package com.example.data.curriculum

import com.example.data.model.GrammarExample
import com.example.data.model.GrammarPoint
import com.example.data.model.Lesson
import com.example.data.model.QuizQuestion
import com.example.data.model.TocflLevel
import com.example.data.model.VocabItem

object B2ExtraCurriculum {

    val lessons: List<Lesson> = listOf(
        // B2-4
        Lesson(
            id = "b2_l4",
            level = TocflLevel.B2,
            order = 4,
            titleZh = "教育制度與終身學習",
            titleVi = "Hệ thống giáo dục & Học tập suốt đời",
            objectiveZh = "探討升學壓力、線上課程趨勢及批判思考能力。",
            objectiveVi = "Thảo luận áp lực thi cử, xu hướng học trực tuyến và tư duy phản biện.",
            vocabList = listOf(
                VocabItem("v_b2_4_1", TocflLevel.B2, "b2_l4", "批判思考", "pīpàn sīkǎo", "ㄆㄧ ㄆㄢˋ ㄙ ㄎㄠˇ", "名 / N", "Tư duy phản biện", "培養獨立思考能力。", "現代教育強調培養學生的批判思考與解決問題能力。", "Xiàndài jiàoyù qiángdiào péiyǎng xuéshēng de pīpàn sīkǎo yǔ jiějué wèntí nénglì.", "Giáo dục hiện đại nhấn mạnh rèn luyện tư duy phản biện và giải quyết vấn đề."),
                VocabItem("v_b2_4_2", TocflLevel.B2, "b2_l4", "學位", "xuéwèi", "ㄒㄩㄝˊ ㄨㄟˋ", "名 / N", "Học vị / Bằng cấp (Cử nhân, Thạc sĩ)", "取得碩士學位。", "他計畫在台北攻讀資訊工程碩士學位。", "Tā jìhuà zài Táiběi gōngdú zīxùn gōngchéng shuòshì xuéwèi.", "Anh ấy dự định theo học bằng Thạc sĩ CNTT ở Đài Bắc."),
                VocabItem("v_b2_4_3", TocflLevel.B2, "b2_l4", "培養", "péiyǎng", "ㄆㄟˊ ㄧㄤˇ", "動 / V", "Bồi dưỡng / Nuôi dưỡng (kỹ năng, thói quen)", "培養語言能力。", "從小培養閱讀習慣對一生助益良多。", "Cóngxiǎo péiyǎng yuèdú xíguàn duì yìshēng zhùyì liángduō.", "Rèn thói quen đọc sách từ nhỏ mang lại lợi ích cả đời."),
                VocabItem("v_b2_4_4", TocflLevel.B2, "b2_l4", "自主學習", "zìzhǔ xuéxí", "ㄗˋ ㄓㄨˇ ㄒㄩㄝˊ ㄒㄧˊ", "名 / N", "Tự chủ học tập", "數位時代必備能力。", "透過自主學習，他一年內從零基礎考到 B2。", "Tòuguò zìzhǔ xuéxí, tā yìnián nèi cóng líng jīchǔ kǎodào B2.", "Nhờ tự học chủ động, anh ấy thi đạt B2 trong 1 năm từ con số 0."),
                VocabItem("v_b2_4_5", TocflLevel.B2, "b2_l4", "啟發", "qǐfā", "ㄑㄧˇ ㄈㄚ", "動・名 / V, N", "Gợi mở / Truyền cảm hứng", "深受啟發。", "這場演講帶給許多現場觀眾極大的啟發。", "Zhè chǎng yǎnjiǎng dài gěi xǔduō xiànchǎng guānzhòng jídà de qǐfā.", "Buổi diễn thuyết mang lại nguồn cảm hứng lớn cho khán giả."),
                VocabItem("v_b2_4_6", TocflLevel.B2, "b2_l4", "評估標準", "pínggū biāozhǔn", "ㄆㄧㄥˊ ㄍㄨ ㄅㄧㄠ ㄓㄨㄣˇ", "名 / N", "Tiêu chí đánh giá", "多元入學評估標準。", "只靠考試成績當評估標準已經過時。", "Zhǐ kào kǎoshì chéngjī dāng pínggū biāozhǔn yǐjīng guòshí.", "Chỉ dùng điểm thi làm tiêu chí đánh giá đã lỗi thời.")
            ),
            grammarList = listOf(
                GrammarPoint(
                    id = "g_b2_4_1", level = TocflLevel.B2, lessonId = "b2_l4",
                    pattern = "無論 / 不管⋯⋯，都⋯⋯",
                    titleVi = "Bất kể / Dù thế nào đi nữa... đều...",
                    explanationZh = "後接疑問詞（誰、什麼、哪裡、怎麼）或選擇項（A 還是 B），表達結果不受條件影響。",
                    explanationVi = "Tương đương 'bất kể... đều...'. Sau 無論/不管 phải có từ để hỏi hoặc lựa chọn.",
                    tipVi = "Lỗi thường gặp: 「不管下雨，我去」 ❌ -> 「不管下不下雨，我都去」 ✅.",
                    examples = listOf(
                        GrammarExample("無論年齡大小，每個人都適合終身學習。", "Wúlùn niánlíng dàxiǎo, měi gè rén dōu shìhé zhōngshēn xuéxí.", "Bất kể tuổi tác lớn nhỏ, ai cũng phù hợp học tập suốt đời."),
                        GrammarExample("不管過程多辛苦，他都不曾放棄目標。", "Bùguǎn guòchéng duō xīnkǔ, tā dōu bùcéng fàngqì mùbiāo.", "Dù quá trình vất vả đến đâu, anh ấy chưa từng từ bỏ mục tiêu.")
                    )
                )
            ),
            quizList = listOf(
                QuizQuestion("q_b2_4_1", TocflLevel.B2, "b2_l4", "文法選擇", "Chọn cặp liên từ đúng", null,
                    "（　）未來科技如何改變職場，具備跨文化溝通力的人才（　）會受到重視。",
                    "Kết quả không đổi bất chấp điều kiện biến động",
                    listOf("雖然⋯⋯卻", "無論⋯⋯都", "既然⋯⋯就", "與其⋯⋯不如"), 1,
                    "「無論⋯⋯都」表達結論不受條件變化影響。",
                    "「無論⋯⋯都」 nghĩa là 'bất kể... đều...'."
                ),
                QuizQuestion("q_b2_4_2", TocflLevel.B2, "b2_l4", "閱讀理解", "Đọc hiểu ngắn",
                    "近年台灣大學推動多元選才，除了學科成績外，更看重學生在專題實作與社會參與所展現的自主學習能力。",
                    "台灣大學目前越來越重視哪一項特質？", "Đọc trọng tâm sau 「更看重」",
                    listOf("死背課本的記憶力", "只參加考試不參加活動", "專題實作與自主學習能力", "家庭收入高低"), 2,
                    "短文明確指出「更看重⋯⋯專題實作與社會參與所展現的自主學習能力」。",
                    "Đại học Đài Loan ngày càng coi trọng năng lực tự học và thực hành chuyên đề."
                )
            )
        ),

        // B2-5
        Lesson(
            id = "b2_l5",
            level = TocflLevel.B2,
            order = 5,
            titleZh = "經濟消費與理財觀念",
            titleVi = "Kinh tế tiêu dùng & Quản lý tài chính",
            objectiveZh = "討論通膨、儲蓄投資、理性消費與「由於⋯⋯因此⋯⋯」。",
            objectiveVi = "Thảo luận lạm phát, tiết kiệm đầu tư và dùng 「由於⋯⋯因此⋯⋯」.",
            vocabList = listOf(
                VocabItem("v_b2_5_1", TocflLevel.B2, "b2_l5", "通貨膨脹", "tōnghuò péngzhàng", "ㄊㄨㄥ ㄏㄨㄛˋ ㄆㄥˊ ㄓㄤˋ", "名 / N", "Lạm phát (viết tắt: 通膨)", "物價上漲。", "受到通貨膨脹影響，餐飲價格普遍調漲。", "Shòudào tōnghuò péngzhàng yǐngxiǎng, cānyǐn jiàgé pǔbiàn tiáozhǎng.", "Do ảnh hưởng lạm phát, giá ăn uống tăng đồng loạt."),
                VocabItem("v_b2_5_2", TocflLevel.B2, "b2_l5", "預算", "yùsuàn", "ㄩˋ ㄙㄨㄢˋ", "名 / N", "Ngân sách / Dự toán chi tiêu", "控制預算、超出預算。", "出國旅遊前最好先訂好每日預算。", "Chūguó lǚyóu qián zuìhǎo xiān dìng hǎo měirì yùsuàn.", "Trước khi du lịch nước ngoài nên lập ngân sách mỗi ngày."),
                VocabItem("v_b2_5_3", TocflLevel.B2, "b2_l5", "儲蓄", "chúxù", "ㄔㄨˊ ㄒㄩˋ", "動・名 / V, N", "Tiết kiệm tích lũy", "儲蓄習慣。", "養成每月定期儲蓄的習慣非常有必要。", "Yǎngchéng měiyuè dìngqī chúxù de xíguàn fēicháng yǒu bìyào.", "Hình thành thói quen tiết kiệm định kỳ hằng tháng rất cần thiết."),
                VocabItem("v_b2_5_4", TocflLevel.B2, "b2_l5", "理性", "lǐxìng", "ㄌㄧˇ ㄒㄧㄥˋ", "形 / Adj", "Lý trí / Tỉnh táo", "理性消費（chi tiêu hợp lý）。", "週年慶促銷時更需要保持理性消費。", "Zhōuniánqìng cùxiāo shí gèng xūyào bǎochí lǐxìng xiāofèi.", "Khi khuyến mãi cuối năm càng cần giữ sự chi tiêu lý trí."),
                VocabItem("v_b2_5_5", TocflLevel.B2, "b2_l5", "景氣", "jǐngqì", "ㄐㄧㄥˇ ㄑㄧˋ", "名 / N", "Tình hình kinh tế thị trường", "景氣好／不景氣。", "今年經濟景氣逐漸回溫。", "Jīnnián jīngjì jǐngqì zhújiàn huíwēn.", "Tình hình kinh tế năm nay dần ấm trở lại."),
                VocabItem("v_b2_5_6", TocflLevel.B2, "b2_l5", "負擔", "fùdān", "ㄈㄨˋ ㄉㄢ", "名・動 / N, V", "Gánh nặng / Chi trả nổi", "房租負擔沉重。", "對社會新鮮人而言，台北房租是不小的負擔。", "Duì shèhuì xīnxiānrén éryán, Táiběi fángzū shì bù xiǎo de fùdān.", "Với người mới đi làm, tiền thuê nhà ở Đài Bắc là gánh nặng không nhỏ.")
            ),
            grammarList = listOf(
                GrammarPoint(
                    id = "g_b2_5_1", level = TocflLevel.B2, lessonId = "b2_l5",
                    pattern = "由於 A，因此／因而 B",
                    titleVi = "Nguyên nhân – kết quả trang trọng 「由於⋯⋯因此⋯⋯」",
                    explanationZh = "比「因為⋯⋯所以」更書面正式，廣泛用於新聞評論與商務報告。",
                    explanationVi = "Tương đương 'do... vì vậy...'. Dùng trong văn viết, báo cáo và đề thi B2/C1.",
                    tipVi = "「由於」 cũng có thể đứng sau chủ ngữ hoặc mở đầu câu.",
                    examples = listOf(
                        GrammarExample("由於原物料成本上漲，因此店家決定調整售價。", "Yóuyú yuánwùliào chéngběn shàngzhǎng, yīncǐ diànjiā juédìng tiáozhěng shòujià.", "Do chi phí nguyên vật liệu tăng, cửa hàng quyết định điều chỉnh giá bán."),
                        GrammarExample("由於準備充分，他因此在面試中脫穎而出。", "Yóuyú zhǔnbèi chōngfèn, tā yīncǐ zài miànshì zhōng tuōyǐng érchū.", "Do chuẩn bị chu đáo nên anh ấy đã nổi bật trong buổi phỏng vấn.")
                    )
                ),
                GrammarPoint(
                    id = "g_b2_5_2", level = TocflLevel.B2, lessonId = "b2_l5",
                    pattern = "寧可 A，也不 B",
                    titleVi = "Thà chấp nhận A còn hơn là làm B 「寧可⋯⋯也不⋯⋯」",
                    explanationZh = "表達在兩難情況下堅定選擇前者，即便需要付出代價。",
                    explanationVi = "Tương đương 'thà... còn hơn...'. Nhấn mạnh sự kiên quyết về nguyên tắc hoặc lựa chọn.",
                    tipVi = "Khác 「與其⋯⋯不如」: 「寧可」 mang sắc thái ý chí kiên quyết mạnh hơn.",
                    examples = listOf(
                        GrammarExample("我寧可多走十分鐘，也不想在尖峰時段擠公車。", "Wǒ nìngkě duō zǒu shí fēnzhōng, yě bù xiǎng zài jiānfēng shíduàn jǐ gōngchē.", "Tôi thà đi bộ thêm 10 phút còn hơn chen xe buýt giờ cao điểm."),
                        GrammarExample("他寧可少買名牌，也要每個月固定儲蓄。", "Tā nìngkě shǎo mǎi míngpái, yě yào měi gè yuè gùdìng chúxù.", "Anh ấy thà bớt mua đồ hiệu để mỗi tháng tiết kiệm cố định.")
                    )
                )
            ),
            quizList = listOf(
                QuizQuestion("q_b2_5_1", TocflLevel.B2, "b2_l5", "詞彙填空", "Điền từ vựng", null,
                    "每逢雙十一購物節，大家很容易衝動下單，忘了控制每月的（　）。",
                    "Kế hoạch giới hạn số tiền chi tiêu mỗi tháng",
                    listOf("預算", "景氣", "學位", "啟發"), 0,
                    "事先規劃好的花費上限稱為「預算」。",
                    "「預算」 nghĩa là ngân sách."
                ),
                QuizQuestion("q_b2_5_2", TocflLevel.B2, "b2_l5", "詞彙選擇", "Chọn từ phù hợp", null,
                    "面對物價持續上漲，許多家庭開始感覺生活開銷的（　）越來越重。",
                    "Gánh nặng về tài chính",
                    listOf("優勢", "負擔", "理性", "標準"), 1,
                    "經濟上的沉重壓力稱為「負擔」。",
                    "「負擔」 nghĩa là gánh nặng."
                )
            )
        ),

        // B2-6
        Lesson(
            id = "b2_l6",
            level = TocflLevel.B2,
            order = 6,
            titleZh = "醫療保健與心理健康",
            titleVi = "Y tế, Chăm sóc sức khỏe & Tâm lý",
            objectiveZh = "討論健保制度、壓力調適、預防醫學與「與其說⋯⋯不如說⋯⋯」。",
            objectiveVi = "Thảo luận hệ thống y tế Đài Loan, cân bằng tâm lý và cấu trúc 「與其說⋯⋯不如說⋯⋯」.",
            vocabList = listOf(
                VocabItem("v_b2_6_1", TocflLevel.B2, "b2_l6", "調適", "tiáoshì", "ㄊㄧㄠˊ ㄕˋ", "動 / V", "Điều tiết / Thích nghi tâm lý", "壓力調適、心理調適。", "適度運動有助於情緒調適與睡眠穩定。", "Shìdù yùndòng yǒuzhù yú qíngxù tiáoshì yǔ shuìmián wěndìng.", "Vận động điều độ giúp điều tiết cảm xúc và ngủ ngon."),
                VocabItem("v_b2_6_2", TocflLevel.B2, "b2_l6", "預防", "yùfáng", "ㄩˋ ㄈㄤˊ", "動 / V", "Phòng ngừa", "預防勝於治療。", "定期健康檢查是預防慢性病的好方法。", "Dìngqī jiànkāng jiǎnchá shì yùfáng mànxìngbìng de hǎo fāngfǎ.", "Khám sức khỏe định kỳ là cách tốt phòng ngừa bệnh mãn tính."),
                VocabItem("v_b2_6_3", TocflLevel.B2, "b2_l6", "諮詢", "zīxún", "ㄗ ㄒㄩㄣˊ", "動・名 / V, N", "Tư vấn / Tham vấn chuyên môn", "心理諮詢、醫療諮詢。", "若感到長期焦慮，可尋求專業心理諮詢。", "Ruò gǎndào chángqī jiāolǜ, kě xúnqiú zhuānyè xīnlǐ zīxún.", "Nếu lo âu kéo dài, có thể tìm đến tư vấn tâm lý chuyên nghiệp."),
                VocabItem("v_b2_6_4", TocflLevel.B2, "b2_l6", "焦慮", "jiāolǜ", "ㄐㄧㄠ ㄌㄩˋ", "形・名 / Adj, N", "Lo âu / Bồn chồn", "緩解焦慮。", "考前適度焦慮是正常的反應。", "Kǎoqián shìdù jiāolǜ shì zhèngcháng de fǎnyìng.", "Lo âu nhẹ trước kỳ thi là phản ứng bình thường."),
                VocabItem("v_b2_6_5", TocflLevel.B2, "b2_l6", "症狀", "zhèngzhuàng", "ㄓㄥˋ ㄓㄨㄤˋ", "名 / N", "Triệu chứng bệnh", "感冒症狀。", "請把你的症狀詳細告訴醫師。", "Qǐng bǎ nǐ de zhèngzhuàng xiángxì gàosu yīshī.", "Hãy mô tả chi tiết triệu chứng cho bác sĩ."),
                VocabItem("v_b2_6_6", TocflLevel.B2, "b2_l6", "康復", "kāngfù", "ㄎㄤ ㄈㄨˋ", "動 / V", "Bình phục / Khỏi bệnh", "早日康復。", "祝你早日康復，身體健康！", "Zhù nǐ zǎorì kāngfù, shēntǐ jiànkāng!", "Chúc bạn sớm bình phục và khỏe mạnh!")
            ),
            grammarList = listOf(
                GrammarPoint(
                    id = "g_b2_6_1", level = TocflLevel.B2, lessonId = "b2_l6",
                    pattern = "與其說 A，不如說 B",
                    titleVi = "Thay vì gọi là A, nói là B đúng hơn",
                    explanationZh = "用於對某種現象做更精準的定義或修正觀點。",
                    explanationVi = "Khác 「與其⋯⋯不如」 (chọn hành động), thêm 「說」 để hiệu chỉnh cách diễn đạt chính xác hơn.",
                    tipVi = "Rất hay dùng trong bài đọc hiểu suy luận ý tác giả (Band B/C).",
                    examples = listOf(
                        GrammarExample("這場成功與其說是運氣，不如說是多年累積的結果。", "Zhè chǎng chénggōng yǔqí shuō shì yùnqì, bùrú shuō shì duōnián lěijī de jiéguǒ.", "Thành công này nói là may mắn không đúng bằng kết quả tích lũy nhiều năm."),
                        GrammarExample("他最近失眠，與其說是體質問題，不如說是壓力太大。", "Tā zuìjìn shīmián, yǔqí shuō shì tǐzhì wèntí, bùrú shuō shì yālì tài dà.", "Dạo này anh ấy mất ngủ, nói do thể chất không bằng do quá áp lực.")
                    )
                )
            ),
            quizList = listOf(
                QuizQuestion("q_b2_6_1", TocflLevel.B2, "b2_l6", "詞彙選擇", "Chọn từ phù hợp", null,
                    "醫生常提醒大家「（　）勝於治療」，平常維持作息正常最重要。",
                    "Chủ động phòng bệnh trước khi mắc",
                    listOf("諮詢", "預防", "康復", "調適"), 1,
                    "「預防勝於治療」是台灣常見的健康宣導名言。",
                    "Thành ngữ y tế quen thuộc: Phòng bệnh hơn chữa bệnh (預防勝於治療)."
                ),
                QuizQuestion("q_b2_6_2", TocflLevel.B2, "b2_l6", "閱讀理解", "Đọc hiểu ngắn",
                    "台灣大學校園多設有免費心理輔導中心，鼓勵學生在面對課業或人際焦慮時主動預約諮詢。",
                    "下列哪一項與文意相符？", "Đọc kỹ đối tượng và chi phí",
                    listOf("諮詢需要支付高額費用", "只有大四學生可以去", "學生遇到焦慮可免費預約心理諮詢", "學校不鼓勵學生談壓力"), 2,
                    "文中提到校內有「免費心理輔導中心」，可主動預約諮詢。",
                    "Sinh viên gặp lo âu có thể đặt lịch tư vấn tâm lý miễn phí."
                )
            )
        ),

        // B2-7
        Lesson(
            id = "b2_l7",
            level = TocflLevel.B2,
            order = 7,
            titleZh = "城市發展與居住正義",
            titleVi = "Phát triển đô thị & Nhà ở",
            objectiveZh = "理解城鄉差距、大眾運輸規劃與公共議題討論。",
            objectiveVi = "Hiểu chênh lệch thành thị – nông thôn, quy hoạch giao thông công cộng.",
            vocabList = listOf(
                VocabItem("v_b2_7_1", TocflLevel.B2, "b2_l7", "都市更新", "dūshì gēngxīn", "ㄉㄨ ㄕˋ ㄍㄥ ㄒㄧㄣ", "名 / N", "Tái thiết / Chỉnh trang đô thị (都更)", "老屋改建。", "老舊社區推動都市更新需要居民達成共識。", "Lǎojiù shèqū tuīdòng dūshì gēngxīn xūyào jūmín dáchéng gòngshí.", "Khu cũ thúc đẩy chỉnh trang đô thị cần sự đồng thuận của cư dân."),
                VocabItem("v_b2_7_2", TocflLevel.B2, "b2_l7", "大眾運輸", "dàzhòng yùnshū", "ㄉㄚˋ ㄓㄨㄥˋ ㄩㄣˋ ㄕㄨ", "名 / N", "Giao thông công cộng", "捷運、公車、台鐵。", "完善的大眾運輸能有效減少交通壅塞。", "Wánshàn de dàzhòng yùnshū néng yǒuxiào jiǎnshǎo jiāotōng yōngsè.", "Giao thông công cộng hoàn thiện giúp giảm ùn tắc hiệu quả."),
                VocabItem("v_b2_7_3", TocflLevel.B2, "b2_l7", "城鄉差距", "chéngxiāng chājù", "ㄔㄥˊ ㄒㄧㄤ ㄔㄚ ㄐㄩˋ", "名 / N", "Chênh lệch thành thị – nông thôn", "縮短城鄉差距。", "遠距教學有助於縮短教育資源的城鄉差距。", "Yuǎnjù jiàoxué yǒuzhù yú suōduǎn jiàoyù zīyuán de chéngxiāng chājù.", "Học từ xa giúp thu hẹp chênh lệch giáo dục giữa thành thị và nông thôn."),
                VocabItem("v_b2_7_4", TocflLevel.B2, "b2_l7", "擁擠", "yōngjǐ", "ㄩㄥ ㄐㄧˇ", "形 / Adj", "Đông đúc / Chật chội", "尖峰時段很擁擠。", "上下班時間的捷運車廂特別擁擠。", "Shàngxiàbān shíjiān de jiéyùn chēxiāng tèbié yōngjǐ.", "Toa tàu MRT giờ cao điểm vô cùng đông đúc."),
                VocabItem("v_b2_7_5", TocflLevel.B2, "b2_l7", "社區", "shèqū", "ㄕㄜˋ ㄑㄩ", "名 / N", "Khu dân cư / Cộng đồng địa phương", "社區活動、社區管委會。", "這個社區環境清幽，生活機能也很完善。", "Zhège shèqū huánjìng qīngyōu, shēnghuó jīnéng yě hěn wánshàn.", "Khu dân cư này yên tĩnh và tiện ích sinh hoạt đầy đủ."),
                VocabItem("v_b2_7_6", TocflLevel.B2, "b2_l7", "生活機能", "shēnghuó jīnéng", "ㄕㄥ ㄏㄨㄛˊ ㄐㄧ ㄋㄥˊ", "名 / N", "Tiện ích sinh hoạt xung quanh (từ chuẩn Đài Loan)", "租屋廣告最高頻詞！", "這間套房附近有超商跟市場，生活機能極佳。", "Zhè jiān tàofáng fùjìn yǒu chāoshāng gēn shìchǎng, shēnghuó jīnéng jíjiā.", "Gần phòng này có siêu thị và chợ, tiện ích sinh hoạt tuyệt vời.")
            ),
            grammarList = listOf(
                GrammarPoint(
                    id = "g_b2_7_1", level = TocflLevel.B2, lessonId = "b2_l7",
                    pattern = "不僅⋯⋯，更⋯⋯",
                    titleVi = "Không chỉ... mà hơn nữa còn... (nhấn mạnh mức cao hơn)",
                    explanationZh = "「不但⋯⋯而且」的書面升級版，「更」強化後半句的價值或程度。",
                    explanationVi = "Cấp độ trang trọng hơn 「不但⋯⋯而且」 — rất được chuộng trong bài viết TOCFL B2/C1.",
                    tipVi = "Sau 「更」 thường là động từ/tính từ trọng tâm.",
                    examples = listOf(
                        GrammarExample("這項政策不僅減輕通勤成本，更降低了城市空氣污染。", "Zhè xiàng zhèngcè bùjǐn jiǎnqīng tōngqín chéngběn, gèng jiàngdī le chéngshì kōngqì wūrǎn.", "Chính sách này không chỉ giảm chi phí đi lại mà còn giảm ô nhiễm không khí."),
                        GrammarExample("圖書館不僅是借書的地方，更是社區交流的空間。", "Túshūguǎn bùjǐn shì jièshū de dìfang, gèng shì shèqū jiāoliú de kōngjiān.", "Thư viện không chỉ là nơi mượn sách mà còn là không gian giao lưu cộng đồng.")
                    )
                )
            ),
            quizList = listOf(
                QuizQuestion("q_b2_7_1", TocflLevel.B2, "b2_l7", "台灣用語", "Thuật ngữ thuê nhà Đài Loan", null,
                    "台灣租屋網站寫著「近捷運、夜市、藥局，生活機能佳」，這裡「生活機能」是指什麼？",
                    "Liên quan đến tiện lợi quanh khu nhà ở",
                    listOf("房間裡有電視", "附近交通購物與日常設施齊全", "房租非常便宜", "房東住在隔壁"), 1,
                    "「生活機能」指住宅周邊的商店、診所、交通等便利程度。",
                    "「生活機能」 chỉ sự đầy đủ tiện ích giao thông, chợ, siêu thị xung quanh."
                ),
                QuizQuestion("q_b2_7_2", TocflLevel.B2, "b2_l7", "詞彙填空", "Điền từ vựng", null,
                    "尖峰時段如果能多搭乘（　），不僅能省錢，也能改善市區塞車問題。",
                    "Hệ thống MRT, xe buýt, tàu lửa",
                    listOf("大眾運輸", "都市更新", "評估標準", "通貨膨脹"), 0,
                    "捷運、公車、火車統稱「大眾運輸」。",
                    "「大眾運輸」 nghĩa là phương tiện giao thông công cộng."
                )
            )
        ),

        // B2-8
        Lesson(
            id = "b2_l8",
            level = TocflLevel.B2,
            order = 8,
            titleZh = "人工智慧與數位轉型",
            titleVi = "Trí tuệ nhân tạo (AI) & Chuyển đổi số",
            objectiveZh = "討論自動化趨勢、資安隱私與「除非⋯⋯否則⋯⋯」表達。",
            objectiveVi = "Thảo luận xu hướng tự động hóa, bảo mật dữ liệu và 「除非⋯⋯否則⋯⋯」.",
            vocabList = listOf(
                VocabItem("v_b2_8_1", TocflLevel.B2, "b2_l8", "人工智慧", "réngōng zhìhuì", "ㄖㄣˊ ㄍㄨㄥ ㄓˋ ㄏㄨㄟˋ", "名 / N", "Trí tuệ nhân tạo (chuẩn Đài Loan)", "中國大陸寫「智能」，台灣固定用「智慧」。", "人工智慧正在快速改變各行各業的工作模式。", "Réngōng zhìhuì zhèngzài kuàisù gǎibiàn gèháng gèyè de gōngzuò móshì.", "AI đang nhanh chóng thay đổi mô hình làm việc mọi ngành."),
                VocabItem("v_b2_8_2", TocflLevel.B2, "b2_l8", "隱私", "yǐnsī", "ㄧㄣˇ ㄙ", "名 / N", "Quyền riêng tư", "個人隱私、保護隱私。", "使用免費應用程式時應留意個人隱私設定。", "Shǐyòng miǎnfèi yìngyòng chéngshì shí yīng liúyì gèrén yǐnsī shèdìng.", "Khi dùng app miễn phí cần lưu ý cài đặt quyền riêng tư."),
                VocabItem("v_b2_8_3", TocflLevel.B2, "b2_l8", "取代", "qǔdài", "ㄑㄩˇ ㄉㄞˋ", "動 / V", "Thay thế", "被機器取代。", "許多專家認為科技難以完全取代人類的情感互動。", "Xǔduō zhuānjiā rènwéi kējì nányǐ wánquán qǔdài rénlèi de qínggǎn hùdòng.", "Nhiều chuyên gia cho rằng công nghệ khó thay thế hoàn toàn cảm xúc con người."),
                VocabItem("v_b2_8_4", TocflLevel.B2, "b2_l8", "資安", "zī'ān", "ㄗ ㄢ", "名 / N", "An ninh mạng (資訊安全)", "防範資安外洩。", "企業必須定期更新系統以確保資安。", "Qǐyè bìxū dìngqī gēngxīn xìtǒng yǐ quèbǎo zī'ān.", "Doanh nghiệp phải cập nhật hệ thống định kỳ để đảm bảo an ninh mạng."),
                VocabItem("v_b2_8_5", TocflLevel.B2, "b2_l8", "應用", "yìngyòng", "ㄧㄥˋ ㄩㄥˋ", "動・名 / V, N", "Ứng dụng", "廣泛應用。", "語音辨識技術已經廣泛應用在手機與汽車中。", "Yǔyīn biànshì jìshù yǐjīng guǎngfàn yìngyòng zài shǒujī yǔ qìchē zhōng.", "Công nghệ nhận dạng giọng nói đã ứng dụng rộng rãi trên điện thoại và xe hơi."),
                VocabItem("v_b2_8_6", TocflLevel.B2, "b2_l8", "詐欺", "zhàqī", "ㄓㄚˋ ㄑㄧ", "名・動 / N, V", "Lừa đảo (khẩu ngữ Đài Loan: 詐騙)", "反詐騙專線 165。", "近年網路詐騙案件增多，民眾務必提高警覺。", "Jìnnián wǎnglù zhàpiàn ànjiàn zēngduō, mínzhòng wùbì tígāo jǐngjué.", "Vụ việc lừa đảo mạng tăng gần đây, người dân cần cảnh giác cao.")
            ),
            grammarList = listOf(
                GrammarPoint(
                    id = "g_b2_8_1", level = TocflLevel.B2, lessonId = "b2_l8",
                    pattern = "除非 A，否則 B",
                    titleVi = "Trừ khi A, nếu không thì B",
                    explanationZh = "「除非」提出唯一的例外條件，「否則」（或「不然」）帶出未滿足條件的後果。",
                    explanationVi = "Tương đương 'trừ khi... nếu không thì...'. Có thể thay 「否則」 bằng 「不然」 trong văn nói.",
                    tipVi = "Ví dụ: 「除非你有雙重驗證，否則帳號不安全。」",
                    examples = listOf(
                        GrammarExample("除非強化資安防護，否則資料仍可能外洩。", "Chúfēi qiánghuà zī'ān fánghù, fǒuzé zīliào réng kěnéng wàixiè.", "Trừ khi tăng cường bảo mật, nếu không dữ liệu vẫn có thể bị rò rỉ."),
                        GrammarExample("除非你親自查證，否則別輕易轉傳訊息。", "Chúfēi nǐ qīnzì cházhèng, fǒuzé bié qīngyì zhuǎnchuán xùnxí.", "Trừ khi tự mình kiểm chứng, nếu không đừng dễ dàng chia sẻ tin nhắn.")
                    )
                )
            ),
            quizList = listOf(
                QuizQuestion("q_b2_8_1", TocflLevel.B2, "b2_l8", "文法選擇", "Chọn liên từ phù hợp", null,
                    "（　）員工定期參加資安訓練，（　）公司系統將面臨被駭風險。",
                    "Nêu điều kiện ngoại lệ duy nhất và hậu quả ngược lại",
                    listOf("雖然⋯⋯但是", "除非⋯⋯否則", "不但⋯⋯而且", "一⋯⋯就"), 1,
                    "「除非⋯⋯否則」表示若不達成唯一條件就會出現不良結果。",
                    "「除非⋯⋯否則」 nghĩa là 'trừ khi... nếu không thì...'."
                ),
                QuizQuestion("q_b2_8_2", TocflLevel.B2, "b2_l8", "詞彙辨析", "Từ vựng chuẩn Đài Loan", null,
                    "在台灣科技新聞裡，Artificial Intelligence 被稱作（　）。",
                    "Lưu ý khác biệt 「智慧」 và 「智能」",
                    listOf("人工智慧", "智能機器", "自動大腦", "數位頭腦"), 0,
                    "台灣官方與學術界統一使用「人工智慧」。",
                    "Đài Loan dùng 「人工智慧」 (không dùng 智能)."
                )
            )
        ),

        // B2-9
        Lesson(
            id = "b2_l9",
            level = TocflLevel.B2,
            order = 9,
            titleZh = "藝術展覽與觀光行銷",
            titleVi = "Triển lãm nghệ thuật & Du lịch văn hóa",
            objectiveZh = "介紹博物館、文創產業、在地特色與「值得」評價句型。",
            objectiveVi = "Mô tả bảo tàng, công nghiệp sáng tạo văn hóa (文創) và đặc sản địa phương.",
            vocabList = listOf(
                VocabItem("v_b2_9_1", TocflLevel.B2, "b2_l9", "文創", "wénchuàng", "ㄨㄣˊ ㄔㄨㄤˋ", "名 / N", "Sáng tạo văn hóa (文化創意)", "松山文創園區、華山文創。", "台北許多舊倉庫改造成了熱門的文創園區。", "Táiběi xǔduō jiù cāngkù gǎizào chéng le rèmén de wénchuàng yuánqū.", "Nhiều nhà kho cũ Đài Bắc được cải tạo thành khu sáng tạo văn hóa."),
                VocabItem("v_b2_9_2", TocflLevel.B2, "b2_l9", "展覽", "zhǎnlǎn", "ㄓㄢˇ ㄌㄢˇ", "名・動 / N, V", "Triển lãm", "舉辦展覽、參觀展覽。", "故宮博物院正在舉辦特展，非常值得一去。", "Gùgōng bówùyuàn zhèngzài jǔbàn tèzhǎn, fēicháng zhídé yí qù.", "Bảo tàng Cố cung đang tổ chức triển lãm đặc biệt, rất đáng đi."),
                VocabItem("v_b2_9_3", TocflLevel.B2, "b2_l9", "在地", "zàidì", "ㄗㄞˋ ㄉㄧˋ", "形 / Adj", "Bản địa / Địa phương (từ đặc trưng Đài Loan)", "在地美食、在地文化。", "這家小店堅持選用在地的有機農產品。", "Zhè jiā xiǎodiàn jiānchí xuǎnyòng zàidì de yǒujī nóngchǎnpǐn.", "Quán nhỏ này kiên trì chọn nông sản hữu cơ bản địa."),
                VocabItem("v_b2_9_4", TocflLevel.B2, "b2_l9", "吸引", "xīyǐn", "ㄒㄧ ㄧㄣˇ", "動 / V", "Thu hút", "吸引觀光客。", "台南的老街與古蹟每年吸引大批國內外旅客。", "Táinán de lǎojiē yǔ gǔjī měinián xīyǐn dàpī guónèiwài lǚkè.", "Phố cổ và di tích Đài Nam mỗi năm thu hút đông đảo du khách."),
                VocabItem("v_b2_9_5", TocflLevel.B2, "b2_l9", "深度旅遊", "shēndù lǚyóu", "ㄕㄣ ㄉㄨˋ ㄌㄩˇ ㄧㄡˊ", "名 / N", "Du lịch trải nghiệm sâu", "相對於走馬看花。", "越來越多人喜歡慢慢體驗文化的深度旅遊。", "Yuèláiyuè duō rén xǐhuan mànman tǐyàn wénhuà de shēndù lǚyóu.", "Ngày càng nhiều người thích du lịch trải nghiệm văn hóa sâu."),
                VocabItem("v_b2_9_6", TocflLevel.B2, "b2_l9", "行銷", "xíngxiāo", "ㄒㄧㄥˊ ㄒㄧㄠ", "動・名 / V, N", "Tiếp thị / Marketing (chuẩn Đài Loan)", "中國大陸說「營銷」，台灣固定用「行銷」。", "善用社群平台進行觀光行銷效果顯著。", "Shànyòng shèqún píngtái jìnxíng guānguāng xíngxiāo xiàoguǒ xiǎnzhù.", "Khéo dùng mạng xã hội làm marketing du lịch hiệu quả rõ rệt.")
            ),
            grammarList = listOf(
                GrammarPoint(
                    id = "g_b2_9_1", level = TocflLevel.B2, lessonId = "b2_l9",
                    pattern = "值得 + V / 一試／一看",
                    titleVi = "Đáng để làm gì đó 「值得」",
                    explanationZh = "評價某件事物具有足夠價值去投入時間或金錢。",
                    explanationVi = "Tương đương 'đáng xem / đáng thử / đáng đi'. Rất tự nhiên khi viết review hoặc nói B2.",
                    tipVi = "Chú ý: 「值得一看」 (đáng xem), 「值得推薦」 (đáng giới thiệu).",
                    examples = listOf(
                        GrammarExample("這部台越合作拍攝的紀錄片非常值得一看。", "Zhè bù Tái-Yuè hézuò pāishè de jìlùpiàn fēicháng zhídé yí kàn.", "Bộ phim tài liệu hợp tác Đài–Việt này rất đáng xem."),
                        GrammarExample("他的學習方法值得我們參考。", "Tā de xuéxí fāngfǎ zhídé wǒmen cānkǎo.", "Phương pháp học của anh ấy rất đáng để chúng ta tham khảo.")
                    )
                )
            ),
            quizList = listOf(
                QuizQuestion("q_b2_9_1", TocflLevel.B2, "b2_l9", "台灣用語", "Từ vựng chuẩn Đài Loan", null,
                    "品牌透過社群貼文推廣產品，台灣稱這個專業為（　）。",
                    "Lưu ý cách gọi từ Marketing tại Đài Loan",
                    listOf("行銷", "展覽", "啟發", "調適"), 0,
                    "台灣標準用語將 Marketing 譯為「行銷」。",
                    "Tại Đài Loan Marketing gọi là 「行銷」."
                ),
                QuizQuestion("q_b2_9_2", TocflLevel.B2, "b2_l9", "詞彙選擇", "Điền từ vựng", null,
                    "花蓮部落推出的手工藝體驗非常能展現（　）文化特色。",
                    "Đặc sắc riêng gắn liền với địa phương",
                    listOf("在地", "擁擠", "焦慮", "理性"), 0,
                    "「在地」為台灣高頻用語，表示屬於當地特色。",
                    "「在地」 nghĩa là bản địa, đặc trưng địa phương."
                )
            )
        ),

        // B2-10
        Lesson(
            id = "b2_l10",
            level = TocflLevel.B2,
            order = 10,
            titleZh = "勞資權益與職場轉變",
            titleVi = "Quyền lợi lao động & Biến chuyển công việc",
            objectiveZh = "理解加班費、休假制度、斜槓職涯與「即使⋯⋯也⋯⋯」。",
            objectiveVi = "Hiểu quy định tăng ca, nghỉ phép, nghề tay trái (斜槓) và 「即使⋯⋯也⋯⋯」.",
            vocabList = listOf(
                VocabItem("v_b2_10_1", TocflLevel.B2, "b2_l10", "特休", "tèxiū", "ㄊㄜˋ ㄒㄧㄡ", "名 / N", "Nghỉ phép năm có lương (特別休假)", "勞基法保障。", "在台灣工作滿半年後就會有三天特休。", "Zài Táiwān gōngzuò mǎn bànnián hòu jiù huì yǒu sān tiān tèxiū.", "Làm đủ nửa năm tại Đài Loan sẽ có 3 ngày nghỉ phép năm."),
                VocabItem("v_b2_10_2", TocflLevel.B2, "b2_l10", "彈性", "tánxìng", "ㄊㄢˊ ㄒㄧㄥˋ", "形・名 / Adj, N", "Linh hoạt (giờ làm, sắp xếp)", "彈性工時。", "許多新創公司提供彈性上下班制度。", "Xǔduō xīnchuàng gōngsī tígōng tánxìng shàngxiàbān zhìdù.", "Nhiều công ty startup cho phép giờ làm việc linh hoạt."),
                VocabItem("v_b2_10_3", TocflLevel.B2, "b2_l10", "加班費", "jiābānfèi", "ㄐㄧㄚ ㄅㄢ ㄈㄟˋ", "名 / N", "Tiền lương tăng ca", "依法計算加班費。", "員工假日加班應依法領取加班費。", "Yuángōng jiàrì jiābān yīng yīfǎ lǐngqǔ jiābānfèi.", "Nhân viên tăng ca ngày lễ được nhận lương làm thêm theo luật."),
                VocabItem("v_b2_10_4", TocflLevel.B2, "b2_l10", "離職", "lízhí", "ㄌㄧˊ ㄓˊ", "離合詞 / V", "Nghỉ việc / Thôi việc", "提前告知離職。", "離職前應確實完成工作交接。", "Lízhí qián yīng quèshí wánchéng gōngzuò jiāojiē.", "Trước khi nghỉ việc cần bàn giao công việc đầy đủ."),
                VocabItem("v_b2_10_5", TocflLevel.B2, "b2_l10", "合約", "héyuē", "ㄏㄜˊ ㄩㄝ", "名 / N", "Hợp đồng (lao động, thuê nhà)", "勞動合約。", "簽訂合約前務必逐條看清權利與義務。", "Qiāndìng héyuē qián wùbì zhútiáo kànqīng quánlì yǔ yìwù.", "Trước khi ký hợp đồng phải đọc kỹ từng điều khoản quyền và nghĩa vụ."),
                VocabItem("v_b2_10_6", TocflLevel.B2, "b2_l10", "斜槓", "xiégàng", "ㄒㄧㄝˊ ㄍㄤˋ", "形・名 / Adj, N", "Đa nghề / Làm nhiều vai trò (Slashie)", "斜槓青年。", "他白天是設計師，晚上教越語，是典型的斜槓青年。", "Tā báitiān shì shèjìshī, wǎnshang jiāo Yuèyǔ, shì diǎnxíng de xiégàng qīngnián.", "Ban ngày là designer, tối dạy tiếng Việt — điển hình thế hệ đa nghề.")
            ),
            grammarList = listOf(
                GrammarPoint(
                    id = "g_b2_10_1", level = TocflLevel.B2, lessonId = "b2_l10",
                    pattern = "即使⋯⋯，也⋯⋯",
                    titleVi = "Cho dù / Ngay cả khi... cũng vẫn...",
                    explanationZh = "引出假設性的讓步條件（尚未發生或極端情況），與事實已發生的「雖然」不同。",
                    explanationVi = "Phân biệt kỹ với 「雖然」: 「雖然」 là sự việc ĐÃ/ĐANG có thật; 「即使」 là GIẢ THIẾT dù có xảy ra.",
                    tipVi = "Hay xuất hiện trong câu bẫy ngữ pháp B2 TOCFL!",
                    examples = listOf(
                        GrammarExample("即使工作再忙，也不能忽略休息與健康。", "Jíshǐ gōngzuò zài máng, yě bù néng hūlüè xiūxí yǔ jiànkāng.", "Cho dù công việc bận đến mấy cũng không được bỏ bê nghỉ ngơi và sức khỏe."),
                        GrammarExample("即使遇到挫折，她依然保持樂觀態度。", "Jíshǐ yùdào cuòzhé, tā yīrán bǎochí lèguān tàidù.", "Dù gặp trắc trở, cô ấy vẫn giữ thái độ lạc quan.")
                    )
                )
            ),
            quizList = listOf(
                QuizQuestion("q_b2_10_1", TocflLevel.B2, "b2_l10", "文法辨析", "Phân biệt 雖然 và 即使", null,
                    "（　）未來市場競爭會越來越激烈，我們（　）應該堅持品質。",
                    "Tình huống giả định chưa xảy ra trong tương lai",
                    listOf("雖然⋯⋯所以", "即使⋯⋯也", "由於⋯⋯因此", "只有⋯⋯才"), 1,
                    "假設性讓步句用「即使⋯⋯也」。",
                    "Với giả thiết tương lai dùng 「即使⋯⋯也」."
                ),
                QuizQuestion("q_b2_10_2", TocflLevel.B2, "b2_l10", "詞彙選擇", "Điền từ vựng", null,
                    "簽訂勞動（　）前，建議先確認薪資結構與加班費計算方式。",
                    "Văn bản thỏa thuận pháp lý giữa công ty và nhân viên",
                    listOf("合約", "展覽", "症狀", "預算"), 0,
                    "勞資雙方簽署的法律文件為「合約」。",
                    "「合約」 nghĩa là hợp đồng."
                )
            )
        )
    )
}
