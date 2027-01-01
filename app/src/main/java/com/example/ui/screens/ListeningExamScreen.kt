package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Headphones
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.VisibilityOff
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
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.ListeningExamSession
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
import kotlin.math.abs

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListeningExamRunnerScreen(
    session: ListeningExamSession,
    initialSpeechRate: Float,
    isSpeaking: Boolean,
    speakingKey: String?,
    onPlayAudio: (script: String, rate: Float, key: String) -> Unit,
    onStopAudio: () -> Unit,
    onRecordPlay: (Int) -> Unit,
    onToggleBlindMode: () -> Unit,
    onTickSecond: () -> Unit,
    onSelectAnswer: (Int, Int) -> Unit,
    onGoToQuestion: (Int) -> Unit,
    onSubmit: () -> Unit,
    onRetake: () -> Unit,
    onClose: () -> Unit
) {
    var showExitConfirm by remember { mutableStateOf(false) }
    var playbackRate by remember(initialSpeechRate) { mutableFloatStateOf(initialSpeechRate) }
    var revealTranscript by remember(session.currentIndex) { mutableStateOf(false) }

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
            title = { Text("確定要離開聽力測驗？/ Thoát bài thi nghe?") },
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
                            text = if (session.isFinished) "聽力結果 / Kết quả nghe" else "盲聽測驗 • Nghe mù",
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
            ListeningResultView(
                session = session,
                playbackRate = playbackRate,
                onPlayAudio = onPlayAudio,
                onStopAudio = onStopAudio,
                onRetake = {
                    onStopAudio()
                    onRetake()
                },
                onClose = {
                    onStopAudio()
                    onClose()
                },
                modifier = Modifier.padding(innerPadding)
            )
        } else {
            val qIdx = session.currentIndex
            val question = session.questions[qIdx]
            val selectedOpt = session.answers[qIdx]
            val playsUsed = session.playCounts[qIdx] ?: 0
            val playsLeft = (session.maxReplaysPerQuestion - playsUsed).coerceAtLeast(0)
            val currentAudioKey = "lis_${question.id}"
            val isThisPlaying = isSpeaking && speakingKey == currentAudioKey
            val canPlay = !session.strictBlindMode || playsLeft > 0 || isThisPlaying
            val accent = bandAccentColor(session.level.band)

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

                // Question strip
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
                                isCurrent -> accent
                                isAnswered -> MaterialTheme.colorScheme.primaryContainer
                                else -> MaterialTheme.colorScheme.surfaceVariant
                            },
                            modifier = Modifier
                                .size(38.dp)
                                .clickable {
                                    onStopAudio()
                                    onGoToQuestion(idx)
                                }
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
                    // Mode & Category row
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
                                    text = if (session.strictBlindMode) "嚴格盲聽" else "練習模式",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Switch(
                                    checked = session.strictBlindMode,
                                    onCheckedChange = {
                                        revealTranscript = false
                                        onToggleBlindMode()
                                    },
                                    modifier = Modifier.testTag("lis_blind_switch")
                                )
                            }
                        }
                    }

                    // Audio Player Hero Card
                    item {
                        Card(
                            shape = RoundedCornerShape(24.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(1.5.dp, accent.copy(alpha = 0.45f)),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(
                                        Brush.verticalGradient(
                                            listOf(accent.copy(alpha = 0.12f), Color.Transparent)
                                        )
                                    )
                                    .padding(18.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Headphones,
                                        contentDescription = null,
                                        tint = accent,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = question.scenarioZh,
                                        style = MaterialTheme.typography.labelLarge,
                                        color = accent
                                    )
                                }

                                Spacer(modifier = Modifier.height(14.dp))

                                // Animated waveform bars
                                AudioWaveformBars(isActive = isThisPlaying, accentColor = accent)

                                Spacer(modifier = Modifier.height(16.dp))

                                // Play / Stop button
                                Button(
                                    onClick = {
                                        if (isThisPlaying) {
                                            onStopAudio()
                                        } else if (canPlay) {
                                            onRecordPlay(qIdx)
                                            onPlayAudio(question.scriptZh, playbackRate, currentAudioKey)
                                        }
                                    },
                                    enabled = canPlay,
                                    shape = RoundedCornerShape(16.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = if (isThisPlaying) WrongRed else accent
                                    ),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(52.dp)
                                        .testTag("lis_play_button")
                                ) {
                                    Icon(
                                        imageVector = if (isThisPlaying) Icons.Rounded.Stop else Icons.Rounded.PlayArrow,
                                        contentDescription = if (isThisPlaying) "停止播放 / Dừng" else "播放音檔 / Phát âm thanh",
                                        modifier = Modifier.size(22.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = when {
                                            isThisPlaying -> "停止播放 / Dừng phát"
                                            session.strictBlindMode && playsLeft == 0 -> "播放次數已用完 (已聽 ${playsUsed} 次)"
                                            playsUsed == 0 -> "播放音檔 / Nghe đoạn hội thoại"
                                            else -> "再聽一次 / Nghe lại"
                                        },
                                        style = MaterialTheme.typography.labelLarge
                                    )
                                }

                                Spacer(modifier = Modifier.height(10.dp))

                                // Counter + Speed chips
                                Text(
                                    text = if (session.strictBlindMode) {
                                        "剩餘播放次數：$playsLeft / ${session.maxReplaysPerQuestion} 次 • Số lần nghe còn lại"
                                    } else {
                                        "練習模式不限播放次數 • Đã nghe $playsUsed lần"
                                    },
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )

                                Spacer(modifier = Modifier.height(8.dp))

                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    listOf(0.75f to "0.75x 慢速", 0.9f to "0.9x 標準", 1.1f to "1.1x 原速").forEach { (r, label) ->
                                        FilterChip(
                                            selected = abs(playbackRate - r) < 0.05f,
                                            onClick = { playbackRate = r },
                                            label = { Text(label, style = MaterialTheme.typography.labelSmall) },
                                            modifier = Modifier.testTag("lis_rate_$label")
                                        )
                                    }
                                }

                                // Transcript reveal only allowed in practice mode
                                if (!session.strictBlindMode) {
                                    Spacer(modifier = Modifier.height(8.dp))
                                    TextButton(
                                        onClick = { revealTranscript = !revealTranscript },
                                        modifier = Modifier.testTag("lis_toggle_transcript")
                                    ) {
                                        Icon(
                                            imageVector = if (revealTranscript) Icons.Rounded.VisibilityOff else Icons.Rounded.Visibility,
                                            contentDescription = null,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text(
                                            text = if (revealTranscript) "隱藏逐字稿 / Ẩn lời thoại" else "查看逐字稿 / Xem lời thoại"
                                        )
                                    }
                                    AnimatedVisibility(visible = revealTranscript) {
                                        Surface(
                                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f),
                                            shape = RoundedCornerShape(14.dp),
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(top = 4.dp)
                                        ) {
                                            Text(
                                                text = question.scriptZh,
                                                style = MaterialTheme.typography.bodyMedium,
                                                modifier = Modifier.padding(12.dp)
                                            )
                                        }
                                    }
                                } else {
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = "盲聽中已隱藏逐字稿，交卷後可查看完整原文與越語解析。",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }

                    // Question prompt
                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.Top
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "第 ${qIdx + 1} 題 / ${session.questions.size}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = accent
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = question.promptZh,
                                    style = MaterialTheme.typography.titleLarge,
                                    color = MaterialTheme.colorScheme.onBackground
                                )
                            }
                            SpeakerIconButton(
                                onClick = { onPlayAudio(question.promptZh, playbackRate, "prompt_${question.id}") },
                                testTag = "lis_speak_prompt"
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
                            testTag = "lis_opt_${qIdx}_$optIdx"
                        )
                    }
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
                                onGoToQuestion(qIdx - 1)
                            },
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
                                onClick = {
                                    onStopAudio()
                                    onGoToQuestion(qIdx + 1)
                                },
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = accent),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("lis_next_button")
                            ) {
                                Text("下一題 / Câu tiếp")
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
                                    .testTag("lis_submit_button")
                            ) {
                                Icon(Icons.Rounded.CheckCircle, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("交卷看原文 (${session.answeredCount}/${session.questions.size})")
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun AudioWaveformBars(
    isActive: Boolean,
    accentColor: Color
) {
    val transition = rememberInfiniteTransition(label = "waveform")
    val barCount = 12
    val animValues = (0 until barCount).map { i ->
        transition.animateFloat(
            initialValue = 0.25f,
            targetValue = if (i % 3 == 0) 1.0f else if (i % 2 == 0) 0.75f else 0.55f,
            animationSpec = infiniteRepeatable(
                animation = tween(durationMillis = 360 + (i % 4) * 90),
                repeatMode = RepeatMode.Reverse
            ),
            label = "bar_$i"
        )
    }

    Row(
        horizontalArrangement = Arrangement.spacedBy(5.dp),
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.height(34.dp)
    ) {
        animValues.forEachIndexed { idx, state ->
            val heightFraction = if (isActive) state.value else (0.22f + (idx % 3) * 0.14f)
            Box(
                modifier = Modifier
                    .width(5.dp)
                    .height((34f * heightFraction).dp)
                    .clip(RoundedCornerShape(3.dp))
                    .background(if (isActive) accentColor else accentColor.copy(alpha = 0.35f))
            )
        }
    }
}

@Composable
private fun ListeningResultView(
    session: ListeningExamSession,
    playbackRate: Float,
    onPlayAudio: (script: String, rate: Float, key: String) -> Unit,
    onStopAudio: () -> Unit,
    onRetake: () -> Unit,
    onClose: () -> Unit,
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
                            "時間到，已自動交卷 / Hết giờ, tự động nộp bài"
                        } else if (passed) {
                            "聽力通過！/ Đạt phần nghe!"
                        } else {
                            "再接再厲！/ Luyện nghe thêm nhé!"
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
                    titleZh = "逐題聽力原文與解析",
                    titleVi = "Lời thoại đầy đủ & giải thích song ngữ",
                    modifier = Modifier.weight(1f)
                )
                FilterChip(
                    selected = showWrongOnly,
                    onClick = { showWrongOnly = !showWrongOnly },
                    label = { Text("錯題 ($wrongCount)") },
                    modifier = Modifier.testTag("lis_filter_wrong")
                )
            }
        }

        items(visibleItems, key = { (idx, q) -> "lis_rev_${idx}_${q.id}" }) { (idx, q) ->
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
                            text = "第 ${idx + 1} 題 • ${q.scenarioZh}",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.weight(1f)
                        )
                        SpeakerIconButton(
                            onClick = {
                                onStopAudio()
                                onPlayAudio(q.scriptZh, playbackRate, "rev_${q.id}")
                            },
                            testTag = "lis_rev_speak_$idx"
                        )
                    }

                    // Full transcript revealed after submit
                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp)
                    ) {
                        Text(
                            text = q.scriptZh,
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.padding(10.dp)
                        )
                    }

                    Text(text = q.promptZh, style = MaterialTheme.typography.titleMedium)
                    Spacer(modifier = Modifier.height(8.dp))
                    q.options.forEachIndexed { optIdx, text ->
                        QuizOptionButton(
                            label = labels.getOrElse(optIdx) { "${optIdx + 1}" },
                            text = text,
                            isSelected = picked == optIdx,
                            showFeedback = true,
                            isCorrectOption = optIdx == q.correctIndex,
                            onClick = {},
                            testTag = "lis_rev_${idx}_opt_$optIdx"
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
