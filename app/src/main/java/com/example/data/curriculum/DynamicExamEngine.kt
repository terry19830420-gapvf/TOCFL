package com.example.data.curriculum

import com.example.data.model.ListeningQuestion
import com.example.data.model.QuizQuestion
import com.example.data.model.ReadingPassageQuestion
import com.example.data.model.ReadingPassageSet
import com.example.data.model.TocflBand
import com.example.data.model.TocflLevel
import com.example.data.model.VocabItem
import java.util.UUID

/**
 * Anti-memorization exam builder:
 * 1. Shuffles A/B/C/D options inside every question while preserving the true correctIndex.
 * 2. Prioritizes previously wrong questions (spaced review) and unseen questions before repeating seen items.
 * 3. Procedurally generates fresh cloze, Zh->Vi, Vi->Zh, and blind TTS listening items from the full vocab bank.
 */
object DynamicExamEngine {

    private fun shuffleOptions(options: List<String>, correctIndex: Int): Pair<List<String>, Int> {
        if (options.size <= 1 || correctIndex !in options.indices) return options to correctIndex
        val tagged = options.mapIndexed { idx, text -> (idx == correctIndex) to text }.shuffled()
        val newCorrect = tagged.indexOfFirst { it.first }.coerceAtLeast(0)
        return tagged.map { it.second } to newCorrect
    }

    fun QuizQuestion.withShuffledOptions(): QuizQuestion {
        val (newOpts, newIdx) = shuffleOptions(options, correctIndex)
        return copy(options = newOpts, correctIndex = newIdx)
    }

    fun ListeningQuestion.withShuffledOptions(): ListeningQuestion {
        val (newOpts, newIdx) = shuffleOptions(options, correctIndex)
        return copy(options = newOpts, correctIndex = newIdx)
    }

    fun ReadingPassageQuestion.withShuffledOptions(): ReadingPassageQuestion {
        val (newOpts, newIdx) = shuffleOptions(options, correctIndex)
        return copy(options = newOpts, correctIndex = newIdx)
    }

    fun ReadingPassageSet.withShuffledOptions(): ReadingPassageSet =
        copy(questions = questions.map { it.withShuffledOptions() })

    private fun pickDistinctDistractors(
        target: VocabItem,
        pool: List<VocabItem>,
        selector: (VocabItem) -> String,
        count: Int = 3
    ): List<String> {
        val correctText = selector(target).trim()
        // Prefer same part-of-speech first so distractors feel realistic, then any word in same level
        val samePos = pool.filter { it.id != target.id && it.partOfSpeech == target.partOfSpeech }.shuffled()
        val others = pool.filter { it.id != target.id && it.partOfSpeech != target.partOfSpeech }.shuffled()

        val result = mutableListOf<String>()
        val used = mutableSetOf(correctText)
        for (candidate in (samePos + others)) {
            if (result.size >= count) break
            val value = selector(candidate).trim()
            if (value.isNotEmpty() && used.add(value)) {
                result.add(value)
            }
        }
        return result
    }

