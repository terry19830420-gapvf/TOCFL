package com.example.data.local

import kotlinx.coroutines.flow.Flow

class ProgressRepository(private val dao: TocflProgressDao) {

    val allLessonProgress: Flow<List<LessonProgressEntity>> = dao.observeAllLessonProgress()
    val allVocabProgress: Flow<List<VocabProgressEntity>> = dao.observeAllVocabProgress()
    val allExamResults: Flow<List<MockExamResultEntity>> = dao.observeAllExamResults()

    suspend fun markLessonCompleted(lessonId: String, levelCode: String, quizScore: Int) {
        val existing = dao.getLessonProgress(lessonId)
        val best = maxOf(existing?.bestQuizScore ?: 0, quizScore)
        dao.upsertLessonProgress(
            LessonProgressEntity(
                lessonId = lessonId,
                levelCode = levelCode,
                isCompleted = true,
                bestQuizScore = best,
                updatedAt = System.currentTimeMillis()
            )
        )
    }

    suspend fun toggleVocabBookmark(vocabId: String, levelCode: String) {
        val existing = dao.getVocabProgress(vocabId)
        val newBookmark = !(existing?.isBookmarked ?: false)
        dao.upsertVocabProgress(
            VocabProgressEntity(
                vocabId = vocabId,
                levelCode = levelCode,
                isBookmarked = newBookmark,
                isMastered = existing?.isMastered ?: false,
                reviewCount = existing?.reviewCount ?: 0,
                updatedAt = System.currentTimeMillis()
            )
        )
    }

    suspend fun setVocabMastered(vocabId: String, levelCode: String, mastered: Boolean) {
        val existing = dao.getVocabProgress(vocabId)
        dao.upsertVocabProgress(
            VocabProgressEntity(
                vocabId = vocabId,
                levelCode = levelCode,
                isBookmarked = existing?.isBookmarked ?: false,
                isMastered = mastered,
                reviewCount = (existing?.reviewCount ?: 0) + 1,
                updatedAt = System.currentTimeMillis()
            )
        )
    }

    suspend fun saveMockExamResult(
        levelCode: String,
        correctCount: Int,
        totalCount: Int,
        elapsedSeconds: Int
    ) {
        val pct = if (totalCount > 0) ((correctCount * 100f) / totalCount).toInt() else 0
        dao.insertExamResult(
            MockExamResultEntity(
                levelCode = levelCode,
                correctCount = correctCount,
                totalCount = totalCount,
                percentage = pct,
                elapsedSeconds = elapsedSeconds,
                timestamp = System.currentTimeMillis()
            )
        )
    }

    suspend fun resetAllProgress() {
        dao.clearLessonProgress()
        dao.clearVocabProgress()
        dao.clearExamResults()
    }
}
