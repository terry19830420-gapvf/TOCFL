package com.example.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Clear
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Replay
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Style
import androidx.compose.material.icons.rounded.TouchApp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.curriculum.TocflCurriculumRepository
import com.example.data.model.TocflLevel
import com.example.data.model.VocabItem
import com.example.ui.FlashcardFilter
import com.example.ui.TocflMainUiState
import com.example.ui.components.BilingualSectionTitle
import com.example.ui.components.BookmarkIconButton
import com.example.ui.components.LevelBadge
import com.example.ui.components.SpeakerIconButton
import com.example.ui.theme.CorrectGreen

@Composable
fun FlashcardScreen(
    uiState: TocflMainUiState,
    selectedLevelFilter: TocflLevel?,
    selectedModeFilter: FlashcardFilter,
    onSelectLevelFilter: (TocflLevel?) -> Unit,
    onSelectModeFilter: (FlashcardFilter) -> Unit,
    onToggleBookmark: (VocabItem) -> Unit,
    onSetMastered: (VocabItem, Boolean) -> Unit,
    onSpeak: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var isBrowseMode by remember { mutableStateOf(false) }
    var searchQuery by remember { mutableStateOf("") }

    val filteredDeck = remember(selectedLevelFilter, selectedModeFilter, searchQuery, uiState.vocabProgressMap) {
        val q = searchQuery.trim().lowercase()
        TocflCurriculumRepository.allVocab.filter { item ->
            val levelOk = selectedLevelFilter == null || item.level == selectedLevelFilter
            val prog = uiState.vocabProgressMap[item.id]
            val modeOk = when (selectedModeFilter) {
                FlashcardFilter.ALL -> true
                FlashcardFilter.UNMASTERED -> prog?.isMastered != true
                FlashcardFilter.BOOKMARKED -> prog?.isBookmarked == true
                FlashcardFilter.MASTERED -> prog?.isMastered == true
            }
            val queryOk = q.isEmpty() ||
                item.word.lowercase().contains(q) ||
                item.pinyin.lowercase().contains(q) ||
                item.meaningVi.lowercase().contains(q) ||
                item.zhuyin.contains(q)
            levelOk && modeOk && queryOk
        }
    }

    var currentIndex by remember(selectedLevelFilter, selectedModeFilter) { mutableIntStateOf(0) }
    var isFlipped by remember(currentIndex, selectedLevelFilter, selectedModeFilter) { mutableStateOf(false) }

    val safeIndex = if (filteredDeck.isNotEmpty()) currentIndex.coerceIn(0, filteredDeck.lastIndex) else 0
    val currentCard = filteredDeck.getOrNull(safeIndex)
    val rotation by animateFloatAsState(
        targetValue = if (isFlipped) 180f else 0f,
        animationSpec = spring(dampingRatio = 0.78f, stiffness = 360f),
        label = "flashcard_flip"
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .then(
                if (isBrowseMode) Modifier.padding(horizontal = 16.dp, vertical = 14.dp)
                else Modifier
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 14.dp)
            ),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        BilingualSectionTitle(
            titleZh = "字卡與高頻字彙庫 (${TocflCurriculumRepository.allVocab.size} 詞)",
            titleVi = "Thẻ Flashcard & Kho từ vựng trọng tâm A1–C2"
        )

        // Mode toggle: Flip Card vs Searchable Bank
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            listOf(false to "翻轉字卡 • Flashcard", true to "字彙檢索 • Kho từ").forEach { (browse, label) ->
                val active = isBrowseMode == browse
                Surface(
                    color = if (active) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface,
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(
                        1.dp,
                        if (active) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag(if (browse) "fc_tab_browse" else "fc_tab_cards")
                        .clickable { isBrowseMode = browse }
                ) {
                    Row(
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxSize()
                    ) {
                        Icon(
                            imageVector = if (browse) Icons.Rounded.MenuBook else Icons.Rounded.Style,
                            contentDescription = null,
                            tint = if (active) androidx.compose.ui.graphics.Color.White else MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = label,
                            style = MaterialTheme.typography.labelLarge,
                            color = if (active) androidx.compose.ui.graphics.Color.White else MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }

        // Level filter row
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            item {
                FilterChip(
                    selected = selectedLevelFilter == null,
                    onClick = { onSelectLevelFilter(null) },
                    label = { Text("全部") },
                    modifier = Modifier.testTag("fc_level_all")
                )
            }
            items(TocflLevel.entries, key = { it.code }) { level ->
                FilterChip(
                    selected = selectedLevelFilter == level,
                    onClick = { onSelectLevelFilter(level) },
                    label = { Text(level.code) },
                    modifier = Modifier.testTag("fc_level_${level.code}")
                )
            }
        }

        // Mode filter row
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(FlashcardFilter.entries) { mode ->
                FilterChip(
                    selected = selectedModeFilter == mode,
                    onClick = { onSelectModeFilter(mode) },
                    label = { Text("${mode.labelZh} • ${mode.labelVi}") },
                    modifier = Modifier.testTag("fc_mode_${mode.name}")
                )
            }
        }

        if (isBrowseMode) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                placeholder = { Text("搜尋中文 / Pinyin / Nghĩa tiếng Việt...") },
                leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                trailingIcon = {
                    if (searchQuery.isNotEmpty()) {
                        IconButton(onClick = { searchQuery = "" }) {
                            Icon(Icons.Rounded.Clear, contentDescription = "清除 / Xóa")
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("vocab_search_input")
            )

            Text(
                text = "共找到 ${filteredDeck.size} 筆高頻詞彙 • Kết quả tìm kiếm",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                contentPadding = PaddingValues(bottom = 16.dp)
            ) {
                items(filteredDeck, key = { it.id }) { item ->
                    val prog = uiState.vocabProgressMap[item.id]
                    val mastered = prog?.isMastered == true
                    val bookmarked = prog?.isBookmarked == true
                    Surface(
                        color = MaterialTheme.colorScheme.surface,
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(
                            1.dp,
                            if (mastered) CorrectGreen.copy(alpha = 0.45f) else MaterialTheme.colorScheme.outline
                        ),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                LevelBadge(level = item.level)
                                Spacer(modifier = Modifier.width(8.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "${item.word}  ${if (uiState.settings.showPinyin) item.pinyin else ""}",
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    if (uiState.settings.showZhuyin && item.zhuyin.isNotBlank()) {
                                        Text(
                                            text = "${item.zhuyin}  •  ${item.partOfSpeech}",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.secondary
                                        )
                                    }
                                }
                                SpeakerIconButton(
                                    onClick = { onSpeak("${item.word}。${item.exampleZh}") },
                                    testTag = "vb_speak_${item.id}"
                                )
                                BookmarkIconButton(
                                    isBookmarked = bookmarked,
                                    onClick = { onToggleBookmark(item) },
                                    testTag = "vb_bm_${item.id}"
                                )
                                IconButton(
                                    onClick = { onSetMastered(item, !mastered) },
                                    modifier = Modifier.testTag("vb_master_${item.id}")
                                ) {
                                    Icon(
                                        imageVector = if (mastered) Icons.Rounded.CheckCircle else Icons.Outlined.CheckCircle,
                                        contentDescription = if (mastered) "取消熟記" else "標記已熟記",
                                        tint = if (mastered) CorrectGreen else MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = item.meaningVi,
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.Medium,
                                color = MaterialTheme.colorScheme.primary
                            )
                            if (item.exampleZh.isNotBlank()) {
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "${item.exampleZh}\n${item.exampleVi}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }
        } else if (currentCard == null) {
            val previewPainter = if (LocalInspectionMode.current) {
                painterResource(R.drawable.img_study_empty)
            } else null

            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    AsyncImage(
                        model = R.drawable.img_study_empty,
                        contentDescription = stringResource(R.string.empty_state_cd),
                        placeholder = previewPainter,
                        error = previewPainter,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth(0.75f)
                            .aspectRatio(4f / 3f)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "目前沒有符合條件的字卡",
                        style = MaterialTheme.typography.titleMedium,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = "Chưa có thẻ từ nào trong bộ lọc này. Hãy thử chọn \"全部 • Tất cả\".",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    OutlinedButton(
                        onClick = {
                            onSelectLevelFilter(null)
                            onSelectModeFilter(FlashcardFilter.ALL)
                        },
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("顯示全部單字 / Hiện tất cả")
                    }
                }
            }
        } else {
            val progress = uiState.vocabProgressMap[currentCard.id]
            val isBookmarked = progress?.isBookmarked == true
            val isMastered = progress?.isMastered == true

            // Progress counter
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "第 ${safeIndex + 1} / ${filteredDeck.size} 張",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                if (isMastered) {
                    Surface(
                        color = CorrectGreen.copy(alpha = 0.14f),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = "已熟記 • Đã thuộc",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = CorrectGreen,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                }
            }

            // Flip Card
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(340.dp)
                    .graphicsLayer {
                        rotationY = rotation
                        cameraDistance = 14f * density
                    }
                    .testTag("flashcard_container")
                    .clickable { isFlipped = !isFlipped }
            ) {
                if (rotation <= 90f) {
                    // FRONT FACE (Traditional Chinese + optional Pinyin / Zhuyin)
                    Card(
                        shape = RoundedCornerShape(28.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)),
                        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
                        modifier = Modifier.fillMaxSize()
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(22.dp),
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                LevelBadge(level = currentCard.level)
                                Row {
                                    SpeakerIconButton(
                                        onClick = { onSpeak(currentCard.word) },
                                        testTag = "fc_speak_front"
                                    )
                                    BookmarkIconButton(
                                        isBookmarked = isBookmarked,
                                        onClick = { onToggleBookmark(currentCard) },
                                        testTag = "fc_bookmark_front"
                                    )
                                }
                            }

                            Column(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = currentCard.word,
                                    fontSize = 48.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    textAlign = TextAlign.Center
                                )
                                if (uiState.settings.showPinyin) {
                                    Spacer(modifier = Modifier.height(10.dp))
                                    Text(
                                        text = currentCard.pinyin,
                                        style = MaterialTheme.typography.titleLarge,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                                if (uiState.settings.showZhuyin) {
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = currentCard.zhuyin,
                                        style = MaterialTheme.typography.titleMedium,
                                        color = MaterialTheme.colorScheme.secondary
                                    )
                                }
                                Spacer(modifier = Modifier.height(10.dp))
                                Text(
                                    text = currentCard.partOfSpeech,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.Center,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.TouchApp,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "點擊翻面看越語解釋 • Chạm để lật thẻ",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                } else {
                    // BACK FACE (Vietnamese Meaning + Note + Example)
                    Card(
                        shape = RoundedCornerShape(28.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)
                        ),
                        border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary),
                        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
                        modifier = Modifier
                            .fillMaxSize()
                            .graphicsLayer { rotationY = 180f }
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(22.dp),
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "${currentCard.word} (${currentCard.pinyin})",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                SpeakerIconButton(
                                    onClick = { onSpeak(currentCard.exampleZh) },
                                    testTag = "fc_speak_example"
                                )
                            }

                            Column {
                                Text(
                                    text = currentCard.meaningVi,
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                if (currentCard.noteZh.isNotBlank()) {
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        text = "台灣用法：${currentCard.noteZh}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                Spacer(modifier = Modifier.height(14.dp))
                                Surface(
                                    color = MaterialTheme.colorScheme.surface,
                                    shape = RoundedCornerShape(14.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(modifier = Modifier.padding(12.dp)) {
                                        Text(
                                            text = currentCard.exampleZh,
                                            style = MaterialTheme.typography.bodyLarge,
                                            fontWeight = FontWeight.Medium,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        if (uiState.settings.showPinyin) {
                                            Text(
                                                text = currentCard.examplePinyin,
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.primary
                                            )
                                        }
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(
                                            text = currentCard.exampleVi,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }

                            Text(
                                text = "點擊返回正面 • Chạm để quay lại",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.align(Alignment.CenterHorizontally)
                            )
                        }
                    }
                }
            }

            // Navigation & Mastery actions
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = {
                        currentIndex = if (safeIndex > 0) safeIndex - 1 else filteredDeck.lastIndex
                        isFlipped = false
                    },
                    modifier = Modifier.testTag("fc_prev_button")
                ) {
                    Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "上一張 / Trước")
                }

                OutlinedButton(
                    onClick = {
                        onSetMastered(currentCard, false)
                        currentIndex = (safeIndex + 1) % filteredDeck.size
                        isFlipped = false
                    },
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(50.dp)
                        .testTag("fc_need_review_button")
                ) {
                    Icon(Icons.Rounded.Replay, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("再複習", style = MaterialTheme.typography.labelLarge)
                }

                Button(
                    onClick = {
                        onSetMastered(currentCard, true)
                        currentIndex = (safeIndex + 1) % filteredDeck.size
                        isFlipped = false
                    },
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = CorrectGreen),
                    modifier = Modifier
                        .weight(1f)
                        .height(50.dp)
                        .testTag("fc_mastered_button")
                ) {
                    Icon(Icons.Rounded.CheckCircle, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("已熟記", style = MaterialTheme.typography.labelLarge)
                }

                IconButton(
                    onClick = {
                        currentIndex = (safeIndex + 1) % filteredDeck.size
                        isFlipped = false
                    },
                    modifier = Modifier.testTag("fc_next_button")
                ) {
                    Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = "下一張 / Tiếp")
                }
            }
        }
    }
}
