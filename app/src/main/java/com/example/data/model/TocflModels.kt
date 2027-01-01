package com.example.data.model

enum class TocflBand(
    val code: String,
    val titleZh: String,
    val titleVi: String
) {
    A("Band A", "基礎級", "Cấp Cơ bản"),
    B("Band B", "進階級", "Cấp Trung cấp"),
    C("Band C", "流利級", "Cấp Cao cấp / Lưu loát")
}

enum class TocflLevel(
    val code: String,
    val band: TocflBand,
    val titleZh: String,
    val titleVi: String,
    val descZh: String,
    val descVi: String,
    val targetVocabCount: String,
    val examMinutes: Int
) {
    A1(
        code = "A1",
        band = TocflBand.A,
        titleZh = "入門級",
        titleVi = "Nhập môn",
        descZh = "掌握基礎日常對話、自我介紹、點餐與時間表達。",
        descVi = "Nắm vững giao tiếp cơ bản hằng ngày, tự giới thiệu, gọi món và thời gian.",
        targetVocabCount = "500 詞 / từ",
        examMinutes = 20
    ),
    A2(
        code = "A2",
        band = TocflBand.A,
        titleZh = "基礎級",
        titleVi = "Cơ bản",
        descZh = "應對台灣交通問路、超商購物與基本就醫情境。",
        descVi = "Xử lý tình huống đi lại ở Đài Loan, mua sắm tiện lợi và khám bệnh cơ bản.",
        targetVocabCount = "1,000 詞 / từ",
        examMinutes = 22
    ),
    B1(
        code = "B1",
        band = TocflBand.B,
        titleZh = "進階級",
        titleVi = "Tiến cấp",
        descZh = "理解租屋、校園打工、旅遊規劃與較長的生活段落。",
        descVi = "Hiểu ngữ cảnh thuê nhà, học đường, làm thêm, du lịch và đoạn văn đời sống.",
        targetVocabCount = "2,500 詞 / từ",
        examMinutes = 25
    ),
    B2(
        code = "B2",
        band = TocflBand.B,
        titleZh = "高階級",
        titleVi = "Cao cấp",
        descZh = "流暢討論職場溝通、環保科技與台灣節慶文化。",
        descVi = "Thảo luận lưu loát về công sở, môi trường, công nghệ và lễ hội Đài Loan.",
        targetVocabCount = "5,000 詞 / từ",
        examMinutes = 25
    ),
    C1(
        code = "C1",
        band = TocflBand.C,
        titleZh = "流利級",
        titleVi = "Lưu loát",
        descZh = "掌握時事評論、商業簡報與書面語精確表達。",
        descVi = "Làm chủ bình luận thời sự, thuyết trình thương mại và văn viết chính xác.",
        targetVocabCount = "8,000 詞 / từ",
        examMinutes = 30
    ),
    C2(
        code = "C2",
        band = TocflBand.C,
        titleZh = "精通級",
        titleVi = "Tinh thông",
        descZh = "靈活運用成語典故、學術論述與深度文化思辨。",
        descVi = "Vận dụng linh hoạt thành ngữ điển tích, nghị luận học thuật và tư duy sâu.",
        targetVocabCount = "8,000+ 詞 / từ",
        examMinutes = 30
    );

    companion object {
        fun fromCode(code: String): TocflLevel =
            entries.firstOrNull { it.code.equals(code, ignoreCase = true) } ?: A1
    }
}

data class VocabItem(
    val id: String,
    val level: TocflLevel,
    val lessonId: String,
    val word: String,
    val pinyin: String,
    val zhuyin: String,
    val partOfSpeech: String,
    val meaningVi: String,
    val noteZh: String,
    val exampleZh: String,
    val examplePinyin: String,
    val exampleVi: String
)

data class GrammarPoint(
    val id: String,
    val level: TocflLevel,
    val lessonId: String,
    val pattern: String,
    val titleVi: String,
    val explanationZh: String,
    val explanationVi: String,
    val tipVi: String,
    val examples: List<GrammarExample>
)

data class GrammarExample(
    val zh: String,
    val pinyin: String,
    val vi: String
)

data class QuizQuestion(
    val id: String,
    val level: TocflLevel,
    val lessonId: String,
    val categoryZh: String,
    val categoryVi: String,
    val passageZh: String? = null,
    val promptZh: String,
    val hintVi: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanationZh: String,
    val explanationVi: String
)

data class Lesson(
    val id: String,
    val level: TocflLevel,
    val order: Int,
    val titleZh: String,
    val titleVi: String,
    val objectiveZh: String,
    val objectiveVi: String,
    val vocabList: List<VocabItem>,
    val grammarList: List<GrammarPoint>,
    val quizList: List<QuizQuestion>
)

data class ListeningQuestion(
    val id: String,
    val level: TocflLevel,
    val categoryZh: String,
    val categoryVi: String,
    val scenarioZh: String,
    val scriptZh: String,
    val promptZh: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanationZh: String,
    val explanationVi: String,
    val isDialogue: Boolean = false
)

data class ReadingPassageQuestion(
    val id: String,
    val promptZh: String,
    val hintVi: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanationZh: String,
    val explanationVi: String
)

enum class ReadingInfoKind {
    ARTICLE,
    TIMETABLE,
    NOTICE,
    POSTER,
    RECEIPT,
    TABLE
}

data class ReadingInfoRow(
    val label: String,
    val value: String,
    val subValue: String? = null
)

data class ReadingPassageSet(
    val id: String,
    val level: TocflLevel,
    val titleZh: String,
    val titleVi: String,
    val passageTypeZh: String,
    val passageTypeVi: String,
    val paragraphs: List<String>,
    val summaryVi: String,
    val questions: List<ReadingPassageQuestion>,
    val infoKind: ReadingInfoKind = ReadingInfoKind.ARTICLE,
    val infoHeader: String? = null,
    val infoRows: List<ReadingInfoRow> = emptyList(),
    val infoFootnote: String? = null
)
