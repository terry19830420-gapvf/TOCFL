package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.School
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.curriculum.TocflCurriculumRepository
import com.example.data.model.TocflLevel
import com.example.data.model.VocabItem
import com.example.ui.TocflMainUiState
import com.example.ui.components.BilingualSectionTitle
import com.example.ui.components.BookmarkIconButton
import com.example.ui.components.LevelBadge
import com.example.ui.components.SpeakerIconButton
import com.example.ui.components.bandAccentColor
import com.example.ui.components.formatDuration
import com.example.ui.theme.CorrectGreen
import com.example.ui.theme.WrongRed
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun ProgressScreen(
    uiState: TocflMainUiState,
    onSetShowPinyin: (Boolean) -> Unit,
    onSetShowZhuyin: (Boolean) -> Unit,
    onSetShowHints: (Boolean) -> Unit,
    onSetSpeechRate: (Float) -> Unit,
    onSetTargetLevel: (TocflLevel) -> Unit,
    onToggleBookmark: (VocabItem) -> Unit,
    onSpeak: (String) -> Unit,
    onResetProgress: () -> Unit,
    modifier: Modifier = Modifier
) {
    var showResetDialog by remember { mutableStateOf(false) }
    val bookmarkedVocab = remember(uiState.vocabProgressMap) {
        TocflCurriculumRepository.allVocab.filter { uiState.vocabProgressMap[it.id]?.isBookmarked == true }
    }
    val dateFormat = remember { SimpleDateFormat("MM/dd HH:mm", Locale.getDefault()) }

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            title = { Text("清除所有學習紀錄？/ Xóa dữ liệu học?") },
            text = { Text("課程進度、熟記單字、收藏與模擬考成績將會全部重設。") },
            confirmButton = {
                TextButton(onClick = {
                    showResetDialog = false
                    onResetProgress()
                }) {
                    Text("確認清除 / Xóa", color = WrongRed)
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetDialog = false }) {
                    Text("取消 / Hủy")
                }
            }
        )
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            BilingualSectionTitle(
                titleZh = "學習進度與設定",
                titleVi = "Thống kê tiến độ A1–C2 & Cài đặt hiển thị"
            )
        }

        // Stats 2x2 grid
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    StatCard(
                        icon = Icons.Rounded.School,
                        labelZh = "已完成課程",
                        labelVi = "Bài đã học",
                        value = "${uiState.completedLessonsCount}/${uiState.totalLessonsCount}",
                        modifier = Modifier.weight(1f)
                    )
                    StatCard(
                        icon = Icons.Rounded.CheckCircle,
                        labelZh = "已熟記單字",
                        labelVi = "Từ đã thuộc",
                        value = "${uiState.masteredVocabCount}/${uiState.totalVocabCount}",
                        modifier = Modifier.weight(1f)
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    StatCard(
                        icon = Icons.Rounded.EmojiEvents,
                        labelZh = "模考平均分",
                        labelVi = "Điểm TB thi thử",
                        value = if (uiState.examHistory.isEmpty()) "—" else "${uiState.averageExamScore}%",
                        modifier = Modifier.weight(1f)
                    )
                    StatCard(
                        icon = Icons.Rounded.Bookmark,
                        labelZh = "收藏生字",
                        labelVi = "Từ đã lưu",
                        value = "${uiState.bookmarkedVocabCount}",
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        // A1-C2 Mastery Breakdown
        item {
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "各級完成度 / Tiến độ theo cấp độ",
                        style = MaterialTheme.typography.titleMedium
                    )
                    TocflLevel.entries.forEach { level ->
                        val totalL = TocflCurriculumRepository.lessonsForLevel(level).size.coerceAtLeast(1)
                        val doneL = uiState.completedCountForLevel(level)
                        val ratio = doneL.toFloat() / totalL
                        val accent = bandAccentColor(level.band)
                        Column {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    LevelBadge(level = level)
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = "${level.titleZh} (${level.titleVi})",
                                        style = MaterialTheme.typography.bodySmall
                                    )
                                }
                                Text(
                                    text = "$doneL / $totalL 課",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = accent,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Spacer(modifier = Modifier.height(5.dp))
                            LinearProgressIndicator(
                                progress = { ratio },
                                color = accent,
                                trackColor = MaterialTheme.colorScheme.surfaceVariant,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(7.dp)
                                    .clip(RoundedCornerShape(4.dp))
                            )
                        }
                    }
                }
            }
        }

        // Settings Card
        item {
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "學習與顯示設定 / Cài đặt học tập",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    SettingSwitchRow(
                        titleZh = "顯示漢語拼音",
                        titleVi = "Hiện phiên âm Pinyin",
                        checked = uiState.settings.showPinyin,
                        onCheckedChange = onSetShowPinyin,
                        testTag = "setting_pinyin_switch"
                    )
                    HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))
                    SettingSwitchRow(
                        titleZh = "顯示台灣注音符號 (ㄅㄆㄇ)",
                        titleVi = "Hiện chú âm Đài Loan (Zhuyin)",
                        checked = uiState.settings.showZhuyin,
                        onCheckedChange = onSetShowZhuyin,
                        testTag = "setting_zhuyin_switch"
                    )
                    HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))
                    SettingSwitchRow(
                        titleZh = "測驗顯示越南文提示",
                        titleVi = "Hiện gợi ý tiếng Việt khi luyện tập",
                        checked = uiState.settings.showVietnameseHints,
                        onCheckedChange = onSetShowHints,
                        testTag = "setting_hints_switch"
                    )
                    HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

                    Text(
                        text = "目標程度 / Mục tiêu TOCFL",
                        style = MaterialTheme.typography.labelLarge
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(TocflLevel.entries) { lvl ->
                            FilterChip(
                                selected = uiState.settings.targetLevelCode == lvl.code,
                                onClick = { onSetTargetLevel(lvl) },
                                label = { Text(lvl.code) }
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "台灣華語語速 / Tốc độ đọc phát âm",
                        style = MaterialTheme.typography.labelLarge
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf(0.75f to "慢速 0.75x", 0.9f to "標準 0.9x", 1.1f to "流暢 1.1x").forEach { (rate, label) ->
                            FilterChip(
                                selected = kotlin.math.abs(uiState.settings.speechRate - rate) < 0.05f,
                                onClick = { onSetSpeechRate(rate) },
                                label = { Text(label) }
                            )
                        }
                    }
                }
            }
        }

        // Bookmarked Vocab
        item {
            BilingualSectionTitle(
                titleZh = "收藏單字 (${bookmarkedVocab.size})",
                titleVi = "Từ vựng đã lưu để ôn tập"
            )
        }
        if (bookmarkedVocab.isEmpty()) {
            item {
                EmptyInfoCard(
                    titleZh = "尚未收藏任何單字",
                    titleVi = "Nhấn biểu tượng dấu trang ở mục Từ vựng hoặc Flashcard để lưu từ khó nhé."
                )
            }
        } else {
            items(bookmarkedVocab, key = { it.id }) { item ->
                Surface(
                    color = MaterialTheme.colorScheme.surface,
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        LevelBadge(level = item.level)
                        Spacer(modifier = Modifier.width(10.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "${item.word} (${item.pinyin})",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = item.meaningVi,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        SpeakerIconButton(
                            onClick = { onSpeak(item.word) },
                            testTag = "bm_speak_${item.id}"
                        )
                        BookmarkIconButton(
                            isBookmarked = true,
                            onClick = { onToggleBookmark(item) },
                            testTag = "bm_remove_${item.id}"
                        )
                    }
                }
            }
        }

        // Exam History
        item {
            BilingualSectionTitle(
                titleZh = "模擬測驗紀錄",
                titleVi = "Lịch sử làm đề thi thử"
            )
        }
        if (uiState.examHistory.isEmpty()) {
            item {
                EmptyInfoCard(
                    titleZh = "還沒有模擬考紀錄",
                    titleVi = "Hãy chuyển sang tab \"模考\" để thử sức với đề thi A1–C2."
                )
            }
        } else {
            items(uiState.examHistory.take(12), key = { it.id }) { res ->
                val parts = res.levelCode.split("_")
                val isBandFull = res.levelCode.startsWith("BAND_")
                val lvl = when (res.levelCode) {
                    "BAND_A" -> TocflLevel.A2
                    "BAND_B" -> TocflLevel.B2
                    "BAND_C" -> TocflLevel.C2
                    else -> TocflLevel.fromCode(parts.first())
                }
                val modeBadge = when {
                    res.levelCode == "BAND_A" -> "Band A 全真 50 題 • Thi đầy đủ"
                    res.levelCode == "BAND_B" -> "Band B 全真 50 題 • Thi đầy đủ"
                    res.levelCode == "BAND_C" -> "Band C 全真 50 題 • Thi đầy đủ"
                    parts.getOrNull(1) == "L" -> "聽力盲測 • Nghe"
                    parts.getOrNull(1) == "R" -> "長篇閱讀 • Đọc"
                    else -> "綜合模考 • Tổng hợp"
                }
                val badgeText = if (isBandFull) res.levelCode.replace("_", " ") else null
                Surface(
                    color = MaterialTheme.colorScheme.surface,
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            if (badgeText != null) {
                                Surface(
                                    color = MaterialTheme.colorScheme.primaryContainer,
                                    shape = RoundedCornerShape(8.dp)
                                ) {
                                    Text(
                                        text = badgeText,
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                    )
                                }
                            } else {
                                LevelBadge(level = lvl)
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text(
                                    text = modeBadge,
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = "${res.correctCount}/${res.totalCount} 題 • 用時 ${formatDuration(res.elapsedSeconds)}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.Medium
                                )
                                Text(
                                    text = dateFormat.format(Date(res.timestamp)),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        Text(
                            text = "${res.percentage}%",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = if (res.percentage >= 70) CorrectGreen else WrongRed
                        )
                    }
                }
            }
        }

        // Transparent local storage note + Reset
        item {
            Surface(
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Info,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = stringResource(R.string.local_storage_notice),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
            OutlinedButton(
                onClick = { showResetDialog = true },
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(1.dp, WrongRed.copy(alpha = 0.4f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("reset_progress_button")
            ) {
                Icon(
                    imageVector = Icons.Rounded.DeleteOutline,
                    contentDescription = null,
                    tint = WrongRed,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text("重設所有進度 / Xóa tiến độ", color = WrongRed)
            }
            Spacer(modifier = Modifier.height(18.dp))
        }
    }
}

@Composable
private fun StatCard(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    labelZh: String,
    labelVi: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        modifier = modifier
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(22.dp)
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = "$labelZh • $labelVi",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun SettingSwitchRow(
    titleZh: String,
    titleVi: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    testTag: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(text = titleZh, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
            Text(text = titleVi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            modifier = Modifier.testTag(testTag)
        )
    }
}

@Composable
private fun EmptyInfoCard(
    titleZh: String,
    titleVi: String
) {
    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(R.drawable.img_study_empty)
    } else null

    Surface(
        color = MaterialTheme.colorScheme.surface,
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = R.drawable.img_study_empty,
                contentDescription = stringResource(R.string.empty_state_cd),
                placeholder = previewPainter,
                error = previewPainter,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .width(96.dp)
                    .aspectRatio(4f / 3f)
                    .clip(RoundedCornerShape(12.dp))
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = titleZh, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = titleVi,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
