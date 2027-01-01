package com.example.ui.screens

import androidx.activity.compose.BackHandler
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Style
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.local.UserSettings
import com.example.data.local.VocabProgressEntity
import com.example.data.model.GrammarPoint
import com.example.data.model.Lesson
import com.example.data.model.QuizQuestion
import com.example.data.model.VocabItem
import com.example.ui.components.BookmarkIconButton
import com.example.ui.components.LevelBadge
import com.example.ui.components.QuizOptionButton
import com.example.ui.components.SpeakerIconButton
import com.example.ui.theme.CorrectGreen
import com.example.ui.theme.CorrectGreenContainer

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LessonDetailScreen(
    lesson: Lesson,
    settings: UserSettings,
    vocabProgressMap: Map<String, VocabProgressEntity>,
    isCompleted: Boolean,
    onBack: () -> Unit,
    onSpeak: (String) -> Unit,
    onToggleBookmark: (VocabItem) -> Unit,
    onSetMastered: (VocabItem, Boolean) -> Unit,
    onCompleteLesson: (Int) -> Unit,
    onLaunchFlashcards: () -> Unit
) {
    BackHandler(onBack = onBack)
    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf(
        "單字 (${lesson.vocabList.size})",
        "文法 (${lesson.grammarList.size})",
        "測驗 (${lesson.quizList.size})"
    )

    Scaffold(
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                ),
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("lesson_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = stringResource(R.string.back_cd)
                        )
                    }
                },
                title = {
                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            LevelBadge(level = lesson.level)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = lesson.titleZh,
                                style = MaterialTheme.typography.titleMedium,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        Text(
                            text = lesson.titleVi,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            // Objective banner
            Surface(
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 6.dp),
                shape = RoundedCornerShape(14.dp)
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(
                        text = lesson.objectiveZh,
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = lesson.objectiveVi,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            PrimaryTabRow(
                selectedTabIndex = selectedTab,
                containerColor = MaterialTheme.colorScheme.background
            ) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        text = {
                            Text(
                                text = title,
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = if (selectedTab == index) FontWeight.Bold else FontWeight.Medium
                            )
                        },
                        modifier = Modifier.testTag("lesson_tab_$index")
                    )
                }
            }

            when (selectedTab) {
                0 -> VocabTabContent(
                    vocabList = lesson.vocabList,
                    settings = settings,
                    vocabProgressMap = vocabProgressMap,
                    onSpeak = onSpeak,
                    onToggleBookmark = onToggleBookmark,
                    onSetMastered = onSetMastered,
                    onLaunchFlashcards = onLaunchFlashcards
                )
                1 -> GrammarTabContent(
                    grammarList = lesson.grammarList,
                    settings = settings,
                    onSpeak = onSpeak
                )
                2 -> LessonQuizTabContent(
                    questions = lesson.quizList,
                    settings = settings,
                    isLessonAlreadyCompleted = isCompleted,
                    onCompleteLesson = onCompleteLesson,
                    onSpeak = onSpeak
                )
            }
        }
    }
}