    private fun generateDynamicGeneralQuestion(
        vocab: VocabItem,
        pool: List<VocabItem>,
        templateSeed: Int
    ): QuizQuestion? {
        val canCloze = vocab.exampleZh.isNotBlank() &&
            vocab.word.isNotBlank() &&
            vocab.exampleZh.contains(vocab.word)

        val mode = when {
            canCloze && templateSeed % 3 == 0 -> 0 // Cloze example sentence
            templateSeed % 3 == 1 -> 1 // Zh -> Vi meaning
            else -> 2 // Vi -> Zh word
        }

        val uid = "dyn_g_${vocab.id}_$mode"
        return when (mode) {
            0 -> {
                val distractors = pickDistinctDistractors(vocab, pool, { it.word })
                if (distractors.size < 3) return null
                val blanked = vocab.exampleZh.replace(vocab.word, "＿＿＿")
                val rawOptions = listOf(vocab.word) + distractors
                val (opts, ans) = shuffleOptions(rawOptions, 0)
                QuizQuestion(
                    id = uid,
                    level = vocab.level,
                    lessonId = vocab.lessonId,
                    categoryZh = "動態例句填空",
                    categoryVi = "Điền từ vào câu (động)",
                    passageZh = null,
                    promptZh = blanked,
                    hintVi = vocab.exampleVi,
                    options = opts,
                    correctIndex = ans,
                    explanationZh = "正確詞彙為「${vocab.word}」（${vocab.pinyin}）：${vocab.noteZh}",
                    explanationVi = "「${vocab.word}」nghĩa là ${vocab.meaningVi}. Câu đầy đủ: ${vocab.exampleZh}"
                )
            }
            1 -> {
                val distractors = pickDistinctDistractors(vocab, pool, { it.meaningVi })
                if (distractors.size < 3) return null
                val rawOptions = listOf(vocab.meaningVi) + distractors
                val (opts, ans) = shuffleOptions(rawOptions, 0)
                QuizQuestion(
                    id = uid,
                    level = vocab.level,
                    lessonId = vocab.lessonId,
                    categoryZh = "動態字義測驗",
                    categoryVi = "Chọn nghĩa tiếng Việt (động)",
                    passageZh = null,
                    promptZh = "請問「${vocab.word}」最適合的意思是？",
                    hintVi = "Từ loại: ${vocab.partOfSpeech} • ${vocab.pinyin}",
                    options = opts,
                    correctIndex = ans,
                    explanationZh = "「${vocab.word}」（${vocab.pinyin}）台灣常用例句：${vocab.exampleZh}",
                    explanationVi = "Nghĩa chính xác: ${vocab.meaningVi}. Ví dụ: ${vocab.exampleVi}"
                )
            }
            else -> {
                val distractors = pickDistinctDistractors(vocab, pool, { it.word })
                if (distractors.size < 3) return null
                val rawOptions = listOf(vocab.word) + distractors
                val (opts, ans) = shuffleOptions(rawOptions, 0)
                QuizQuestion(
                    id = uid,
                    level = vocab.level,
                    lessonId = vocab.lessonId,
                    categoryZh = "動態選詞測驗",
                    categoryVi = "Chọn từ tiếng Trung (động)",
                    passageZh = null,
                    promptZh = "哪一個詞語符合「${vocab.meaningVi}」的意思？",
                    hintVi = "Từ loại: ${vocab.partOfSpeech}",
                    options = opts,
                    correctIndex = ans,
                    explanationZh = "正確答案是「${vocab.word}」（${vocab.pinyin}）。例句：${vocab.exampleZh}",
                    explanationVi = "Đáp án đúng: ${vocab.word} (${vocab.pinyin}) — ${vocab.exampleVi}"
                )
            }
        }
    }

    private fun generateDynamicListeningQuestion(
        vocab: VocabItem,
        pool: List<VocabItem>,
        templateSeed: Int
    ): ListeningQuestion? {
        val hasExample = vocab.exampleZh.isNotBlank() && vocab.exampleVi.isNotBlank()
        val mode = if (hasExample && templateSeed % 2 == 0) 0 else 1
        val uid = "dyn_l_${vocab.id}_$mode"

        return if (mode == 0) {
            val distractors = pickDistinctDistractors(vocab, pool, { it.exampleVi })
            if (distractors.size < 3) return null
            val rawOptions = listOf(vocab.exampleVi) + distractors
            val (opts, ans) = shuffleOptions(rawOptions, 0)
            ListeningQuestion(
                id = uid,
                level = vocab.level,
                categoryZh = "動態句義盲聽",
                categoryVi = "Nghe hiểu câu (động)",
                scenarioZh = "單句語音辨識 / Nghe câu đơn (${vocab.level.code})",
                scriptZh = vocab.exampleZh,
                promptZh = "請問剛才聽到的句子是什麼意思？",
                options = opts,
                correctIndex = ans,
                explanationZh = "原文：「${vocab.exampleZh}」（核心詞：${vocab.word}）",
                explanationVi = "Nghĩa đúng: ${vocab.exampleVi} (${vocab.word}: ${vocab.meaningVi})",
                isDialogue = false
            )
        } else {
            val distractors = pickDistinctDistractors(vocab, pool, { it.meaningVi })
            if (distractors.size < 3) return null
            val rawOptions = listOf(vocab.meaningVi) + distractors
            val (opts, ans) = shuffleOptions(rawOptions, 0)
            ListeningQuestion(
                id = uid,
                level = vocab.level,
                categoryZh = "動態聽詞辨義",
                categoryVi = "Nghe từ chọn nghĩa (động)",
                scenarioZh = "單字與例句聽辨 / Nghe từ trọng tâm",
                scriptZh = if (hasExample) "${vocab.word}。\n${vocab.exampleZh}" else vocab.word,
                promptZh = "請問剛才讀出的關鍵詞是什麼意思？",
                options = opts,
                correctIndex = ans,
                explanationZh = "關鍵詞：「${vocab.word}」（${vocab.pinyin}）— ${vocab.exampleZh}",
                explanationVi = "Nghĩa chính xác: ${vocab.meaningVi}",
                isDialogue = false
            )
        }
    }

