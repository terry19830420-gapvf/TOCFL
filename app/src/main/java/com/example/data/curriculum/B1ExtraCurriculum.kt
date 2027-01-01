package com.example.data.curriculum

import com.example.data.model.GrammarExample
import com.example.data.model.GrammarPoint
import com.example.data.model.Lesson
import com.example.data.model.QuizQuestion
import com.example.data.model.TocflLevel
import com.example.data.model.VocabItem

object B1ExtraCurriculum {

    val lessons: List<Lesson> = listOf(
        // B1-4
        Lesson(
            id = "b1_l4",
            level = TocflLevel.B1,
            order = 4,
            titleZh = "報稅與行政申辦",
            titleVi = "Khai thuế & Thủ tục hành chính",
            objectiveZh = "了解居留證、所得稅申報、郵政劃撥與戶政事務所常見用語。",
            objectiveVi = "Hiểu thuật ngữ khai thuế thu nhập, gia hạn thẻ cư trú và thủ tục hành chính Đài Loan.",
            vocabList = listOf(
                VocabItem("v_b1_4_1", TocflLevel.B1, "b1_l4", "報稅", "bàoshuì", "ㄅㄠˋ ㄕㄨㄟˋ", "離合詞 / V", "Khai thuế / Đóng thuế", "台灣每年五月為綜所稅申報期。", "每年五月記得要去國稅局或線上報稅。", "Měinián wǔyuè jìde yào qù guóshuìjú huò xiànshàng bàoshuì.", "Tháng 5 hằng năm nhớ đến cục thuế hoặc khai thuế trực tuyến."),
                VocabItem("v_b1_4_2", TocflLevel.B1, "b1_l4", "文件", "wénjiàn", "ㄨㄣˊ ㄐㄧㄢˋ", "名 / N", "Tài liệu / Hồ sơ giấy tờ", "準備申請文件。", "申辦前請先確認所有文件是否齊全。", "Shēnbàn qián qǐng xiān quèrèn suǒyǒu wénjiàn shìfǒu qíquán.", "Trước khi làm thủ tục hãy kiểm tra đủ giấy tờ chưa."),
                VocabItem("v_b1_4_3", TocflLevel.B1, "b1_l4", "申請", "shēnqǐng", "ㄕㄣ ㄑㄧㄥˇ", "動・名 / V, N", "Nộp đơn / Đăng ký xin", "申請獎學金、申請延期。", "我想申請這個學期的海外學生獎學金。", "Wǒ xiǎng shēnqǐng zhège xuéqī de hǎiwài xuéshēng jiǎngxuéjīn.", "Tôi muốn nộp đơn xin học bổng sinh viên quốc tế học kỳ này."),
                VocabItem("v_b1_4_4", TocflLevel.B1, "b1_l4", "期限", "qíxiàn", "ㄑㄧˊ ㄒㄧㄢˋ", "名 / N", "Thời hạn / Hạn chót", "繳費期限、申請期限。", "請務必在截止期限前寄出資料。", "Qǐng wùbì zài jiézhǐ qíxiàn qián jìchū zīliào.", "Xin vui lòng gửi hồ sơ trước thời hạn kết thúc."),
                VocabItem("v_b1_4_5", TocflLevel.B1, "b1_l4", "證件", "zhèngjiàn", "ㄓㄥˋ ㄐㄧㄢˋ", "名 / N", "Giấy tờ tùy thân", "雙證件（2 loại giấy tờ tùy thân）。", "領取掛號信時需要出示身分證件。", "Lǐngqǔ guàhàoxìn shí xūyào chūshì shēnfèn zhèngjiàn.", "Khi nhận thư bảo đảm cần xuất trình giấy tờ tùy thân."),
                VocabItem("v_b1_4_6", TocflLevel.B1, "b1_l4", "印章", "yìnzhāng", "ㄧㄣˋ ㄓㄤ", "名 / N", "Con dấu cá nhân (rất phổ biến ở Đài Loan)", "台灣銀行開戶與合約常用私章。", "在台灣辦銀行戶頭通常需要準備印章。", "Zài Táiwān bàn yínháng hùtóu tōngcháng xūyào zhǔnbèi yìnzhāng.", "Mở tài khoản ngân hàng ở Đài Loan thường cần mang con dấu."),
                VocabItem("v_b1_4_7", TocflLevel.B1, "b1_l4", "影印", "yǐngyìn", "ㄧㄥˇ ㄧㄣˋ", "動 / V", "Photo / Sao chụp (chuẩn Đài Loan)", "台灣說「影印」，非「複印」。", "超商裡面的機器就可以影印證件。", "Chāoshāng lǐmiàn de jīqì jiù kěyǐ yǐngyìn zhèngjiàn.", "Máy trong cửa hàng tiện lợi có thể photo giấy tờ ngay.")
            ),
            grammarList = listOf(
                GrammarPoint(
                    id = "g_b1_4_1", level = TocflLevel.B1, lessonId = "b1_l4",
                    pattern = "必須 / 務必 + V",
                    titleVi = "Biểu thị bắt buộc 「必須」 và nhấn mạnh lưu ý 「務必」",
                    explanationZh = "「必須」表示客觀要求不得不做；「務必」常用在公告或叮嚀中，語氣更正式強烈。",
                    explanationVi = "「必須」 = phải; 「務必」 = nhất định phải (rất hay gặp trong thông báo hành chính/thi TOCFL).",
                    tipVi = "Đừng nhầm 「必須」 (phải + động từ) với 「必需」 (cần thiết + danh từ).",
                    examples = listOf(
                        GrammarExample("考生務必提前十五分鐘進入試場。", "Kǎoshēng wùbì tíqián shíwǔ fēnzhōng jìnrù shìchǎng.", "Thí sinh nhất định phải vào phòng thi trước 15 phút."),
                        GrammarExample("在期限前我們必須補齊這份文件。", "Zài qíxiàn qián wǒmen bìxū bǔqí zhè fèn wénjiàn.", "Trước hạn chót chúng tôi phải bổ sung đủ giấy tờ này.")
                    )
                ),
                GrammarPoint(
                    id = "g_b1_4_2", level = TocflLevel.B1, lessonId = "b1_l4",
                    pattern = "是否 + V / Adj",
                    titleVi = "Câu hỏi lựa chọn trang trọng với 「是否」",
                    explanationZh = "「是否」相當於書面語的「是不是」，常放在句子中間表達確認或間接問句。",
                    explanationVi = "Tương đương 'liệu có... hay không' (thay cho 是不是 trong văn viết và biểu mẫu).",
                    tipVi = "Không lặp lại 「嗎」 ở cuối câu khi đã dùng 「是否」!",
                    examples = listOf(
                        GrammarExample("請確認您的英文姓名是否與護照一致。", "Qǐng quèrèn nín de Yīngwén xìngmíng shìfǒu yǔ hùzhào yízhì.", "Xin xác nhận tên tiếng Anh có trùng khớp với hộ chiếu không."),
                        GrammarExample("明天是否停班停課要看市政府公告。", "Míngtiān shìfǒu tíngbān tíngkè yào kàn shìzhèngfǔ gōnggào.", "Ngày mai có nghỉ làm nghỉ học không còn tùy thông báo chính quyền.")
                    )
                )
            ),
            quizList = listOf(
                QuizQuestion("q_b1_4_1", TocflLevel.B1, "b1_l4", "閱讀理解", "Đọc hiểu thông báo",
                    "移民署公告：居留證效期屆滿前 30 日內，請務必攜帶護照、在學證明與照片辦理延期。",
                    "這則公告提醒申請人要注意什麼？", "Đọc thời điểm và vật dụng cần mang",
                    listOf("過期後再慢慢來辦", "到期前三十天內帶齊文件辦理", "不用帶護照也可以延期", "只能在網路上取消居留證"), 1,
                    "「效期屆滿前 30 日內，請務必⋯⋯」即提醒在到期前一個月內辦理。",
                    "Cần gia hạn trong vòng 30 ngày trước khi hết hạn."
                ),
                QuizQuestion("q_b1_4_2", TocflLevel.B1, "b1_l4", "台灣用語", "Từ vựng chuẩn Đài Loan", null,
                    "我要去便利商店把護照正反面（　）一份交給學校。",
                    "Hành động sao chụp giấy tờ theo cách gọi Đài Loan",
                    listOf("影印", "郵寄", "掛號", "加值"), 0,
                    "台灣標準用語為「影印」。",
                    "Ở Đài Loan gọi photocopy là 「影印」."
                )
            )
        ),

        // B1-5
        Lesson(
            id = "b1_l5",
            level = TocflLevel.B1,
            order = 5,
            titleZh = "人際關係與職場禮貌",
            titleVi = "Quan hệ xã hội & Phép lịch sự",
            objectiveZh = "學習讚美、安慰、道歉與表達謝意的進階口語與被動句「被」。",
            objectiveVi = "Học cách khen ngợi, an ủi, xin lỗi và dùng câu bị động chữ 「被」.",
            vocabList = listOf(
                VocabItem("v_b1_5_1", TocflLevel.B1, "b1_l5", "誤會", "wùhuì", "ㄨˋ ㄏㄨㄟˋ", "名・動 / N, V", "Hiểu lầm", "解開誤會（hóa giải hiểu lầm）。", "我們之間只是有一點小誤會，說開就好了。", "Wǒmen zhījiān zhǐshì yǒu yìdiǎn xiǎo wùhuì, shuōkāi jiù hǎo le.", "Giữa chúng tôi chỉ có chút hiểu lầm nhỏ, nói rõ là ổn."),
                VocabItem("v_b1_5_2", TocflLevel.B1, "b1_l5", "體諒", "tǐliàng", "ㄊㄧˇ ㄌㄧㄤˋ", "動 / V", "Thông cảm / Cảm thông", "感謝您的體諒。", "大家都很辛苦，應該互相體諒。", "Dàjiā dōu hěn xīnkǔ, yīnggāi hùxiāng tǐliàng.", "Ai cũng vất vả cả, nên thông cảm cho nhau."),
                VocabItem("v_b1_5_3", TocflLevel.B1, "b1_l5", "鼓勵", "gǔlì", "ㄍㄨˇ ㄌㄧˋ", "動・名 / V, N", "Động viên / Khích lệ", "老師的鼓勵讓我很有信心。", "謝謝你一直鼓勵我勇敢開口說中文。", "Xièxie nǐ yìzhí gǔlì wǒ yǒnggǎn kāikǒu shuō Zhōngwén.", "Cảm ơn bạn luôn động viên tôi mạnh dạn nói tiếng Trung."),
                VocabItem("v_b1_5_4", TocflLevel.B1, "b1_l5", "耐心", "nàixīn", "ㄋㄞˋ ㄒㄧㄣ", "名・形 / N, Adj", "Kiên nhẫn", "對學生很有耐心。", "這位台灣老師對外籍生非常有耐心。", "Zhè wèi Táiwān lǎoshī duì wàijíshēng fēicháng yǒu nàixīn.", "Thầy giáo Đài Loan này rất kiên nhẫn với du học sinh."),
                VocabItem("v_b1_5_5", TocflLevel.B1, "b1_l5", "誠實", "chéngshí", "ㄔㄥˊ ㄕˊ", "形 / Adj", "Trung thực / Thành thật", "誠實面對問題。", "做人最重要的是誠實守信用。", "Zuòrén zuì zhòngyào de shì chéngshí shǒu xìnyòng.", "Làm người quan trọng nhất là trung thực và giữ chữ tín."),
                VocabItem("v_b1_5_6", TocflLevel.B1, "b1_l5", "原諒", "yuánliàng", "ㄩㄢˊ ㄌㄧㄤˋ", "動 / V", "Tha thứ", "請原諒我的粗心。", "既然他真心道歉了，你就原諒他吧。", "Jìrán tā zhēnxīn dàoqiàn le, nǐ jiù yuánliàng tā ba.", "Anh ấy đã thật lòng xin lỗi rồi, bạn tha thứ đi nhé."),
                VocabItem("v_b1_5_7", TocflLevel.B1, "b1_l5", "麻煩", "máfan", "ㄇㄚˊ ㄈㄢˊ", "動・形・名 / V, Adj, N", "Phiền / Rắc rối / Nhờ vả", "台灣高頻禮貌句：麻煩您了！", "不好意思，這件事可能要麻煩你一下。", "Bù hǎoyìsi, zhè jiàn shì kěnéng yào máfan nǐ yíxià.", "Ngại quá, việc này chắc phải làm phiền bạn một chút.")
            ),
            grammarList = listOf(
                GrammarPoint(
                    id = "g_b1_5_1", level = TocflLevel.B1, lessonId = "b1_l5",
                    pattern = "A + 被 + (B) + 動詞 + 結果",
                    titleVi = "Câu bị động với 「被」",
                    explanationZh = "「被」用於表示主語遭受某個動作，通常帶有不如意或意外的結果（口語也常說「叫／讓」）。",
                    explanationVi = "Tương đương 'bị / được' trong tiếng Việt. Lưu ý động từ không được đứng trơ trọi mà phải có 了/走/掉/批評...",
                    tipVi = "Khác tiếng Việt: khen ngợi tích cực ít dùng 「被」 (trừ vài cụm mới như 被稱讚).",
                    examples = listOf(
                        GrammarExample("我的傘在超商門口被人拿錯了。", "Wǒ de sǎn zài chāoshāng ménkǒu bèi rén ná cuò le.", "Ô của tôi trước cửa hàng tiện lợi bị người ta cầm nhầm mất."),
                        GrammarExample("因為沒寫完作業，他被老師批評了。", "Yīnwèi méi xiěwán zuòyè, tā bèi lǎoshī pīpíng le.", "Vì chưa làm xong bài tập, cậu ấy bị giáo viên phê bình.")
                    )
                )
            ),
            quizList = listOf(
                QuizQuestion("q_b1_5_1", TocflLevel.B1, "b1_l5", "文法填空", "Chọn cấu trúc đúng", null,
                    "我的自行車昨天停在捷運站外面，（　）小偷偷走了。",
                    "Chủ ngữ là vật chịu tác động xấu",
                    listOf("把", "被", "讓", "給"), 1,
                    "強調主語「自行車」遭遇負面動作「偷走」，用被動介詞「被」。",
                    "Dùng câu bị động chữ 「被」 khi chịu tác động không mong muốn."
                ),
                QuizQuestion("q_b1_5_2", TocflLevel.B1, "b1_l5", "詞彙選擇", "Chọn từ phù hợp", null,
                    "謝謝您在我遲到時沒有生氣，還願意（　）我的難處。",
                    "Biểu thị sự cảm thông trước hoàn cảnh của người khác",
                    listOf("誤會", "體諒", "放棄", "緊張"), 1,
                    "理解他人的困難叫「體諒」。",
                    "「體諒」 nghĩa là thông cảm, cảm thông."
                )
            )
        ),

        // B1-6
        Lesson(
            id = "b1_l6",
            level = TocflLevel.B1,
            order = 6,
            titleZh = "飲食文化與健康習慣",
            titleVi = "Văn hóa ẩm thực & Lối sống khỏe",
            objectiveZh = "討論營養均衡、熬夜影響、食安觀念與「越⋯⋯越⋯⋯」。",
            objectiveVi = "Thảo luận dinh dưỡng cân bằng, tác hại thức khuya và cấu trúc 「越⋯⋯越⋯⋯」.",
            vocabList = listOf(
                VocabItem("v_b1_6_1", TocflLevel.B1, "b1_l6", "熬夜", "áoyè", "ㄠˊ ㄧㄝˋ", "離合詞 / V", "Thức khuya", "長期熬夜對肝不好。", "考試前不要一直熬夜，精神會變差。", "Kǎoshì qián bú yào yìzhí áoyè, jīngshén huì biàn chà.", "Trước kỳ thi đừng thức khuya mãi, tinh thần sẽ giảm sút."),
                VocabItem("v_b1_6_2", TocflLevel.B1, "b1_l6", "均衡", "jūnhéng", "ㄐㄩㄣ ㄏㄥˊ", "形 / Adj", "Cân bằng", "營養均衡（dinh dưỡng cân bằng）。", "三餐要注意飲食均衡，多吃蔬菜水果。", "Sāncān yào zhùyì yǐnshí jūnhéng, duō chī shūcài shuǐguǒ.", "Ba bữa cần chú ý ăn uống cân bằng, ăn nhiều rau quả."),
                VocabItem("v_b1_6_3", TocflLevel.B1, "b1_l6", "壓力", "yālì", "ㄧㄚ ㄌㄧˋ", "名 / N", "Áp lực / Stress", "工作壓力、減輕壓力。", "聽輕鬆的音樂能幫助減輕生活壓力。", "Tīng qīngsōng de yīnyuè néng bāngzhù jiǎnqīng shēnghuó yālì.", "Nghe nhạc nhẹ nhàng giúp giảm áp lực cuộc sống."),
                VocabItem("v_b1_6_4", TocflLevel.B1, "b1_l6", "油膩", "yóunì", "ㄧㄡˊ ㄋㄧˋ", "形 / Adj", "Béo ngấy / Nhiều dầu mỡ", "夜市炸物比較油膩。", "最近吃得太油膩，我想喝點清淡的湯。", "Zuìjìn chī de tài yóunì, wǒ xiǎng hē diǎn qīngdàn de tāng.", "Dạo này ăn hơi nhiều dầu mỡ, tôi muốn uống chút canh thanh đạm."),
                VocabItem("v_b1_6_5", TocflLevel.B1, "b1_l6", "改善", "gǎishàn", "ㄍㄞˇ ㄕㄢˋ", "動 / V", "Cải thiện", "改善睡眠品質。", "養成早睡習慣後，我的健康改善很多。", "Yǎngchéng zǎoshuì xíguàn hòu, wǒ de jiànkāng gǎishàn hěn duō.", "Sau khi rèn thói quen ngủ sớm, sức khỏe tôi cải thiện nhiều."),
                VocabItem("v_b1_6_6", TocflLevel.B1, "b1_l6", "效果", "xiàoguǒ", "ㄒㄧㄠˋ ㄍㄨㄛˇ", "名 / N", "Hiệu quả / Tác dụng", "很有效果。", "每天快走半小時，瘦身效果不錯。", "Měitiān kuàizǒu bàn xiǎoshí, shòushēn xiàoguǒ búcuò.", "Đi bộ nhanh nửa tiếng mỗi ngày, hiệu quả giảm cân khá tốt."),
                VocabItem("v_b1_6_7", TocflLevel.B1, "b1_l6", "避免", "bìmiǎn", "ㄅㄧˋ ㄇㄧㄢˇ", "動 / V", "Tránh / Phòng tránh", "避免發生危險。", "睡前最好避免喝濃茶或咖啡。", "Shuìqián zuìhǎo bìmiǎn hē nóngchá huò kāfēi.", "Trước khi ngủ tốt nhất tránh uống trà đặc hay cà phê.")
            ),
            grammarList = listOf(
                GrammarPoint(
                    id = "g_b1_6_1", level = TocflLevel.B1, lessonId = "b1_l6",
                    pattern = "越 A，越 B",
                    titleVi = "Càng... càng... (越來越 / 越A越B)",
                    explanationZh = "表達兩個情況成正比連動變化。單純隨時間變化時用「越來越 + Adj/V」。",
                    explanationVi = "Diễn tả hai yếu tố cùng tăng/giảm. Lưu ý: nếu chỉ một vế theo thời gian thì dùng 「越來越」.",
                    tipVi = "Không bao giờ thêm 「很」 sau 「越」! Sai: 「越學越很難」 ❌.",
                    examples = listOf(
                        GrammarExample("漢字越寫越順手，越學越有興趣。", "Hànzì yuè xiě yuè shùnshǒu, yuè xué yuè yǒu xìngqù.", "Chữ Hán càng viết càng quen tay, càng học càng thấy thích."),
                        GrammarExample("手搖飲喝得越少，身體越健康。", "Shǒuyáoyǐn hē de yuè shǎo, shēntǐ yuè jiànkāng.", "Trà sữa uống càng ít thì cơ thể càng khỏe.")
                    )
                )
            ),
            quizList = listOf(
                QuizQuestion("q_b1_6_1", TocflLevel.B1, "b1_l6", "文法選擇", "Chọn câu đúng", null,
                    "醫生建議我：（　）常熬夜，精神就（　）容易變差。",
                    "Diễn tả sự biến đổi tỷ lệ thuận",
                    listOf("越⋯⋯越", "雖然⋯⋯但是", "除非⋯⋯否則", "不但⋯⋯而且"), 0,
                    "表示熬夜次數與精神變差連動，用「越⋯⋯越」。",
                    "「越⋯⋯越」 = càng... càng..."
                ),
                QuizQuestion("q_b1_6_2", TocflLevel.B1, "b1_l6", "詞彙填空", "Điền từ vựng", null,
                    "為了（　）腸胃不舒服，晚上最好少吃炸雞等太油膩的食物。",
                    "Hành động phòng tránh trước điều không tốt",
                    listOf("鼓勵", "避免", "改善", "習慣"), 1,
                    "預先防止不良情況發生用「避免」。",
                    "「避免」 nghĩa là tránh."
                )
            )
        ),

        // B1-7
        Lesson(
            id = "b1_l7",
            level = TocflLevel.B1,
            order = 7,
            titleZh = "媒體新聞與社群網路",
            titleVi = "Tin tức & Mạng xã hội",
            objectiveZh = "理解新聞報導常見詞彙、假訊息辨識及「根據⋯⋯」表達。",
            objectiveVi = "Đọc hiểu tin tức ngắn, nhận biết tin giả và dùng 「根據」.",
            vocabList = listOf(
                VocabItem("v_b1_7_1", TocflLevel.B1, "b1_l7", "報導", "bàodǎo", "ㄅㄠˋ ㄉㄠˇ", "動・名 / V, N", "Đưa tin / Bản tin", "新聞報導。", "根據新聞報導，明天東北季風會增強。", "Gēnjù xīnwén bàodǎo, míngtiān dōngběi jìfēng huì zēngqiáng.", "Theo bản tin thời sự, gió mùa đông bắc ngày mai sẽ mạnh lên."),
                VocabItem("v_b1_7_2", TocflLevel.B1, "b1_l7", "資訊", "zīxùn", "ㄗ ㄒㄩㄣˋ", "名 / N", "Thông tin (chuẩn Đài Loan)", "中國大陸多說「信息」，台灣常用「資訊」。", "網路上的資訊很多，要小心查證。", "Wǎnglù shàng de zīxùn hěn duō, yào xiǎoxīn cházhèng.", "Thông tin trên mạng rất nhiều, cần cẩn thận kiểm chứng."),
                VocabItem("v_b1_7_3", TocflLevel.B1, "b1_l7", "查證", "cházhèng", "ㄔㄚˊ ㄓㄥˋ", "動 / V", "Kiểm chứng / Xác minh", "事實查核。", "轉傳消息前，應該先查證是否屬實。", "Zhuǎnchuán xiāoxi qián, yīnggāi xiān cházhèng shìfǒu shǔshí.", "Trước khi chia sẻ tin, nên kiểm chứng xem có đúng sự thật không."),
                VocabItem("v_b1_7_4", TocflLevel.B1, "b1_l7", "影片", "yǐngpiàn", "ㄧㄥˇ ㄆㄧㄢˋ", "名 / N", "Video / Clip (chuẩn Đài Loan)", "台灣稱「影片」，不說「視頻」。", "這支教學影片在網路上非常受歡迎。", "Zhè zhī jiàoxué yǐngpiàn zài wǎnglù shàng fēicháng shòu huānyíng.", "Video giảng dạy này trên mạng rất được yêu thích."),
                VocabItem("v_b1_7_5", TocflLevel.B1, "b1_l7", "分享", "fēnxiǎng", "ㄈㄣ ㄒㄧㄤˇ", "動 / V", "Chia sẻ", "分享心得、分享貼文。", "歡迎大家留言分享你的學習方法。", "Huānyíng dàjiā liúyán fēnxiǎng nǐ de xuéxí fāngfǎ.", "Mời mọi người bình luận chia sẻ phương pháp học."),
                VocabItem("v_b1_7_6", TocflLevel.B1, "b1_l7", "留言", "liúyán", "ㄌㄧㄡˊ ㄧㄢˊ", "離合詞 / V", "Bình luận / Để lại lời nhắn", "底下留言。", "有人在你的貼文下面留言問問題。", "Yǒu rén zài nǐ de tiēwén xiàmiàn liúyán wèn wèntí.", "Có người bình luận hỏi dưới bài đăng của bạn.")
            ),
            grammarList = listOf(
                GrammarPoint(
                    id = "g_b1_7_1", level = TocflLevel.B1, lessonId = "b1_l7",
                    pattern = "根據 + 來源，⋯⋯",
                    titleVi = "Trích dẫn nguồn tin với 「根據」",
                    explanationZh = "表示資訊、數據或結論的依據，常見於新聞、報告與考試閱讀題。",
                    explanationVi = "Tương đương 'theo... / căn cứ vào...'. Rất hay mở đầu câu hỏi đọc hiểu TOCFL.",
                    tipVi = "Ví dụ kinh điển: 「根據這篇短文，下列何者正確？」",
                    examples = listOf(
                        GrammarExample("根據氣象局資料，本週降雨機率高達八成。", "Gēnjù qìxiàngjú zīliào, běn zhōu jiàngyǔ jīlǜ gāodá bā chéng.", "Theo dữ liệu cục khí tượng, xác suất mưa tuần này lên đến 80%."),
                        GrammarExample("根據調查，越來越多年輕人習慣線上看新聞。", "Gēnjù diàochá, yuèláiyuè duō niánqīngrén xíguàn xiànshàng kàn xīnwén.", "Theo khảo sát, ngày càng nhiều bạn trẻ quen đọc tin online.")
                    )
                )
            ),
            quizList = listOf(
                QuizQuestion("q_b1_7_1", TocflLevel.B1, "b1_l7", "台灣用語", "Từ vựng chuẩn Đài Loan", null,
                    "在 YouTube 上看到很棒的華語教學 video，台灣人稱為（　）。",
                    "Lưu ý từ vựng Đài Loan khác Đại lục",
                    listOf("影片", "節目", "錄音", "海報"), 0,
                    "台灣標準用語把 video 稱作「影片」。",
                    "Ở Đài Loan video gọi là 「影片」 (không gọi 視頻)."
                ),
                QuizQuestion("q_b1_7_2", TocflLevel.B1, "b1_l7", "閱讀理解", "Đọc hiểu ngắn",
                    "社群媒體上常出現未經證實的假訊息，專家呼籲民眾在按分享之前務必先透過可靠來源查證。",
                    "專家建議民眾怎麼做？", "Đọc hành động trước khi nhấn chia sẻ",
                    listOf("看到就立刻轉傳", "先確認消息來源是否真實", "完全不要使用網路", "每天只看娛樂影片"), 1,
                    "文章強調在分享前應先「查證」。",
                    "Chuyên gia khuyên nên kiểm chứng nguồn tin trước khi chia sẻ."
                )
            )
        ),

        // B1-8
        Lesson(
            id = "b1_l8",
            level = TocflLevel.B1,
            order = 8,
            titleZh = "消費維權與退換貨",
            titleVi = "Quyền lợi người tiêu dùng & Đổi trả hàng",
            objectiveZh = "能溝通商品瑕疵、辦理退換貨並看懂保固與鑑賞期說明。",
            objectiveVi = "Trao đổi khi hàng lỗi, yêu cầu đổi trả và hiểu điều khoản bảo hành tại Đài Loan.",
            vocabList = listOf(
                VocabItem("v_b1_8_1", TocflLevel.B1, "b1_l8", "退貨", "tuìhuò", "ㄊㄨㄟˋ ㄏㄨㄛˋ", "離合詞 / V", "Trả hàng hoàn tiền", "台灣網購一般享七天鑑賞期。", "衣服尺寸不合，我打算寄回去退貨。", "Yīfu chǐcùn bùhé, wǒ dǎsuàn jì huíqù tuìhuò.", "Áo không vừa size, tôi định gửi lại để trả hàng."),
                VocabItem("v_b1_8_2", TocflLevel.B1, "b1_l8", "瑕疵", "xiácī", "ㄒㄧㄚˊ ㄘ", "名 / N", "Lỗi / Khuyết tật sản phẩm", "商品瑕疵可免費更換。", "我剛拆封就發現螢幕有一點瑕疵。", "Wǒ gāng chāifēng jiù fāxiàn yíngmù yǒu yìdiǎn xiácī.", "Vừa mở hộp tôi đã thấy màn hình hơi bị lỗi."),
                VocabItem("v_b1_8_3", TocflLevel.B1, "b1_l8", "保固", "bǎogù", "ㄅㄠˇ ㄍㄨˋ", "名・動 / N, V", "Bảo hành (chuẩn Đài Loan)", "原廠保固一年。", "這台筆電提供兩年的免費維修保固。", "Zhè tái bǐdiàn tígōng liǎng nián de miǎnfèi wéixiū bǎogù.", "Chiếc laptop này bảo hành sửa chữa miễn phí 2 năm."),
                VocabItem("v_b1_8_4", TocflLevel.B1, "b1_l8", "發票證明", "fāpiào zhèngmíng", "ㄈㄚ ㄆㄧㄠˋ ㄓㄥˋ ㄇㄧㄥˊ", "名 / N", "Hóa đơn chứng từ mua hàng", "退換貨必備發票。", "辦理退換貨時必須帶著發票證明。", "Bànlǐ tuìhuànhuò shí bìxū dàizhe fāpiào zhèngmíng.", "Khi đổi trả hàng bắt buộc phải mang hóa đơn."),
                VocabItem("v_b1_8_5", TocflLevel.B1, "b1_l8", "退款", "tuìkuǎn", "ㄊㄨㄟˋ ㄎㄨㄢˇ", "離合詞 / V", "Hoàn tiền", "五個工作天內退款。", "店家承諾在七天內完成退款。", "Diànjiā chéngnuò zài qī tiān nèi wánchéng tuìkuǎn.", "Cửa hàng cam kết hoàn tiền trong vòng 7 ngày."),
                VocabItem("v_b1_8_6", TocflLevel.B1, "b1_l8", "客服", "kèfú", "ㄎㄜˋ ㄈㄨˊ", "名 / N", "Chăm sóc khách hàng", "聯絡客服。", "若訂單有問題，請直接聯繫線上客服。", "Ruò dìngdān yǒu wèntí, qǐng zhíjiē liánxì xiànshàng kèfú.", "Nếu đơn hàng có vấn đề, xin liên hệ CSKH trực tuyến.")
            ),
            grammarList = listOf(
                GrammarPoint(
                    id = "g_b1_8_1", level = TocflLevel.B1, lessonId = "b1_l8",
                    pattern = "除了⋯⋯(以外)，還／也⋯⋯",
                    titleVi = "Ngoài ra... còn... (除了⋯⋯以外)",
                    explanationZh = "「除了 A 以外，還 B」表示加上另一項；「除了 A 以外，都 B」表示排除 A。",
                    explanationVi = "Lưu ý phân biệt: đi với 「還/也」 là THÊM VÀO; đi với 「都」 là LOẠI TRỪ!",
                    tipVi = "Đọc kỹ câu hỏi TOCFL xem vế sau là 「還」 hay 「都」!",
                    examples = listOf(
                        GrammarExample("除了發票以外，還要保留原本的外包裝。", "Chúle fāpiào yǐwài, hái yào bǎoliú yuánběn de wài bāozhuāng.", "Ngoài hóa đơn ra, còn phải giữ lại hộp bao bì gốc."),
                        GrammarExample("除了星期一公休以外，每天都有營業。", "Chúle xīngqīyī gōngxiū yǐwài, měitiān dōu yǒu yíngyè.", "Ngoại trừ thứ Hai nghỉ, ngày nào cũng mở cửa.")
                    )
                )
            ),
            quizList = listOf(
                QuizQuestion("q_b1_8_1", TocflLevel.B1, "b1_l8", "文法辨析", "Phân biệt 除了⋯⋯還 / 都", null,
                    "這家店（　）退換貨（　），也提供一年免費維修保固。",
                    "Hai dịch vụ được bổ sung thêm cho nhau",
                    listOf("除了⋯⋯以外", "因為⋯⋯所以", "雖然⋯⋯但是", "如果⋯⋯就"), 0,
                    "「除了⋯⋯以外，也⋯⋯」表達疊加兩項服務。",
                    "「除了⋯⋯以外，也」 diễn tả 'ngoài... còn có...'."
                ),
                QuizQuestion("q_b1_8_2", TocflLevel.B1, "b1_l8", "詞彙填空", "Điền từ vựng", null,
                    "新買的耳機左邊沒有聲音，屬於產品（　），可以免費更換。",
                    "Lỗi kỹ thuật từ nhà sản xuất",
                    listOf("保固", "瑕疵", "期限", "證件"), 1,
                    "商品本身的缺陷稱為「瑕疵」。",
                    "「瑕疵」 nghĩa là lỗi/khuyết tật sản phẩm."
                )
            )
        ),

        // B1-9
        Lesson(
            id = "b1_l9",
            level = TocflLevel.B1,
            order = 9,
            titleZh = "規劃留學與職涯方向",
            titleVi = "Du học & Định hướng nghề nghiệp",
            objectiveZh = "談論申請科系、目標設定、克服困難與表達條件「只要⋯⋯就⋯⋯」。",
            objectiveVi = "Thảo luận ngành học, mục tiêu, vượt khó khăn và câu điều kiện 「只要⋯⋯就⋯⋯」.",
            vocabList = listOf(
                VocabItem("v_b1_9_1", TocflLevel.B1, "b1_l9", "科系", "kēxì", "ㄎㄜ ㄒㄧˋ", "名 / N", "Ngành học / Khoa", "資工系、企管系、華語系。", "你未來想申請大學的哪一個科系？", "Nǐ wèilái xiǎng shēnqǐng dàxué de nǎ yí gè kēxì?", "Tương lai bạn muốn đăng ký ngành nào ở đại học?"),
                VocabItem("v_b1_9_2", TocflLevel.B1, "b1_l9", "目標", "mùbiāo", "ㄇㄨˋ ㄅㄧㄠ", "名 / N", "Mục tiêu", "設定目標、達成目標。", "我今年的目標是考過 TOCFL B2。", "Wǒ jīnnián de mùbiāo shì kǎoguò TOCFL B2.", "Mục tiêu năm nay của tôi là thi đỗ TOCFL B2."),
                VocabItem("v_b1_9_3", TocflLevel.B1, "b1_l9", "克服", "kèfú", "ㄎㄜˋ ㄈㄨˊ", "動 / V", "Vượt qua / Khắc phục", "克服困難、克服緊張。", "只要肯練習，就能克服寫漢字的困難。", "Zhǐyào kěn liànxí, jiù néng kèfú xiě Hànzì de kùnnán.", "Chỉ cần chịu khó luyện tập, sẽ vượt qua khó khăn viết chữ Hán."),
                VocabItem("v_b1_9_4", TocflLevel.B1, "b1_l9", "優勢", "yōushì", "ㄧㄡ ㄕˋ", "名 / N", "Lợi thế / Ưu thế", "雙語優勢。", "會說越語和華語在台商企業是很大優勢。", "Huì shuō Yuèyǔ hé Huáyǔ zài Táishāng qǐyè shì hěn dà yōushì.", "Biết tiếng Việt và tiếng Hoa là lợi thế lớn tại doanh nghiệp Đài Loan."),
                VocabItem("v_b1_9_5", TocflLevel.B1, "b1_l9", "機會", "jīhuì", "ㄐㄧ ㄏㄨㄟˋ", "名 / N", "Cơ hội", "工作機會、把握機會。", "在台灣實習是非常難得的學習機會。", "Zài Táiwān shíxí shì fēicháng nándé de xuéxí jīhuì.", "Thực tập ở Đài Loan là cơ hội học hỏi rất hiếm có."),
                VocabItem("v_b1_9_6", TocflLevel.B1, "b1_l9", "決定", "juédìng", "ㄐㄩㄝˊ ㄉㄧㄥˋ", "動・名 / V, N", "Quyết định", "做決定。", "畢業後他決定先留在台北工作兩年。", "Bìyè hòu tā juédìng xiān liú zài Táiběi gōngzuò liǎng nián.", "Sau khi tốt nghiệp anh ấy quyết định ở lại Đài Bắc làm 2 năm.")
            ),
            grammarList = listOf(
                GrammarPoint(
                    id = "g_b1_9_1", level = TocflLevel.B1, lessonId = "b1_l9",
                    pattern = "只要 A，就 B",
                    titleVi = "Điều kiện đủ 「只要⋯⋯就⋯⋯」 (chỉ cần... là...)",
                    explanationZh = "表達達成 B 只需要滿足條件 A，語氣積極正向。",
                    explanationVi = "Tương đương 'chỉ cần... thì sẽ...'. Đối lập với 「只有⋯⋯才⋯⋯」 (chỉ có... mới...).",
                    tipVi = "Phân biệt: 「只要努力就會進步」 (khích lệ) vs 「只有報名才能考試」 (điều kiện bắt buộc duy nhất).",
                    examples = listOf(
                        GrammarExample("只要每天背十個單字，三個月就很有感。", "Zhǐyào měitiān bèi shí gè dānzì, sān gè yuè jiù hěn yǒugǎn.", "Chỉ cần thuộc 10 từ mỗi ngày, 3 tháng sẽ thấy hiệu quả rõ rệt."),
                        GrammarExample("只要有心學習，什麼時候開始都不晚。", "Zhǐyào yǒuxīn xuéxí, shénme shíhòu kāishǐ dōu bù wǎn.", "Chỉ cần có tâm học hỏi, bắt đầu lúc nào cũng không muộn.")
                    )
                )
            ),
            quizList = listOf(
                QuizQuestion("q_b1_9_1", TocflLevel.B1, "b1_l9", "文法選擇", "Chọn cặp liên từ đúng", null,
                    "（　）你願意堅持練習聽力與閱讀，（　）一定能順利通過考試。",
                    "Câu điều kiện khích lệ: chỉ cần... thì sẽ...",
                    listOf("雖然⋯⋯但是", "只要⋯⋯就", "只有⋯⋯就", "不管⋯⋯卻"), 1,
                    "「只要⋯⋯就」表達充分條件，語氣正向鼓勵。",
                    "Dùng 「只要⋯⋯就」 (chỉ cần... thì sẽ...)."
                ),
                QuizQuestion("q_b1_9_2", TocflLevel.B1, "b1_l9", "詞彙填空", "Điền từ vựng", null,
                    "剛來台灣時我常聽不懂台語口音，但現在已經慢慢（　）這個問題了。",
                    "Giải quyết/vượt qua được một khó khăn",
                    listOf("決定", "克服", "放棄", "申請"), 1,
                    "戰勝困難或障礙稱為「克服」。",
                    "「克服」 nghĩa là vượt qua, khắc phục."
                )
            )
        ),

        // B1-10
        Lesson(
            id = "b1_l10",
            level = TocflLevel.B1,
            order = 10,
            titleZh = "緊急應變與防災常識",
            titleVi = "Ứng phó khẩn cấp & Phòng chống thiên tai",
            objectiveZh = "看懂台灣地震、颱風警報用語及緊急電話（119、110）。",
            objectiveVi = "Hiểu cảnh báo động đất, bão ở Đài Loan và số khẩn cấp 119, 110.",
            vocabList = listOf(
                VocabItem("v_b1_10_1", TocflLevel.B1, "b1_l10", "地震", "dìzhèn", "ㄉㄧˋ ㄓㄣˋ", "名・動 / N, V", "Động đất", "口訣：趴下、掩護、穩住。", "台灣位於地震帶，平時要有防災準備。", "Táiwān wèiyú dìzhèndài, píngshí yào yǒu fángzāi zhǔnbèi.", "Đài Loan nằm trên vành đai động đất, cần chuẩn bị phòng tai nạn."),
                VocabItem("v_b1_10_2", TocflLevel.B1, "b1_l10", "避難", "bìnàn", "ㄅㄧˋ ㄋㄢˋ", "動 / V", "Tránh nạn / Lánh nạn", "避難包（túi thoát hiểm）。", "地震時先在原地保護頭部，再前往空曠處避難。", "Dìzhèn shí xiān zài yuándì bǎohù tóubù, zài qiánwǎng kōngkuàngchù bìnàn.", "Khi động đất bảo vệ đầu tại chỗ trước, sau đó ra nơi thoáng."),
                VocabItem("v_b1_10_3", TocflLevel.B1, "b1_l10", "救護車", "jiùhùchē", "ㄐㄧㄡˋ ㄏㄨˋ ㄔㄜ", "名 / N", "Xe cứu thương (gọi 119)", "火警與救護撥 119，報警撥 110。", "有人昏倒了，快打 119 叫救護車！", "Yǒu rén hūndǎo le, kuài dǎ 119 jiào jiùhùchē!", "Có người ngất rồi, mau gọi 119 gọi xe cứu thương!"),
                VocabItem("v_b1_10_4", TocflLevel.B1, "b1_l10", "停電", "tíngdiàn", "ㄊㄧㄥˊ ㄉㄧㄢˋ", "離合詞 / V", "Mất điện / Cúp điện", "颱風時可能停水停電。", "昨晚颱風太強，附近有幾個小時停電。", "Zuówǎn táifēng tài qiáng, fùjìn yǒu jǐ gè xiǎoshí tíngdiàn.", "Tối qua bão mạnh quá, khu này bị mất điện mấy tiếng."),
                VocabItem("v_b1_10_5", TocflLevel.B1, "b1_l10", "注意", "zhùyì", "ㄓㄨˋ ㄧˋ", "動 / V", "Chú ý / Cẩn trọng", "注意安全。", "豪雨期間請隨時注意山區土石流警報。", "Háoyǔ qījiān qǐng suíshí zhùyì shānqū tǔshíliú jǐngbào.", "Mùa mưa lớn xin luôn chú ý cảnh báo sạt lở vùng núi."),
                VocabItem("v_b1_10_6", TocflLevel.B1, "b1_l10", "警報", "jǐngbào", "ㄐㄧㄥˇ ㄅㄠˋ", "名 / N", "Cảnh báo / Báo động", "國家級警報簡訊。", "我的手機剛剛響起了地震警報。", "Wǒ de shǒujī gānggāng xiǎngqǐ le dìzhèn jǐngbào.", "Điện thoại tôi vừa kêu chuông cảnh báo động đất.")
            ),
            grammarList = listOf(
                GrammarPoint(
                    id = "g_b1_10_1", level = TocflLevel.B1, lessonId = "b1_l10",
                    pattern = "萬一⋯⋯，就⋯⋯",
                    titleVi = "Lỡ như / Phòng khi... 「萬一」",
                    explanationZh = "表示發生機率較低、但需要事先防範的不利假設狀況。",
                    explanationVi = "Tương đương 'lỡ như / nhỡ đâu...' (tình huống xấu ít xảy ra nhưng cần đề phòng).",
                    tipVi = "Khác 「如果」: 「萬一」 chỉ dùng cho tình huống bất lợi/rủi ro.",
                    examples = listOf(
                        GrammarExample("萬一遇到停電，手電筒就能派上用場。", "Wànyī yùdào tíngdiàn, shǒudiàntǒng jiù néng pàishàng yòngchǎng.", "Lỡ như gặp cúp điện, đèn pin sẽ dùng được ngay."),
                        GrammarExample("萬一護照遺失了，要立刻報警並聯絡辦事處。", "Wànyī hùzhào yíshī le, yào lìkè bàojǐng bìng liánxì bànshìchù.", "Nhỡ đâu mất hộ chiếu, phải báo cảnh sát và liên hệ văn phòng ngay.")
                    )
                )
            ),
            quizList = listOf(
                QuizQuestion("q_b1_10_1", TocflLevel.B1, "b1_l10", "生活常識", "Kiến thức đời sống Đài Loan", null,
                    "在台灣如果遇到緊急疾病需要叫救護車，應該撥打哪一個號碼？",
                    "Số khẩn cấp y tế & cứu hỏa tại Đài Loan",
                    listOf("110", "119", "165", "1999"), 1,
                    "台灣消防與救護電話是 119；報警是 110；反詐騙是 165。",
                    "Gọi xe cứu thương/cứu hỏa tại Đài Loan bấm số 119."
                ),
                QuizQuestion("q_b1_10_2", TocflLevel.B1, "b1_l10", "文法選擇", "Chọn từ liên kết", null,
                    "你出門最好把備用鑰匙帶在身上，（　）忘記鎖門還打得開。",
                    "Dùng cho giả thiết bất lợi ít mong muốn",
                    listOf("雖然", "萬一", "既然", "即使"), 1,
                    "表示預想低機率的不利狀況用「萬一」。",
                    "「萬一」 mang nghĩa 'phòng khi / lỡ như'."
                )
            )
        )
    )
}
