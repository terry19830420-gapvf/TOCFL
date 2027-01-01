package com.example.data.curriculum

import com.example.data.model.GrammarPoint
import com.example.data.model.Lesson
import com.example.data.model.ListeningQuestion
import com.example.data.model.QuizQuestion
import com.example.data.model.ReadingPassageSet
import com.example.data.model.TocflLevel
import com.example.data.model.VocabItem

object TocflCurriculumRepository {

    val allLessons: List<Lesson> = (
        BandACurriculum.lessons +
            A1ExtraCurriculum.lessons +
            A2ExtraCurriculum.lessons +
            BandBCurriculum.lessons +
            B1ExtraCurriculum.lessons +
            B2ExtraCurriculum.lessons +
            BandCCurriculum.lessons +
            C1ExtraCurriculum.lessons +
            C2ExtraCurriculum.lessons
        ).sortedWith(compareBy({ it.level.ordinal }, { it.order }))

    private val lessonVocab: List<VocabItem> = allLessons.flatMap { it.vocabList }

    val lessonVocabCount: Int = lessonVocab.size

    private val expandedBankVocab: List<VocabItem> =
        VocabBankA.a1Words +
            VocabBankA.a2Words +
            VocabBankB.b1Words +
            VocabBankB.b2Words +
            VocabBankC.c1Words +
            VocabBankC.c2Words +
            VocabBankExtra.allExtraWords +
            VocabBankScaleA.a1Words +
            VocabBankScaleA.a2Words +
            VocabBankScaleB.b1Words +
            VocabBankScaleB.b2Words +
            VocabBankScaleC.c1Words +
            VocabBankScaleC.c2Words

    val allVocab: List<VocabItem> = (lessonVocab + expandedBankVocab)
        .distinctBy { "${it.level.code}:${it.word.trim()}" }

    val allGrammar: List<GrammarPoint> = allLessons.flatMap { it.grammarList }

    val allQuestions: List<QuizQuestion> =
        allLessons.flatMap { it.quizList } +
            MockQuizExtraBank.allQuestions +
            SynonymGrammarBank.allQuestions

    val allListeningQuestions: List<ListeningQuestion> =
        ListeningBank.allQuestions + ListeningBankExtra.allQuestions

    val allReadingSets: List<ReadingPassageSet> =
        ReadingBank.allSets + ReadingBankExtra.allSets + InfoReadingBank.allSets

    val totalReadingQuestions: Int = allReadingSets.sumOf { it.questions.size }

    fun lessonsForLevel(level: TocflLevel): List<Lesson> =
        allLessons.filter { it.level == level }.sortedBy { it.order }

    fun lessonById(id: String): Lesson? =
        allLessons.firstOrNull { it.id == id }

    fun vocabForLevel(level: TocflLevel): List<VocabItem> =
        allVocab.filter { it.level == level }

    fun grammarForLevel(level: TocflLevel): List<GrammarPoint> =
        allGrammar.filter { it.level == level }

    fun questionsForLevel(level: TocflLevel): List<QuizQuestion> =
        allQuestions.filter { it.level == level }

    fun listeningForLevel(level: TocflLevel): List<ListeningQuestion> =
        allListeningQuestions.filter { it.level == level }

    fun readingSetsForLevel(level: TocflLevel): List<ReadingPassageSet> =
        allReadingSets.filter { it.level == level }

    fun mockExamQuestionsForLevel(level: TocflLevel): List<QuizQuestion> {
        val levelQuestions = questionsForLevel(level)
        return levelQuestions.shuffled()
    }
}

