package com.example.data.curriculum

import com.example.data.model.GrammarExample
import com.example.data.model.GrammarPoint
import com.example.data.model.Lesson
import com.example.data.model.QuizQuestion
import com.example.data.model.TocflLevel
import com.example.data.model.VocabItem

object C1ExtraCurriculum {

    val lessons: List<Lesson> = listOf(
        // C1-3
        Lesson(
            id = "c1_l3",
            level = TocflLevel.C1,
            order = 3,
            titleZh = "總體經濟與供應鏈重組",
            titleVi = "Kinh tế vĩ mô & Tái cơ cấu chuỗi cung ứng",
            objectiveZh = "掌握產業轉型、外資投資、匯率波動等財經報導常用書面語。",
            objectiveVi = "Đọc hiểu tin tức kinh tế về chuyển dịch chuỗi cung ứng, đầu tư FDI và tỷ giá.",
            vocabList = listOf(
                VocabItem("v_c1_3_1", TocflLevel.C1, "c1_l3", "供應鏈", "gōngyìngliàn", "ㄍㄨㄥ ㄧㄥˋ ㄌㄧㄢˋ", "名 / N", "Chuỗi cung ứng", "全球半導體供應鏈。", "企業紛紛分散生產據點以提升供應鏈韌性。", "Qǐyè fēnfēn fēnsàn shēngchǎn jùdiǎn yǐ tíshēng gōngyìngliàn rènxìng.", "Các doanh nghiệp phân tán cơ sở sản xuất để tăng sức bền chuỗi cung ứng."),
                VocabItem("v_c1_3_2", TocflLevel.C1, "c1_l3", "韌性", "rènxìng", "ㄖㄣˋ ㄒㄧㄥˋ", "名 / N", "Sức chống chịu / Tính bền bỉ (Resilience)", "經濟韌性、社會韌性。", "面對外部衝擊，當地中小企業展現極高韌性。", "Miànduì wàibù chōngjí, dāngdì zhōngxiǎo qǐyè zhǎnxiàn jígāo rènxìng.", "Trước cú sốc bên ngoài, SME sở tại thể hiện sức chống chịu rất cao."),
                VocabItem("v_c1_3_3", TocflLevel.C1, "c1_l3", "布局", "bùjú", "ㄅㄨˋ ㄐㄩˊ", "動・名 / V, N", "Bố trí chiến lược / Mở rộng thị trường", "全球布局（東南亞布局）。", "許多台灣大廠已將越南列為重要海外布局。", "Xǔduō Táiwān dàchǎng yǐ jiāng Yuènán lièwéi zhòngyào hǎiwài bùjú.", "Nhiều tập đoàn lớn Đài Loan xếp Việt Nam là điểm chiến lược quan trọng."),
                VocabItem("v_c1_3_4", TocflLevel.C1, "c1_l3", "波動", "bōdòng", "ㄅㄛ ㄉㄨㄥˋ", "動・名 / V, N", "Biến động (tỷ giá, thị trường)", "匯率劇烈波動。", "出口業者必須妥善因應匯率波動帶來的風險。", "Chūkǒu yèzhě bìxū tuǒshàn yīnyìng huìlǜ bōdòng dàilái de fēngxiǎn.", "Doanh nghiệp xuất khẩu cần ứng phó rủi ro từ biến động tỷ giá."),
                VocabItem("v_c1_3_5", TocflLevel.C1, "c1_l3", "因應", "yīnyìng", "ㄧㄣ ㄧㄥˋ", "動 / V", "Ứng phó / Thích ứng theo (chuẩn Đài Loan)", "中國大陸寫「應對」，台灣新聞固定用「因應」。", "我們需提出配套方案以因應國際情勢變化。", "Wǒmen xū tíchū pèitào fāng'àn yǐ yīnyìng guójì qíngshì biànhuà.", "Cần đưa ra giải pháp đồng bộ để ứng phó biến động quốc tế."),
                VocabItem("v_c1_3_6", TocflLevel.C1, "c1_l3", "樞紐", "shūniǔ", "ㄕㄨ ㄋㄧㄡˇ", "名 / N", "Trung tâm đầu mối / Hub", "交通樞紐、科技樞紐。", "該城市憑藉地理優勢成為區域物流樞紐。", "Gāi chéngshì píngjiè dìlǐ yōushì chéngwéi qūyù wùliú shūniǔ.", "Thành phố này nhờ vị trí địa lý trở thành đầu mối logistics khu vực.")
            ),
            grammarList = listOf(
                GrammarPoint(
                    id = "g_c1_3_1", level = TocflLevel.C1, lessonId = "c1_l3",
                    pattern = "憑藉 + N / 優勢，⋯⋯",
                    titleVi = "Dựa vào / Nhờ vào thế mạnh (憑藉)",
                    explanationZh = "書面語介詞，等同較口語的「靠著」，用以突顯達成某成就的核心條件。",
                    explanationVi = "Giới từ văn viết cao cấp, thay thế 「靠著」 trong báo cáo kinh tế/học thuật.",
                    tipVi = "Ví dụ: 「憑藉多年累積的研發實力」.",
                    examples = listOf(
                        GrammarExample("該團隊憑藉卓越的技術，成功打入歐美市場。", "Gāi tuánduì píngjiè zhuóyuè de jìshù, chénggōng dǎrù Ōu-Měi shìchǎng.", "Nhóm này nhờ kỹ thuật xuất sắc đã thâm nhập thành công thị trường Âu–Mỹ."),
                        GrammarExample("台灣憑藉精密製造能力，在國際產業鏈佔有要角。", "Táiwān píngjiè jīngmì zhìzào nénglì, zài guójì chǎnyèliàn zhànyǒu yàojué.", "Đài Loan nhờ năng lực chế tạo chính xác giữ vai trò chủ chốt.")
                    )
                )
            ),
            quizList = listOf(
                QuizQuestion("q_c1_3_1", TocflLevel.C1, "c1_l3", "台灣書面語", "Từ vựng báo chí Đài Loan", null,
                    "面對全球通膨與匯率變動，財經專家呼籲出口商提早制定風險控管策略以妥善（　）。",
                    "Động từ chuẩn báo chí Đài Loan nghĩa là 'ứng phó'",
                    listOf("因應", "應酬", "延誤", "推託"), 0,
                    "台灣新聞與公文標準用語為「因應」（因應措施、因應挑戰）。",
                    "Báo chí Đài Loan luôn dùng 「因應」 (ứng phó)."
                ),
                QuizQuestion("q_c1_3_2", TocflLevel.C1, "c1_l3", "詞彙選擇", "Chọn từ vựng chính xác", null,
                    "儘管疫情造成工廠一度停擺，但該企業仍展現強大（　），迅速恢復產能。",
                    "Khả năng phục hồi và chịu đựng cú sốc",
                    listOf("樞紐", "波動", "韌性", "共識"), 2,
                    "「韌性」指遭受衝擊後仍能撐住並快速恢復的能力。",
                    "「韌性」 nghĩa là sức chống chịu/phục hồi (resilience)."
                )
            )
        ),

        // C1-4
        Lesson(
            id = "c1_l4",
            level = TocflLevel.C1,
            order = 4,
            titleZh = "環境政策與淨零碳排",
            titleVi = "Chính sách môi trường & Phát thải ròng bằng 0",
            objectiveZh = "閱讀氣候變遷、再生能源、碳權交易等高階環保議題文章。",
            objectiveVi = "Đọc hiểu bài luận về biến đổi khí hậu, năng lượng tái tạo và tín chỉ carbon.",
            vocabList = listOf(
                VocabItem("v_c1_4_1", TocflLevel.C1, "c1_l4", "淨零", "jìnglíng", "ㄐㄧㄥˋ ㄌㄧㄥˊ", "名・形 / N, Adj", "Phát thải ròng bằng 0 (Net Zero)", "2050 淨零排放。", "各國正積極訂定路線圖，力拚達成淨零轉型。", "Gèguó zhèng jījí dìngdìng lùxiàntú, lìpīn dáchéng jìnglíng zhuǎnxíng.", "Các nước đang tích cực vạch lộ trình để đạt chuyển đổi Net Zero."),
                VocabItem("v_c1_4_2", TocflLevel.C1, "c1_l4", "再生能源", "zàishēng néngyuán", "ㄗㄞˋ ㄕㄥ ㄋㄥˊ ㄩㄢˊ", "名 / N", "Năng lượng tái tạo", "風力發電、太陽能。", "台灣近年大力投資離岸風電等再生能源。", "Táiwān jìnnián dàlì tóuzī lí'àn fēngdiàn děng zàishēng néngyuán.", "Những năm gần đây Đài Loan đầu tư mạnh vào điện gió ngoài khơi."),
                VocabItem("v_c1_4_3", TocflLevel.C1, "c1_l4", "耗能", "hàonéng", "ㄏㄠˋ ㄋㄥˊ", "動・形 / V, Adj", "Tiêu hao năng lượng", "高耗能產業。", "資料中心屬於高度耗能設施，亟需提升能效。", "Zīliào zhōngxīn shǔyú gāodù hàonéng shèshī, jíxū tíshēng néngxiào.", "Trung tâm dữ liệu tiêu thụ nhiều năng lượng, rất cần nâng hiệu suất."),
                VocabItem("v_c1_4_4", TocflLevel.C1, "c1_l4", "亟需", "jíxū", "ㄐㄧˊ ㄒㄩ", "動 / V", "Cực kỳ cấp bách cần", "書面高頻詞（注意讀音 jí）。", "偏鄉地區亟需穩定且乾淨的能源供應。", "Piānxiāng dìqū jíxū wěndìng qiě gānjìng de néngyuán gōngyìng.", "Vùng sâu vùng xa đang cấp bách cần nguồn năng lượng sạch, ổn định."),
                VocabItem("v_c1_4_5", TocflLevel.C1, "c1_l4", "落實", "luòshí", "ㄌㄨㄛˋ ㄕˊ", "動 / V", "Thực thi / Đưa vào thực tiễn", "落實減碳措施。", "再好的減碳法規若無法落實，也僅是空談。", "Zài hǎo de jiǎntàn fǎguī ruò wúfǎ luòshí, yě jǐn shì kōngtán.", "Quy định giảm carbon tốt đến đâu mà không thực thi cũng chỉ là nói suông."),
                VocabItem("v_c1_4_6", TocflLevel.C1, "c1_l4", "衝擊", "chōngjí", "ㄔㄨㄥ ㄐㄧˊ", "名・動 / N, V", "Tác động mạnh / Cú sốc", "環境衝擊評估（環評）。", "極端氣候已對農業收成造成不可逆的衝擊。", "Jíduān qìhòu yǐ duì nóngyè shōuchéng zàochéng bùkěnì de chōngjí.", "Thời tiết cực đoan đã gây tác động không thể đảo ngược lên nông nghiệp.")
            ),
            grammarList = listOf(
                GrammarPoint(
                    id = "g_c1_4_1", level = TocflLevel.C1, lessonId = "c1_l4",
                    pattern = "倘若 / 若⋯⋯，勢必⋯⋯",
                    titleVi = "Nếu như... chắc chắn sẽ dẫn đến... (書面條件)",
                    explanationZh = "「倘若」比「如果」莊重，「勢必」表示依目前趨勢必然發生某種結果（多用於警訊）。",
                    explanationVi = "Dùng khi phân tích hệ quả tất yếu trong bài luận môi trường, kinh tế, chính sách.",
                    tipVi = "Ví dụ: 「倘若缺乏監管，勢必引發嚴重污染。」",
                    examples = listOf(
                        GrammarExample("倘若各國不攜手合作，氣候危機勢必加劇。", "Tǎngruò gèguó bù xiéshǒu hézuò, qìhòu wēijī shìbì jiājù.", "Nếu các nước không chung tay, khủng hoảng khí hậu chắc chắn nghiêm trọng hơn."),
                        GrammarExample("能源轉型若延宕，產業競爭力勢必受挫。", "Néngyuán zhuǎnxíng ruò yándàng, chǎnyè jìngzhēnglì shìbì shòucuò.", "Nếu chuyển đổi năng lượng chậm trễ, sức cạnh tranh ngành chắc chắn suy giảm.")
                    )
                ),
                GrammarPoint(
                    id = "g_c1_4_2", level = TocflLevel.C1, lessonId = "c1_l4",
                    pattern = "況且⋯⋯ / 更何況⋯⋯",
                    titleVi = "Huống chi / Hơn nữa là... (遞進論證)",
                    explanationZh = "在已經提出一項理由後，再補充更有分量的論據加強說服力。",
                    explanationVi = "Dùng trong lập luận phản biện C1 để đưa ra lý do bổ sung thuyết phục hơn.",
                    tipVi = "Ví dụ: 「此案成本過高，況且尚未完成環評。」",
                    examples = listOf(
                        GrammarExample("再生能源成本已大幅下降，況且能兼顧長期環境利益。", "Zàishēng néngyuán chéngběn yǐ dàfú xiàjiàng, kuàngqiě néng jiāngù chángqī huánjìng lìyì.", "Chi phí năng lượng tái tạo đã giảm mạnh, huống chi còn bảo vệ môi trường lâu dài."),
                        GrammarExample("短期救濟非長久之計，更何況財政負擔日益沉重。", "Duǎnqī jiùjì fēi chángjiǔ zhī jì, gèng hékuàng cáizhèng fùdān rìyì chénzhòng.", "Cứu trợ ngắn hạn không bền, huống hồ gánh nặng tài chính ngày càng lớn.")
                    )
                )
            ),
            quizList = listOf(
                QuizQuestion("q_c1_4_1", TocflLevel.C1, "c1_l4", "閱讀推論", "Đọc hiểu suy luận",
                    "許多企業高喊淨零口號，但若缺乏透明的碳盤查機制與第三方驗證，極易淪為「漂綠」行銷。",
                    "根據作者觀點，企業要避免「漂綠」疑慮，關鍵為何？", "Chú ý hai yếu tố sau 「若缺乏」",
                    listOf("減少所有廣告預算", "建立透明盤查機制與獨立第三方驗證", "完全不提及環保議題", "只使用傳統煤炭發電"), 1,
                    "作者點出缺乏「透明的碳盤查機制與第三方驗證」易造成漂綠。",
                    "Cần cơ chế kiểm kê carbon minh bạch và xác minh bởi bên thứ ba."
                ),
                QuizQuestion("q_c1_4_2", TocflLevel.C1, "c1_l4", "詞彙填空", "Chọn từ văn viết", null,
                    "環保政策制定後，必須結合地方政府與民眾的力量才能真正（　）。",
                    "Biến kế hoạch thành hành động thực tế",
                    listOf("波動", "落實", "衝擊", "權衡"), 1,
                    "將規定付諸實行稱為「落實」。",
                    "「落實」 nghĩa là thực thi vào thực tế."
                )
            )
        ),

        // C1-5
        Lesson(
            id = "c1_l5",
            level = TocflLevel.C1,
            order = 5,
            titleZh = "法律常識與勞務合約",
            titleVi = "Kiến thức pháp lý & Hợp đồng",
            objectiveZh = "理解條款、違約、訴訟、仲裁與保障權益的正式法律詞彙。",
            objectiveVi = "Đọc hiểu điều khoản hợp đồng, vi phạm hợp đồng, hòa giải và thuật ngữ pháp lý.",
            vocabList = listOf(
                VocabItem("v_c1_5_1", TocflLevel.C1, "c1_l5", "違約", "wéiyuē", "ㄨㄟˊ ㄩㄝ", "離合詞 / V", "Vi phạm hợp đồng", "違約金（tiền phạt vi phạm）。", "若乙方提前終止合約，須依條款支付違約金。", "Ruò yǐfāng tíqián zhōngzhǐ héyuē, xū yī tiáokuǎn zhīfù wéiyuē jīn.", "Nếu bên B chấm dứt hợp đồng sớm, phải trả phí phạt vi phạm."),
                VocabItem("v_c1_5_2", TocflLevel.C1, "c1_l5", "條款", "tiáokuǎn", "ㄊㄧㄠˊ ㄎㄨㄢˇ", "名 / N", "Điều khoản", "保密條款、免責條款。", "簽署前請逐字審閱合約中的保密條款。", "Qiānshǔ qián qǐng zhúzì shěnyuè héyuē zhōng de bǎomì tiáokuǎn.", "Trước khi ký xin rà soát từng chữ điều khoản bảo mật."),
                VocabItem("v_c1_5_3", TocflLevel.C1, "c1_l5", "調解", "tiáojiě", "ㄊㄧㄠˊ ㄐㄧㄝˇ", "動・名 / V, N", "Hòa giải", "勞資調解。", "遇有糾紛時，可先透過區公所調解委員會處理。", "Yù yǒu jiūfēn shí, kě xiān tòuguò qūgōngsuǒ tiáojiě wěiyuánhuì chǔlǐ.", "Khi có tranh chấp, có thể qua ủy ban hòa giải quận xử lý trước."),
                VocabItem("v_c1_5_4", TocflLevel.C1, "c1_l5", "訴訟", "sùsòng", "ㄙㄨˋ ㄙㄨㄥˋ", "名・動 / N, V", "Tố tụng / Kiện tụng", "民事訴訟、法律訴訟。", "法律訴訟往往耗時費力，雙方多半傾向和解。", "Fǎlǜ sùsòng wǎngwǎng hàoshí fèilì, shuāngfāng duōbàn qīngxiàng héjiě.", "Kiện tụng thường tốn thời gian công sức, hai bên thường ưu tiên hòa giải."),
                VocabItem("v_c1_5_5", TocflLevel.C1, "c1_l5", "賦予", "fùyǔ", "ㄈㄨˋ ㄩˇ", "動 / V", "Trao cho (quyền hạn, nghĩa vụ)", "法律賦予公民的權利。", "憲法賦予每位國民言論自由與受教權。", "Xiànfǎ fùyǔ měi wèi guómín yánlùn zìyóu yǔ shòujiàoquán.", "Hiến pháp trao cho mọi công dân quyền tự do ngôn luận và học tập."),
                VocabItem("v_c1_5_6", TocflLevel.C1, "c1_l5", "效力", "xiàolì", "ㄒㄧㄠˋ ㄌㄧˋ", "名 / N", "Hiệu lực pháp lý", "具法律效力。", "未經雙方簽名蓋章之草案不具法律效力。", "Wèi jīng shuāngfāng qiānmíng gàizhāng zhī cǎo'àn bù jù fǎlǜ xiàolì.", "Bản thảo chưa ký tên đóng dấu không có hiệu lực pháp lý.")
            ),
            grammarList = listOf(
                GrammarPoint(
                    id = "g_c1_5_1", level = TocflLevel.C1, lessonId = "c1_l5",
                    pattern = "凡是⋯⋯，皆／均須⋯⋯",
                    titleVi = "Mọi trường hợp... đều phải... (法規條文句型)",
                    explanationZh = "「凡是⋯⋯皆／均」為公文與法規高頻句型，表達無例外的全稱規範。",
                    explanationVi = "Tương đương 'tất cả những ai / mọi trường hợp... đều phải...'. Dùng nhiều trong quy chế và đề đọc C1.",
                    tipVi = "「均」 và 「皆」 là dạng văn viết của 「都」.",
                    examples = listOf(
                        GrammarExample("凡是未依規定繳交保證金者，均視同放棄資格。", "Fánshì wèi yī guīdìng jiǎojiāo bǎozhèngjīn zhě, jūn shìtóng fàngqì zīgé.", "Mọi trường hợp không nộp tiền đảm bảo theo quy định đều xem như bỏ quyền."),
                        GrammarExample("凡是在台居留滿半年之外籍人士，皆依法納入健保。", "Fánshì zài Tái jūliú mǎn bànnián zhī wàijí rénshì, jiē yīfǎ nàrù jiànbǎo.", "Mọi người nước ngoài cư trú tại Đài Loan đủ 6 tháng đều tham gia BHYT.")
                    )
                )
            ),
            quizList = listOf(
                QuizQuestion("q_c1_5_1", TocflLevel.C1, "c1_l5", "公文閱讀", "Đọc hiểu văn bản pháp lý",
                    "本契約自雙方簽署之日起生效；任何修改須以書面形式確認，口頭約定概不具效力。",
                    "若其中一方想修改合約內容，必須怎麼做？", "Chú ý cụm từ 「須以書面形式確認」",
                    listOf("打電話口頭說一聲即可", "透過雙方確認的書面文件修改", "單方面自己改寫", "不需告知對方"), 1,
                    "契約明訂須以「書面形式確認」，口頭約定無效。",
                    "Mọi sửa đổi phải xác nhận bằng văn bản (書面形式)."
                ),
                QuizQuestion("q_c1_5_2", TocflLevel.C1, "c1_l5", "詞彙選擇", "Chọn từ pháp lý", null,
                    "為避免冗長的法律（　），兩家企業決定先交由公正第三方進行仲裁。",
                    "Quá trình kiện tụng tại tòa án",
                    listOf("訴訟", "條款", "妥協", "授權"), 0,
                    "法院審理糾紛的正式程序為「訴訟」。",
                    "「訴訟」 nghĩa là tố tụng/kiện tụng."
                )
            )
        ),

        // C1-6
        Lesson(
            id = "c1_l6",
            level = TocflLevel.C1,
            order = 6,
            titleZh = "公衛議題與科學素養",
            titleVi = "Y tế cộng đồng & Hiểu biết khoa học",
            objectiveZh = "閱讀臨床研究、統計誤差、因果關係與審慎評論的學術報導。",
            objectiveVi = "Đọc hiểu báo cáo khoa học, tương quan vs nhân quả và diễn đạt thận trọng.",
            vocabList = listOf(
                VocabItem("v_c1_6_1", TocflLevel.C1, "c1_l6", "實證", "shízhèng", "ㄕˊ ㄓㄥˋ", "名・動 / N, V", "Thực chứng / Bằng chứng khoa học", "實證醫學、實證研究。", "醫療決策必須建立在嚴謹的科學實證基礎上。", "Yīliáo juécè bìxū jiànlì zài yánjǐn de kēxué shízhèng jīchǔ shàng.", "Quyết định y khoa phải dựa trên nền tảng bằng chứng khoa học nghiêm ngặt."),
                VocabItem("v_c1_6_2", TocflLevel.C1, "c1_l6", "誤差", "wùchā", "ㄨˋ ㄔㄚ", "名 / N", "Sai số", "統計誤差、縮小誤差。", "樣本數過少容易導致調查結果產生誤差。", "Yàngběnshù guò shǎo róngyì dǎozhì diàochá jiéguǒ chǎnshēng wùchā.", "Cỡ mẫu quá ít dễ dẫn đến sai số trong kết quả khảo sát."),
                VocabItem("v_c1_6_3", TocflLevel.C1, "c1_l6", "相關性", "xiāngguānxìng", "ㄒㄧㄤ ㄍㄨㄢ ㄒㄧㄥˋ", "名 / N", "Tính tương quan", "相關性不等於因果關係。", "研究顯示兩者具高度相關性，但尚難斷定因果。", "Yánjiū xiǎnshì liǎngzhě jù gāodù xiāngguānxìng, dàn shàngnán duàndìng yīnguǒ.", "Nghiên cứu cho thấy hai yếu tố tương quan cao nhưng chưa khẳng định nhân quả."),
                VocabItem("v_c1_6_4", TocflLevel.C1, "c1_l6", "亟待", "jídài", "ㄐㄧˊ ㄉㄞˋ", "動 / V", "Cấp bách chờ đợi (giải quyết)", "亟待解決。", "醫療人力短缺是台灣目前亟待解決的難題。", "Yīliáo rénlì duǎnquē shì Táiwān mùqián jídài jiějué de nántí.", "Thiếu hụt nhân lực y tế là bài toán cấp bách của Đài Loan hiện nay."),
                VocabItem("v_c1_6_5", TocflLevel.C1, "c1_l6", "推論", "tuīlùn", "ㄊㄨㄟ ㄌㄨㄣˋ", "動・名 / V, N", "Suy luận", "合理推論。", "切勿憑單一案例就驟然作出全面性的推論。", "Qièwù píng dānyī ànlì jiù zhòurán zuòchū quánmiànxìng de tuīlùn.", "Tuyệt đối đừng dựa vào một ca đơn lẻ mà vội suy luận tổng quát."),
                VocabItem("v_c1_6_6", TocflLevel.C1, "c1_l6", "佐證", "zuǒzhèng", "ㄗㄨㄛˇ ㄓㄥˋ", "動・名 / V, N", "Bằng chứng củng cố / Chứng minh thêm", "缺乏數據佐證。", "這項論點尚缺乏足夠的實驗數據佐證。", "Zhè xiàng lùndiǎn shàng quēfá zúgòu de shíyàn shùjù zuǒzhèng.", "Luận điểm này vẫn thiếu dữ liệu thực nghiệm củng cố.")
            ),
            grammarList = listOf(
                GrammarPoint(
                    id = "g_c1_6_1", level = TocflLevel.C1, lessonId = "c1_l6",
                    pattern = "未必⋯⋯，但⋯⋯",
                    titleVi = "Chưa hẳn đã... nhưng... (審慎評斷)",
                    explanationZh = "避免絕對武斷的語氣，表示「不一定如此」，常見於學術寫作與社論。",
                    explanationVi = "Tương đương 'chưa chắc / chưa hẳn là...'. Giúp lập luận khách quan chuẩn C1.",
                    tipVi = "Khác 「不會」 (chắc chắn không); 「未必」 chỉ là xác suất chưa chắc chắn.",
                    examples = listOf(
                        GrammarExample("高價位的保健食品未必對每個人都有效。", "Gāojiàwèi de bǎojiàn shípǐn wèibì duì měi gè rén dōu yǒuxiào.", "Thực phẩm chức năng đắt tiền chưa hẳn có hiệu quả với mọi người."),
                        GrammarExample("短期數據看似樂觀，但長期未必能維持。", "Duǎnqī shùjù kànsì lèguān, dàn chángqī wèibì néng wéichí.", "Số liệu ngắn hạn trông khả quan nhưng dài hạn chưa chắc duy trì được.")
                    )
                )
            ),
            quizList = listOf(
                QuizQuestion("q_c1_6_1", TocflLevel.C1, "c1_l6", "邏輯思辨", "Tư duy khoa học",
                    "研究發現「愛吃冰淇淋的季節，溺水人數也升高」，兩者雖有相關性，但並無直接因果關係。",
                    "這句話主要想提醒讀者什麼？", "Phân biệt 「相關性」 và 「因果關係」",
                    listOf("夏天吃冰淇淋會害人溺水", "統計上同時出現未必代表互為因果", "不該做任何科學研究", "冬天比較適合游泳"), 1,
                    "作者透過例子強調「相關性不等於因果關係」。",
                    "Nhắc nhở người đọc: tương quan thống kê chưa hẳn là quan hệ nhân quả."
                ),
                QuizQuestion("q_c1_6_2", TocflLevel.C1, "c1_l6", "詞彙選擇", "Chọn từ văn viết", null,
                    "在缺乏客觀數據（　）的情況下，不應輕易採信網路上的偏方。",
                    "Chứng cứ khoa học để hỗ trợ một nhận định",
                    listOf("誤差", "佐證", "波動", "樞紐"), 1,
                    "提供額外證據支持論點稱為「佐證」。",
                    "「佐證」 nghĩa là chứng cứ củng cố."
                )
            )
        ),

        // C1-7
        Lesson(
            id = "c1_l7",
            level = TocflLevel.C1,
            order = 7,
            titleZh = "媒體識讀與輿論操作",
            titleVi = "Đọc hiểu truyền thông & Dư luận",
            objectiveZh = "辨識偏見、立場框架、帶風向用語與客觀新聞分析。",
            objectiveVi = "Phân biệt thiên kiến truyền thông, định hướng dư luận và đọc báo đa chiều.",
            vocabList = listOf(
                VocabItem("v_c1_7_1", TocflLevel.C1, "c1_l7", "輿論", "yúlùn", "ㄩˊ ㄌㄨㄣˋ", "名 / N", "Dư luận xã hội", "引發輿論嘩然。", "事件曝光後，網路上迅速形成強烈的輿論壓力。", "Shìjiàn pùguāng hòu, wǎnglù shàng xùnsù xíngchéng qiángliè de yúlùn yālì.", "Sau khi sự việc lộ ra, dư luận mạng nhanh chóng tạo áp lực mạnh."),
                VocabItem("v_c1_7_2", TocflLevel.C1, "c1_l7", "同溫層", "tóngwēncéng", "ㄊㄨㄥˊ ㄨㄣ ㄘㄥˊ", "名 / N", "Buồng vang thông tin (Echo chamber)", "台灣社群媒體分析高頻詞。", "演算法容易讓使用者陷入只看單一觀點的同溫層。", "Yǎnsuànfǎ róngyì ràng shǐyòngzhě xiànrù zhǐ kàn dānyī guāndiǎn de tóngwēncéng.", "Thuật toán dễ khiến người dùng rơi vào 'buồng vang' một chiều."),
                VocabItem("v_c1_7_3", TocflLevel.C1, "c1_l7", "斷章取義", "duànzhāng qǔyì", "ㄉㄨㄢˋ ㄓㄤ ㄑㄩˇ ㄧˋ", "成語 / Thành ngữ", "Cắt câu lấy nghĩa / Trích dẫn sai ngữ cảnh", "避免斷章取義。", "部分標題為了吸引點閱率，刻意斷章取義。", "Bùfèn biāotí wèile xīyǐn diǎnyuèlǜ, kèyì duànzhāng qǔyì.", "Một số tiêu đề cố tình cắt câu lấy nghĩa để câu view."),
                VocabItem("v_c1_7_4", TocflLevel.C1, "c1_l7", "偏頗", "piānpō", "ㄆㄧㄢ ㄆㄛ", "形 / Adj", "Phiến diện / Thiên lệch", "立場偏頗。", "媒體若報導失衡，恐導致民眾產生偏頗的認知。", "Méitǐ ruò bàodǎo shīhéng, kǒng dǎozhì mínzhòng chǎnshēng piānpō de rènzhī.", "Nếu truyền thông đưa tin mất cân bằng, e dân chúng nhận thức phiến diện."),
                VocabItem("v_c1_7_5", TocflLevel.C1, "c1_l7", "客觀", "kèguān", "ㄎㄜˋ ㄍㄨㄢ", "形 / Adj", "Khách quan", "反義詞為「主觀」（chủ quan）。", "閱讀新聞時應對比各方來源，維持客觀判斷。", "Yuèdú xīnwén shí yīng duìbǐ gèfāng láiyuán, wéichí kèguān pànduàn.", "Khi đọc tin nên đối chiếu nhiều nguồn để giữ phán đoán khách quan."),
                VocabItem("v_c1_7_6", TocflLevel.C1, "c1_l7", "演算法", "yǎnsuànfǎ", "ㄧㄢˇ ㄙㄨㄢˋ ㄈㄚˇ", "名 / N", "Thuật toán (chuẩn Đài Loan)", "中國大陸寫「算法」，台灣說「演算法」。", "社群平台的演算法往往偏好情緒化的貼文。", "Shèqún píngtái de yǎnsuànfǎ wǎngwǎng piānhào qíngxùhuà de tiēwén.", "Thuật toán mạng xã hội thường ưu tiên bài đăng giàu cảm xúc.")
            ),
            grammarList = listOf(
                GrammarPoint(
                    id = "g_c1_7_1", level = TocflLevel.C1, lessonId = "c1_l7",
                    pattern = "以至於 / 致使 + 不良結果",
                    titleVi = "Đến mức mà / Dẫn tới hậu quả (以至於)",
                    explanationZh = "表示由於前述情況發展過度，自然引發後續結果。",
                    explanationVi = "Tương đương 'đến mức mà... khiến cho...'. Thường đứng trước vế chỉ hậu quả không mong muốn.",
                    tipVi = "Chú ý: 「以至於」 nối hai vế câu rất tự nhiên trong bài viết C1.",
                    examples = listOf(
                        GrammarExample("人們過度依賴懶人包，以至於忽略了事件背後的複雜脈絡。", "Rénmen guòdù yīlài lǎnrénbāo, yǐzhìyú hūlüè le shìjiàn bèihòu de fùzá màiluò.", "Người ta quá lệ thuộc bản tóm tắt đến mức bỏ qua bối cảnh phức tạp."),
                        GrammarExample("資訊過於碎片化，致使大眾難以專心閱讀長篇文章。", "Zīxùn guòyú suìpiànhuà, zhìshǐ dàzhòng nányǐ zhuānxīn yuèdú chángpiān wénzhāng.", "Thông tin quá phân mảnh khiến công chúng khó tập trung đọc bài dài.")
                    )
                )
            ),
            quizList = listOf(
                QuizQuestion("q_c1_7_1", TocflLevel.C1, "c1_l7", "詞彙理解", "Hiểu thuật ngữ mạng Đài Loan", null,
                    "在社群媒體上，因為演算法只推薦你喜歡的立場，導致視野越來越窄，這種現象稱作（　）。",
                    "Thuật ngữ chỉ không gian chỉ có ý kiến giống mình",
                    listOf("同溫層", "供應鏈", "實證研究", "樞紐"), 0,
                    "「同溫層」指只聽見與自己意見相近聲音的封閉環境。",
                    "「同溫層」 nghĩa là echo chamber (buồng vang thông tin)."
                ),
                QuizQuestion("q_c1_7_2", TocflLevel.C1, "c1_l7", "成語運用", "Vận dụng thành ngữ", null,
                    "這篇報導只擷取發言人十秒鐘的談話就大作文章，根本是在（　）。",
                    "Cố tình tách lời nói khỏi ngữ cảnh gốc",
                    listOf("斷章取義", "相輔相成", "循序漸進", "潛移默化"), 0,
                    "不顧全文脈絡只取片段意思誤導大眾，即「斷章取義」。",
                    "「斷章取義」 nghĩa là cắt câu lấy nghĩa."
                )
            )
        ),

        // C1-8
        Lesson(
            id = "c1_l8",
            level = TocflLevel.C1,
            order = 8,
            titleZh = "公共行政與市民參與",
            titleVi = "Hành chính công & Sự tham gia công dân",
            objectiveZh = "掌握公民提案、資訊公開、問責制度與社論分析用語。",
            objectiveVi = "Nắm từ vựng về tham gia chính sách công, minh bạch thông tin và trách nhiệm giải trình.",
            vocabList = listOf(
                VocabItem("v_c1_8_1", TocflLevel.C1, "c1_l8", "透明", "tòumíng", "ㄊㄡˋ ㄇㄧㄥˊ", "形 / Adj", "Minh bạch", "資訊公開透明。", "政府預算透明化能有效提升市民對公部門的信任。", "Zhèngfǔ yùsuàn tòumínghuà néng yǒuxiào tíshēng shìmín duì gōngbùmén de xìnrèn.", "Minh bạch ngân sách công giúp tăng niềm tin người dân."),
                VocabItem("v_c1_8_2", TocflLevel.C1, "c1_l8", "倡議", "chàngyì", "ㄔㄤˋ ㄧˋ", "動・名 / V, N", "Vận động / Khởi xướng (Advocacy)", "政策倡議、公民倡議。", "民間團體近年積極倡議行人路權改革。", "Mínjiān tuánduì jìnnián jījí chàngyì xíngrén lùquán gǎigé.", "Các tổ chức xã hội tích cực vận động cải cách quyền người đi bộ."),
                VocabItem("v_c1_8_3", TocflLevel.C1, "c1_l8", "監督", "jiāndū", "ㄐㄧㄢ ㄉㄨ", "動 / V", "Giám sát", "監督政府、社會監督。", "新聞媒體扮演監督公共權力的重要角色。", "Xīnwén méitǐ bànyǎn jiāndū gōnggòng quánlì de zhòngyào juésè.", "Truyền thông đóng vai trò giám sát quyền lực công."),
                VocabItem("v_c1_8_4", TocflLevel.C1, "c1_l8", "凝聚", "níngjù", "ㄋㄧㄥˊ ㄐㄩˋ", "動 / V", "Gắn kết / Tập hợp (đồng thuận)", "凝聚共識。", "公聽會能匯集多元意見並凝聚社區共識。", "Gōngtīnghuì néng huìjí duōyuán yìjiàn bìng níngjù shèqū gòngshí.", "Buổi điều trần công giúp gom ý kiến đa chiều và gắn kết đồng thuận."),
                VocabItem("v_c1_8_5", TocflLevel.C1, "c1_l8", "妥協", "tuǒxié", "ㄊㄨㄛˇ ㄒㄧㄝˊ", "動・名 / V, N", "Thỏa hiệp / Nhượng bộ hai chiều", "尋找妥協點。", "在民主社會中，政策推動往往需要理性對話與妥協。", "Zài mínzhǔ shèhuì zhōng, zhèngcè tuīdòng wǎngwǎng xūyào lǐxìng duìhuà yǔ tuǒxié.", "Trong xã hội dân chủ, thúc đẩy chính sách cần đối thoại và thỏa hiệp."),
                VocabItem("v_c1_8_6", TocflLevel.C1, "c1_l8", "阻力", "zǔlì", "ㄗㄨˇ ㄌㄧˋ", "名 / N", "Lực cản / Sự phản đối", "遭遇龐大阻力。", "任何制度革新在初期難免遭遇既得利益者的阻力。", "Rènhé zhìdù géxīn zài chūqī nánmiǎn zāoyù jìdé lìyìzhě de zǔlì.", "Mọi cải cách thể chế ban đầu khó tránh khỏi lực cản.")
            ),
            grammarList = listOf(
                GrammarPoint(
                    id = "g_c1_8_1", level = TocflLevel.C1, lessonId = "c1_l8",
                    pattern = "難免⋯⋯ (khó tránh khỏi)",
                    titleVi = "Thừa nhận hệ quả khó tránh 「難免」",
                    explanationZh = "表達在特定困難或轉變下，發生某種小失誤或障礙幾乎不可避免。",
                    explanationVi = "Tương đương 'khó tránh khỏi...'. Rất tinh tế khi đánh giá chính sách hoặc trình bày quan điểm cân bằng.",
                    tipVi = "Có thể dùng 「在所難免」 ở cuối câu.",
                    examples = listOf(
                        GrammarExample("跨部門協調時，意見分歧在所難免。", "Kuà bùmén xiétiáo shí, yìjiàn fēnqí zài suǒ nánmiǎn.", "Khi phối hợp liên phòng ban, bất đồng quan điểm là khó tránh."),
                        GrammarExample("初期推動新制難免遭遇部分民眾的反彈。", "Chūqī tuīdòng xīnzhì nánmiǎn zāoyù bùfèn mínzhòng de fǎntán.", "Giai đoạn đầu thực hiện quy chế mới khó tránh khỏi phản ứng.")
                    )
                )
            ),
            quizList = listOf(
                QuizQuestion("q_c1_8_1", TocflLevel.C1, "c1_l8", "詞彙選擇", "Chọn từ phù hợp", null,
                    "地方政府舉辦說明會，希望廣納居民意見以（　）改造方案的社會共識。",
                    "Động từ cố định kết hợp với 「共識」",
                    listOf("監督", "凝聚", "妥協", "波動"), 1,
                    "「凝聚共識」為高頻正式搭配詞。",
                    "「凝聚共識」 nghĩa là tập hợp/gắn kết sự đồng thuận."
                ),
                QuizQuestion("q_c1_8_2", TocflLevel.C1, "c1_l8", "閱讀理解", "Đọc hiểu ngắn",
                    "透過參與式預算制度，市民不再只是被動接受建設結果，而能親自提案並決定部分地方經費的用途。",
                    "「參與式預算」的核心特色是什麼？", "Đọc phần sau 「而能」",
                    listOf("全部交由海外專家決定", "市民能主動提案並影響部分經費分配", "政府停止編列所有預算", "只限企業老闆參加"), 1,
                    "短文指出市民可親自提案並決定部分地方經費用途。",
                    "Người dân được chủ động đề xuất và quyết định một phần ngân sách."
                )
            )
        ),

        // C1-9
        Lesson(
            id = "c1_l9",
            level = TocflLevel.C1,
            order = 9,
            titleZh = "心理認知與決策偏誤",
            titleVi = "Tâm lý nhận thức & Thiên lệch quyết định",
            objectiveZh = "探討從眾效應、沉沒成本與行為經濟學相關論述。",
            objectiveVi = "Đọc hiểu bài phân tích về hiệu ứng đám đông, chi phí chìm và tâm lý học.",
            vocabList = listOf(
                VocabItem("v_c1_9_1", TocflLevel.C1, "c1_l9", "盲點", "mángdiǎn", "ㄇㄤˊ ㄉㄧㄢˇ", "名 / N", "Điểm mù (trong tư duy hoặc giao thông)", "思維盲點。", "透過同儕回饋往往能發現自己未察覺的盲點。", "Tòuguò tóngchái huíkuì wǎngwǎng néng fāxiàn zìjǐ wèi chájué de mángdiǎn.", "Nhờ góp ý từ đồng nghiệp ta dễ thấy điểm mù chưa nhận ra."),
                VocabItem("v_c1_9_2", TocflLevel.C1, "c1_l9", "從眾", "cóngzhòng", "ㄘㄨㄥˊ ㄓㄨㄥˋ", "動 / V", "Chạy theo đám đông", "從眾效應。", "排隊名店熱潮往往源於人類心理上的從眾傾向。", "Páiduì míngdiàn rècháo wǎngwǎng yuányú rénlèi xīnlǐ shàng de cóngzhòng qīngxiàng.", "Trào lưu xếp hàng quán nổi tiếng thường bắt nguồn từ tâm lý đám đông."),
                VocabItem("v_c1_9_3", TocflLevel.C1, "c1_l9", "執著", "zhízhuó", "ㄓˊ ㄓㄨㄛˊ", "形・動 / Adj, V", "Cố chấp / Kiên trì bám giữ", "過於執著於過去。", "過度執著於沉沒成本反而容易錯失止損時機。", "Guòdù zhízhuó yú chénmò chéngběn fǎn'ér róngyì cuòshī zhǐsǔn shíjī.", "Quá bám vào chi phí chìm ngược lại dễ lỡ cơ hội cắt lỗ."),
                VocabItem("v_c1_9_4", TocflLevel.C1, "c1_l9", "察覺", "chájué", "ㄔㄚˊ ㄐㄩㄝˊ", "動 / V", "Nhận ra / Phát hiện (tinh tế)", "敏銳察覺。", "他敏銳地察覺到專案進度可能出現延誤。", "Tā mǐnruì de chájué dào zhuān'àn jìndù kěnéng chūxiàn yánwù.", "Anh ấy nhạy bén nhận ra tiến độ dự án có nguy cơ chậm trễ."),
                VocabItem("v_c1_9_5", TocflLevel.C1, "c1_l9", "驅使", "qūshǐ", "ㄑㄩ ㄕˇ", "動 / V", "Thúc đẩy / Khiến cho (động cơ)", "受利益驅使。", "強烈的好奇心驅使她展開長達三年的田野調查。", "Qiángliè de hàoqíxīn qūshǐ tā zhǎnkāi chángdá sānnián de tiányě diàochá.", "Sự tò mò mãnh liệt thúc đẩy cô thực hiện nghiên cứu thực địa 3 năm.")
            ),
            grammarList = listOf(
                GrammarPoint(
                    id = "g_c1_9_1", level = TocflLevel.C1, lessonId = "c1_l9",
                    pattern = "反而⋯⋯ (ngược lại / trái lại)",
                    titleVi = "Diễn tả kết quả trái ngược mong đợi 「反而」",
                    explanationZh = "用於表達事情朝著與一般預測完全相反的方向發展。",
                    explanationVi = "Tương đương 'ngược lại / trái lại lại...'. Rất hay đi kèm 「不但不⋯⋯反而⋯⋯」.",
                    tipVi = "Không nhầm với 「相反」 (tính từ đứng đầu câu).",
                    examples = listOf(
                        GrammarExample("考前過度緊張不但沒幫助，反而影響臨場發揮。", "Kǎoqián guòdù jǐnzhāng búdàn méi bāngzhù, fǎn'ér yǐngxiǎng línchǎng fāhuī.", "Căng thẳng quá trước thi không giúp gì mà ngược lại ảnh hưởng phong độ."),
                        GrammarExample("越是催促孩子，他反而越不願意開口。", "Yuè shì cuīcù háizi, tā fǎn'ér yuè bú yuànyì kāikǒu.", "Càng giục đứa trẻ thì ngược lại nó càng không muốn mở lời.")
                    )
                )
            ),
            quizList = listOf(
                QuizQuestion("q_c1_9_1", TocflLevel.C1, "c1_l9", "文法選擇", "Chọn phó từ chuyển ý", null,
                    "這部電影被大批網友批評後，票房不但沒有下跌，（　）逆勢成長。",
                    "Kết quả trái ngược hoàn toàn dự đoán thông thường",
                    listOf("因此", "反而", "未必", "固然"), 1,
                    "「不但沒⋯⋯反而⋯⋯」為典型反向轉折結構。",
                    "Dùng 「反而」 (ngược lại)."
                ),
                QuizQuestion("q_c1_9_2", TocflLevel.C1, "c1_l9", "詞彙選擇", "Chọn từ vựng", null,
                    "如果一個人只因為已經花了很多錢，就繼續投資失敗的計畫，這就是受到沉沒成本影響而過度（　）。",
                    "Bám giữ cứng nhắc không chịu buông bỏ",
                    listOf("察覺", "執著", "倡議", "妥協"), 1,
                    "過度堅持不放手稱為「執著」。",
                    "「執著」 nghĩa là chấp niệm, cố chấp bám giữ."
                )
            )
        ),

        // C1-10
        Lesson(
            id = "c1_l10",
            level = TocflLevel.C1,
            order = 10,
            titleZh = "國際外交與東南亞交流",
            titleVi = "Ngoại giao quốc tế & Giao lưu Đông Nam Á",
            objectiveZh = "熟悉區域合作、雙邊關係、文化交流與「借重」「促進」等外交辭彙。",
            objectiveVi = "Nắm vững từ vựng về hợp tác song phương Đài–Việt và giao lưu khu vực.",
            vocabList = listOf(
                VocabItem("v_c1_10_1", TocflLevel.C1, "c1_l10", "雙邊", "shuāngbiān", "ㄕㄨㄤ ㄅㄧㄢ", "形 / Adj", "Song phương (Đài–Việt)", "雙邊貿易、雙邊協議。", "台越近年在經貿與教育上的雙邊交流日益緊密。", "Tái-Yuè jìnnián zài jīngmào yǔ jiàoyù shàng de shuāngbiān jiāoliú rìyì jǐnmì.", "Giao lưu song phương Đài–Việt về kinh tế và giáo dục ngày càng chặt chẽ."),
                VocabItem("v_c1_10_2", TocflLevel.C1, "c1_l10", "互惠", "hùhuì", "ㄏㄨˋ ㄏㄨㄟˋ", "動・形 / V, Adj", "Cùng có lợi / Hỗ trợ lẫn nhau", "平等互惠。", "國際合作應建立在尊重與平等互惠的原則上。", "Guójì hézuò yīng jiànlì zài zūnzhòng yǔ píngděng hùhuì de yuánzé shàng.", "Hợp tác quốc tế nên dựa trên nguyên tắc tôn trọng và cùng có lợi."),
                VocabItem("v_c1_10_3", TocflLevel.C1, "c1_l10", "促進", "cùjìn", "ㄘㄨˋ ㄐㄧㄣˋ", "動 / V", "Thúc đẩy", "促進觀光、促進理解。", "語言學習是促進台越民間友誼的重要橋樑。", "Yǔyán xuéxí shì cùjìn Tái-Yuè mínjiān yǒuyì de zhòngyào qiáoliáng.", "Học ngôn ngữ là cầu nối quan trọng thúc đẩy hữu nghị Đài–Việt."),
                VocabItem("v_c1_10_4", TocflLevel.C1, "c1_l10", "蓬勃", "péngbó", "ㄆㄥˊ ㄅㄛˊ", "形 / Adj", "Phát triển mạnh mẽ / Sôi nổi", "蓬勃發展。", "越南科技新創生態圈近年呈現蓬勃發展之勢。", "Yuènán kējì xīnchuàng shēngtàiquān jìnnián chéngxiàn péngbó fāzhǎn zhī shì.", "Hệ sinh thái startup công nghệ Việt Nam phát triển mạnh mẽ."),
                VocabItem("v_c1_10_5", TocflLevel.C1, "c1_l10", "借重", "jièzhòng", "ㄐㄧㄝˋ ㄓㄨㄥˋ", "動 / V", "Trọng dụng / Nhờ đến năng lực", "借重您的專業。", "本公司誠摯希望能借重您在越南市場的豐富經驗。", "Běn gōngsī chéngzhì xīwàng néng jièzhòng nín zài Yuènán shìchǎng de fēngfù jīngyàn.", "Công ty chúng tôi trân trọng muốn nhờ đến kinh nghiệm dày dặn của bạn.")
            ),
            grammarList = listOf(
                GrammarPoint(
                    id = "g_c1_10_1", level = TocflLevel.C1, lessonId = "c1_l10",
                    pattern = "日益 + Adj / V (ngày càng)",
                    titleVi = "Biểu thị xu hướng gia tăng trang trọng 「日益」",
                    explanationZh = "相當於口語的「一天比一天」「越來越」，常搭配雙音節形容詞或動詞。",
                    explanationVi = "Tương đương 'ngày càng...' (dạng văn viết trang trọng của 越來越).",
                    tipVi = "Ví dụ: 「雙語人才需求日益增加。」",
                    examples = listOf(
                        GrammarExample("東南亞語文在台灣職場的重要性日益提升。", "Dōngnányà yǔwén zài Táiwān zhíchǎng de zhòngyàoxìng rìyì tíshēng.", "Tầm quan trọng của ngôn ngữ Đông Nam Á tại Đài Loan ngày càng tăng."),
                        GrammarExample("氣候異常現象日益頻繁，全球皆受波及。", "Qìhòu yìcháng xiànxiàng rìyì pínfán, quánqiú jiē shòu bōjí.", "Hiện tượng thời tiết bất thường ngày càng dày đặc.")
                    )
                )
            ),
            quizList = listOf(
                QuizQuestion("q_c1_10_1", TocflLevel.C1, "c1_l10", "商務書信", "Văn phong ngoại giao / kinh doanh", null,
                    "這項合作案我們非常希望能（　）貴團隊在軟體開發上的專業經驗。",
                    "Cách diễn đạt lịch sự 'nhờ đến/trọng dụng năng lực'",
                    listOf("借重", "察覺", "妥協", "監督"), 0,
                    "「借重」為正式禮貌敬語，表示倚重對方專長。",
                    "「借重」 nghĩa là trân trọng nhờ cậy/tận dụng chuyên môn."
                ),
                QuizQuestion("q_c1_10_2", TocflLevel.C1, "c1_l10", "詞彙填空", "Điền từ chính xác", null,
                    "近年台灣與越南之間的留學生交流（　）頻繁，形成良性互動。",
                    "Phó từ văn viết nghĩa là 'ngày càng'",
                    listOf("日益", "未必", "固然", "倘若"), 0,
                    "「日益＋形容詞」等同書面版的「越來越」。",
                    "「日益」 nghĩa là ngày càng."
                )
            )
        )
    )
}
