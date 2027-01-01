package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Headphones
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.curriculum.DynamicExamEngine
import com.example.data.curriculum.TocflCurriculumRepository
import com.example.data.model.TocflBand
import com.example.data.model.TocflLevel
import com.example.ui.MockExamSession
import com.example.ui.TocflMainUiState
import com.example.ui.components.BilingualSectionTitle
import com.example.ui.components.LevelBadge
import com.example.ui.components.QuizOptionButton
import com.example.ui.components.SpeakerIconButton
import com.example.ui.components.bandAccentColor
import com.example.ui.components.formatDuration
import com.example.ui.theme.CorrectGreen
import com.example.ui.theme.CorrectGreenContainer
import com.example.ui.theme.WrongRed
import kotlinx.coroutines.delay

enum class MockExamMode(val titleZh: String, val titleVi: String) {
    GENERAL("綜合模考", "Tổng hợp"),
    LISTENING("聽力盲測", "Nghe mù"),
    READING("長篇閱讀", "Đọc dài")
}

@Composable
fun MockExamHubScreen(
    uiState: TocflMainUiState,
    onStartExam: (TocflLevel, Boolean) -> Unit,
    onStartBandExam: (TocflBand) -> Unit,
    onStartWrongDrill: (TocflLevel) -> Unit,
    onStartListening: (TocflLevel, Boolean, Boolean) -> Unit,
    onStartReading: (TocflLevel, Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedMode by remember { mutableStateOf(MockExamMode.GENERAL) }
    var timedMode by remember { mutableStateOf(true) }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            BilingualSectionTitle(
                titleZh = "TOCFL 模擬試題",
                titleVi = "Phòng thi thử TOCFL (A1–C2)"
            )
        }

        // Mock Exam Banner
        item {
            val previewPainter = if (LocalInspectionMode.current) {
                painterResource(R.drawable.img_mock_exam_banner)
            } else null

            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(16f / 9f)
                ) {
                    AsyncImage(
                        model = R.drawable.img_mock_exam_banner,
                        contentDescription = stringResource(R.string.mock_exam_banner_cd),
                        placeholder = previewPainter,
                        error = previewPainter,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.horizontalGradient(
                                    colors = listOf(
                                        Color(0xF5F3EFE7),
                                        Color(0xDAF3EFE7),
                                        Color.Transparent
                                    )
                                )
                            )
                    )
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(18.dp),
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "全真題型練習",
                            style = MaterialTheme.typography.headlineMedium,
                            color = Color(0xFF1B2422)
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Mô phỏng dạng đề đọc hiểu &\ntừ vựng Đài Loan kèm giải thích\nsong ngữ Trung – Việt.",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFF3F4C49)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "及格標準 • Đạt: 70%+",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF0F6B5E)
                        )
                    }
                }
            }
        }

        // 3-mode selector bar
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                MockExamMode.entries.forEach { mode ->
                    val isSelected = selectedMode == mode
                    val icon = when (mode) {
                        MockExamMode.GENERAL -> Icons.Rounded.Quiz
                        MockExamMode.LISTENING -> Icons.Rounded.Headphones
                        MockExamMode.READING -> Icons.AutoMirrored.Rounded.MenuBook
                    }
                    Surface(
                        color = if (isSelected) MaterialTheme.colorScheme.primary
                        else MaterialTheme.colorScheme.surface,
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(
                            1.dp,
                            if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline
                        ),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("mock_mode_${mode.name}")
                            .clickable { selectedMode = mode }
                    ) {
                        Column(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 10.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(
                                imageVector = icon,
                                contentDescription = mode.titleZh,
                                tint = if (isSelected) Color.White else MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = mode.titleZh,
                                style = MaterialTheme.typography.labelLarge,
                                color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = mode.titleVi,
                                style = MaterialTheme.typography.labelSmall,
                                color = if (isSelected) Color.White.copy(alpha = 0.85f)
                                else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }

        // Countdown toggle + Mode explanation strip
        item {
            Surface(
                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(
                        text = when (selectedMode) {
                            MockExamMode.GENERAL -> "防背題動態組卷（22 題／回）：已納入 B1–C2 近義詞與高階文法辨析題，每次洗牌 A/B/C/D，優先抽「錯題」與「未考過新題」。"
                            MockExamMode.LISTENING -> "盲聽動態組卷（14 題／回）：8 題角色音高區分對話／廣播 ＋ 6 題字彙庫例句即時盲聽，每次打亂題序與選項。"
                            MockExamMode.READING -> "長篇閱讀＋台灣實境資訊題組（每級 6 篇）：含 4 篇三段式文章與 2 篇時刻表／收據／公告／租屋條款等結構化題組。"
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Rounded.Timer,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "正式限時倒數（到時自動交卷）/ Đếm ngược tự nộp",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        Switch(
                            checked = timedMode,
                            onCheckedChange = { timedMode = it },
                            modifier = Modifier.testTag("mock_timed_switch")
                        )
                    }
                }
            }
        }

        // Band A / B / C Full-Length 50-question Simulation Papers
        if (selectedMode == MockExamMode.GENERAL) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    BilingualSectionTitle(
                        titleZh = "全真混合模擬大卷（50 題 / 60 分鐘）",
                        titleVi = "Đề thi đầy đủ 50 câu theo Band A / B / C (60 phút đếm ngược)"
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        TocflBand.entries.forEach { band ->
                            val accent = bandAccentColor(band)
                            val bestBand = uiState.bestBandExamFor(band)
                            Surface(
                                color = MaterialTheme.colorScheme.surface,
                                shape = RoundedCornerShape(16.dp),
                                border = BorderStroke(1.5.dp, accent.copy(alpha = 0.55f)),
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("start_band_full_${band.name}")
                                    .clickable { onStartBandExam(band) }
                            ) {
                                Column(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 12.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text(
                                        text = band.code,
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = accent
                                    )
                                    Text(
                                        text = when (band) {
                                            TocflBand.A -> "A1+A2"
                                            TocflBand.B -> "B1+B2"
                                            TocflBand.C -> "C1+C2"
                                        },
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = "50 題 • 60 分",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.SemiBold,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    if (bestBand != null) {
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(
                                            text = "最高 ${bestBand.percentage}%",
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = if (bestBand.percentage >= 70) CorrectGreen else WrongRed
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // Level exam cards
        items(TocflLevel.entries, key = { "${selectedMode.name}_${it.code}" }) { level ->
            val accent = bandAccentColor(level.band)
            val seenIds = uiState.settings.seenQuestionIds
            val wrongIds = uiState.settings.wrongQuestionIds
            val wrongGeneral = DynamicExamEngine.wrongGeneralCount(level, wrongIds)
            val vocabPoolCount = TocflCurriculumRepository.vocabForLevel(level).size
            val synCount = DynamicExamEngine.synonymQuestionCount(level)
            val infoSetCount = DynamicExamEngine.infoReadingSetCount(level)
            val best = when (selectedMode) {
                MockExamMode.GENERAL -> uiState.bestExamForLevel(level)
                MockExamMode.LISTENING -> uiState.bestListeningForLevel(level)
                MockExamMode.READING -> uiState.bestReadingForLevel(level)
            }
            val metaText = when (selectedMode) {
                MockExamMode.GENERAL -> {
                    val unseen = DynamicExamEngine.unseenCuratedGeneralCount(level, seenIds)
                    val synSuffix = if (synCount > 0) " • 辨析 $synCount 題" else ""
                    val timeSuffix = if (timedMode) " • ${level.examMinutes}分" else " • 不限時"
                    "22 題/回$timeSuffix • 未考精選 $unseen$synSuffix • 字庫 $vocabPoolCount 詞"
                }
                MockExamMode.LISTENING -> {
                    val unseen = DynamicExamEngine.unseenCuratedListeningCount(level, seenIds)
                    val timeSuffix = if (timedMode) " • 18分" else " • 不限時"
                    "14 題/回$timeSuffix • 未聽對話 $unseen • 動態音庫 $vocabPoolCount 詞"
                }
                MockExamMode.READING -> {
                    val sets = TocflCurriculumRepository.readingSetsForLevel(level)
                    val unseen = DynamicExamEngine.unseenReadingQuestionCount(level, seenIds)
                    val timeSuffix = if (timedMode) " • 30分" else " • 不限時"
                    "${sets.size} 篇(含實境 $infoSetCount 篇) / ${sets.sumOf { it.questions.size }} 題$timeSuffix • 未做 $unseen"
                }
            }
            val cardTitle = when (selectedMode) {
                MockExamMode.GENERAL -> "${level.titleZh}綜合模考"
                MockExamMode.LISTENING -> "${level.titleZh}盲聽聽力"
                MockExamMode.READING -> "${level.titleZh}閱讀與實境"
            }
            val onLaunch = {
                when (selectedMode) {
                    MockExamMode.GENERAL -> onStartExam(level, timedMode)
                    MockExamMode.LISTENING -> onStartListening(level, true, timedMode)
                    MockExamMode.READING -> onStartReading(level, timedMode)
                }
            }

            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(
                    width = if (best != null && best.percentage >= 70) 1.5.dp else 1.dp,
                    color = if (best != null && best.percentage >= 70) CorrectGreen.copy(alpha = 0.45f)
                    else MaterialTheme.colorScheme.outline
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("mock_exam_card_${selectedMode.name}_${level.code}")
                    .clickable(onClick = onLaunch)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                LevelBadge(level = level)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = cardTitle,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                            Text(
                                text = when (selectedMode) {
                                    MockExamMode.GENERAL -> "Đề trộn động ${level.code} — Xáo A/B/C/D"
                                    MockExamMode.LISTENING -> "Nghe mù TTS ${level.code} — Xáo A/B/C/D"
                                    MockExamMode.READING -> "Đọc hiểu dài ${level.code} — Xáo A/B/C/D"
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = metaText,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        Button(
                            onClick = onLaunch,
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = accent),
                            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
                            modifier = Modifier.testTag("start_mock_${selectedMode.name}_${level.code}")
                        ) {
                            Text("新卷", style = MaterialTheme.typography.labelLarge)
                        }
                    }

                    if (best != null || (selectedMode == MockExamMode.GENERAL && wrongGeneral > 0)) {
                        Spacer(modifier = Modifier.height(10.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            if (best != null) {
                                Surface(
                                    color = if (best.percentage >= 70) CorrectGreenContainer
                                    else MaterialTheme.colorScheme.secondaryContainer,
                                    shape = RoundedCornerShape(8.dp)
                                ) {
                                    Text(
                                        text = "最高 ${best.percentage}%",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = if (best.percentage >= 70) CorrectGreen
                                        else MaterialTheme.colorScheme.onSecondaryContainer,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                    )
                                }
                            }
                            if (selectedMode == MockExamMode.GENERAL && wrongGeneral > 0) {
                                OutlinedButton(
                                    onClick = { onStartWrongDrill(level) },
                                    shape = RoundedCornerShape(10.dp),
                                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                                    modifier = Modifier.testTag("drill_wrong_${level.code}")
                                ) {
                                    Text(
                                        text = "錯題重練 ($wrongGeneral)",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = WrongRed
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        item { Spacer(modifier = Modifier.height(12.dp)) }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MockExamRunnerScreen(
    session: MockExamSession,
    defaultShowHints: Boolean,
    onTickSecond: () -> Unit,
    onSelectAnswer: (Int, Int) -> Unit,
    onGoToQuestion: (Int) -> Unit,
    onSubmit: () -> Unit,
    onRetake: () -> Unit,
    onClose: () -> Unit,
    onSpeak: (String) -> Unit
) {
    var showExitConfirm by remember { mutableStateOf(false) }
    var showHints by remember { mutableStateOf(defaultShowHints) }

    BackHandler {
        if (session.isFinished) onClose() else showExitConfirm = true
    }

    LaunchedEffect(session.isFinished) {
        while (!session.isFinished) {
            delay(1000L)
            onTickSecond()
        }
    }

    if (showExitConfirm) {
        AlertDialog(
            onDismissRequest = { showExitConfirm = false },
            title = { Text("確定要離開測驗？/ Thoát bài thi?") },
            text = { Text("目前的作答進度將不會儲存。/ Tiến trình hiện tại sẽ không được lưu.") },
            confirmButton = {
                TextButton(onClick = {
                    showExitConfirm = false
                    onClose()
                }) {
                    Text("離開 / Thoát", color = WrongRed)
                }
            },
            dismissButton = {
                TextButton(onClick = { showExitConfirm = false }) {
                    Text("繼續作答 / Tiếp tục")
                }
            }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background),
                navigationIcon = {
                    IconButton(onClick = { if (session.isFinished) onClose() else showExitConfirm = true }) {
                        Icon(Icons.Rounded.Close, contentDescription = stringResource(R.string.back_cd))
                    }
                },
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        val bandOverride = session.bandOverride
                        if (bandOverride != null) {
                            Surface(
                                color = bandAccentColor(bandOverride).copy(alpha = 0.16f),
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Text(
                                    text = bandOverride.code,
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = bandAccentColor(bandOverride),
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                )
                            }
                        } else {
                            LevelBadge(level = session.level)
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = when {
                                session.isFinished -> "測驗結果 / Kết quả"
                                session.titleOverride != null -> session.titleOverride
                                else -> "模擬測驗 • Thi thử"
                            },
                            style = MaterialTheme.typography.titleMedium
                        )
                    }
                },
                actions = {
                    val rem = session.remainingSeconds
                    val isUrgent = rem != null && rem <= 120 && !session.isFinished
                    Surface(
                        color = if (isUrgent) WrongRed.copy(alpha = 0.15f)
                        else MaterialTheme.colorScheme.surfaceVariant,
                        shape = RoundedCornerShape(10.dp),
                        border = if (isUrgent) BorderStroke(1.dp, WrongRed) else null,
                        modifier = Modifier.padding(end = 12.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                Icons.Rounded.Timer,
                                contentDescription = null,
                                tint = if (isUrgent) WrongRed else MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = formatDuration(rem ?: session.elapsedSeconds),
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = if (isUrgent) FontWeight.Bold else FontWeight.SemiBold,
                                color = if (isUrgent) WrongRed else MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            )
        }
    ) { innerPadding ->
        if (session.isFinished) {
            MockExamResultView(
                session = session,
                onRetake = onRetake,
                onClose = onClose,
                onSpeak = onSpeak,
                modifier = Modifier.padding(innerPadding)
            )
        } else {
            val qIdx = session.currentIndex
            val question = session.questions[qIdx]
            val selectedOpt = session.answers[qIdx]

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                LinearProgressIndicator(
                    progress = { session.answeredCount.toFloat() / session.questions.size.coerceAtLeast(1) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(5.dp)
                )

                // Question number strip
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    itemsIndexed(session.questions) { idx, _ ->
                        val isCurrent = idx == qIdx
                        val isAnswered = session.answers.containsKey(idx)
                        Surface(
                            shape = CircleShape,
                            color = when {
                                isCurrent -> MaterialTheme.colorScheme.primary
                                isAnswered -> MaterialTheme.colorScheme.primaryContainer
                                else -> MaterialTheme.colorScheme.surfaceVariant
                            },
                            modifier = Modifier
                                .size(38.dp)
                                .clickable { onGoToQuestion(idx) }
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = "${idx + 1}",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = when {
                                        isCurrent -> Color.White
                                        isAnswered -> MaterialTheme.colorScheme.onPrimaryContainer
                                        else -> MaterialTheme.colorScheme.onSurfaceVariant
                                    }
                                )
                            }
                        }
                    }
                }

                LazyColumn(
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                color = MaterialTheme.colorScheme.surfaceVariant,
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Text(
                                    text = "${question.categoryZh} • ${question.categoryVi}",
                                    style = MaterialTheme.typography.labelSmall,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = "越語提示",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Switch(
                                    checked = showHints,
                                    onCheckedChange = { showHints = it }
                                )
                            }
                        }
                    }

                    if (!question.passageZh.isNullOrBlank()) {
                        item {
                            Surface(
                                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
                                shape = RoundedCornerShape(16.dp),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(14.dp)) {
                                    Text(
                                        text = question.passageZh,
                                        style = MaterialTheme.typography.bodyLarge
                                    )
                                }
                            }
                        }
                    }

                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.Top
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "第 ${qIdx + 1} 題 / ${session.questions.size}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = question.promptZh,
                                    style = MaterialTheme.typography.titleLarge,
                                    color = MaterialTheme.colorScheme.onBackground
                                )
                                if (showHints) {
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = "提示 / Gợi ý: ${question.hintVi}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                            SpeakerIconButton(
                                onClick = { onSpeak(question.passageZh ?: question.promptZh) },
                                testTag = "mock_speak_q_$qIdx"
                            )
                        }
                    }

                    val labels = listOf("A", "B", "C", "D")
                    itemsIndexed(question.options) { optIdx, optText ->
                        QuizOptionButton(
                            label = labels.getOrElse(optIdx) { "${optIdx + 1}" },
                            text = optText,
                            isSelected = selectedOpt == optIdx,
                            showFeedback = false,
                            isCorrectOption = false,
                            onClick = { onSelectAnswer(qIdx, optIdx) },
                            testTag = "mock_opt_${qIdx}_$optIdx"
                        )
                    }
                }

                // Bottom action bar
                Surface(
                    color = MaterialTheme.colorScheme.surface,
                    shadowElevation = 6.dp,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        OutlinedButton(
                            onClick = { onGoToQuestion(qIdx - 1) },
                            enabled = qIdx > 0,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.height(48.dp)
                        ) {
                            Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("上一題")
                        }

                        if (qIdx < session.questions.lastIndex) {
                            Button(
                                onClick = { onGoToQuestion(qIdx + 1) },
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("mock_next_button")
                            ) {
                                Text("下一題 / Câu tiếp")
                                Spacer(modifier = Modifier.width(4.dp))
                                Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
                            }
                        } else {
                            Button(
                                onClick = onSubmit,
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = CorrectGreen),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("mock_submit_button")
                            ) {
                                Icon(Icons.Rounded.CheckCircle, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("交卷看結果 (${session.answeredCount}/${session.questions.size})")
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun MockExamResultView(
    session: MockExamSession,
    onRetake: () -> Unit,
    onClose: () -> Unit,
    onSpeak: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val passed = session.percentage >= 70
    var showWrongOnly by remember { mutableStateOf(false) }
    val wrongCount = session.questions.indices.count { idx -> session.answers[idx] != session.questions[idx].correctIndex }
    val visibleItems = remember(session, showWrongOnly) {
        session.questions.mapIndexed { idx, q -> idx to q }
            .filter { (idx, q) -> !showWrongOnly || session.answers[idx] != q.correctIndex }
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (passed) CorrectGreenContainer else MaterialTheme.colorScheme.secondaryContainer
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(22.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = Icons.Rounded.EmojiEvents,
                        contentDescription = null,
                        tint = if (passed) CorrectGreen else MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.size(48.dp)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = if (session.isTimedOut) {
                            "時間到，系統已自動交卷 / Hết giờ, đã tự động nộp bài"
                        } else if (passed) {
                            "恭喜通過！/ Chúc mừng bạn đạt!"
                        } else {
                            "再接再厲！/ Cần ôn tập thêm!"
                        },
                        style = MaterialTheme.typography.headlineMedium,
                        color = if (passed) CorrectGreen else MaterialTheme.colorScheme.onSecondaryContainer
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "${session.percentage}%",
                        style = MaterialTheme.typography.displayLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "答對 ${session.correctCount}/${session.questions.size} 題 • 用時 ${formatDuration(session.elapsedSeconds)}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        OutlinedButton(onClick = onRetake, shape = RoundedCornerShape(12.dp)) {
                            Text("重考 / Thi lại")
                        }
                        Button(onClick = onClose, shape = RoundedCornerShape(12.dp)) {
                            Text("返回 / Xong")
                        }
                    }
                }
            }
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                BilingualSectionTitle(
                    titleZh = "逐題雙語解析",
                    titleVi = "Xem lại đáp án & giải thích song ngữ",
                    modifier = Modifier.weight(1f)
                )
                FilterChip(
                    selected = showWrongOnly,
                    onClick = { showWrongOnly = !showWrongOnly },
                    label = { Text("錯題 ($wrongCount)") },
                    modifier = Modifier.testTag("mock_filter_wrong")
                )
            }
        }

        items(visibleItems, key = { (idx, q) -> "rev_${idx}_${q.id}" }) { (idx, q) ->
            val picked = session.answers[idx]
            val labels = listOf("A", "B", "C", "D")

            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "第 ${idx + 1} 題 • ${q.categoryZh}",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                        SpeakerIconButton(
                            onClick = { onSpeak(q.promptZh) },
                            testTag = "review_speak_$idx"
                        )
                    }
                    Text(text = q.promptZh, style = MaterialTheme.typography.titleMedium)
                    Spacer(modifier = Modifier.height(10.dp))
                    q.options.forEachIndexed { optIdx, text ->
                        QuizOptionButton(
                            label = labels.getOrElse(optIdx) { "${optIdx + 1}" },
                            text = text,
                            isSelected = picked == optIdx,
                            showFeedback = true,
                            isCorrectOption = optIdx == q.correctIndex,
                            onClick = {},
                            testTag = "review_q_${idx}_opt_$optIdx"
                        )
                        if (optIdx < q.options.lastIndex) Spacer(modifier = Modifier.height(6.dp))
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f))
                            .padding(10.dp)
                    ) {
                        Column {
                            Text(text = q.explanationZh, style = MaterialTheme.typography.bodySmall)
                            Text(
                                text = q.explanationVi,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }
    }
}