@Composable
private fun VocabTabContent(
    vocabList: List<VocabItem>,
    settings: UserSettings,
    vocabProgressMap: Map<String, VocabProgressEntity>,
    onSpeak: (String) -> Unit,
    onToggleBookmark: (VocabItem) -> Unit,
    onSetMastered: (VocabItem, Boolean) -> Unit,
    onLaunchFlashcards: () -> Unit
) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        item {
            OutlinedButton(
                onClick = onLaunchFlashcards,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("lesson_open_flashcards_button")
            ) {
                Icon(
                    imageVector = Icons.Rounded.Style,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text("用翻轉字卡練習本級單字 / Ôn bằng Flashcard")
            }
        }

        items(vocabList, key = { it.id }) { item ->
            val progress = vocabProgressMap[item.id]
            val isBookmarked = progress?.isBookmarked == true
            val isMastered = progress?.isMastered == true

            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(
                    width = if (isMastered) 1.4.dp else 1.dp,
                    color = if (isMastered) CorrectGreen.copy(alpha = 0.4f) else MaterialTheme.colorScheme.outline
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.Top,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = item.word,
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Surface(
                                    color = MaterialTheme.colorScheme.surfaceVariant,
                                    shape = RoundedCornerShape(8.dp)
                                ) {
                                    Text(
                                        text = item.partOfSpeech,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                                    )
                                }
                            }
                            if (settings.showPinyin || settings.showZhuyin) {
                                Spacer(modifier = Modifier.height(4.dp))
                                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                    if (settings.showPinyin) {
                                        Text(
                                            text = item.pinyin,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = MaterialTheme.colorScheme.primary,
                                            fontWeight = FontWeight.Medium
                                        )
                                    }
                                    if (settings.showZhuyin) {
                                        Text(
                                            text = item.zhuyin,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = MaterialTheme.colorScheme.secondary
                                        )
                                    }
                                }
                            }
                        }

                        Row {
                            SpeakerIconButton(
                                onClick = { onSpeak(item.word) },
                                testTag = "speak_vocab_${item.id}"
                            )
                            BookmarkIconButton(
                                isBookmarked = isBookmarked,
                                onClick = { onToggleBookmark(item) },
                                testTag = "bookmark_vocab_${item.id}"
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = item.meaningVi,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    if (item.noteZh.isNotBlank()) {
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "臺灣用法 / Ghi chú: ${item.noteZh}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = item.exampleZh,
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.Medium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                if (settings.showPinyin) {
                                    Text(
                                        text = item.examplePinyin,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                                Text(
                                    text = item.exampleVi,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            SpeakerIconButton(
                                onClick = { onSpeak(item.exampleZh) },
                                testTag = "speak_example_${item.id}"
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End
                    ) {
                        if (isMastered) {
                            OutlinedButton(
                                onClick = { onSetMastered(item, false) },
                                shape = RoundedCornerShape(12.dp),
                                border = BorderStroke(1.dp, CorrectGreen),
                                colors = ButtonDefaults.outlinedButtonColors(
                                    containerColor = CorrectGreenContainer,
                                    contentColor = CorrectGreen
                                ),
                                modifier = Modifier.testTag("master_toggle_${item.id}")
                            ) {
                                Icon(Icons.Rounded.CheckCircle, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("已熟記 • Đã thuộc", style = MaterialTheme.typography.labelMedium)
                            }
                        } else {
                            OutlinedButton(
                                onClick = { onSetMastered(item, true) },
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.testTag("master_toggle_${item.id}")
                            ) {
                                Text("標記為已熟記 • Đánh dấu đã thuộc", style = MaterialTheme.typography.labelMedium)
                            }
                        }
                    }
                }
            }
        }
        item { Spacer(modifier = Modifier.height(20.dp)) }
    }
}

@Composable
private fun GrammarTabContent(
    grammarList: List<GrammarPoint>,
    settings: UserSettings,
    onSpeak: (String) -> Unit
) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        items(grammarList, key = { it.id }) { grammar ->
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = grammar.pattern,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = grammar.titleVi,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = grammar.explanationZh,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = grammar.explanationVi,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Spacer(modifier = Modifier.height(12.dp))
                    Surface(
                        color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.75f),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Lightbulb,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.tertiary,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = grammar.tipVi,
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.Medium,
                                color = MaterialTheme.colorScheme.onTertiaryContainer
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "例句 / Ví dụ",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    grammar.examples.forEachIndexed { idx, ex ->
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 8.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = ex.zh,
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontWeight = FontWeight.Medium,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    if (settings.showPinyin) {
                                        Text(
                                            text = ex.pinyin,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                    }
                                    Text(
                                        text = ex.vi,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                SpeakerIconButton(
                                    onClick = { onSpeak(ex.zh) },
                                    testTag = "speak_grammar_${grammar.id}_$idx"
                                )
                            }
                        }
                    }
                }
            }
        }
        item { Spacer(modifier = Modifier.height(20.dp)) }
    }
}

