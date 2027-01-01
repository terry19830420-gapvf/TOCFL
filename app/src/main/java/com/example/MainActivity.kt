package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material.icons.outlined.Style
import androidx.compose.material.icons.rounded.BarChart
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Style
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.curriculum.TocflCurriculumRepository
import com.example.data.local.PreferencesRepository
import com.example.data.local.ProgressRepository
import com.example.data.local.TocflDatabase
import com.example.data.model.Lesson
import com.example.ui.FlashcardFilter
import com.example.ui.TocflViewModel
import com.example.ui.screens.FlashcardScreen
import com.example.ui.screens.LearnHomeScreen
import com.example.ui.screens.LessonDetailScreen
import com.example.ui.screens.ListeningExamRunnerScreen
import com.example.ui.screens.MockExamHubScreen
import com.example.ui.screens.MockExamRunnerScreen
import com.example.ui.screens.ProgressScreen
import com.example.ui.screens.ReadingExamRunnerScreen
import com.example.ui.theme.TocflVietTheme
import com.example.util.TaiwanTtsManager

private enum class MainTab(
    val route: String,
    val labelZh: String,
    val labelVi: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
) {
    LEARN("learn", "學習", "Học", Icons.Rounded.MenuBook, Icons.Outlined.MenuBook),
    FLASHCARDS("flashcards", "字卡", "Thẻ từ", Icons.Rounded.Style, Icons.Outlined.Style),
    MOCK_EXAM("mock_exam", "模考", "Thi thử", Icons.Rounded.Quiz, Icons.Outlined.Quiz),
    PROGRESS("progress", "進度", "Tiến độ", Icons.Rounded.BarChart, Icons.Outlined.BarChart)
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TocflVietTheme {
                TocflAppRoot()
            }
        }
    }
}

