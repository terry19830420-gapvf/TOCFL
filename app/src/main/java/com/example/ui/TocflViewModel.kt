package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.curriculum.DynamicExamEngine
import com.example.data.curriculum.TocflCurriculumRepository
import com.example.data.local.LessonProgressEntity
import com.example.data.local.MockExamResultEntity
import com.example.data.local.PreferencesRepository
import com.example.data.local.ProgressRepository
import com.example.data.local.UserSettings
import com.example.data.local.VocabProgressEntity
import com.example.data.model.Lesson
import com.example.data.model.ListeningQuestion
import com.example.data.model.QuizQuestion
import com.example.data.model.ReadingPassageSet
import com.example.data.model.TocflBand
import com.example.data.model.TocflLevel
import com.example.data.model.VocabItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class FlashcardFilter(val labelZh: String, val labelVi: String) {
    ALL("全部", "Tất cả"),
    UNMASTERED("待複習", "Cần ôn"),
    BOOKMARKED("已收藏", "Đã lưu"),
    MASTERED("已熟記", "Đã thuộc")
}

data class MockExamSession(
    val level: TocflLevel,
    val questions: List<QuizQuestion>,
    val currentIndex: Int = 0,
    val answers: Map<Int, Int> = emptyMap(),
    val elapsedSeconds: Int = 0,
    val isFinished: Boolean = false,
    val timeLimitSeconds: Int? = null,
    val isTimedOut: Boolean = false,
    val bandOverride: TocflBand? = null,
    val titleOverride: String? = null
) {
    val answeredCount: Int get() = answers.size
    val correctCount: Int
        get() = questions.indices.count { idx -> answers[idx] == questions[idx].correctIndex }
    val percentage: Int
        get() = if (questions.isEmpty()) 0 else ((correctCount * 100f) / questions.size).toInt()
    val remainingSeconds: Int?
        get() = timeLimitSeconds?.let { (it - elapsedSeconds).coerceAtLeast(0) }
    val saveLevelCode: String
        get() = bandOverride?.let { "BAND_${it.name}" } ?: level.code
}

data class ListeningExamSession(
    val level: TocflLevel,
    val questions: List<ListeningQuestion>,
    val currentIndex: Int = 0,
    val answers: Map<Int, Int> = emptyMap(),
    val playCounts: Map<Int, Int> = emptyMap(),
    val strictBlindMode: Boolean = true,
    val elapsedSeconds: Int = 0,
    val isFinished: Boolean = false,
    val timeLimitSeconds: Int? = null,
    val isTimedOut: Boolean = false
) {
    val answeredCount: Int get() = answers.size
    val correctCount: Int
        get() = questions.indices.count { idx -> answers[idx] == questions[idx].correctIndex }
    val percentage: Int
        get() = if (questions.isEmpty()) 0 else ((correctCount * 100f) / questions.size).toInt()
    val maxReplaysPerQuestion: Int get() = 2
    val remainingSeconds: Int?
        get() = timeLimitSeconds?.let { (it - elapsedSeconds).coerceAtLeast(0) }
}

data class ReadingExamSession(
    val level: TocflLevel,
    val sets: List<ReadingPassageSet>,
    val currentSetIndex: Int = 0,
    val answers: Map<String, Int> = emptyMap(),
    val elapsedSeconds: Int = 0,
    val isFinished: Boolean = false,
    val timeLimitSeconds: Int? = null,
    val isTimedOut: Boolean = false
) {
    val totalQuestions: Int get() = sets.sumOf { it.questions.size }
    val answeredCount: Int get() = answers.size
    val correctCount: Int
        get() = sets.flatMap { it.questions }.count { q -> answers[q.id] == q.correctIndex }
    val percentage: Int
        get() = if (totalQuestions == 0) 0 else ((correctCount * 100f) / totalQuestions).toInt()
    val remainingSeconds: Int?
        get() = timeLimitSeconds?.let { (it - elapsedSeconds).coerceAtLeast(0) }
}