@Composable
private fun LessonQuizTabContent(
    questions: List<QuizQuestion>,
    settings: UserSettings,
    isLessonAlreadyCompleted: Boolean,
    onCompleteLesson: (Int) -> Unit,
    onSpeak: (String) -> Unit
) {
    val selectedAnswers = remember(questions) { mutableStateMapOf<Int, Int>() }
    var submitted by remember(questions) { mutableStateOf(false) }

    val correctCount = questions.indices.count { selectedAnswers[it] == questions[it].correctIndex }
    val scorePct = if (questions.isNotEmpty()) (correctCount * 100) / questions.size else 100

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        if (submitted) {
            item {
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = if (scorePct >= 60) CorrectGreenContainer else MaterialTheme.colorScheme.secondaryContainer,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = if (scorePct >= 60) "課程完成！/ Hoàn thành bài học!" else "再加油！/ Cố gắng thêm nhé!",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = if (scorePct >= 60) CorrectGreen else MaterialTheme.colorScheme.onSecondaryContainer
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "答對 $correctCount / ${questions.size} 題 ($scorePct%)",
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        OutlinedButton(
                            onClick = {
                                selectedAnswers.clear()
                                submitted = false
                            },
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.testTag("lesson_quiz_retry_button")
                        ) {
                            Text("重新作答 / Làm lại")
                        }
                    }
                }
            }
        }

        itemsIndexed(questions, key = { _, q -> q.id }) { qIdx, question ->
            val picked = selectedAnswers[qIdx]
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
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
                                text = "第 ${qIdx + 1} 題 • ${question.categoryZh} (${question.categoryVi})",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                        SpeakerIconButton(
                            onClick = { onSpeak(question.passageZh ?: question.promptZh) },
                            testTag = "speak_quiz_${question.id}"
                        )
                    }

                    if (!question.passageZh.isNullOrBlank()) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = question.passageZh,
                                style = MaterialTheme.typography.bodyLarge,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = question.promptZh,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    if (settings.showVietnameseHints) {
                        Spacer(modifier = Modifier.height(3.dp))
                        Text(
                            text = "提示 / Gợi ý: ${question.hintVi}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))
                    val labels = listOf("A", "B", "C", "D")
                    question.options.forEachIndexed { optIdx, option ->
                        QuizOptionButton(
                            label = labels.getOrElse(optIdx) { "${optIdx + 1}" },
                            text = option,
                            isSelected = picked == optIdx,
                            showFeedback = submitted,
                            isCorrectOption = optIdx == question.correctIndex,
                            onClick = {
                                if (!submitted) selectedAnswers[qIdx] = optIdx
                            },
                            testTag = "lesson_q_${qIdx}_opt_$optIdx"
                        )
                        if (optIdx < question.options.lastIndex) {
                            Spacer(modifier = Modifier.height(8.dp))
                        }
                    }

                    if (submitted) {
                        Spacer(modifier = Modifier.height(12.dp))
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .background(MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f))
                                .padding(12.dp)
                        ) {
                            Column {
                                Text(
                                    text = "解析 / Giải thích",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Spacer(modifier = Modifier.height(3.dp))
                                Text(
                                    text = question.explanationZh,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = question.explanationVi,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }
        }

        if (!submitted) {
            item {
                Button(
                    onClick = {
                        submitted = true
                        onCompleteLesson(scorePct)
                    },
                    enabled = selectedAnswers.size == questions.size,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("lesson_quiz_submit_button")
                ) {
                    Text(
                        text = if (selectedAnswers.size == questions.size) "送出答案並完成課程 / Nộp bài & Hoàn thành"
                        else "請作答全部題目 (${selectedAnswers.size}/${questions.size})",
                        style = MaterialTheme.typography.labelLarge
                    )
                }
                if (!isLessonAlreadyCompleted) {
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedButton(
                        onClick = { onCompleteLesson(100) },
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("lesson_mark_done_button")
                    ) {
                        Text("直接標記本課已完成 / Đánh dấu hoàn thành")
                    }
                }
            }
        }

        item { Spacer(modifier = Modifier.height(20.dp)) }
    }
}
