package com.example.data.curriculum

import com.example.data.model.GrammarExample
import com.example.data.model.GrammarPoint
import com.example.data.model.Lesson
import com.example.data.model.QuizQuestion
import com.example.data.model.TocflLevel
import com.example.data.model.VocabItem

object BandBCurriculum {

    val lessons: List<Lesson> = listOf(
        // ==================== B1-1 ====================
        Lesson(
            id = "b1_l1",
            level = TocflLevel.B1,
            order = 1,
            titleZh = "租屋與社區生活",
            titleVi = "Thuê nhà & Đời sống khu phố",
            objectiveZh = "熟悉租屋簽約用語（押金、管理費）及台灣垃圾分類文化。",
            objectiveVi = "Thành thạo thuật ngữ thuê nhà (tiền cọc, phí quản lý) và văn hóa phân loại rác tại Đài Loan.",
            vocabList = listOf(
                VocabItem(
                    id = "v_b1_1_1", level = TocflLevel.B1, lessonId = "b1_l1",
                    word = "房東", pinyin = "fángdōng", zhuyin = "ㄈㄤˊ ㄉㄨㄥ",
                    partOfSpeech = "名 / Danh từ",
                    meaningVi = "Chủ nhà cho thuê",
                    noteZh = "相對詞為「房客」(người thuê nhà)。",
                    exampleZh = "房東說下個月會來修冷氣。",
                    examplePinyin = "Fángdōng shuō xià gè yuè huì lái xiū lěngqì.",
                    exampleVi = "Chủ nhà nói tháng sau sẽ tới sửa máy lạnh."
                ),
                VocabItem(
                    id = "v_b1_1_2", level = TocflLevel.B1, lessonId = "b1_l1",
                    word = "押金", pinyin = "yājīn", zhuyin = "ㄧㄚ ㄐㄧㄣ",
                    partOfSpeech = "名 / Danh từ",
                    meaningVi = "Tiền đặt cọc thuê nhà",
                    noteZh = "台灣租屋常見規則是「押二付一」(cọc 2 tháng trả trước 1 tháng)。",
                    exampleZh = "簽約時需要先付兩個月的押金。",
                    examplePinyin = "Qiānyuē shí xūyào xiān fù liǎng gè yuè de yājīn.",
                    exampleVi = "Khi ký hợp đồng cần đặt cọc trước 2 tháng tiền nhà."
                ),
                VocabItem(
                    id = "v_b1_1_3", level = TocflLevel.B1, lessonId = "b1_l1",
                    word = "管理費", pinyin = "guǎnlǐfèi", zhuyin = "ㄍㄨㄢˇ ㄌㄧˇ ㄈㄟˋ",
                    partOfSpeech = "名 / Danh từ",
                    meaningVi = "Phí quản lý chung cư/tòa nhà",
                    noteZh = "大樓通常包含收包裹與代收垃圾服務。",
                    exampleZh = "這個房租已經包含水費和管理費了。",
                    examplePinyin = "Zhège fángzū yǐjīng bāohán shuǐfèi hé guǎnlǐfèi le.",
                    exampleVi = "Tiền thuê này đã bao gồm tiền nước và phí quản lý rồi."
                ),
                VocabItem(
                    id = "v_b1_1_4", level = TocflLevel.B1, lessonId = "b1_l1",
                    word = "垃圾車", pinyin = "lèsèchē", zhuyin = "ㄌㄜˋ ㄙㄜˋ ㄔㄜ",
                    partOfSpeech = "名 / Danh từ",
                    meaningVi = "Xe rác (lưu ý cách đọc Đài Loan: lèsè!)",
                    noteZh = "台灣讀音為「ㄌㄜˋ ㄙㄜˋ (lèsè)」，中國大陸讀作 lājī。",
                    exampleZh = "晚上七點聽到音樂，就要下樓等垃圾車。",
                    examplePinyin = "Wǎnshang qī diǎn tīngdào yīnyuè, jiù yào xiàlóu děng lèsèchē.",
                    exampleVi = "7 giờ tối nghe thấy nhạc là phải xuống lầu chờ xe rác."
                ),
                VocabItem(
                    id = "v_b1_1_5", level = TocflLevel.B1, lessonId = "b1_l1",
                    word = "資源回收", pinyin = "zīyuán huíshōu", zhuyin = "ㄗ ㄩㄢˊ ㄏㄨㄟˊ ㄕㄡ",
                    partOfSpeech = "名 / Danh từ",
                    meaningVi = "Tái chế / Phân loại rác tái chế",
                    noteZh = "寶特瓶、紙箱與鋁罐需另外分類回收。",
                    exampleZh = "丟垃圾前要把紙箱拿去做資源回收。",
                    examplePinyin = "Diū lèsè qián yào bǎ zhǐxiāng ná qù zuò zīyuán huíshōu.",
                    exampleVi = "Trước khi vứt rác phải mang thùng giấy đi tái chế riêng."
                )
            ),
            grammarList = listOf(
                GrammarPoint(
                    id = "g_b1_1_1", level = TocflLevel.B1, lessonId = "b1_l1",
                    pattern = "把 + 受詞 + 動詞 + 結果／處置",
                    titleVi = "Câu chữ 「把」 (tác động / xử lý đối tượng)",
                    explanationZh = "「把」將明確的受詞移到動詞前面，強調動作對該事物造成的改變、位置移動或結果。",
                    explanationVi = "Đưa tân ngữ xác định lên trước động từ để nhấn mạnh sự tác động hoặc thay đổi vị trí của vật đó.",
                    tipVi = "Động từ trong câu chữ 「把」 KHÔNG được đứng một mình — phải kèm bổ ngữ (到, 好, 掉, 進去...).",
                    examples = listOf(
                        GrammarExample("請把合約仔細看一遍再簽名。", "Qǐng bǎ héyuē zǐxì kàn yí biàn zài qiānmíng.", "Xin hãy đọc kỹ hợp đồng một lượt rồi mới ký tên."),
                        GrammarExample("我已經把冷氣關掉了。", "Wǒ yǐjīng bǎ lěngqì guāndiào le.", "Tôi đã tắt máy lạnh rồi.")
                    )
                )
            ),
            quizList = listOf(
                QuizQuestion(
                    id = "q_b1_1_1", level = TocflLevel.B1, lessonId = "b1_l1",
                    categoryZh = "閱讀理解", categoryVi = "Đọc hiểu thông báo",
                    passageZh = "房東通知：本棟公寓週三與週日不收垃圾，資源回收請務必清洗乾淨後再交給回收人員。",
                    promptZh = "根據公告，哪一天可以丟垃圾？",
                    hintVi = "Đọc kỹ hai ngày KHÔNG thu gom rác",
                    options = listOf("星期三", "星期日", "星期五", "每天都可以"),
                    correctIndex = 2,
                    explanationZh = "公告說週三與週日不收垃圾，因此選項中只有星期五可以。",
                    explanationVi = "Thông báo nói Thứ Tư và Chủ Nhật không thu rác, nên chỉ Thứ Sáu được vứt."
                ),
                QuizQuestion(
                    id = "q_b1_1_2", level = TocflLevel.B1, lessonId = "b1_l1",
                    categoryZh = "文法選擇", categoryVi = "Chọn cấu trúc ngữ pháp",
                    promptZh = "請你出門前，記得（　）陽台的衣服收進來。",
                    hintVi = "Dùng câu chữ xử lý đối tượng 「衣服」",
                    options = listOf("被", "把", "比", "跟"),
                    correctIndex = 1,
                    explanationZh = "強調對「衣服」做「收進來」的處置動作，應使用「把」。",
                    explanationVi = "Dùng 「把」 để diễn tả việc tác động lên 「衣服」 (lấy quần áo vào nhà)."
                )
            )
        ),

        // ==================== B1-2 ====================
        Lesson(
            id = "b1_l2",
            level = TocflLevel.B1,
            order = 2,
            titleZh = "校園與打工經驗",
            titleVi = "Học đường & Kinh nghiệm làm thêm",
            objectiveZh = "學習台灣學生打工、申請居留證與課程作業常用表達。",
            objectiveVi = "Học cách nói về làm thêm sinh viên, thẻ cư trú (ARC) và bài tập tại trường.",
            vocabList = listOf(
                VocabItem(
                    id = "v_b1_2_1", level = TocflLevel.B1, lessonId = "b1_l2",
                    word = "居留證", pinyin = "jūliúzhèng", zhuyin = "ㄐㄩ ㄌㄧㄡˊ ㄓㄥˋ",
                    partOfSpeech = "名 / Danh từ",
                    meaningVi = "Thẻ cư trú Đài Loan (ARC)",
                    noteZh = "外籍學生與工作人士在台灣的重要身分證件。",
                    exampleZh = "記得在居留證到期前一個月去移民署延期。",
                    examplePinyin = "Jìde zài jūliúzhèng dàoqī qián yí gè yuè qù yímínshǔ yánqī.",
                    exampleVi = "Nhớ đến Sở Di trú gia hạn trước khi thẻ cư trú hết hạn 1 tháng."
                ),
                VocabItem(
                    id = "v_b1_2_2", level = TocflLevel.B1, lessonId = "b1_l2",
                    word = "打工", pinyin = "dǎgōng", zhuyin = "ㄉㄚˇ ㄍㄨㄥ",
                    partOfSpeech = "離合詞 / Động từ",
                    meaningVi = "Làm thêm bán thời gian",
                    noteZh = "外籍學生需先申請「工作證」才能合法打工。",
                    exampleZh = "我每個禮拜六在咖啡廳打工五個小時。",
                    examplePinyin = "Wǒ měi gè lǐbàiliù zài kāfēitīng dǎgōng wǔ gè xiǎoshí.",
                    exampleVi = "Mỗi thứ Bảy tôi làm thêm ở quán cà phê 5 tiếng."
                ),
                VocabItem(
                    id = "v_b1_2_3", level = TocflLevel.B1, lessonId = "b1_l2",
                    word = "報告", pinyin = "bàogào", zhuyin = "ㄅㄠˋ ㄍㄠˋ",
                    partOfSpeech = "名・動 / Danh từ & Động từ",
                    meaningVi = "Bài thuyết trình / Báo cáo",
                    noteZh = "台灣大學生常說「做報告」「交報告」「上台報告」。",
                    exampleZh = "我們這組下禮拜二要上台做期末報告。",
                    examplePinyin = "Wǒmen zhè zǔ xià lǐbài'èr yào shàngtái zuò qīmò bàogào.",
                    exampleVi = "Nhóm chúng tôi thứ Ba tuần sau phải lên thuyết trình cuối kỳ."
                ),
                VocabItem(
                    id = "v_b1_2_4", level = TocflLevel.B1, lessonId = "b1_l2",
                    word = "經驗", pinyin = "jīngyàn", zhuyin = "ㄐㄧㄥ ㄧㄢˋ",
                    partOfSpeech = "名 / Danh từ",
                    meaningVi = "Kinh nghiệm",
                    noteZh = "常用搭配：工作經驗、累積經驗。",
                    exampleZh = "這份工作讓我學到很多寶貴的經驗。",
                    examplePinyin = "Zhè fèn gōngzuò ràng wǒ xuédào hěn duō bǎoguì de jīngyàn.",
                    exampleVi = "Công việc này giúp tôi học được rất nhiều kinh nghiệm quý báu."
                )
            ),
            grammarList = listOf(
                GrammarPoint(
                    id = "g_b1_2_1", level = TocflLevel.B1, lessonId = "b1_l2",
                    pattern = "雖然 A，但是 B",
                    titleVi = "Cặp liên từ nhượng bộ 「雖然⋯⋯但是⋯⋯」",
                    explanationZh = "表達轉折關係。中文裡「雖然」和「但是」可以同時出現。",
                    explanationVi = "Tương đương 'tuy... nhưng...'. Lưu ý khác với tiếng Anh (không dùng both although/but), tiếng Trung có thể dùng cả hai.",
                    tipVi = "Trong văn nói Đài Loan cũng hay thay 「但是」 bằng 「不過」 hoặc 「可是」.",
                    examples = listOf(
                        GrammarExample("雖然打工很累，但是我認識了很多台灣朋友。", "Suīrán dǎgōng hěn lèi, dànshì wǒ rènshì le hěn duō Táiwān péngyou.", "Tuy làm thêm rất mệt nhưng tôi đã quen được nhiều bạn Đài Loan."),
                        GrammarExample("雖然考試有點難，可是我還是及格了。", "Suīrán kǎoshì yǒudiǎn nán, kěshì wǒ háishì jígé le.", "Tuy bài thi hơi khó nhưng tôi vẫn đỗ.")
                    )
                )
            ),
            quizList = listOf(
                QuizQuestion(
                    id = "q_b1_2_1", level = TocflLevel.B1, lessonId = "b1_l2",
                    categoryZh = "詞彙填空", categoryVi = "Điền từ vựng",
                    promptZh = "外籍學生在台灣想合法去餐廳打工，除了居留證之外，還需要申請（　）。",
                    hintVi = "Giấy phép để được làm việc hợp pháp",
                    options = listOf("學生證", "工作證", "信用卡", "會員卡"),
                    correctIndex = 1,
                    explanationZh = "在台灣留學的外籍生必須持有有效「工作證」才能合法打工。",
                    explanationVi = "Du học sinh tại Đài Loan phải có 「工作證」 (giấy phép lao động) mới được làm thêm hợp pháp."
                )
            )
        ),

        // ==================== B1-3 ====================
        Lesson(
            id = "b1_l3",
            level = TocflLevel.B1,
            order = 3,
            titleZh = "旅遊規劃與天氣",
            titleVi = "Lên kế hoạch du lịch & Thời tiết",
            objectiveZh = "能討論台灣環島行程、颱風假資訊與天氣變化。",
            objectiveVi = "Thảo luận về lịch trình du lịch Đài Loan, thông tin nghỉ bão và thời tiết.",
            vocabList = listOf(
                VocabItem(
                    id = "v_b1_3_1", level = TocflLevel.B1, lessonId = "b1_l3",
                    word = "颱風", pinyin = "táifēng", zhuyin = "ㄊㄞˊ ㄈㄥ",
                    partOfSpeech = "名 / Danh từ",
                    meaningVi = "Cơn bão",
                    noteZh = "台灣夏秋季常有颱風，政府會發布「停班停課」。",
                    exampleZh = "新聞說明天可能會有颱風，出門要小心。",
                    examplePinyin = "Xīnwén shuō míngtiān kěnéng huì yǒu táifēng, chūmén yào xiǎoxīn.",
                    exampleVi = "Tin tức nói ngày mai có thể có bão, ra ngoài phải cẩn thận."
                ),
                VocabItem(
                    id = "v_b1_3_2", level = TocflLevel.B1, lessonId = "b1_l3",
                    word = "住宿", pinyin = "zhùsù", zhuyin = "ㄓㄨˋ ㄙㄨˋ",
                    partOfSpeech = "名・動 / Danh từ & Động từ",
                    meaningVi = "Lưu trú / Chỗ ở khi du lịch",
                    noteZh = "台灣旅遊很流行住民宿（mínsù）。",
                    exampleZh = "連假期間台南的住宿很難訂。",
                    examplePinyin = "Liánjià qījiān Táinán de zhùsù hěn nán dìng.",
                    exampleVi = "Dịp nghỉ lễ dài ngày, chỗ ở tại Đài Nam rất khó đặt."
                ),
                VocabItem(
                    id = "v_b1_3_3", level = TocflLevel.B1, lessonId = "b1_l3",
                    word = "行程", pinyin = "xíngchéng", zhuyin = "ㄒㄧㄥˊ ㄔㄥˊ",
                    partOfSpeech = "名 / Danh từ",
                    meaningVi = "Lịch trình / Hành trình",
                    noteZh = "常用搭配：安排行程、取消行程。",
                    exampleZh = "因為下雨，我們臨時取消了爬山的行程。",
                    examplePinyin = "Yīnwèi xiàyǔ, wǒmen línshí qǔxiāo le páshān de xíngchéng.",
                    exampleVi = "Vì trời mưa, chúng tôi tạm hủy lịch trình leo núi."
                ),
                VocabItem(
                    id = "v_b1_3_4", level = TocflLevel.B1, lessonId = "b1_l3",
                    word = "潮濕", pinyin = "cháoshī", zhuyin = "ㄔㄠˊ ㄕ",
                    partOfSpeech = "形 / Tính từ",
                    meaningVi = "Ẩm ướt (rất đặc trưng mùa đông miền Bắc Đài Loan)",
                    noteZh = "台北冬天常常又冷又潮濕，需要開除濕機。",
                    exampleZh = "最近一直下雨，房間裡感覺很潮濕。",
                    examplePinyin = "Zuìjìn yìzhí xiàyǔ, fángjiān lǐ gǎnjué hěn cháoshī.",
                    exampleVi = "Dạo này mưa suốt, trong phòng cảm giác rất ẩm ướt."
                )
            ),
            grammarList = listOf(
                GrammarPoint(
                    id = "g_b1_3_1", level = TocflLevel.B1, lessonId = "b1_l3",
                    pattern = "一 + V1，就 + V2",
                    titleVi = "Ngay khi... thì liền...",
                    explanationZh = "表示兩個動作幾乎同時發生，V2 緊接著 V1 出現。",
                    explanationVi = "Nhấn mạnh hành động thứ hai xảy ra ngay lập tức sau hành động thứ nhất.",
                    tipVi = "Có thể dùng cho cả thói quen hằng ngày lẫn một sự việc vừa xảy ra.",
                    examples = listOf(
                        GrammarExample("我一到高雄，就去吃了有名的牛肉麵。", "Wǒ yí dào Gāoxióng, jiù qù chī le yǒumíng de niúròumiàn.", "Vừa tới Cao Hùng là tôi đi ăn ngay món mì bò nổi tiếng."),
                        GrammarExample("天氣一冷，大家就喜歡去吃火鍋。", "Tiānqì yì lěng, dàjiā jiù xǐhuan qù chī huǒguō.", "Thời tiết hễ trở lạnh là mọi người lại thích đi ăn lẩu.")
                    )
                )
            ),
            quizList = listOf(
                QuizQuestion(
                    id = "q_b1_3_1", level = TocflLevel.B1, lessonId = "b1_l3",
                    categoryZh = "文法選擇", categoryVi = "Chọn ngữ pháp",
                    promptZh = "他（　）回到宿舍，（　）馬上打開除濕機。",
                    hintVi = "Diễn tả hành động xảy ra ngay lập tức sau hành động trước",
                    options = listOf("雖然⋯⋯但是", "一⋯⋯就", "不但⋯⋯而且", "因為⋯⋯所以"),
                    correctIndex = 1,
                    explanationZh = "「一⋯⋯就」表達兩個動作緊密銜接。",
                    explanationVi = "「一⋯⋯就」 nghĩa là 'vừa mới... liền...'."
                )
            )
        ),

        // ==================== B2-1 ====================
        Lesson(
            id = "b2_l1",
            level = TocflLevel.B2,
            order = 1,
            titleZh = "職場溝通與面試",
            titleVi = "Giao tiếp công sở & Phỏng vấn",
            objectiveZh = "掌握履歷、面試應對、跨文化溝通及職場禮儀用語。",
            objectiveVi = "Làm chủ từ vựng CV, phỏng vấn, giao tiếp đa văn hóa và ứng xử công sở.",
            vocabList = listOf(
                VocabItem(
                    id = "v_b2_1_1", level = TocflLevel.B2, lessonId = "b2_l1",
                    word = "履歷", pinyin = "lǚlì", zhuyin = "ㄌㄩˇ ㄌㄧˋ",
                    partOfSpeech = "名 / Danh từ",
                    meaningVi = "Hồ sơ xin việc / CV (Sơ yếu lý lịch)",
                    noteZh = "台灣求職常用「104 人力銀行」投遞履歷。",
                    exampleZh = "面試前我請學長幫我修改履歷。",
                    examplePinyin = "Miànshì qián wǒ qǐng xuézhǎng bāng wǒ xiūgǎi lǚlì.",
                    exampleVi = "Trước buổi phỏng vấn tôi nhờ đàn anh sửa giúp CV."
                ),
                VocabItem(
                    id = "v_b2_1_2", level = TocflLevel.B2, lessonId = "b2_l1",
                    word = "責任感", pinyin = "zérèngǎn", zhuyin = "ㄗㄜˊ ㄖㄣˋ ㄍㄢˇ",
                    partOfSpeech = "名 / Danh từ",
                    meaningVi = "Tinh thần trách nhiệm",
                    noteZh = "面試描述個人優點時的高頻詞彙。",
                    exampleZh = "主管非常欣賞他積極主動與有責任感的態度。",
                    examplePinyin = "Zhǔguǎn fēicháng xīnshǎng tā jījí zhǔdòng yǔ yǒu zérèngǎn de tàidù.",
                    exampleVi = "Quản lý rất đánh giá cao thái độ chủ động và có trách nhiệm của anh ấy."
                ),
                VocabItem(
                    id = "v_b2_1_3", level = TocflLevel.B2, lessonId = "b2_l1",
                    word = "效率", pinyin = "xiàolǜ", zhuyin = "ㄒㄧㄠˋ ㄌㄩˋ",
                    partOfSpeech = "名 / Danh từ",
                    meaningVi = "Hiệu suất / Năng suất làm việc",
                    noteZh = "常用搭配：提高效率、工作有效率。",
                    exampleZh = "導入新的軟體之後，團隊的溝通效率提高了不少。",
                    examplePinyin = "Dǎorù xīn de ruǎntǐ zhīhòu, tuánduì de gōutōng xiàolǜ tígāo le bùshǎo.",
                    exampleVi = "Sau khi áp dụng phần mềm mới, hiệu suất giao tiếp của nhóm tăng lên đáng kể."
                ),
                VocabItem(
                    id = "v_b2_1_4", level = TocflLevel.B2, lessonId = "b2_l1",
                    word = "薪資", pinyin = "xīnzī", zhuyin = "ㄒㄧㄣ ㄗ",
                    partOfSpeech = "名 / Danh từ",
                    meaningVi = "Mức lương / Thu nhập",
                    noteZh = "比「薪水」更正式，常見於徵才公告與合約。",
                    exampleZh = "這家公司提供完善的福利與具競爭力的薪資。",
                    examplePinyin = "Zhè jiā gōngsī tígōng wánshàn de fúlì yǔ jù jìngzhēnglì de xīnzī.",
                    exampleVi = "Công ty này cung cấp chế độ phúc lợi hoàn thiện và mức lương cạnh tranh."
                )
            ),
            grammarList = listOf(
                GrammarPoint(
                    id = "g_b2_1_1", level = TocflLevel.B2, lessonId = "b2_l1",
                    pattern = "不但⋯⋯，而且⋯⋯ / 甚至⋯⋯",
                    titleVi = "Cấu trúc tăng tiến 「不但⋯⋯而且⋯⋯」",
                    explanationZh = "用於表達一層比一層更進階的事實或優點，主語相同時放在「不但」前；不同則分別放後面。",
                    explanationVi = "Diễn tả mức độ tăng tiến (không những... mà còn...). Nếu hai vế chung chủ ngữ, đặt chủ ngữ trước 「不但」.",
                    tipVi = "Lỗi phổ biến: 「不但我會說中文，而且他也會」 (khác chủ ngữ thì chủ ngữ đứng SAU 不但!).",
                    examples = listOf(
                        GrammarExample("她不但精通中越雙語，而且熟悉台灣商業文化。", "Tā búdàn jīngtōng Zhōng-Yuè shuāngyǔ, érqiě shúxī Táiwān shāngyè wénhuà.", "Cô ấy không những tinh thông song ngữ Trung-Việt mà còn am hiểu văn hóa thương mại Đài Loan."),
                        GrammarExample("這個工具不但省時，甚至能減少人為錯誤。", "Zhège gōngjù búdàn shěngshí, shènzhì néng jiǎnshǎo rénwéi cuòwù.", "Công cụ này không chỉ tiết kiệm thời gian mà thậm chí còn giảm sai sót do con người.")
                    )
                )
            ),
            quizList = listOf(
                QuizQuestion(
                    id = "q_b2_1_1", level = TocflLevel.B2, lessonId = "b2_l1",
                    categoryZh = "閱讀測驗", categoryVi = "Đọc hiểu công sở",
                    passageZh = "本公司正招募熟悉東南亞市場的專案人員，具備越語溝通能力與相關工作經驗者優先錄取，待遇面議。",
                    promptZh = "請問下列哪一項最符合「待遇面議」的意思？",
                    hintVi = "Cụm từ phổ biến trong tin tuyển dụng Đài Loan",
                    options = listOf("不提供薪水", "薪資在面試時討論", "固定領基本工資", "需要自己先付押金"),
                    correctIndex = 1,
                    explanationZh = "「待遇面議」是指薪資福利會在面試過程中依照能力與經驗進一步協商。",
                    explanationVi = "「待遇面議」 nghĩa là lương thưởng thỏa thuận trực tiếp khi phỏng vấn."
                )
            )
        ),

        // ==================== B2-2 ====================
        Lesson(
            id = "b2_l2",
            level = TocflLevel.B2,
            order = 2,
            titleZh = "環保與科技生活",
            titleVi = "Bảo vệ môi trường & Công nghệ",
            objectiveZh = "討論減塑、永續發展及數位工具如何改變日常生活。",
            objectiveVi = "Thảo luận về giảm nhựa, phát triển bền vững và công nghệ số trong đời sống.",
            vocabList = listOf(
                VocabItem(
                    id = "v_b2_2_1", level = TocflLevel.B2, lessonId = "b2_l2",
                    word = "永續", pinyin = "yǒngxù", zhuyin = "ㄩㄥˇ ㄒㄩˋ",
                    partOfSpeech = "形 / Tính từ",
                    meaningVi = "Bền vững (từ chuẩn Đài Loan, e.g. 永續發展)",
                    noteZh = "中國大陸多說「可持續」，台灣固定說「永續」。",
                    exampleZh = "越來越多企業重視環境保護與永續發展。",
                    examplePinyin = "Yuèláiyuè duō qǐyè zhòngshì huánjìng bǎohù yǔ yǒngxù fāzhǎn.",
                    exampleVi = "Ngày càng nhiều doanh nghiệp coi trọng bảo vệ môi trường và phát triển bền vững."
                ),
                VocabItem(
                    id = "v_b2_2_2", level = TocflLevel.B2, lessonId = "b2_l2",
                    word = "環保杯", pinyin = "huánbǎobēi", zhuyin = "ㄏㄨㄢˊ ㄅㄠˇ ㄅㄟ",
                    partOfSpeech = "名 / Danh từ",
                    meaningVi = "Ly giữ nhiệt / Cốc cá nhân bảo vệ môi trường",
                    noteZh = "在台灣自備環保杯買飲料通常可折抵 5 元！",
                    exampleZh = "自備環保杯買飲料不但省錢，還能減少垃圾。",
                    examplePinyin = "Zìbèi huánbǎobēi mǎi yǐnliào búdàn shěngqián, hái néng jiǎnshǎo lèsè.",
                    exampleVi = "Tự mang cốc cá nhân mua đồ uống vừa tiết kiệm tiền vừa giảm rác thải."
                ),
                VocabItem(
                    id = "v_b2_2_3", level = TocflLevel.B2, lessonId = "b2_l2",
                    word = "軟體", pinyin = "ruǎntǐ", zhuyin = "ㄖㄨㄢˇ ㄊㄧˇ",
                    partOfSpeech = "名 / Danh từ",
                    meaningVi = "Phần mềm (từ chuẩn Đài Loan)",
                    noteZh = "硬體（phần cứng）、軟體（phần mềm）、網路（mạng internet）。",
                    exampleZh = "這款翻譯軟體支援正體中文和越南語。",
                    examplePinyin = "Zhè kuǎn fānyì ruǎntǐ zhīyuán zhèngtǐ Zhōngwén hé Yuènányǔ.",
                    exampleVi = "Phần mềm dịch thuật này hỗ trợ tiếng Trung phồn thể và tiếng Việt."
                ),
                VocabItem(
                    id = "v_b2_2_4", level = TocflLevel.B2, lessonId = "b2_l2",
                    word = "便利性", pinyin = "biànlìxìng", zhuyin = "ㄅㄧㄢˋ ㄌㄧˋ ㄒㄧㄥˋ",
                    partOfSpeech = "名 / Danh từ",
                    meaningVi = "Tính tiện lợi",
                    noteZh = "用於較正式的論述或分析優缺點。",
                    exampleZh = "行動支付大幅提升了我們日常購物的便利性。",
                    examplePinyin = "Xíngdòng zhīfù dàfú tíshēng le wǒmen rìcháng gòuwù de biànlìxìng.",
                    exampleVi = "Thanh toán di động nâng cao đáng kể tính tiện lợi khi mua sắm hằng ngày."
                )
            ),
            grammarList = listOf(
                GrammarPoint(
                    id = "g_b2_2_1", level = TocflLevel.B2, lessonId = "b2_l2",
                    pattern = "隨著 + N / 變化，S + 逐漸／越來越⋯⋯",
                    titleVi = "Cùng với sự thay đổi... (隨著)",
                    explanationZh = "表示某現象伴隨另一個條件的變化而同步發展，多用於正式口語與寫作。",
                    explanationVi = "Diễn tả một xu hướng phát triển song song với một điều kiện/thời gian thay đổi.",
                    tipVi = "Thường mở đầu đoạn văn nghị luận hoặc bài thi viết/nói B2 trở lên.",
                    examples = listOf(
                        GrammarExample("隨著環保意識抬頭，許多店家不再提供一次性餐具。", "Suízhe huánbǎo yìshí táitóu, xǔduō diànjiā bú zài tígōng yícìxìng cānjù.", "Cùng với ý thức bảo vệ môi trường tăng cao, nhiều quán không còn phát dụng cụ ăn một lần."),
                        GrammarExample("隨著科技進步，遠距工作已成為常見模式。", "Suízhe kējì jìnbù, yuǎnjù gōngzuò yǐ chéngwéi chángjiàn móshì.", "Cùng với tiến bộ công nghệ, làm việc từ xa đã trở thành mô hình phổ biến.")
                    )
                )
            ),
            quizList = listOf(
                QuizQuestion(
                    id = "q_b2_2_1", level = TocflLevel.B2, lessonId = "b2_l2",
                    categoryZh = "詞彙辨析", categoryVi = "Phân biệt từ vựng Đài Loan",
                    promptZh = "在台灣，我們把 computer software 和 internet 分別稱作什麼？",
                    hintVi = "Chú ý từ vựng chuẩn dùng tại Đài Loan",
                    options = listOf("軟件／網絡", "軟體／網路", "程式／連線", "工具／網際"),
                    correctIndex = 1,
                    explanationZh = "台灣標準用語為「軟體」、「硬體」與「網路」。",
                    explanationVi = "Từ chuẩn của Đài Loan là 「軟體」 (phần mềm) và 「網路」 (mạng)."
                )
            )
        ),

        // ==================== B2-3 ====================
        Lesson(
            id = "b2_l3",
            level = TocflLevel.B2,
            order = 3,
            titleZh = "台灣文化與節慶",
            titleVi = "Văn hóa Đài Loan & Lễ hội",
            objectiveZh = "比較台越文化相似之處（農曆新年、中秋節、端午節）與台灣夜市文化。",
            objectiveVi = "So sánh nét tương đồng văn hóa Việt–Đài (Tết Nguyên đán, Trung thu, Đoan ngọ) và văn hóa chợ đêm.",
            vocabList = listOf(
                VocabItem(
                    id = "v_b2_3_1", level = TocflLevel.B2, lessonId = "b2_l3",
                    word = "習俗", pinyin = "xísú", zhuyin = "ㄒㄧˊ ㄙㄨˊ",
                    partOfSpeech = "名 / Danh từ",
                    meaningVi = "Phong tục tập quán",
                    noteZh = "傳統習俗（phong tục truyền thống）。",
                    exampleZh = "台灣和越南有許多相似的傳統過年習俗。",
                    examplePinyin = "Táiwān hé Yuènán yǒu xǔduō xiāngsì de chuántǒng guònián xísú.",
                    exampleVi = "Đài Loan và Việt Nam có rất nhiều phong tục đón Tết truyền thống tương đồng."
                ),
                VocabItem(
                    id = "v_b2_3_2", level = TocflLevel.B2, lessonId = "b2_l3",
                    word = "團圓", pinyin = "tuányuán", zhuyin = "ㄊㄨㄢˊ ㄩㄢˊ",
                    partOfSpeech = "動・形 / Động từ & Tính từ",
                    meaningVi = "Đoàn viên / Sum họp gia đình",
                    noteZh = "除夕夜吃團圓飯（bữa cơm tất niên sum họp）。",
                    exampleZh = "中秋節對兩地的人來說，都是象徵團圓的重要節日。",
                    examplePinyin = "Zhōngqiūjié duì liǎngdì de rén lái shuō, dōu shì xiàngzhēng tuányuán de zhòngyào jiérì.",
                    exampleVi = "Tết Trung thu với người dân hai nơi đều là ngày lễ quan trọng tượng trưng cho sự đoàn viên."
                ),
                VocabItem(
                    id = "v_b2_3_3", level = TocflLevel.B2, lessonId = "b2_l3",
                    word = "人情味", pinyin = "rénqíngwèi", zhuyin = "ㄖㄣˊ ㄑㄧㄥˊ ㄨㄟˋ",
                    partOfSpeech = "名 / Danh từ",
                    meaningVi = "Tình người ấm áp (đặc trưng khi nhắc đến Đài Loan)",
                    noteZh = "形容人與人之間溫暖、樂於助人的氛圍。",
                    exampleZh = "很多越南朋友都覺得台灣人非常有人情味。",
                    examplePinyin = "Hěn duō Yuènán péngyou dōu juéde Táiwān rén fēicháng yǒu rénqíngwèi.",
                    exampleVi = "Rất nhiều bạn Việt Nam đều cảm thấy người Đài Loan rất giàu tình người."
                ),
                VocabItem(
                    id = "v_b2_3_4", level = TocflLevel.B2, lessonId = "b2_l3",
                    word = "象徵", pinyin = "xiàngzhēng", zhuyin = "ㄒㄧㄤˋ ㄓㄥ",
                    partOfSpeech = "動・名 / Động từ & Danh từ",
                    meaningVi = "Tượng trưng cho / Biểu tượng",
                    noteZh = "常見於介紹文化意涵與節慶的文章。",
                    exampleZh = "放天燈象徵祈求平安與實現心願。",
                    examplePinyin = "Fàng tiāndēng xiàngzhēng qíqiú píng'ān yǔ shíxiàn xīnyuàn.",
                    exampleVi = "Thả đèn trời tượng trưng cho việc cầu bình an và thực hiện điều ước."
                )
            ),
            grammarList = listOf(
                GrammarPoint(
                    id = "g_b2_3_1", level = TocflLevel.B2, lessonId = "b2_l3",
                    pattern = "對⋯⋯來說",
                    titleVi = "Đối với... mà nói",
                    explanationZh = "用以指出某一觀點、價值判斷的立場或適用對象。",
                    explanationVi = "Nêu góc nhìn hoặc đối tượng áp dụng của một nhận định (rất hữu ích khi so sánh văn hóa).",
                    tipVi = "Đừng nhầm với 「跟⋯⋯說」 (nói chuyện với ai đó).",
                    examples = listOf(
                        GrammarExample("對留學生來說，節慶時最容易想家。", "Duì liúxuéshēng lái shuō, jiéqìng shí zuì róngyì xiǎngjiā.", "Đối với du học sinh mà nói, dịp lễ Tết dễ nhớ nhà nhất."),
                        GrammarExample("對我而言，烤肉已經成為台灣中秋節的特色。", "Duì wǒ éryán, kǎoròu yǐjīng chéngwéi Táiwān Zhōngqiūjié de tèsè.", "Đối với tôi, nướng thịt đã trở thành nét đặc trưng của Trung thu Đài Loan.")
                    )
                )
            ),
            quizList = listOf(
                QuizQuestion(
                    id = "q_b2_3_1", level = TocflLevel.B2, lessonId = "b2_l3",
                    categoryZh = "詞彙填空", categoryVi = "Điền từ vựng",
                    promptZh = "在台灣迷路時，路邊的阿伯熱情地帶我走到捷運站，讓我深深感受到當地的（　）。",
                    hintVi = "Từ diễn tả sự ấm áp, hiếu khách của con người Đài Loan",
                    options = listOf("人情味", "管理費", "責任感", "便利性"),
                    correctIndex = 0,
                    explanationZh = "「人情味」專指人與人之間溫暖友善、願意互相幫忙的情感。",
                    explanationVi = "「人情味」 miêu tả tình người ấm áp, thân thiện."
                )
            )
        )
    )
}