data class TocflMainUiState(
    val settings: UserSettings = UserSettings(),
    val lessonProgressMap: Map<String, LessonProgressEntity> = emptyMap(),
    val vocabProgressMap: Map<String, VocabProgressEntity> = emptyMap(),
    val examHistory: List<MockExamResultEntity> = emptyList()
) {
    val selectedLevel: TocflLevel get() = TocflLevel.fromCode(settings.selectedLevelCode)
    val totalLessonsCount: Int get() = TocflCurriculumRepository.allLessons.size
    val completedLessonsCount: Int get() = lessonProgressMap.values.count { it.isCompleted }
    val totalVocabCount: Int get() = TocflCurriculumRepository.allVocab.size
    val masteredVocabCount: Int get() = vocabProgressMap.values.count { it.isMastered }
    val bookmarkedVocabCount: Int get() = vocabProgressMap.values.count { it.isBookmarked }
    val averageExamScore: Int
        get() = if (examHistory.isEmpty()) 0 else examHistory.map { it.percentage }.average().toInt()

    fun bestExamForLevel(level: TocflLevel): MockExamResultEntity? =
        examHistory.filter { it.levelCode == level.code }.maxByOrNull { it.percentage }

    fun bestListeningForLevel(level: TocflLevel): MockExamResultEntity? =
        examHistory.filter { it.levelCode == "${level.code}_L" }.maxByOrNull { it.percentage }

    fun bestReadingForLevel(level: TocflLevel): MockExamResultEntity? =
        examHistory.filter { it.levelCode == "${level.code}_R" }.maxByOrNull { it.percentage }

    fun bestBandExamFor(band: TocflBand): MockExamResultEntity? =
        examHistory.filter { it.levelCode == "BAND_${band.name}" }.maxByOrNull { it.percentage }

    fun completedCountForLevel(level: TocflLevel): Int =
        TocflCurriculumRepository.lessonsForLevel(level).count { lessonProgressMap[it.id]?.isCompleted == true }

    fun masteredVocabForLevel(level: TocflLevel): Int =
        TocflCurriculumRepository.vocabForLevel(level).count { vocabProgressMap[it.id]?.isMastered == true }

    fun nextUncompletedLesson(): Lesson =
        TocflCurriculumRepository.allLessons.firstOrNull { lessonProgressMap[it.id]?.isCompleted != true }
            ?: TocflCurriculumRepository.allLessons.first()
}