    /**
     * Builds a fresh 22-question General Mock Exam paper combining:
     * - Curated official-style questions (wrong-first -> unseen-first -> seen fallback)
     * - Procedurally generated dynamic vocab/cloze questions (wrong-first -> unseen-first)
     * Every question has randomized A/B/C/D options and fresh question ordering.
     */
    fun buildSmartGeneralPaper(
        level: TocflLevel,
        seenIds: Set<String>,
        wrongIds: Set<String>,
        targetSize: Int = 22,
        curatedTarget: Int = 12
    ): List<QuizQuestion> {
        val curatedAll = TocflCurriculumRepository.questionsForLevel(level)
        val wrongCurated = curatedAll.filter { it.id in wrongIds }.shuffled()
        val unseenCurated = curatedAll.filter { it.id !in seenIds && it.id !in wrongIds }.shuffled()
        val seenCurated = curatedAll.filter { it.id in seenIds && it.id !in wrongIds }.shuffled()
        val chosenCurated = (wrongCurated + unseenCurated + seenCurated).take(curatedTarget)

        val vocabPool = TocflCurriculumRepository.vocabForLevel(level)
        val dynamicNeeded = (targetSize - chosenCurated.size).coerceAtLeast(0)
        val randomBase = (0..1000).random()

        // Prioritize unseen dynamic vocab items
        val prioritizedVocab = vocabPool.sortedBy { v ->
            val anyWrong = (0..2).any { "dyn_g_${v.id}_$it" in wrongIds }
            val anyUnseen = (0..2).any { "dyn_g_${v.id}_$it" !in seenIds }
            when {
                anyWrong -> 0
                anyUnseen -> 1
                else -> 2
            }
        }.let { list ->
            val g0 = list.filter { v -> (0..2).any { "dyn_g_${v.id}_$it" in wrongIds } }.shuffled()
            val g1 = list.filter { v -> (0..2).none { "dyn_g_${v.id}_$it" in wrongIds } && (0..2).any { "dyn_g_${v.id}_$it" !in seenIds } }.shuffled()
            val g2 = list.filter { v -> (0..2).none { "dyn_g_${v.id}_$it" in wrongIds } && (0..2).all { "dyn_g_${v.id}_$it" in seenIds } }.shuffled()
            g0 + g1 + g2
        }

        val chosenDynamic = mutableListOf<QuizQuestion>()
        for ((idx, vocab) in prioritizedVocab.withIndex()) {
            if (chosenDynamic.size >= dynamicNeeded) break
            // Pick a template seed not yet seen if possible
            val preferredSeed = (0..2).firstOrNull { "dyn_g_${vocab.id}_$it" !in seenIds }
                ?: (randomBase + idx)
            generateDynamicGeneralQuestion(vocab, vocabPool, preferredSeed)?.let {
                chosenDynamic.add(it)
            }
        }

        return (chosenCurated.map { it.withShuffledOptions() } + chosenDynamic).shuffled()
    }