@Composable
private fun TocflAppRoot() {
    val context = LocalContext.current
    val db = remember(context) { TocflDatabase.getInstance(context) }
    val progressRepo = remember(db) { ProgressRepository(db.progressDao()) }
    val prefsRepo = remember(context) { PreferencesRepository(context) }

    val viewModel: TocflViewModel = viewModel(
        factory = TocflViewModel.Factory(progressRepo, prefsRepo)
    )

    val uiState by viewModel.mainState.collectAsStateWithLifecycle()
    val mockSession by viewModel.mockExamSession.collectAsStateWithLifecycle()
    val listeningSession by viewModel.listeningSession.collectAsStateWithLifecycle()
    val readingSession by viewModel.readingSession.collectAsStateWithLifecycle()
    val flashcardLevelFilter by viewModel.flashcardLevelFilter.collectAsStateWithLifecycle()
    val flashcardModeFilter by viewModel.flashcardModeFilter.collectAsStateWithLifecycle()

    val ttsManager = remember(context) { TaiwanTtsManager(context) }
    val isSpeaking by ttsManager.isSpeaking.collectAsStateWithLifecycle()
    val speakingKey by ttsManager.speakingKey.collectAsStateWithLifecycle()
    DisposableEffect(ttsManager) {
        onDispose { ttsManager.shutdown() }
    }
    val speak: (String) -> Unit = { text ->
        ttsManager.speak(text, uiState.settings.speechRate)
    }

    var currentTab by remember { mutableStateOf(MainTab.LEARN) }
    var activeLesson by remember { mutableStateOf<Lesson?>(null) }

    // Full-screen overlays: Mock / Listening / Reading Exam Runners take priority, then Lesson Detail
    val currentListening = listeningSession
    val currentReading = readingSession
    val currentMock = mockSession
    val currentLesson = activeLesson

    if (currentListening != null) {
        ListeningExamRunnerScreen(
            session = currentListening,
            initialSpeechRate = uiState.settings.speechRate,
            isSpeaking = isSpeaking,
            speakingKey = speakingKey,
            onPlayAudio = { script, rate, key -> ttsManager.speakSegmented(script, rate, key) },
            onStopAudio = { ttsManager.stop() },
            onRecordPlay = { viewModel.recordListeningPlay(it) },
            onToggleBlindMode = { viewModel.toggleListeningBlindMode() },
            onTickSecond = { viewModel.tickListeningSecond() },
            onSelectAnswer = { qIdx, optIdx -> viewModel.selectListeningAnswer(qIdx, optIdx) },
            onGoToQuestion = { viewModel.goToListeningQuestion(it) },
            onSubmit = { viewModel.submitListeningExam() },
            onRetake = {
                viewModel.startListeningExam(
                    level = currentListening.level,
                    strictBlind = currentListening.strictBlindMode,
                    timedMode = currentListening.timeLimitSeconds != null
                )
            },
            onClose = { viewModel.closeListeningExam() }
        )
        return
    }

    if (currentReading != null) {
        ReadingExamRunnerScreen(
            session = currentReading,
            defaultShowHints = uiState.settings.showVietnameseHints,
            onTickSecond = { viewModel.tickReadingSecond() },
            onSelectAnswer = { qId, optIdx -> viewModel.selectReadingAnswer(qId, optIdx) },
            onGoToSet = { viewModel.goToReadingSet(it) },
            onSubmit = { viewModel.submitReadingExam() },
            onRetake = {
                viewModel.startReadingExam(
                    level = currentReading.level,
                    timedMode = currentReading.timeLimitSeconds != null
                )
            },
            onClose = { viewModel.closeReadingExam() },
            onSpeakPassage = { text -> ttsManager.speakSegmented(text, uiState.settings.speechRate, "reading") },
            onStopAudio = { ttsManager.stop() }
        )
        return
    }

    if (currentMock != null) {
        MockExamRunnerScreen(
            session = currentMock,
            defaultShowHints = uiState.settings.showVietnameseHints,
            onTickSecond = { viewModel.tickMockExamSecond() },
            onSelectAnswer = { qIdx, optIdx -> viewModel.selectMockAnswer(qIdx, optIdx) },
            onGoToQuestion = { viewModel.goToMockQuestion(it) },
            onSubmit = { viewModel.submitMockExam() },
            onRetake = {
                val band = currentMock.bandOverride
                if (band != null) {
                    viewModel.startBandFullMockExam(band)
                } else {
                    viewModel.startMockExam(
                        level = currentMock.level,
                        timedMode = currentMock.timeLimitSeconds != null
                    )
                }
            },
            onClose = { viewModel.closeMockExam() },
            onSpeak = speak
        )
        return
    }

    if (currentLesson != null) {
        val latestLesson = TocflCurriculumRepository.lessonById(currentLesson.id) ?: currentLesson
        LessonDetailScreen(
            lesson = latestLesson,
            settings = uiState.settings,
            vocabProgressMap = uiState.vocabProgressMap,
            isCompleted = uiState.lessonProgressMap[latestLesson.id]?.isCompleted == true,
            onBack = { activeLesson = null },
            onSpeak = speak,
            onToggleBookmark = { viewModel.toggleBookmark(it) },
            onSetMastered = { vocab, mastered -> viewModel.setVocabMastered(vocab, mastered) },
            onCompleteLesson = { score -> viewModel.markLessonCompleted(latestLesson, score) },
            onLaunchFlashcards = {
                viewModel.setFlashcardLevelFilter(latestLesson.level)
                viewModel.setFlashcardModeFilter(FlashcardFilter.ALL)
                activeLesson = null
                currentTab = MainTab.FLASHCARDS
            }
        )
        return
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavRail = maxWidth >= 600.dp

        Scaffold(
            contentWindowInsets = WindowInsets.safeDrawing,
            bottomBar = {
                if (!useNavRail) {
                    NavigationBar(
                        containerColor = MaterialTheme.colorScheme.surface,
                        tonalElevation = 2.dp
                    ) {
                        MainTab.entries.forEach { tab ->
                            val selected = currentTab == tab
                            NavigationBarItem(
                                selected = selected,
                                onClick = { currentTab = tab },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = "${tab.labelZh} / ${tab.labelVi}"
                                    )
                                },
                                label = {
                                    Text(
                                        text = "${tab.labelZh}\n${tab.labelVi}",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                        textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                                        maxLines = 2
                                    )
                                },
                                modifier = Modifier.testTag("nav_${tab.route}")
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (useNavRail) {
                    NavigationRail(
                        containerColor = MaterialTheme.colorScheme.surface,
                        modifier = Modifier.fillMaxHeight()
                    ) {
                        Spacer(modifier = Modifier.weight(0.1f))
                        MainTab.entries.forEach { tab ->
                            val selected = currentTab == tab
                            NavigationRailItem(
                                selected = selected,
                                onClick = { currentTab = tab },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = "${tab.labelZh} / ${tab.labelVi}"
                                    )
                                },
                                label = {
                                    Text(
                                        text = tab.labelZh,
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                                    )
                                },
                                modifier = Modifier.testTag("rail_${tab.route}")
                            )
                        }
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }

                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.TopCenter
                ) {
                    Crossfade(
                        targetState = currentTab,
                        modifier = Modifier.widthIn(max = 720.dp),
                        label = "tab_crossfade"
                    ) { tab ->
                        when (tab) {
                            MainTab.LEARN -> LearnHomeScreen(
                                uiState = uiState,
                                onSelectLevel = { viewModel.selectLevel(it) },
                                onOpenLesson = { activeLesson = it },
                                onOpenFlashcards = {
                                    viewModel.setFlashcardLevelFilter(uiState.selectedLevel)
                                    currentTab = MainTab.FLASHCARDS
                                }
                            )
                            MainTab.FLASHCARDS -> FlashcardScreen(
                                uiState = uiState,
                                selectedLevelFilter = flashcardLevelFilter,
                                selectedModeFilter = flashcardModeFilter,
                                onSelectLevelFilter = { viewModel.setFlashcardLevelFilter(it) },
                                onSelectModeFilter = { viewModel.setFlashcardModeFilter(it) },
                                onToggleBookmark = { viewModel.toggleBookmark(it) },
                                onSetMastered = { vocab, mastered -> viewModel.setVocabMastered(vocab, mastered) },
                                onSpeak = speak
                            )
                            MainTab.MOCK_EXAM -> MockExamHubScreen(
                                uiState = uiState,
                                onStartExam = { level, timed -> viewModel.startMockExam(level, timed) },
                                onStartBandExam = { band -> viewModel.startBandFullMockExam(band) },
                                onStartWrongDrill = { level -> viewModel.startWrongDrillExam(level) },
                                onStartListening = { level, strict, timed -> viewModel.startListeningExam(level, strict, timed) },
                                onStartReading = { level, timed -> viewModel.startReadingExam(level, timed) }
                            )
                            MainTab.PROGRESS -> ProgressScreen(
                                uiState = uiState,
                                onSetShowPinyin = { viewModel.setShowPinyin(it) },
                                onSetShowZhuyin = { viewModel.setShowZhuyin(it) },
                                onSetShowHints = { viewModel.setShowVietnameseHints(it) },
                                onSetSpeechRate = { viewModel.setSpeechRate(it) },
                                onSetTargetLevel = { viewModel.setTargetLevel(it) },
                                onToggleBookmark = { viewModel.toggleBookmark(it) },
                                onSpeak = speak,
                                onResetProgress = { viewModel.resetAllProgress() }
                            )
                        }
                    }
                }
            }
        }
    }
}
