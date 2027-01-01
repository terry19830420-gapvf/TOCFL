package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.Campaign
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.ReceiptLong
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.TableChart
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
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
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.ReadingInfoKind
import com.example.data.model.ReadingInfoRow
import com.example.ui.ReadingExamSession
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReadingExamRunnerScreen(
    session: ReadingExamSession,
    defaultShowHints: Boolean,
    onTickSecond: () -> Unit,
    onSelectAnswer: (String, Int) -> Unit,
    onGoToSet: (Int) -> Unit,
    onSubmit: () -> Unit,
    onRetake: () -> Unit,
    onClose: () -> Unit,
    onSpeakPassage: (String) -> Unit,
    onStopAudio: () -> Unit
) {
    var showExitConfirm by remember { mutableStateOf(false) }
    var showHints by remember { mutableStateOf(defaultShowHints) }
    var passageExpanded by remember(session.currentSetIndex) { mutableStateOf(true) }
    var showViSummary by remember(session.currentSetIndex) { mutableStateOf(false) }

    BackHandler {
        onStopAudio()
        if (session.isFinished) onClose() else showExitConfirm = true
    }

    DisposableEffect(Unit) {
        onDispose { onStopAudio() }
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
            title = { Text("確定要離開閱讀測驗？/ Thoát bài đọc hiểu?") },
            text = { Text("目前的作答進度將不會儲存。/ Tiến trình hiện tại sẽ không được lưu.") },
            confirmButton = {
                TextButton(onClick = {
                    showExitConfirm = false
                    onStopAudio()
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
                    IconButton(onClick = {
                        onStopAudio()
                        if (session.isFinished) onClose() else showExitConfirm = true
                    }) {
                        Icon(Icons.Rounded.Close, contentDescription = stringResource(R.string.back_cd))
                    }
                },
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        LevelBadge(level = session.level)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = if (session.isFinished) "閱讀結果 / Kết quả đọc" else "長篇閱讀 • Đọc dài",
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
            ReadingResultView(
                session = session,
                onRetake = {
                    onStopAudio()
                    onRetake()
                },
                onClose = {
                    onStopAudio()
                    onClose()
                },
                onSpeak = onSpeakPassage,
                modifier = Modifier.padding(innerPadding)
            )
        } else {
            val setIdx = session.currentSetIndex
            val currentSet = session.sets[setIdx]
            val accent = bandAccentColor(session.level.band)

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                LinearProgressIndicator(
                    progress = { session.answeredCount.toFloat() / session.totalQuestions.coerceAtLeast(1) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(5.dp)
                )

                // Scrollable Passage Set selector pills + Hint switch
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    LazyRow(
                        modifier = Modifier.weight(1f),
                        contentPadding = PaddingValues(start = 16.dp, end = 8.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        itemsIndexed(session.sets) { idx, set ->
                            val answeredInSet = set.questions.count { session.answers.containsKey(it.id) }
                            val tagPrefix = if (set.infoRows.isNotEmpty()) "實境" else "文章"
                            FilterChip(
                                selected = idx == setIdx,
                                onClick = {
                                    onStopAudio()
                                    onGoToSet(idx)
                                },
                                label = {
                                    Text(
                                        text = "$tagPrefix ${idx + 1} ($answeredInSet/${set.questions.size})",
                                        style = MaterialTheme.typography.labelMedium
                                    )
                                },
                                modifier = Modifier.testTag("read_set_chip_$idx")
                            )
                        }
                    }
                    Row(
                        modifier = Modifier.padding(end = 16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "提示",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Switch(
                            checked = showHints,
                            onCheckedChange = { showHints = it },
                            modifier = Modifier.testTag("read_hints_switch")
                        )
                    }
                }

                LazyColumn(
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    // Multi-paragraph Passage Card
                    item {
                        Card(
                            shape = RoundedCornerShape(22.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(1.5.dp, accent.copy(alpha = 0.4f)),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        Icon(
                                            imageVector = Icons.AutoMirrored.Rounded.MenuBook,
                                            contentDescription = null,
                                            tint = accent,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Surface(
                                            color = accent.copy(alpha = 0.12f),
                                            shape = RoundedCornerShape(8.dp)
                                        ) {
                                            Text(
                                                text = "${currentSet.passageTypeZh} • ${currentSet.passageTypeVi}",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = accent,
                                                fontWeight = FontWeight.Bold,
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                            )
                                        }
                                    }
                                    SpeakerIconButton(
                                        onClick = { onSpeakPassage(currentSet.paragraphs.joinToString("\n")) },
                                        testTag = "read_speak_passage"
                                    )
                                    IconButton(onClick = { passageExpanded = !passageExpanded }) {
                                        Icon(
                                            imageVector = if (passageExpanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                                            contentDescription = if (passageExpanded) "收合文章" else "展開文章"
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = currentSet.titleZh,
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = currentSet.titleVi,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )

                                AnimatedVisibility(visible = passageExpanded) {
                                    Column(
                                        modifier = Modifier.padding(top = 12.dp),
                                        verticalArrangement = Arrangement.spacedBy(12.dp)
                                    ) {
                                        // Structured Info-Reading Table / Poster / Notice / Receipt Card
                                        if (currentSet.infoRows.isNotEmpty()) {
                                            StructuredInfoCard(
                                                kind = currentSet.infoKind,
                                                header = currentSet.infoHeader ?: currentSet.titleZh,
                                                rows = currentSet.infoRows,
                                                footnote = currentSet.infoFootnote,
                                                accent = accent
                                            )
                                        }

                                        currentSet.paragraphs.forEachIndexed { pIdx, para ->
                                            Surface(
                                                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
                                                shape = RoundedCornerShape(14.dp),
                                                modifier = Modifier.fillMaxWidth()
                                            ) {
                                                Column(modifier = Modifier.padding(12.dp)) {
                                                    if (currentSet.paragraphs.size > 1) {
                                                        Text(
                                                            text = "第 ${pIdx + 1} 段",
                                                            style = MaterialTheme.typography.labelSmall,
                                                            color = accent,
                                                            fontWeight = FontWeight.Bold
                                                        )
                                                        Spacer(modifier = Modifier.height(4.dp))
                                                    } else if (currentSet.infoRows.isNotEmpty()) {
                                                        Text(
                                                            text = "補充說明",
                                                            style = MaterialTheme.typography.labelSmall,
                                                            color = accent,
                                                            fontWeight = FontWeight.Bold
                                                        )
                                                        Spacer(modifier = Modifier.height(4.dp))
                                                    }
                                                    Text(
                                                        text = para,
                                                        style = MaterialTheme.typography.bodyLarge,
                                                        lineHeight = 28.sp,
                                                        color = MaterialTheme.colorScheme.onSurface
                                                    )
                                                }
                                            }
                                        }

                                        if (showHints) {
                                            TextButton(
                                                onClick = { showViSummary = !showViSummary },
                                                modifier = Modifier.testTag("read_toggle_summary")
                                            ) {
                                                Icon(
                                                    imageVector = Icons.Rounded.Lightbulb,
                                                    contentDescription = null,
                                                    modifier = Modifier.size(16.dp)
                                                )
                                                Spacer(modifier = Modifier.width(6.dp))
                                                Text(
                                                    if (showViSummary) "隱藏大意 / Ẩn tóm tắt"
                                                    else "看越語大意 / Xem tóm tắt ý chính"
                                                )
                                            }
                                            AnimatedVisibility(visible = showViSummary) {
                                                Surface(
                                                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.6f),
                                                    shape = RoundedCornerShape(12.dp),
                                                    modifier = Modifier.fillMaxWidth()
                                                ) {
                                                    Text(
                                                        text = currentSet.summaryVi,
                                                        style = MaterialTheme.typography.bodySmall,
                                                        modifier = Modifier.padding(10.dp)
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    // Linked Questions header
                    item {
                        BilingualSectionTitle(
                            titleZh = "閱讀題組問題 (${currentSet.questions.size} 題)",
                            titleVi = "Trả lời các câu hỏi liên kết theo bài đọc"
                        )
                    }

                    itemsIndexed(currentSet.questions, key = { _, q -> q.id }) { qIdx, q ->
                        val picked = session.answers[q.id]
                        val labels = listOf("A", "B", "C", "D")

                        Card(
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(
                                1.dp,
                                if (picked != null) accent.copy(alpha = 0.45f) else MaterialTheme.colorScheme.outline
                            ),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Text(
                                    text = "題組 ${setIdx + 1}-${qIdx + 1}",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = accent
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = q.promptZh,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.SemiBold
                                )
                                if (showHints) {
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(
                                        text = q.hintVi,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                Spacer(modifier = Modifier.height(10.dp))
                                q.options.forEachIndexed { optIdx, optText ->
                                    QuizOptionButton(
                                        label = labels.getOrElse(optIdx) { "${optIdx + 1}" },
                                        text = optText,
                                        isSelected = picked == optIdx,
                                        showFeedback = false,
                                        isCorrectOption = false,
                                        onClick = { onSelectAnswer(q.id, optIdx) },
                                        testTag = "read_${q.id}_opt_$optIdx"
                                    )
                                    if (optIdx < q.options.lastIndex) Spacer(modifier = Modifier.height(6.dp))
                                }
                            }
                        }
                    }

                    item { Spacer(modifier = Modifier.height(8.dp)) }
                }

                // Bottom nav bar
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
                            onClick = {
                                onStopAudio()
                                onGoToSet(setIdx - 1)
                            },
                            enabled = setIdx > 0,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.height(48.dp)
                        ) {
                            Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("上一篇")
                        }

                        if (setIdx < session.sets.lastIndex) {
                            Button(
                                onClick = {
                                    onStopAudio()
                                    onGoToSet(setIdx + 1)
                                },
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = accent),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("read_next_set_button")
                            ) {
                                Text("下一篇題組 / Bài tiếp")
                                Spacer(modifier = Modifier.width(4.dp))
                                Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
                            }
                        } else {
                            Button(
                                onClick = {
                                    onStopAudio()
                                    onSubmit()
                                },
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = CorrectGreen),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("read_submit_button")
                            ) {
                                Icon(Icons.Rounded.CheckCircle, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("交卷看解析 (${session.answeredCount}/${session.totalQuestions})")
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ReadingResultView(
    session: ReadingExamSession,
    onRetake: () -> Unit,
    onClose: () -> Unit,
    onSpeak: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val passed = session.percentage >= 70
    val labels = listOf("A", "B", "C", "D")
    var showWrongOnly by remember { mutableStateOf(false) }
    val allQs = remember(session) { session.sets.flatMap { it.questions } }
    val wrongCount = allQs.count { q -> session.answers[q.id] != q.correctIndex }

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
                            "時間到，已自動交卷 / Hết giờ, tự động nộp bài"
                        } else if (passed) {
                            "閱讀通過！/ Đạt đọc hiểu!"
                        } else {
                            "再接再厲！/ Luyện đọc thêm nhé!"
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
                        text = "答對 ${session.correctCount}/${session.totalQuestions} 題 • 用時 ${formatDuration(session.elapsedSeconds)}",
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
                Text(
                    text = "題組詳解 / Xem lại đáp án",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                FilterChip(
                    selected = showWrongOnly,
                    onClick = { showWrongOnly = !showWrongOnly },
                    label = { Text("錯題 ($wrongCount)") },
                    modifier = Modifier.testTag("read_filter_wrong")
                )
            }
        }

        session.sets.forEachIndexed { setIdx, set ->
            val setQuestions = set.questions.filter { q -> !showWrongOnly || session.answers[q.id] != q.correctIndex }
            if (setQuestions.isNotEmpty()) {
                item {
                    BilingualSectionTitle(
                        titleZh = "題組 ${setIdx + 1}：${set.titleZh}",
                        titleVi = "${set.titleVi} — ${set.summaryVi}"
                    )
                }
                itemsIndexed(setQuestions, key = { _, q -> "rev_${q.id}" }) { qIdx, q ->
                val picked = session.answers[q.id]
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
                                text = "題組 ${setIdx + 1}-${qIdx + 1}",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.primary
                            )
                            SpeakerIconButton(
                                onClick = { onSpeak(q.promptZh) },
                                testTag = "read_rev_speak_${q.id}"
                            )
                        }
                        Text(text = q.promptZh, style = MaterialTheme.typography.titleMedium)
                        Spacer(modifier = Modifier.height(8.dp))
                        q.options.forEachIndexed { optIdx, optText ->
                            QuizOptionButton(
                                label = labels.getOrElse(optIdx) { "${optIdx + 1}" },
                                text = optText,
                                isSelected = picked == optIdx,
                                showFeedback = true,
                                isCorrectOption = optIdx == q.correctIndex,
                                onClick = {},
                                testTag = "read_rev_${q.id}_$optIdx"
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
    }
}

@Composable
private fun StructuredInfoCard(
    kind: ReadingInfoKind,
    header: String,
    rows: List<ReadingInfoRow>,
    footnote: String?,
    accent: androidx.compose.ui.graphics.Color
) {
    val icon = when (kind) {
        ReadingInfoKind.TIMETABLE -> Icons.Rounded.Schedule
        ReadingInfoKind.RECEIPT -> Icons.Rounded.ReceiptLong
        ReadingInfoKind.POSTER -> Icons.Rounded.Campaign
        ReadingInfoKind.NOTICE -> Icons.Rounded.Lightbulb
        ReadingInfoKind.TABLE, ReadingInfoKind.ARTICLE -> Icons.Rounded.TableChart
    }
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.5.dp, accent.copy(alpha = 0.55f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            // Distinct header banner simulating a real Taiwanese notice / ticket / poster / table
            Surface(
                color = accent.copy(alpha = 0.14f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = accent,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = header,
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = accent
                    )
                }
            }

            rows.forEachIndexed { idx, row ->
                if (idx > 0) {
                    HorizontalDivider(
                        color = MaterialTheme.colorScheme.outline.copy(alpha = 0.4f),
                        modifier = Modifier.padding(horizontal = 12.dp)
                    )
                }
                val bg = if (idx % 2 == 1) MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.25f)
                else MaterialTheme.colorScheme.surface
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(bg)
                        .padding(horizontal = 12.dp, vertical = 9.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Top
                    ) {
                        Text(
                            text = row.label,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.weight(0.45f)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Column(
                            modifier = Modifier.weight(0.55f),
                            horizontalAlignment = Alignment.End
                        ) {
                            Text(
                                text = row.value,
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            if (!row.subValue.isNullOrBlank()) {
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = row.subValue,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }

            if (!footnote.isNullOrBlank()) {
                HorizontalDivider(color = accent.copy(alpha = 0.35f))
                Surface(
                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.4f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = footnote,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                    )
                }
            }
        }
    }
}