class TocflViewModel(
    private val progressRepo: ProgressRepository,
    private val prefsRepo: PreferencesRepository
) : ViewModel() {

    val mainState: StateFlow<TocflMainUiState> = combine(
        prefsRepo.settingsFlow,
        progressRepo.allLessonProgress,
        progressRepo.allVocabProgress,
        progressRepo.allExamResults
    ) { settings, lessons, vocab, exams ->
        TocflMainUiState(
            settings = settings,
            lessonProgressMap = lessons.associateBy { it.lessonId },
            vocabProgressMap = vocab.associateBy { it.vocabId },
            examHistory = exams
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = TocflMainUiState()
    )

    private val _mockExamSession = MutableStateFlow<MockExamSession?>(null)
    val mockExamSession: StateFlow<MockExamSession?> = _mockExamSession.asStateFlow()

    private val _listeningSession = MutableStateFlow<ListeningExamSession?>(null)
    val listeningSession: StateFlow<ListeningExamSession?> = _listeningSession.asStateFlow()

    private val _readingSession = MutableStateFlow<ReadingExamSession?>(null)
    val readingSession: StateFlow<ReadingExamSession?> = _readingSession.asStateFlow()

    private val _flashcardLevelFilter = MutableStateFlow<TocflLevel?>(null)
    val flashcardLevelFilter: StateFlow<TocflLevel?> = _flashcardLevelFilter.asStateFlow()

    private val _flashcardModeFilter = MutableStateFlow(FlashcardFilter.ALL)
    val flashcardModeFilter: StateFlow<FlashcardFilter> = _flashcardModeFilter.asStateFlow()

    fun selectLevel(level: TocflLevel) {
        viewModelScope.launch {
            prefsRepo.setSelectedLevel(level.code)
        }
    }

    fun setTargetLevel(level: TocflLevel) {
        viewModelScope.launch {
            prefsRepo.setTargetLevel(level.code)
        }
    }

    fun setShowPinyin(enabled: Boolean) {
        viewModelScope.launch { prefsRepo.setShowPinyin(enabled) }
    }

    fun setShowZhuyin(enabled: Boolean) {
        viewModelScope.launch { prefsRepo.setShowZhuyin(enabled) }
    }

    fun setShowVietnameseHints(enabled: Boolean) {
        viewModelScope.launch { prefsRepo.setShowVietnameseHints(enabled) }
    }

    fun setSpeechRate(rate: Float) {
        viewModelScope.launch { prefsRepo.setSpeechRate(rate) }
    }

    fun toggleBookmark(vocab: VocabItem) {
        viewModelScope.launch {
            progressRepo.toggleVocabBookmark(vocab.id, vocab.level.code)
        }
    }

    fun setVocabMastered(vocab: VocabItem, mastered: Boolean) {
        viewModelScope.launch {
            progressRepo.setVocabMastered(vocab.id, vocab.level.code, mastered)
        }
    }

    fun markLessonCompleted(lesson: Lesson, quizScore: Int) {
        viewModelScope.launch {
            progressRepo.markLessonCompleted(lesson.id, lesson.level.code, quizScore)
        }
    }

    fun setFlashcardLevelFilter(level: TocflLevel?) {
        _flashcardLevelFilter.value = level
    }

    fun setFlashcardModeFilter(mode: FlashcardFilter) {
        _flashcardModeFilter.value = mode
    }

    fun startMockExam(level: TocflLevel, timedMode: Boolean = true) {
        val settings = mainState.value.settings
        val questions = DynamicExamEngine.buildSmartGeneralPaper(
            level = level,
            seenIds = settings.seenQuestionIds,
            wrongIds = settings.wrongQuestionIds
        )
        _mockExamSession.value = MockExamSession(
            level = level,
            questions = questions,
            timeLimitSeconds = if (timedMode) level.examMinutes * 60 else null
        )
    }

    fun startBandFullMockExam(band: TocflBand) {
        val settings = mainState.value.settings
        val questions = DynamicExamEngine.buildBandFullMockPaper(
            band = band,
            seenIds = settings.seenQuestionIds,
            wrongIds = settings.wrongQuestionIds
        )
        val representativeLevel = when (band) {
            TocflBand.A -> TocflLevel.A2
            TocflBand.B -> TocflLevel.B2
            TocflBand.C -> TocflLevel.C2
        }
        _mockExamSession.value = MockExamSession(
            level = representativeLevel,
            questions = questions,
            timeLimitSeconds = 60 * 60, // Official 60-minute countdown
            bandOverride = band,
            titleOverride = "${band.code} 全真 50 題"
        )
    }

    fun startWrongDrillExam(level: TocflLevel) {
        val settings = mainState.value.settings
        val questions = DynamicExamEngine.buildWrongOnlyGeneralPaper(
            level = level,
            wrongIds = settings.wrongQuestionIds
        )
        if (questions.isNotEmpty()) {
            _mockExamSession.value = MockExamSession(
                level = level,
                questions = questions,
                timeLimitSeconds = null,
                titleOverride = "${level.code} 錯題重練"
            )
        }
    }

    fun selectMockAnswer(questionIndex: Int, optionIndex: Int) {
        _mockExamSession.update { session ->
            if (session == null || session.isFinished) return@update session
            session.copy(answers = session.answers + (questionIndex to optionIndex))
        }
    }

    fun goToMockQuestion(index: Int) {
        _mockExamSession.update { session ->
            if (session == null) return@update null
            session.copy(currentIndex = index.coerceIn(0, (session.questions.size - 1).coerceAtLeast(0)))
        }
    }

    fun tickMockExamSecond() {
        val current = _mockExamSession.value ?: return
        if (current.isFinished) return
        val nextElapsed = current.elapsedSeconds + 1
        val limit = current.timeLimitSeconds
        if (limit != null && nextElapsed >= limit) {
            _mockExamSession.value = current.copy(elapsedSeconds = limit, isTimedOut = true)
            submitMockExam(timedOut = true)
        } else {
            _mockExamSession.value = current.copy(elapsedSeconds = nextElapsed)
        }
    }

    fun submitMockExam(timedOut: Boolean = false) {
        val current = _mockExamSession.value ?: return
        if (current.isFinished) return
        val finished = current.copy(isFinished = true, isTimedOut = timedOut || current.isTimedOut)
        _mockExamSession.value = finished
        val correctIds = mutableSetOf<String>()
        val wrongIds = mutableSetOf<String>()
        finished.questions.forEachIndexed { idx, q ->
            if (finished.answers[idx] == q.correctIndex) correctIds.add(q.id) else wrongIds.add(q.id)
        }
        viewModelScope.launch {
            prefsRepo.recordExamOutcome(correctIds, wrongIds)
            progressRepo.saveMockExamResult(
                levelCode = finished.saveLevelCode,
                correctCount = finished.correctCount,
                totalCount = finished.questions.size,
                elapsedSeconds = finished.elapsedSeconds
            )
        }
    }

    fun closeMockExam() {
        _mockExamSession.value = null
    }

    // Blind Listening Exam
    fun startListeningExam(level: TocflLevel, strictBlind: Boolean = true, timedMode: Boolean = true) {
        val settings = mainState.value.settings
        val qs = DynamicExamEngine.buildSmartListeningPaper(
            level = level,
            seenIds = settings.seenQuestionIds,
            wrongIds = settings.wrongQuestionIds
        )
        _listeningSession.value = ListeningExamSession(
            level = level,
            questions = qs,
            strictBlindMode = strictBlind,
            timeLimitSeconds = if (timedMode) 18 * 60 else null
        )
    }

    fun recordListeningPlay(questionIndex: Int) {
        _listeningSession.update { session ->
            if (session == null) return@update null
            val current = session.playCounts[questionIndex] ?: 0
            session.copy(playCounts = session.playCounts + (questionIndex to (current + 1)))
        }
    }

    fun toggleListeningBlindMode() {
        _listeningSession.update { session ->
            if (session == null || session.isFinished) return@update session
            session.copy(strictBlindMode = !session.strictBlindMode)
        }
    }

    fun selectListeningAnswer(questionIndex: Int, optionIndex: Int) {
        _listeningSession.update { session ->
            if (session == null || session.isFinished) return@update session
            session.copy(answers = session.answers + (questionIndex to optionIndex))
        }
    }

    fun goToListeningQuestion(index: Int) {
        _listeningSession.update { session ->
            if (session == null) return@update null
            session.copy(currentIndex = index.coerceIn(0, (session.questions.size - 1).coerceAtLeast(0)))
        }
    }

    fun tickListeningSecond() {
        val current = _listeningSession.value ?: return
        if (current.isFinished) return
        val nextElapsed = current.elapsedSeconds + 1
        val limit = current.timeLimitSeconds
        if (limit != null && nextElapsed >= limit) {
            _listeningSession.value = current.copy(elapsedSeconds = limit, isTimedOut = true)
            submitListeningExam(timedOut = true)
        } else {
            _listeningSession.value = current.copy(elapsedSeconds = nextElapsed)
        }
    }

    fun submitListeningExam(timedOut: Boolean = false) {
        val current = _listeningSession.value ?: return
        if (current.isFinished) return
        val finished = current.copy(isFinished = true, isTimedOut = timedOut || current.isTimedOut)
        _listeningSession.value = finished
        val correctIds = mutableSetOf<String>()
        val wrongIds = mutableSetOf<String>()
        finished.questions.forEachIndexed { idx, q ->
            if (finished.answers[idx] == q.correctIndex) correctIds.add(q.id) else wrongIds.add(q.id)
        }
        viewModelScope.launch {
            prefsRepo.recordExamOutcome(correctIds, wrongIds)
            progressRepo.saveMockExamResult(
                levelCode = "${finished.level.code}_L",
                correctCount = finished.correctCount,
                totalCount = finished.questions.size,
                elapsedSeconds = finished.elapsedSeconds
            )
        }
    }

    fun closeListeningExam() {
        _listeningSession.value = null
    }

    // Multi-Paragraph Reading Exam
    fun startReadingExam(level: TocflLevel, timedMode: Boolean = true) {
        val settings = mainState.value.settings
        val sets = DynamicExamEngine.buildShuffledReadingPaper(
            level = level,
            seenIds = settings.seenQuestionIds,
            wrongIds = settings.wrongQuestionIds
        )
        _readingSession.value = ReadingExamSession(
            level = level,
            sets = sets,
            timeLimitSeconds = if (timedMode) 30 * 60 else null
        )
    }

    fun selectReadingAnswer(questionId: String, optionIndex: Int) {
        _readingSession.update { session ->
            if (session == null || session.isFinished) return@update session
            session.copy(answers = session.answers + (questionId to optionIndex))
        }
    }

    fun goToReadingSet(index: Int) {
        _readingSession.update { session ->
            if (session == null) return@update null
            session.copy(currentSetIndex = index.coerceIn(0, (session.sets.size - 1).coerceAtLeast(0)))
        }
    }

    fun tickReadingSecond() {
        val current = _readingSession.value ?: return
        if (current.isFinished) return
        val nextElapsed = current.elapsedSeconds + 1
        val limit = current.timeLimitSeconds
        if (limit != null && nextElapsed >= limit) {
            _readingSession.value = current.copy(elapsedSeconds = limit, isTimedOut = true)
            submitReadingExam(timedOut = true)
        } else {
            _readingSession.value = current.copy(elapsedSeconds = nextElapsed)
        }
    }

    fun submitReadingExam(timedOut: Boolean = false) {
        val current = _readingSession.value ?: return
        if (current.isFinished) return
        val finished = current.copy(isFinished = true, isTimedOut = timedOut || current.isTimedOut)
        _readingSession.value = finished
        val correctIds = mutableSetOf<String>()
        val wrongIds = mutableSetOf<String>()
        finished.sets.flatMap { it.questions }.forEach { q ->
            if (finished.answers[q.id] == q.correctIndex) correctIds.add(q.id) else wrongIds.add(q.id)
        }
        viewModelScope.launch {
            prefsRepo.recordExamOutcome(correctIds, wrongIds)
            progressRepo.saveMockExamResult(
                levelCode = "${finished.level.code}_R",
                correctCount = finished.correctCount,
                totalCount = finished.totalQuestions,
                elapsedSeconds = finished.elapsedSeconds
            )
        }
    }

    fun closeReadingExam() {
        _readingSession.value = null
    }

    fun resetAllProgress() {
        viewModelScope.launch {
            progressRepo.resetAllProgress()
            prefsRepo.clearQuestionTracking()
        }
    }

    class Factory(
        private val progressRepo: ProgressRepository,
        private val prefsRepo: PreferencesRepository
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return TocflViewModel(progressRepo, prefsRepo) as T
        }
    }
}