    /**
     * Builds a fresh 14-question Blind Listening paper mixing:
     * - 8 curated multi-turn dialogues & broadcasts (wrong-first -> unseen-first)
     * - 6 dynamically generated blind TTS sentence/word listening items from the vocab bank
     */
    fun buildSmartListeningPaper(
        level: TocflLevel,
        seenIds: Set<String>,
        wrongIds: Set<String>,
        targetSize: Int = 14,
        curatedTarget: Int = 8
    ): List<ListeningQuestion> {
        val curatedAll = TocflCurriculumRepository.listeningForLevel(level)
        val wrongCurated = curatedAll.filter { it.id in wrongIds }.shuffled()
        val unseenCurated = curatedAll.filter { it.id !in seenIds && it.id !in wrongIds }.shuffled()
        val seenCurated = curatedAll.filter { it.id in seenIds && it.id !in wrongIds }.shuffled()
        val chosenCurated = (wrongCurated + unseenCurated + seenCurated).take(curatedTarget)

        val vocabPool = TocflCurriculumRepository.vocabForLevel(level)
        val dynamicNeeded = (targetSize - chosenCurated.size).coerceAtLeast(0)
        val prioritizedVocab = vocabPool.sortedBy { v ->
            val anyUnseen = (0..1).any { "dyn_l_${v.id}_$it" !in seenIds }
            if (anyUnseen) 0 else 1
        }.let { list ->
            val g0 = list.filter { v -> (0..1).any { "dyn_l_${v.id}_$it" !in seenIds } }.shuffled()
            val g1 = list.filter { v -> (0..1).all { "dyn_l_${v.id}_$it" in seenIds } }.shuffled()
            g0 + g1
        }

        val chosenDynamic = mutableListOf<ListeningQuestion>()
        for ((idx, vocab) in prioritizedVocab.withIndex()) {
            if (chosenDynamic.size >= dynamicNeeded) break
            val seed = (0..1).firstOrNull { "dyn_l_${vocab.id}_$it" !in seenIds } ?: idx
            generateDynamicListeningQuestion(vocab, vocabPool, seed)?.let {
                chosenDynamic.add(it)
            }
        }

        return (chosenCurated.map { it.withShuffledOptions() } + chosenDynamic).shuffled()
    }

    /**
     * Shuffles reading set order (wrong/unseen sets first) and randomizes A/B/C/D options inside each question.
     */
    fun buildShuffledReadingPaper(
        level: TocflLevel,
        seenIds: Set<String>,
        wrongIds: Set<String>
    ): List<ReadingPassageSet> {
        val allSets = TocflCurriculumRepository.readingSetsForLevel(level)
        val wrongSets = allSets.filter { s -> s.questions.any { it.id in wrongIds } }.shuffled()
        val unseenSets = allSets.filter { s ->
            s.questions.none { it.id in wrongIds } && s.questions.any { it.id !in seenIds }
        }.shuffled()
        val seenSets = allSets.filter { s ->
            s.questions.none { it.id in wrongIds } && s.questions.all { it.id in seenIds }
        }.shuffled()
        return (wrongSets + unseenSets + seenSets).map { it.withShuffledOptions() }
    }

    /**
     * Builds a targeted wrong-answer review quiz for General Mock mode.
     */
    fun buildWrongOnlyGeneralPaper(
        level: TocflLevel,
        wrongIds: Set<String>
    ): List<QuizQuestion> {
        val curatedWrong = TocflCurriculumRepository.questionsForLevel(level)
            .filter { it.id in wrongIds }
            .map { it.withShuffledOptions() }
        val vocabPool = TocflCurriculumRepository.vocabForLevel(level)
        val dynamicWrong = wrongIds
            .filter { it.startsWith("dyn_g_") }
            .mapNotNull { id ->
                // dyn_g_<vocabId>_<mode>
                val raw = id.removePrefix("dyn_g_")
                val mode = raw.substringAfterLast("_").toIntOrNull() ?: return@mapNotNull null
                val vocabId = raw.substringBeforeLast("_")
                val vocab = vocabPool.firstOrNull { it.id == vocabId } ?: return@mapNotNull null
                generateDynamicGeneralQuestion(vocab, vocabPool, mode)
            }
        val combined = (curatedWrong + dynamicWrong).shuffled()
        return if (combined.isNotEmpty()) combined else emptyList()
    }

    /**
     * Helper for quick counts shown in MockExamHubScreen badges.
     */
    fun unseenCuratedGeneralCount(level: TocflLevel, seenIds: Set<String>): Int =
        TocflCurriculumRepository.questionsForLevel(level).count { it.id !in seenIds }

