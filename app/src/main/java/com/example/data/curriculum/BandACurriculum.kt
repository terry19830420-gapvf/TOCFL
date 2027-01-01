package com.example.data.curriculum

import com.example.data.model.GrammarExample
import com.example.data.model.GrammarPoint
import com.example.data.model.Lesson
import com.example.data.model.QuizQuestion
import com.example.data.model.TocflLevel
import com.example.data.model.VocabItem

object BandACurriculum {

    val lessons: List<Lesson> = listOf(
        // ==================== A1-1 ====================
        Lesson(
            id = "a1_l1",
            level = TocflLevel.A1,
            order = 1,
            titleZh = "打招呼與自我介紹",
            titleVi = "Chào hỏi & Giới thiệu bản thân",
            objectiveZh = "學會禮貌問候、介紹國籍與名字，並使用「是」「叫」「來自」。",
            objectiveVi = "Học cách chào hỏi lịch sự, giới thiệu tên và quốc tịch bằng 是, 叫, 來自.",
            vocabList = listOf(
                VocabItem(
                    id = "v_a1_1_1", level = TocflLevel.A1, lessonId = "a1_l1",
                    word = "你好", pinyin = "nǐ hǎo", zhuyin = "ㄋㄧˇ ㄏㄠˇ",
                    partOfSpeech = "慣用語 / Cụm từ",
                    meaningVi = "Xin chào (dùng thân mật hoặc ngang hàng)",
                    noteZh = "對長輩或老師常用「您好」。",
                    exampleZh = "你好，請問你叫什麼名字？",
                    examplePinyin = "Nǐ hǎo, qǐngwèn nǐ jiào shénme míngzi?",
                    exampleVi = "Xin chào, xin hỏi bạn tên là gì?"
                ),
                VocabItem(
                    id = "v_a1_1_2", level = TocflLevel.A1, lessonId = "a1_l1",
                    word = "越南", pinyin = "Yuènán", zhuyin = "ㄩㄝˋ ㄋㄢˊ",
                    partOfSpeech = "專名 / Danh từ riêng",
                    meaningVi = "Việt Nam",
                    noteZh = "「越南人」表示來自越南的人。",
                    exampleZh = "我是越南人，我現在住在台北。",
                    examplePinyin = "Wǒ shì Yuènán rén, wǒ xiànzài zhù zài Táiběi.",
                    exampleVi = "Tôi là người Việt Nam, hiện tôi sống ở Đài Bắc."
                ),
                VocabItem(
                    id = "v_a1_1_3", level = TocflLevel.A1, lessonId = "a1_l1",
                    word = "台灣", pinyin = "Táiwān", zhuyin = "ㄊㄞˊ ㄨㄢ",
                    partOfSpeech = "專名 / Danh từ riêng",
                    meaningVi = "Đài Loan",
                    noteZh = "日常生活中常寫作「台灣」，正式文書也見「臺灣」。",
                    exampleZh = "我來台灣學中文。",
                    examplePinyin = "Wǒ lái Táiwān xué Zhōngwén.",
                    exampleVi = "Tôi đến Đài Loan để học tiếng Trung."
                ),
                VocabItem(
                    id = "v_a1_1_4", level = TocflLevel.A1, lessonId = "a1_l1",
                    word = "請問", pinyin = "qǐngwèn", zhuyin = "ㄑㄧㄥˇ ㄨㄣˋ",
                    partOfSpeech = "動 / Động từ",
                    meaningVi = "Xin hỏi (rất lịch sự ở Đài Loan)",
                    noteZh = "台灣人開口問問題前非常喜歡說「請問」。",
                    exampleZh = "請問，洗手間在哪裡？",
                    examplePinyin = "Qǐngwèn, xǐshǒujiān zài nǎlǐ?",
                    exampleVi = "Xin hỏi, nhà vệ sinh ở đâu ạ?"
                ),
                VocabItem(
                    id = "v_a1_1_5", level = TocflLevel.A1, lessonId = "a1_l1",
                    word = "不好意思", pinyin = "bù hǎoyìsi", zhuyin = "ㄅㄨˋ ㄏㄠˇ ㄧˋ ㄙ˙",
                    partOfSpeech = "慣用語 / Cụm từ",
                    meaningVi = "Ngại quá / Xin lỗi nhẹ / Làm phiền một chút",
                    noteZh = "台灣最高頻的禮貌用語，比「對不起」更輕鬆自然。",
                    exampleZh = "不好意思，麻煩你讓一下。",
                    examplePinyin = "Bù hǎoyìsi, máfan nǐ ràng yíxià.",
                    exampleVi = "Xin lỗi làm phiền, nhờ bạn tránh sang một chút nhé."
                ),
                VocabItem(
                    id = "v_a1_1_6", level = TocflLevel.A1, lessonId = "a1_l1",
                    word = "名字", pinyin = "míngzi", zhuyin = "ㄇㄧㄥˊ ㄗ˙",
                    partOfSpeech = "名 / Danh từ",
                    meaningVi = "Tên",
                    noteZh = "「姓」是姓氏，「名字」是名或全名。",
                    exampleZh = "老師的名字很好聽。",
                    examplePinyin = "Lǎoshī de míngzi hěn hǎotīng.",
                    exampleVi = "Tên của thầy/cô rất hay."
                )
            ),
            grammarList = listOf(
                GrammarPoint(
                    id = "g_a1_1_1", level = TocflLevel.A1, lessonId = "a1_l1",
                    pattern = "S + 是 + N / 不是 + N",
                    titleVi = "Cấu trúc khẳng định & phủ định với 「是」 (là)",
                    explanationZh = "「是」用來連接主語和名詞，否定時在前面加「不」（注意變調為 bú）。",
                    explanationVi = "「是」 dùng để nối chủ ngữ với danh từ (tương đương 'là'). Phủ định thêm 「不」 phía trước (đọc biến điệu là bú shì). Không dùng 「是」 trước tính từ đơn thuần.",
                    tipVi = "Lỗi thường gặp: Đừng nói 「我是很高興」! Hãy nói 「我很高興」 (Tôi rất vui).",
                    examples = listOf(
                        GrammarExample("我是大學生，不是高中生。", "Wǒ shì dàxuéshēng, bú shì gāozhōngshēng.", "Tôi là sinh viên đại học, không phải học sinh cấp 3."),
                        GrammarExample("這是我的中文老師。", "Zhè shì wǒ de Zhōngwén lǎoshī.", "Đây là giáo viên tiếng Trung của tôi.")
                    )
                ),
                GrammarPoint(
                    id = "g_a1_1_2", level = TocflLevel.A1, lessonId = "a1_l1",
                    pattern = "S + 叫 + 名字",
                    titleVi = "Giới thiệu tên bằng 「叫」",
                    explanationZh = "問對方名字用「你叫什麼名字？」，回答用「我叫⋯⋯」。",
                    explanationVi = "Dùng 「叫」 để nói tên riêng hoặc họ tên đầy đủ khi giao tiếp thân mật.",
                    tipVi = "Với người lớn tuổi nên hỏi: 「請問您貴姓？」 (Xin hỏi quý danh/họ của ngài?).",
                    examples = listOf(
                        GrammarExample("我叫阮明玉，請多多指教。", "Wǒ jiào Ruǎn Míngyù, qǐng duōduō zhǐjiào.", "Tôi tên Nguyễn Minh Ngọc, mong được chỉ bảo thêm."),
                        GrammarExample("他叫陳志明，是台灣人。", "Tā jiào Chén Zhìmíng, shì Táiwān rén.", "Anh ấy tên Trần Chí Minh, là người Đài Loan.")
                    )
                )
            ),
            quizList = listOf(
                QuizQuestion(
                    id = "q_a1_1_1", level = TocflLevel.A1, lessonId = "a1_l1",
                    categoryZh = "詞彙填空", categoryVi = "Điền từ vựng",
                    promptZh = "（　），請問車站怎麼走？",
                    hintVi = "Lời mở đầu lịch sự khi muốn nhờ người Đài Loan giúp đỡ",
                    options = listOf("不好意思", "沒關係", "再見", "不客氣"),
                    correctIndex = 0,
                    explanationZh = "台灣人在開口問路前最常說「不好意思」，表示禮貌打擾。",
                    explanationVi = "「不好意思」 (xin lỗi làm phiền) là cách mở lời rất lịch sự khi hỏi đường ở Đài Loan."
                ),
                QuizQuestion(
                    id = "q_a1_1_2", level = TocflLevel.A1, lessonId = "a1_l1",
                    categoryZh = "對話理解", categoryVi = "Hiểu hội thoại",
                    passageZh = "A：你叫什麼名字？\nB：我叫阿芳，我是越南人。",
                    promptZh = "請問 B 是哪裡人？",
                    hintVi = "Hỏi B là người nước nào?",
                    options = listOf("台灣人", "越南人", "日本人", "美國人"),
                    correctIndex = 1,
                    explanationZh = "對話中 B 明確說「我是越南人」。",
                    explanationVi = "Trong hội thoại B nói rõ 「我是越南人」 (Tôi là người Việt Nam)."
                )
            )
        ),

        // ==================== A1-2 ====================
        Lesson(
            id = "a1_l2",
            level = TocflLevel.A1,
            order = 2,
            titleZh = "數字、時間與日常生活",
            titleVi = "Số đếm, Thời gian & Sinh hoạt hằng ngày",
            objectiveZh = "熟悉時間說法、星期與台灣日常動詞「去」「上班」「上課」。",
            objectiveVi = "Thành thạo cách nói giờ, thứ trong tuần và các động từ sinh hoạt như 去, 上班, 上課.",
            vocabList = listOf(
                VocabItem(
                    id = "v_a1_2_1", level = TocflLevel.A1, lessonId = "a1_l2",
                    word = "現在", pinyin = "xiànzài", zhuyin = "ㄒㄧㄢˋ ㄗㄞˋ",
                    partOfSpeech = "名 / Danh từ",
                    meaningVi = "Bây giờ / Hiện tại",
                    noteZh = "常放在句首或主語後面。",
                    exampleZh = "現在早上八點半。",
                    examplePinyin = "Xiànzài zǎoshang bā diǎn bàn.",
                    exampleVi = "Bây giờ là 8 giờ rưỡi sáng."
                ),
                VocabItem(
                    id = "v_a1_2_2", level = TocflLevel.A1, lessonId = "a1_l2",
                    word = "星期", pinyin = "xīngqī", zhuyin = "ㄒㄧㄥ ㄑㄧ",
                    partOfSpeech = "名 / Danh từ",
                    meaningVi = "Thứ / Tuần (ở Đài Loan cũng nói 禮拜)",
                    noteZh = "星期一到星期六；星期天或星期日。",
                    exampleZh = "我每個星期三晚上上中文課。",
                    examplePinyin = "Wǒ měi gè xīngqīsān wǎnshang shàng Zhōngwén kè.",
                    exampleVi = "Tôi học tiếng Trung vào mỗi tối thứ Tư."
                ),
                VocabItem(
                    id = "v_a1_2_3", level = TocflLevel.A1, lessonId = "a1_l2",
                    word = "上課", pinyin = "shàngkè", zhuyin = "ㄕㄤˋ ㄎㄜˋ",
                    partOfSpeech = "離合詞 / Động từ ly hợp",
                    meaningVi = "Vào học / Đi học",
                    noteZh = "反義詞是「下課」(tan học)。",
                    exampleZh = "我們九點開始上課。",
                    examplePinyin = "Wǒmen jiǔ diǎn kāishǐ shàngkè.",
                    exampleVi = "Chúng tôi bắt đầu vào học lúc 9 giờ."
                ),
                VocabItem(
                    id = "v_a1_2_4", level = TocflLevel.A1, lessonId = "a1_l2",
                    word = "上班", pinyin = "shàngbān", zhuyin = "ㄕㄤˋ ㄅㄢ",
                    partOfSpeech = "離合詞 / Động từ ly hợp",
                    meaningVi = "Đi làm",
                    noteZh = "反義詞是「下班」(tan làm)。",
                    exampleZh = "他每天騎機車去上班。",
                    examplePinyin = "Tā měitiān qí jīchē qù shàngbān.",
                    exampleVi = "Anh ấy đi làm bằng xe máy mỗi ngày."
                ),
                VocabItem(
                    id = "v_a1_2_5", level = TocflLevel.A1, lessonId = "a1_l2",
                    word = "機車", pinyin = "jīchē", zhuyin = "ㄐㄧ ㄔㄜ",
                    partOfSpeech = "名 / Danh từ",
                    meaningVi = "Xe máy (từ chuẩn Đài Loan)",
                    noteZh = "台灣用語是「機車」，中國大陸多說「摩托車」。",
                    exampleZh = "在台灣騎機車要戴安全帽。",
                    examplePinyin = "Zài Táiwān qí jīchē yào dài ānquánmào.",
                    exampleVi = "Đi xe máy ở Đài Loan phải đội mũ bảo hiểm."
                )
            ),
            grammarList = listOf(
                GrammarPoint(
                    id = "g_a1_2_1", level = TocflLevel.A1, lessonId = "a1_l2",
                    pattern = "S + 時間 + 在地點 + V",
                    titleVi = "Trật tự từ với Thời gian & Địa điểm",
                    explanationZh = "中文語序通常是「主語＋時間＋在＋地點＋動作」。時間與地點放在動詞前面。",
                    explanationVi = "Khác với tiếng Việt (nói địa điểm/thời gian ở cuối câu), tiếng Trung luôn đặt Thời gian và Địa điểm TRƯỚC động từ.",
                    tipVi = "Không nói 「我學中文在台灣」, phải nói 「我在台灣學中文」.",
                    examples = listOf(
                        GrammarExample("我明天八點在學校見你。", "Wǒ míngtiān bā diǎn zài xuéxiào jiàn nǐ.", "Ngày mai 8 giờ tôi gặp bạn ở trường."),
                        GrammarExample("她晚上在圖書館看書。", "Tā wǎnshang zài túshūguǎn kànshū.", "Buổi tối cô ấy đọc sách ở thư viện.")
                    )
                )
            ),
            quizList = listOf(
                QuizQuestion(
                    id = "q_a1_2_1", level = TocflLevel.A1, lessonId = "a1_l2",
                    categoryZh = "語序判斷", categoryVi = "Sắp xếp trật tự câu",
                    promptZh = "下面哪一個句子是正確的？",
                    hintVi = "Nhớ quy tắc: Chủ ngữ + Thời gian + Địa điểm + Động từ",
                    options = listOf(
                        "我喝咖啡在台北今天。",
                        "我今天在台北喝咖啡。",
                        "我在台北喝咖啡今天。",
                        "今天喝咖啡我在台北。"
                    ),
                    correctIndex = 1,
                    explanationZh = "正確語序為：主語（我）＋時間（今天）＋地點（在台北）＋動作（喝咖啡）。",
                    explanationVi = "Trật tự chuẩn: Tôi (我) + hôm nay (今天) + ở Đài Bắc (在台北) + uống cà phê (喝咖啡)."
                ),
                QuizQuestion(
                    id = "q_a1_2_2", level = TocflLevel.A1, lessonId = "a1_l2",
                    categoryZh = "台灣用語", categoryVi = "Từ vựng Đài Loan",
                    promptZh = "在台灣，「戴安全帽」通常是為了騎什麼？",
                    hintVi = "Phương tiện rất phổ biến ở cả Việt Nam và Đài Loan",
                    options = listOf("捷運", "公車", "機車", "高鐵"),
                    correctIndex = 2,
                    explanationZh = "台灣稱摩托車為「機車」，騎機車必須戴安全帽。",
                    explanationVi = "Ở Đài Loan xe máy gọi là 「機車」 và bắt buộc đội mũ bảo hiểm."
                )
            )
        ),

        // ==================== A1-3 ====================
        Lesson(
            id = "a1_l3",
            level = TocflLevel.A1,
            order = 3,
            titleZh = "台灣美食與點餐",
            titleVi = "Ẩm thực Đài Loan & Gọi món",
            objectiveZh = "能看懂飲料店甜度冰塊用語，並用「內用／外帶」順利點餐。",
            objectiveVi = "Hiểu cách chọn độ ngọt/đá quán trà sữa và gọi món ăn mang về/tại chỗ.",
            vocabList = listOf(
                VocabItem(
                    id = "v_a1_3_1", level = TocflLevel.A1, lessonId = "a1_l3",
                    word = "便當", pinyin = "biàndāng", zhuyin = "ㄅㄧㄢˋ ㄉㄤ",
                    partOfSpeech = "名 / Danh từ",
                    meaningVi = "Cơm hộp Đài Loan",
                    noteZh = "台鐵便當、雞腿便當都是台灣經典美食。",
                    exampleZh = "中午我想買一個雞腿便當。",
                    examplePinyin = "Zhōngwǔ wǒ xiǎng mǎi yí gè jītuǐ biàndāng.",
                    exampleVi = "Buổi trưa tôi muốn mua một hộp cơm đùi gà."
                ),
                VocabItem(
                    id = "v_a1_3_2", level = TocflLevel.A1, lessonId = "a1_l3",
                    word = "內用", pinyin = "nèiyòng", zhuyin = "ㄋㄟˋ ㄩㄥˋ",
                    partOfSpeech = "動 / Động từ",
                    meaningVi = "Ăn tại chỗ",
                    noteZh = "外帶（wàidài）則是指打包帶走。",
                    exampleZh = "老闆，這裡內用還是外帶？",
                    examplePinyin = "Lǎobǎn, zhèlǐ nèiyòng háishì wàidài?",
                    exampleVi = "Chủ quán ơi, ở đây ăn tại chỗ hay mang đi ạ?"
                ),
                VocabItem(
                    id = "v_a1_3_3", level = TocflLevel.A1, lessonId = "a1_l3",
                    word = "半糖", pinyin = "bàntáng", zhuyin = "ㄅㄢˋ ㄊㄤˊ",
                    partOfSpeech = "名 / Danh từ",
                    meaningVi = "50% đường (nửa đường)",
                    noteZh = "無糖 0%、微糖 30%、半糖 50%、少糖 70%。",
                    exampleZh = "我要一杯珍珠奶茶，半糖去冰。",
                    examplePinyin = "Wǒ yào yì bēi zhēnzhū nǎichá, bàntáng qùbīng.",
                    exampleVi = "Cho tôi một ly trà sữa trân châu, nửa đường không đá."
                ),
                VocabItem(
                    id = "v_a1_3_4", level = TocflLevel.A1, lessonId = "a1_l3",
                    word = "多少錢", pinyin = "duōshǎo qián", zhuyin = "ㄉㄨㄛ ㄕㄠˇ ㄑㄧㄢˊ",
                    partOfSpeech = "疑問詞 / Nghi vấn",
                    meaningVi = "Bao nhiêu tiền?",
                    noteZh = "台灣結帳常用「總共多少錢？」。",
                    exampleZh = "請問這杯牛肉麵加蛋總共多少錢？",
                    examplePinyin = "Qǐngwèn zhè wǎn niúròumiàn jiā dàn zǒnggòng duōshǎo qián?",
                    exampleVi = "Xin hỏi tô mì bò thêm trứng này tổng cộng bao nhiêu tiền?"
                ),
                VocabItem(
                    id = "v_a1_3_5", level = TocflLevel.A1, lessonId = "a1_l3",
                    word = "塑膠袋", pinyin = "sùjiāodài", zhuyin = "ㄙㄨˋ ㄐㄧㄠ ㄉㄞˋ",
                    partOfSpeech = "名 / Danh từ",
                    meaningVi = "Túi nilon",
                    noteZh = "台灣超商與飲料店通常需要另外付費買塑膠袋。",
                    exampleZh = "請問需要塑膠袋嗎？不用，謝謝！",
                    examplePinyin = "Qǐngwèn xūyào sùjiāodài ma? Búyòng, xièxie!",
                    exampleVi = "Xin hỏi bạn có cần túi nilon không? Không cần đâu, cảm ơn!"
                )
            ),
            grammarList = listOf(
                GrammarPoint(
                    id = "g_a1_3_1", level = TocflLevel.A1, lessonId = "a1_l3",
                    pattern = "A 還是 B？",
                    titleVi = "Câu hỏi lựa chọn với 「還是」 (hay là)",
                    explanationZh = "用在疑問句中，讓對方從兩個選項中選一個。陳述句則用「或者」。",
                    explanationVi = "「還是」 chỉ dùng trong câu hỏi lựa chọn. Nếu là câu trần thuật (hoặc là), hãy dùng 「或者」.",
                    tipVi = "Người Đài Loan ở quầy thu ngân luôn hỏi: 「內用還是外帶？」",
                    examples = listOf(
                        GrammarExample("你想喝熱的還是冰的？", "Nǐ xiǎng hē rè de háishì bīng de?", "Bạn muốn uống nóng hay đá?"),
                        GrammarExample("中午吃便當還是吃麵？", "Zhōngwǔ chī biàndāng háishì chī miàn?", "Trưa nay ăn cơm hộp hay ăn mì?")
                    )
                )
            ),
            quizList = listOf(
                QuizQuestion(
                    id = "q_a1_3_1", level = TocflLevel.A1, lessonId = "a1_l3",
                    categoryZh = "情境對話", categoryVi = "Tình huống thực tế",
                    passageZh = "店員：您好，請問要點什麼？\n客人：我要一杯烏龍茶，微糖少冰。",
                    promptZh = "客人希望飲料的甜度是多少？",
                    hintVi = "「微糖」 nghĩa là ít đường (~30%)",
                    options = listOf("無糖 (0%)", "微糖 (30%)", "半糖 (50%)", "全糖 (100%)"),
                    correctIndex = 1,
                    explanationZh = "台灣飲料店「微糖」通常指約三分糖（30% 甜度）。",
                    explanationVi = "「微糖」 là mức đường ít (khoảng 30%)."
                )
            )
        ),

        // ==================== A2-1 ====================
        Lesson(
            id = "a2_l1",
            level = TocflLevel.A2,
            order = 1,
            titleZh = "交通與問路",
            titleVi = "Giao thông & Hỏi đường",
            objectiveZh = "能搭乘台灣捷運、高鐵與公車，並看懂轉乘與方向指示。",
            objectiveVi = "Có thể đi tàu điện MRT, tàu cao tốc HSR và xe buýt Đài Loan.",
            vocabList = listOf(
                VocabItem(
                    id = "v_a2_1_1", level = TocflLevel.A2, lessonId = "a2_l1",
                    word = "捷運", pinyin = "jiéyùn", zhuyin = "ㄐㄧㄝˊ ㄩㄣˋ",
                    partOfSpeech = "名 / Danh từ",
                    meaningVi = "Tàu điện ngầm / MRT (từ chuẩn Đài Loan)",
                    noteZh = "台灣稱為「捷運」（MRT），不是「地鐵」。",
                    exampleZh = "搭捷運去台北車站只要十五分鐘。",
                    examplePinyin = "Dā jiéyùn qù Táiběi Chēzhàn zhǐ yào shíwǔ fēnzhōng.",
                    exampleVi = "Đi MRT tới ga Đài Bắc chỉ mất 15 phút."
                ),
                VocabItem(
                    id = "v_a2_1_2", level = TocflLevel.A2, lessonId = "a2_l1",
                    word = "悠遊卡", pinyin = "Yōuyóukǎ", zhuyin = "ㄧㄡ ㄧㄡˊ ㄎㄚˇ",
                    partOfSpeech = "名 / Danh từ",
                    meaningVi = "Thẻ giao thông EasyCard",
                    noteZh = "除了搭捷運、公車，也能在超商結帳付款。",
                    exampleZh = "我的悠遊卡快沒錢了，要先加值。",
                    examplePinyin = "Wǒ de Yōuyóukǎ kuài méi qián le, yào xiān jiāzhí.",
                    exampleVi = "Thẻ EasyCard của tôi sắp hết tiền rồi, phải nạp trước."
                ),
                VocabItem(
                    id = "v_a2_1_3", level = TocflLevel.A2, lessonId = "a2_l1",
                    word = "轉車", pinyin = "zhuǎnchē", zhuyin = "ㄓㄨㄢˇ ㄔㄜ",
                    partOfSpeech = "離合詞 / Động từ",
                    meaningVi = "Chuyển tuyến / Đổi xe",
                    noteZh = "捷運換線時也可以說「轉乘」。",
                    exampleZh = "你要在忠孝復興站轉車。",
                    examplePinyin = "Nǐ yào zài Zhōngxiào Fùxīng zhàn zhuǎnchē.",
                    exampleVi = "Bạn phải chuyển tuyến tại ga Zhongxiao Fuxing."
                ),
                VocabItem(
                    id = "v_a2_1_4", level = TocflLevel.A2, lessonId = "a2_l1",
                    word = "直走", pinyin = "zhízǒu", zhuyin = "ㄓˊ ㄗㄡˇ",
                    partOfSpeech = "動 / Động từ",
                    meaningVi = "Đi thẳng",
                    noteZh = "常用搭配：右轉（yòuzhuǎn）左轉（zuǒzhuǎn）。",
                    exampleZh = "從二號出口出來，一直直走就到了。",
                    examplePinyin = "Cóng èr hào chūkǒu chūlái, yìzhí zhízǒu jiù dào le.",
                    exampleVi = "Ra khỏi cửa số 2 rồi đi thẳng là tới."
                ),
                VocabItem(
                    id = "v_a2_1_5", level = TocflLevel.A2, lessonId = "a2_l1",
                    word = "紅綠燈", pinyin = "hónglǜdēng", zhuyin = "ㄏㄨㄥˊ ㄌㄩˋ ㄉㄥ",
                    partOfSpeech = "名 / Danh từ",
                    meaningVi = "Đèn giao thông (đèn đỏ đèn xanh)",
                    noteZh = "問路時常用來當作明顯地標。",
                    exampleZh = "過了前面的紅綠燈再左轉。",
                    examplePinyin = "Guòle qiánmiàn de hónglǜdēng zài zuǒzhuǎn.",
                    exampleVi = "Qua đèn giao thông phía trước rồi rẽ trái."
                )
            ),
            grammarList = listOf(
                GrammarPoint(
                    id = "g_a2_1_1", level = TocflLevel.A2, lessonId = "a2_l1",
                    pattern = "先 A，再 B",
                    titleVi = "Diễn tả trình tự hành động: trước... sau đó...",
                    explanationZh = "表示兩個動作的先後順序，通常用於還未發生的計畫或指引路線。",
                    explanationVi = "Dùng khi hướng dẫn đường đi hoặc nói kế hoạch tương lai theo thứ tự trước sau.",
                    tipVi = "Nếu kể chuyện ĐÃ xảy ra trong quá khứ thì dùng 「先 A，然後 B」.",
                    examples = listOf(
                        GrammarExample("你先搭捷運到公館站，再走五分鐘。", "Nǐ xiān dā jiéyùn dào Gōngguǎn zhàn, zài zǒu wǔ fēnzhōng.", "Bạn đi MRT tới ga Gongguan trước, rồi đi bộ 5 phút."),
                        GrammarExample("我先去超商領錢，再去夜市買吃的。", "Wǒ xiān qù chāoshāng lǐngqián, zài qù yèshì mǎi chī de.", "Tôi ra cửa hàng tiện lợi rút tiền trước, rồi đi chợ đêm mua đồ ăn.")
                    )
                )
            ),
            quizList = listOf(
                QuizQuestion(
                    id = "q_a2_1_1", level = TocflLevel.A2, lessonId = "a2_l1",
                    categoryZh = "詞彙選擇", categoryVi = "Chọn từ vựng",
                    promptZh = "在台北搭捷運時，如果卡片餘額不夠，我們要去機器前面（　）。",
                    hintVi = "Hành động nạp thêm tiền vào thẻ EasyCard",
                    options = listOf("加值", "退貨", "寄信", "請假"),
                    correctIndex = 0,
                    explanationZh = "台灣用語把儲值稱為「加值」。",
                    explanationVi = "「加值」 là nạp tiền vào thẻ giao thông (悠遊卡)."
                ),
                QuizQuestion(
                    id = "q_a2_1_2", level = TocflLevel.A2, lessonId = "a2_l1",
                    categoryZh = "閱讀理解", categoryVi = "Đọc hiểu ngắn",
                    passageZh = "從學校門口出去以後，先過馬路，看到便利商店就右轉，郵局就在你的左邊。",
                    promptZh = "郵局在哪裡？",
                    hintVi = "Đọc kỹ vị trí sau khi rẽ phải ở cửa hàng tiện lợi",
                    options = listOf("在學校裡面", "在便利商店旁邊", "過馬路後左轉", "在馬路對面左邊直走"),
                    correctIndex = 1,
                    explanationZh = "看到便利商店右轉後就在左邊，說明郵局鄰近便利商店。",
                    explanationVi = "Sau khi thấy cửa hàng tiện lợi thì rẽ phải là bưu điện nằm bên trái."
                )
            )
        ),

        // ==================== A2-2 ====================
        Lesson(
            id = "a2_l2",
            level = TocflLevel.A2,
            order = 2,
            titleZh = "購物與超商服務",
            titleVi = "Mua sắm & Cửa hàng tiện lợi",
            objectiveZh = "了解台灣便利商店的發票、載具、刷卡與折扣表達方式。",
            objectiveVi = "Hiểu cách dùng hóa đơn trúng thưởng, quét mã, quẹt thẻ và giảm giá ở Đài Loan.",
            vocabList = listOf(
                VocabItem(
                    id = "v_a2_2_1", level = TocflLevel.A2, lessonId = "a2_l2",
                    word = "發票", pinyin = "fāpiào", zhuyin = "ㄈㄚ ㄆㄧㄠˋ",
                    partOfSpeech = "名 / Danh từ",
                    meaningVi = "Hóa đơn (có thể dò số trúng thưởng!)",
                    noteZh = "台灣的統一發票每兩個月開獎一次。",
                    exampleZh = "店員問我要不要把發票存載具。",
                    examplePinyin = "Diànyuán wèn wǒ yào bú yào bǎ fāpiào cún zàijù.",
                    exampleVi = "Nhân viên hỏi tôi có muốn lưu hóa đơn vào mã điện tử không."
                ),
                VocabItem(
                    id = "v_a2_2_2", level = TocflLevel.A2, lessonId = "a2_l2",
                    word = "打折", pinyin = "dǎzhé", zhuyin = "ㄉㄚˇ ㄓㄜˊ",
                    partOfSpeech = "離合詞 / Động từ",
                    meaningVi = "Giảm giá (chú ý cách tính của Đài Loan!)",
                    noteZh = "「打八折」是付 80%（即越南說的 giảm 20%）。",
                    exampleZh = "這件外套今天打七折，非常划算。",
                    examplePinyin = "Zhè jiàn wàitào jīntiān dǎ qī zhé, fēicháng huásuàn.",
                    exampleVi = "Chiếc áo khoác này hôm nay giảm 30% (chỉ trả 70%), rất hời."
                ),
                VocabItem(
                    id = "v_a2_2_3", level = TocflLevel.A2, lessonId = "a2_l2",
                    word = "刷卡", pinyin = "shuākǎ", zhuyin = "ㄕㄨㄚ ㄎㄚˇ",
                    partOfSpeech = "離合詞 / Động từ",
                    meaningVi = "Quẹt thẻ / Thanh toán thẻ",
                    noteZh = "也可以說「付現」（trả tiền mặt）。",
                    exampleZh = "不好意思，請問這裡可以刷卡嗎？",
                    examplePinyin = "Bù hǎoyìsi, qǐngwèn zhèlǐ kěyǐ shuākǎ ma?",
                    exampleVi = "Xin lỗi, ở đây có thanh toán bằng thẻ được không ạ?"
                ),
                VocabItem(
                    id = "v_a2_2_4", level = TocflLevel.A2, lessonId = "a2_l2",
                    word = "試穿", pinyin = "shìchuān", zhuyin = "ㄕˋ ㄔㄨㄢ",
                    partOfSpeech = "動 / Động từ",
                    meaningVi = "Mặc thử (quần áo, giày dép)",
                    noteZh = "更衣室（gēngyīshì）是試衣間。",
                    exampleZh = "這雙球鞋我可以試穿看看嗎？",
                    examplePinyin = "Zhè shuāng qiúxié wǒ kěyǐ shìchuān kànkan ma?",
                    exampleVi = "Đôi giày thể thao này tôi có thể đi thử xem sao không?"
                ),
                VocabItem(
                    id = "v_a2_2_5", level = TocflLevel.A2, lessonId = "a2_l2",
                    word = "買一送一", pinyin = "mǎi yī sòng yī", zhuyin = "ㄇㄞˇ ㄧ ㄙㄨㄥˋ ㄧ",
                    partOfSpeech = "慣用語 / Cụm từ",
                    meaningVi = "Mua 1 tặng 1",
                    noteZh = "超商咖啡常有週末買一送一活動。",
                    exampleZh = "這家店的咖啡今天買一送一。",
                    examplePinyin = "Zhè jiā diàn de kāfēi jīntiān mǎi yī sòng yī.",
                    exampleVi = "Cà phê ở quán này hôm nay mua 1 tặng 1."
                )
            ),
            grammarList = listOf(
                GrammarPoint(
                    id = "g_a2_2_1", level = TocflLevel.A2, lessonId = "a2_l2",
                    pattern = "比 + B + (Adj) + 一點／得多",
                    titleVi = "So sánh hơn với 「比」",
                    explanationZh = "「A 比 B ＋ 形容詞」表示 A 的程度超過 B。注意形容詞前面不能加「很」或「非常」。",
                    explanationVi = "Dùng để so sánh hơn giữa hai đồ vật/giá cả. CẤM dùng 「很」 hoặc 「非常」 ngay trước tính từ!",
                    tipVi = "Sai: 「這件比那件很貴」. Đúng: 「這件比那件貴多了」 (đắt hơn nhiều).",
                    examples = listOf(
                        GrammarExample("這家夜市的水果比超市便宜一點。", "Zhè jiā yèshì de shuǐguǒ bǐ chāoshì piányi yìdiǎn.", "Trái cây ở chợ đêm này rẻ hơn siêu thị một chút."),
                        GrammarExample("藍色的包包比紅色的好看。", "Lánsè de bāobāo bǐ hóngsè de hǎokàn.", "Chiếc túi màu xanh đẹp hơn màu đỏ.")
                    )
                )
            ),
            quizList = listOf(
                QuizQuestion(
                    id = "q_a2_2_1", level = TocflLevel.A2, lessonId = "a2_l2",
                    categoryZh = "文化與數學", categoryVi = "Đọc hiểu thực tế Đài Loan",
                    promptZh = "一件原價 1,000 元的衣服「打八折」，請問要付多少錢？",
                    hintVi = "Chú ý: 打八折 nghĩa là trả 80% giá gốc (giảm 20%)",
                    options = listOf("200 元", "800 元", "850 元", "920 元"),
                    correctIndex = 1,
                    explanationZh = "台灣「打八折」等於原價 × 0.8，所以 1,000 × 0.8 = 800 元。",
                    explanationVi = "「打八折」 = 80% giá gốc, tức 1,000 × 0.8 = 800 Đài tệ."
                )
            )
        ),

        // ==================== A2-3 ====================
        Lesson(
            id = "a2_l3",
            level = TocflLevel.A2,
            order = 3,
            titleZh = "看醫生與健康",
            titleVi = "Khám bệnh & Sức khỏe",
            objectiveZh = "能描述感冒症狀，並使用台灣健保卡掛號看診。",
            objectiveVi = "Mô tả được triệu chứng cảm cúm và đăng ký khám bệnh bằng thẻ bảo hiểm y tế Đài Loan.",
            vocabList = listOf(
                VocabItem(
                    id = "v_a2_3_1", level = TocflLevel.A2, lessonId = "a2_l3",
                    word = "健保卡", pinyin = "jiànbǎokǎ", zhuyin = "ㄐㄧㄢˋ ㄅㄠˇ ㄎㄚˇ",
                    partOfSpeech = "名 / Danh từ",
                    meaningVi = "Thẻ bảo hiểm y tế quốc dân (NHI Đài Loan)",
                    noteZh = "在台灣留學或工作都會拿到健保卡，看診很便宜。",
                    exampleZh = "去診所看病記得要帶健保卡。",
                    examplePinyin = "Qù zhěnsuǒ kànbìng jìde yào dài jiànbǎokǎ.",
                    exampleVi = "Đi phòng khám bệnh nhớ mang theo thẻ bảo hiểm y tế."
                ),
                VocabItem(
                    id = "v_a2_3_2", level = TocflLevel.A2, lessonId = "a2_l3",
                    word = "掛號", pinyin = "guàhào", zhuyin = "ㄍㄨㄚˋ ㄏㄠˋ",
                    partOfSpeech = "離合詞 / Động từ",
                    meaningVi = "Đăng ký số khám bệnh",
                    noteZh = "許多台灣診所支援線上掛號。",
                    exampleZh = "小姐，我要掛號，我今天發燒了。",
                    examplePinyin = "Xiǎojiě, wǒ yào guàhào, wǒ jīntiān fāshāo le.",
                    exampleVi = "Chị ơi, tôi muốn đăng ký khám, hôm nay tôi bị sốt rồi."
                ),
                VocabItem(
                    id = "v_a2_3_3", level = TocflLevel.A2, lessonId = "a2_l3",
                    word = "發燒", pinyin = "fāshāo", zhuyin = "ㄈㄚ ㄕㄠ",
                    partOfSpeech = "離合詞 / Động từ",
                    meaningVi = "Bị sốt",
                    noteZh = "常見症狀：咳嗽（ho）、流鼻水（sổ mũi）、喉嚨痛（đau họng）。",
                    exampleZh = "他昨天晚上開始發燒，還一直咳嗽。",
                    examplePinyin = "Tā zuótiān wǎnshang kāishǐ fāshāo, hái yìzhí késòu.",
                    exampleVi = "Tối qua anh ấy bắt đầu sốt, lại còn ho liên tục."
                ),
                VocabItem(
                    id = "v_a2_3_4", level = TocflLevel.A2, lessonId = "a2_l3",
                    word = "過敏", pinyin = "guòmǐn", zhuyin = "ㄍㄨㄛˋ ㄇㄧㄣˇ",
                    partOfSpeech = "動 / Động từ",
                    meaningVi = "Dị ứng",
                    noteZh = "領藥或看診時醫生常問「對藥物有沒有過敏？」。",
                    exampleZh = "我對海鮮過敏，不能吃蝦子。",
                    examplePinyin = "Wǒ duì hǎixiān guòmǐn, bù néng chī xiāzi.",
                    exampleVi = "Tôi bị dị ứng hải sản, không ăn được tôm."
                ),
                VocabItem(
                    id = "v_a2_3_5", level = TocflLevel.A2, lessonId = "a2_l3",
                    word = "飯後吃", pinyin = "fànhòu chī", zhuyin = "ㄈㄢˋ ㄏㄡˋ ㄔ",
                    partOfSpeech = "片語 / Cụm từ",
                    meaningVi = "Uống thuốc sau khi ăn",
                    noteZh = "中文說「吃藥」，不是「喝藥」喔！",
                    exampleZh = "這包藥一天三次，飯後吃。",
                    examplePinyin = "Zhè bāo yào yìtiān sāncì, fànhòu chī.",
                    exampleVi = "Gói thuốc này ngày uống 3 lần, sau bữa ăn."
                )
            ),
            grammarList = listOf(
                GrammarPoint(
                    id = "g_a2_3_1", level = TocflLevel.A2, lessonId = "a2_l3",
                    pattern = "對 + N + 過敏 / 有興趣",
                    titleVi = "Cấu trúc giới từ 「對」",
                    explanationZh = "「對」後面放對象，再接形容詞或動詞，表示針對某事物的反應或態度。",
                    explanationVi = "「對」 đứng trước đối tượng, biểu thị thái độ hoặc phản ứng (vd: dị ứng với..., có hứng thú với...).",
                    tipVi = "Người Việt hay quên từ 「對」. Nhớ nói 「我對台灣文化有興趣」.",
                    examples = listOf(
                        GrammarExample("請問你對什麼食物過敏嗎？", "Qǐngwèn nǐ duì shénme shíwù guòmǐn ma?", "Xin hỏi bạn có bị dị ứng với món ăn nào không?"),
                        GrammarExample("多喝溫開水對身體很好。", "Duō hē wēn kāishuǐ duì shēntǐ hěn hǎo.", "Uống nhiều nước ấm rất tốt cho sức khỏe.")
                    )
                )
            ),
            quizList = listOf(
                QuizQuestion(
                    id = "q_a2_3_1", level = TocflLevel.A2, lessonId = "a2_l3",
                    categoryZh = "文法填空", categoryVi = "Điền ngữ pháp",
                    promptZh = "醫生提醒我，這些感冒藥要記得每天三餐飯後（　）。",
                    hintVi = "Động từ đi kèm với 「藥」 trong tiếng Trung",
                    options = listOf("喝", "吃", "看", "做"),
                    correctIndex = 1,
                    explanationZh = "在中文裡，服藥固定使用動詞「吃藥」，不是越南語直譯的「喝藥」。",
                    explanationVi = "Trong tiếng Trung luôn nói 「吃藥」 (không nói 喝藥 dù tiếng Việt dịch là 'uống thuốc')."
                )
            )
        )
    )
}