    fun wrongGeneralCount(level: TocflLevel, wrongIds: Set<String>): Int {
        val curated = TocflCurriculumRepository.questionsForLevel(level).count { it.id in wrongIds }
        val vocabIds = TocflCurriculumRepository.vocabForLevel(level).map { it.id }.toSet()
        val dynamic = wrongIds.count { id ->
            id.startsWith("dyn_g_") && id.removePrefix("dyn_g_").substringBeforeLast("_") in vocabIds
        }
        return curated + dynamic
    }

    /**
     * Builds a full-length 50-question mixed simulation paper for an official TOCFL Band
     * (Band A = A1+A2, Band B = B1+B2, Band C = C1+C2), prioritizing wrong & unseen curated
     * questions (including synonym/grammar discrimination) plus dynamic vocab/cloze questions.
     * All options are shuffled and questions are randomly ordered across both levels.
     */
    fun buildBandFullMockPaper(
        band: TocflBand,
        seenIds: Set<String>,
        wrongIds: Set<String>,
        targetSize: Int = 50,
        curatedTarget: Int = 34
    ): List<QuizQuestion> {
        val bandLevels = TocflLevel.entries.filter { it.band == band }
        val curatedAll = bandLevels.flatMap { TocflCurriculumRepository.questionsForLevel(it) }
        val wrongCurated = curatedAll.filter { it.id in wrongIds }.shuffled()
        val unseenCurated = curatedAll.filter { it.id !in seenIds && it.id !in wrongIds }.shuffled()
        val seenCurated = curatedAll.filter { it.id in seenIds && it.id !in wrongIds }.shuffled()
        val chosenCurated = (wrongCurated + unseenCurated + seenCurated).take(curatedTarget)

        val vocabPool = bandLevels.flatMap { TocflCurriculumRepository.vocabForLevel(it) }
        val dynamicNeeded = (targetSize - chosenCurated.size).coerceAtLeast(0)
        val randomBase = (0..1000).random()

        val wrongVocab = vocabPool.filter { v -> (0..2).any { "dyn_g_${v.id}_$it" in wrongIds } }.shuffled()
        val unseenVocab = vocabPool.filter { v ->
            (0..2).none { "dyn_g_${v.id}_$it" in wrongIds } &&
                (0..2).any { "dyn_g_${v.id}_$it" !in seenIds }
        }.shuffled()
        val seenVocab = vocabPool.filter { v ->
            (0..2).none { "dyn_g_${v.id}_$it" in wrongIds } &&
                (0..2).all { "dyn_g_${v.id}_$it" in seenIds }
        }.shuffled()
        val prioritizedVocab = wrongVocab + unseenVocab + seenVocab

        val chosenDynamic = mutableListOf<QuizQuestion>()
        for ((idx, vocab) in prioritizedVocab.withIndex()) {
            if (chosenDynamic.size >= dynamicNeeded) break
            val sameLevelPool = TocflCurriculumRepository.vocabForLevel(vocab.level)
            val preferredSeed = (0..2).firstOrNull { "dyn_g_${vocab.id}_$it" !in seenIds }
                ?: (randomBase + idx)
            generateDynamicGeneralQuestion(vocab, sameLevelPool, preferredSeed)?.let {
                chosenDynamic.add(it)
            }
        }

        return (chosenCurated.map { it.withShuffledOptions() } + chosenDynamic).shuffled()
    }

    fun synonymQuestionCount(level: TocflLevel): Int =
        SynonymGrammarBank.allQuestions.count { it.level == level }

    fun infoReadingSetCount(level: TocflLevel): Int =
        InfoReadingBank.allSets.count { it.level == level }

    fun unseenCuratedListeningCount(level: TocflLevel, seenIds: Set<String>): Int =
        TocflCurriculumRepository.listeningForLevel(level).count { it.id !in seenIds }

    fun unseenReadingQuestionCount(level: TocflLevel, seenIds: Set<String>): Int =
        TocflCurriculumRepository.readingSetsForLevel(level).flatMap { it.questions }.count { it.id !in seenIds }

    @Suppress("unused")
    fun freshSessionToken(): String = UUID.randomUUID().toString()
}
