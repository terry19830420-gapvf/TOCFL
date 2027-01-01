package com.example.data.curriculum

import com.example.data.model.GrammarExample
import com.example.data.model.GrammarPoint
import com.example.data.model.Lesson
import com.example.data.model.QuizQuestion
import com.example.data.model.TocflLevel
import com.example.data.model.VocabItem

object A2ExtraCurriculum {

    val lessons: List<Lesson> = listOf(
        // A2-4
        Lesson(
            id = "a2_l4",
            level = TocflLevel.A2,
            order = 4,
            titleZh = "銀行開戶與郵局寄信",
            titleVi = "Ngân hàng & Bưu điện tại Đài Loan",
            objectiveZh = "能辦理領錢、換匯、寄包裹，看懂郵局與 ATM 常見詞彙。",
            objectiveVi = "Biết cách rút tiền, đổi ngoại tệ, gửi bưu kiện ở ngân hàng và bưu điện Đài Loan.",
            vocabList = listOf(
                VocabItem("v_a2_4_1", TocflLevel.A2, "a2_l4", "郵局", "yóujú", "ㄧㄡˊ ㄐㄩˊ", "名 / N", "Bưu điện (Đài Loan cũng dùng để mở tài khoản!)", "台灣學生常在郵局開戶存錢。", "我要去郵局寄包裹回越南。", "Wǒ yào qù yóujú jì bāoguǒ huí Yuènán.", "Tôi muốn đến bưu điện gửi kiện hàng về Việt Nam."),
                VocabItem("v_a2_4_2", TocflLevel.A2, "a2_l4", "包裹", "bāoguǒ", "ㄅㄠ ㄍㄨㄛˇ", "名 / N", "Bưu kiện / Kiện hàng", "寄包裹、收包裹。", "媽媽從家鄉寄了一個包裹給我。", "Māma cóng jiāxiāng jì le yí gè bāoguǒ gěi wǒ.", "Mẹ từ quê gửi một kiện hàng cho tôi."),
                VocabItem("v_a2_4_3", TocflLevel.A2, "a2_l4", "領錢", "lǐngqián", "ㄌㄧㄥˇ ㄑㄧㄢˊ", "離合詞 / V", "Rút tiền", "台灣多說「領錢」或「提款」。", "超商裡面通常都有提款機可以領錢。", "Chāoshāng lǐmiàn tōngcháng dōu yǒu tíkuǎnjī kěyǐ lǐngqián.", "Trong cửa hàng tiện lợi thường có máy ATM để rút tiền."),
                VocabItem("v_a2_4_4", TocflLevel.A2, "a2_l4", "帳號", "zhànghào", "ㄓㄤˋ ㄏㄠˋ", "名 / N", "Số tài khoản (hoặc tên đăng nhập)", "銀行帳號、轉帳。", "請給我你的銀行帳號，我轉錢給你。", "Qǐng gěi wǒ nǐ de yínháng zhànghào, wǒ zhuǎnqián gěi nǐ.", "Cho tôi xin số tài khoản ngân hàng, tôi chuyển tiền cho bạn."),
                VocabItem("v_a2_4_5", TocflLevel.A2, "a2_l4", "護照", "hùzhào", "ㄏㄨˋ ㄓㄠˋ", "名 / N", "Hộ chiếu", "開戶與換錢時必帶證件。", "辦銀行帳戶需要帶護照和居留證。", "Bàn yínháng zhànghù xūyào dài hùzhào hé jūliúzhèng.", "Mở tài khoản ngân hàng cần mang hộ chiếu và thẻ cư trú."),
                VocabItem("v_a2_4_6", TocflLevel.A2, "a2_l4", "手續費", "shǒuxùfèi", "ㄕㄡˇ ㄒㄩˋ ㄈㄟˋ", "名 / N", "Phí giao dịch / Phí thủ tục", "跨行轉帳通常需要手續費。", "用這台機器跨行領錢要付十五元手續費。", "Yòng zhè tái jīqì kuàháng lǐngqián yào fù shíwǔ yuán shǒuxùfèi.", "Rút tiền liên ngân hàng bằng máy này mất 15 Đài tệ phí."),
                VocabItem("v_a2_4_7", TocflLevel.A2, "a2_l4", "地址", "dìzhǐ", "ㄉㄧˋ ㄓˇ", "名 / N", "Địa chỉ", "收件人地址、寄件人地址。", "請在這張單子上寫清楚越南的地址。", "Qǐng zài zhè zhāng dānzi shàng xiě qīngchu Yuènán de dìzhǐ.", "Xin hãy ghi rõ địa chỉ Việt Nam lên tờ phiếu này.")
            ),
            grammarList = listOf(
                GrammarPoint(
                    id = "g_a2_4_1", level = TocflLevel.A2, lessonId = "a2_l4",
                    pattern = "幫 + 對象 + V",
                    titleVi = "Nhờ vả / làm giúp ai đó bằng 「幫」",
                    explanationZh = "「幫」表示替別人做某件事，如「幫我寫一下地址」。口語非常高頻。",
                    explanationVi = "Dùng 「幫」 (giúp) để nhờ ai làm việc gì cho mình hoặc nói mình làm giúp người khác.",
                    tipVi = "Không nói 「寫地址給我」 khi muốn nói 'viết giúp tôi' — hãy nói 「幫我寫地址」.",
                    examples = listOf(
                        GrammarExample("小姐，可以幫我換零錢嗎？", "Xiǎojiě, kěyǐ bāng wǒ huàn língqián ma?", "Chị ơi, có thể đổi tiền lẻ giúp tôi không?"),
                        GrammarExample("郵局人員幫我檢查包裹有沒有超重。", "Yóujú rényuán bāng wǒ jiǎnchá bāoguǒ yǒu méiyǒu chāozhòng.", "Nhân viên bưu điện kiểm tra giúp tôi kiện hàng có quá cân không.")
                    )
                )
            ),
            quizList = listOf(
                QuizQuestion(
                    "q_a2_4_1", TocflLevel.A2, "a2_l4", "詞彙選擇", "Chọn từ vựng", null,
                    "我去銀行的 ATM 跨行（　）時，需要付五元的手續費。",
                    "Hành động rút tiền mặt ở cây ATM",
                    listOf("寄信", "領錢", "打卡", "加值"), 1,
                    "從銀行或超商 ATM 取現金稱為「領錢」。",
                    "Rút tiền tại ATM gọi là 「領錢」."
                ),
                QuizQuestion(
                    "q_a2_4_2", TocflLevel.A2, "a2_l4", "情境判斷", "Tình huống thực tế",
                    "店員：您要用現金還是轉帳？\n小華：我用轉帳，請給我您的（　）。",
                    "空格裡最適合填入哪個詞？",
                    "Muốn chuyển khoản cần xin thông tin gì?",
                    listOf("帳號", "護照", "天氣", "安全帽"), 0,
                    "轉帳必須知道對方的銀行「帳號」。",
                    "Chuyển khoản cần biết 「帳號」 (số tài khoản)."
                )
            )
        ),

        // A2-5
        Lesson(
            id = "a2_l5",
            level = TocflLevel.A2,
            order = 5,
            titleZh = "餐廳訂位與飲食偏好",
            titleVi = "Đặt bàn nhà hàng & Khẩu vị",
            objectiveZh = "會打電話訂位、說明忌口（不吃辣、素食）及表達餐點感受。",
            objectiveVi = "Gọi điện đặt bàn, nói khẩu vị (không ăn cay, ăn chay) và khen món ăn.",
            vocabList = listOf(
                VocabItem("v_a2_5_1", TocflLevel.A2, "a2_l5", "訂位", "dìngwèi", "ㄉㄧㄥˋ ㄨㄟˋ", "離合詞 / V", "Đặt bàn trước", "熱門餐廳週末一定要先訂位。", "請問今天晚上七點可以訂位嗎？", "Qǐngwèn jīntiān wǎnshang qī diǎn kěyǐ dìngwèi ma?", "Xin hỏi tối nay 7 giờ có thể đặt bàn không ạ?"),
                VocabItem("v_a2_5_2", TocflLevel.A2, "a2_l5", "吃素", "chīsù", "ㄔ ㄙㄨˋ", "離合詞 / V", "Ăn chay", "台灣素食餐廳選擇非常多（素食：món chay）。", "我朋友吃素，可以幫我們推薦素食嗎？", "Wǒ péngyou chīsù, kěyǐ bāng wǒmen tuījiàn sùshí ma?", "Bạn tôi ăn chay, có thể giới thiệu món chay giúp không?"),
                VocabItem("v_a2_5_3", TocflLevel.A2, "a2_l5", "排隊", "páiduì", "ㄆㄞˊ ㄉㄨㄟˋ", "離合詞 / V", "Xếp hàng", "台灣有名的早餐店常要排隊。", "這家小籠包太好吃了，每天都要排隊。", "Zhè jiā xiǎolóngbāo tài hǎochī le, měitiān dōu yào páiduì.", "Quán tiểu long bao này ngon quá, ngày nào cũng phải xếp hàng."),
                VocabItem("v_a2_5_4", TocflLevel.A2, "a2_l5", "結帳", "jiézhàng", "ㄐㄧㄝˊ ㄓㄤˋ", "離合詞 / V", "Thanh toán / Tính tiền", "台灣口語也說「買單」。", "服務生，不好意思，我們要結帳。", "Fúwùshēng, bù hǎoyìsi, wǒmen yào jiézhàng.", "Phục vụ ơi, làm phiền cho chúng tôi tính tiền."),
                VocabItem("v_a2_5_5", TocflLevel.A2, "a2_l5", "香菜", "xiāngcài", "ㄒㄧㄤ ㄘㄞˋ", "名 / N", "Ngò rí / Rau mùi", "點臭豆腐或麵線時常會問要不要加香菜。", "老闆，我的麵線不要加香菜，謝謝。", "Lǎobǎn, wǒ de miànxiàn bú yào jiā xiāngcài, xièxie.", "Chủ quán ơi, mì sợi của tôi đừng bỏ rau mùi nhé, cảm ơn."),
                VocabItem("v_a2_5_6", TocflLevel.A2, "a2_l5", "鹹", "xián", "ㄒㄧㄢˊ", "形 / Adj", "Mặn", "其他味道：酸（chua）、甜（ngọt）、苦（đắng）、辣（cay）。", "這個湯有一點太鹹了。", "Zhège tāng yǒu yìdiǎn tài xián le.", "Món canh này hơi bị mặn quá."),
                VocabItem("v_a2_5_7", TocflLevel.A2, "a2_l5", "推薦", "tuījiàn", "ㄊㄨㄟ ㄐㄧㄢˋ", "動 / V", "Giới thiệu / Gợi ý món ngon", "老闆推薦的招牌菜。", "請問你們店裡最推薦哪一道菜？", "Qǐngwèn nǐmen diàn lǐ zuì tuījiàn nǎ yí dào cài?", "Xin hỏi quán mình gợi ý nhất món nào ạ?")
            ),
            grammarList = listOf(
                GrammarPoint(
                    id = "g_a2_5_1", level = TocflLevel.A2, lessonId = "a2_l5",
                    pattern = "有一點 + (負面形容詞)",
                    titleVi = "Phân biệt 「有一點」 (hơi) và 「一點」 (một chút)",
                    explanationZh = "「有一點」放在形容詞前面，常表達不太滿意的感覺；「一點」放在形容詞或名詞後面。",
                    explanationVi = "「有一點」 đứng TRƯỚC tính từ (thường chê nhẹ: hơi mặn, hơi đắt); 「一點」 đứng SAU tính từ (rẻ hơn một chút).",
                    tipVi = "Sai: 「這道菜有一點好吃」. Đúng: 「這道菜有一點太辣」.",
                    examples = listOf(
                        GrammarExample("這杯咖啡有一點苦，我想加一點糖。", "Zhè bēi kāfēi yǒu yìdiǎn kǔ, wǒ xiǎng jiā yìdiǎn táng.", "Ly cà phê này hơi đắng, tôi muốn thêm chút đường."),
                        GrammarExample("這家餐廳的價錢有一點貴。", "Zhè jiā cāntīng de jiàqián yǒu yìdiǎn guì.", "Giá của nhà hàng này hơi đắt một chút.")
                    )
                )
            ),
            quizList = listOf(
                QuizQuestion(
                    "q_a2_5_1", TocflLevel.A2, "a2_l5", "文法選擇", "Chọn từ ngữ pháp", null,
                    "這盤炒飯（　）太鹹了，我喝了兩杯水。",
                    "Đứng trước tính từ diễn tả sự không hài lòng nhẹ",
                    listOf("一點", "有一點", "非常一點", "多一點"), 1,
                    "放在負面形容詞前表達輕微抱怨用「有一點」。",
                    "「有一點」 đứng trước tính từ mang ý 'hơi...'."
                ),
                QuizQuestion(
                    "q_a2_5_2", TocflLevel.A2, "a2_l5", "閱讀理解", "Đọc hiểu ngắn",
                    "餐廳公告：本店座位有限，假日用餐前請提前兩天電話訂位，以免現場久候。",
                    "如果星期六想去吃飯，應該怎麼做？",
                    "Đọc yêu cầu của thông báo vào ngày nghỉ",
                    listOf("星期六直接去就一定有位子", "星期四以前先打電話訂位", "不用排隊可以直接進去", "先付一半的錢"), 1,
                    "假日須提前兩天訂位，星期六往前兩天即星期四。",
                    "Thứ Bảy là ngày nghỉ, đặt trước 2 ngày tức là từ Thứ Năm."
                )
            )
        ),

        // A2-6
        Lesson(
            id = "a2_l6",
            level = TocflLevel.A2,
            order = 6,
            titleZh = "約見面與修改計畫",
            titleVi = "Hẹn gặp & Thay đổi lịch hẹn",
            objectiveZh = "能邀約朋友、禮貌改期與表達時間衝突。",
            objectiveVi = "Hẹn gặp bạn bè, xin dời lịch lịch sự và diễn tả lý do bận việc.",
            vocabList = listOf(
                VocabItem("v_a2_6_1", TocflLevel.A2, "a2_l6", "有空", "yǒukòng", "ㄧㄡˇ ㄎㄨㄥˋ", "形 / Adj", "Có thời gian rảnh", "反義詞為「沒空」（bận）。", "你這個星期五下午有空嗎？", "Nǐ zhège xīngqīwǔ xiàwǔ yǒukòng ma?", "Chiều thứ Sáu này bạn có rảnh không?"),
                VocabItem("v_a2_6_2", TocflLevel.A2, "a2_l6", "遲到", "chídào", "ㄔˊ ㄉㄠˋ", "動 / V", "Đến muộn / Đi trễ", "準時（zhǔnshí）為 đúng giờ。", "對不起，路上塞車，我可能會遲到十分鐘。", "Duìbuqǐ, lùshàng sāichē, wǒ kěnéng huì chídào shí fēnzhōng.", "Xin lỗi, trên đường kẹt xe, tôi có thể đến trễ 10 phút."),
                VocabItem("v_a2_6_3", TocflLevel.A2, "a2_l6", "塞車", "sāichē", "ㄙㄞ ㄔㄜ", "離合詞 / V", "Kẹt xe / Tắc đường (chuẩn Đài Loan)", "中國大陸說「堵車」，台灣說「塞車」。", "下班時間台北橋常常塞車。", "Xiàbān shíjiān Táiběiqiáo chángcháng sāichē.", "Giờ tan tầm cầu Đài Bắc thường bị kẹt xe."),
                VocabItem("v_a2_6_4", TocflLevel.A2, "a2_l6", "臨時", "línshí", "ㄌㄧㄣˊ ㄕˊ", "副・形 / Adv, Adj", "Đột xuất / Tạm thời", "臨時有事（có việc đột xuất）。", "我老闆臨時開會，我們可以改期嗎？", "Wǒ lǎobǎn línshí kāihuì, wǒmen kěyǐ gǎiqī ma?", "Sếp tôi họp đột xuất, chúng mình đổi ngày được không?"),
                VocabItem("v_a2_6_5", TocflLevel.A2, "a2_l6", "改天", "gǎitiān", "ㄍㄞˇ ㄊㄧㄢ", "名・副 / N, Adv", "Hôm khác / Khi khác", "台灣人婉拒邀約時的溫柔說法。", "今天真的太累了，改天再一起吃飯吧！", "Jīntiān zhēn de tài lèi le, gǎitiān zài yìqǐ chīfàn ba!", "Hôm nay mệt quá rồi, hôm khác cùng đi ăn nhé!"),
                VocabItem("v_a2_6_6", TocflLevel.A2, "a2_l6", "見面", "jiànmiàn", "ㄐㄧㄢˋ ㄇㄧㄢˋ", "離合詞 / V", "Gặp mặt", "約在捷運站見面。", "好久不見，這週六一起見面聊天吧！", "Hǎojiǔ bú jiàn, zhè zhōuliù yìqǐ jiànmiàn liáotiān ba!", "Lâu rồi không gặp, thứ Bảy này gặp nhau trò chuyện nhé!"),
                VocabItem("v_a2_6_7", TocflLevel.A2, "a2_l6", "出發", "chūfā", "ㄔㄨ ㄈㄚ", "動 / V", "Xuất phát / Lên đường", "準備出發了。", "我已經從家裡出發了，二十分鐘後到。", "Wǒ yǐjīng cóng jiālǐ chūfā le, èrshí fēnzhōng hòu dào.", "Tôi xuất phát từ nhà rồi, 20 phút nữa tới.")
            ),
            grammarList = listOf(
                GrammarPoint(
                    id = "g_a2_6_1", level = TocflLevel.A2, lessonId = "a2_l6",
                    pattern = "因為 A，所以 B",
                    titleVi = "Cặp liên từ nguyên nhân – kết quả 「因為⋯⋯所以⋯⋯」",
                    explanationZh = "「因為」引出原因，「所以」帶出結果，可同時出現也可單獨使用。",
                    explanationVi = "Tương đương 'vì... nên...'. Có thể dùng cả cặp hoặc chỉ dùng 「因為」 hay 「所以」.",
                    tipVi = "Giải thích lý do đến muộn: 「因為塞車，所以我遲到了。」",
                    examples = listOf(
                        GrammarExample("因為突然下大雨，所以我們取消了野餐。", "Yīnwèi tūrán xià dàyǔ, suǒyǐ wǒmen qǔxiāo le yěcān.", "Vì trời bỗng đổ mưa lớn nên chúng tôi hủy buổi dã ngoại."),
                        GrammarExample("因為我臨時要加班，今天沒辦法跟你吃飯。", "Yīnwèi wǒ línshí yào jiābān, jīntiān méi bànfǎ gēn nǐ chīfàn.", "Vì đột xuất phải tăng ca nên hôm nay không đi ăn với bạn được.")
                    )
                )
            ),
            quizList = listOf(
                QuizQuestion(
                    "q_a2_6_1", TocflLevel.A2, "a2_l6", "台灣用語", "Từ vựng Đài Loan", null,
                    "下班時間馬路上車子太多不能動，台灣人說（　）。",
                    "Cách gọi 'kẹt xe' chuẩn của Đài Loan",
                    listOf("塞車", "轉車", "開車", "停車"), 0,
                    "台灣標準用語為「塞車」。",
                    "Từ chuẩn tại Đài Loan là 「塞車」."
                ),
                QuizQuestion(
                    "q_a2_6_2", TocflLevel.A2, "a2_l6", "對話理解", "Hội thoại ngắn",
                    "A：今晚去看電影好嗎？\nB：真不好意思，我明天要考試，改天再約好嗎？",
                    "B 的意思是什麼？",
                    "「改天再約」 là cách từ chối lịch sự",
                    listOf("B 今晚會準時去", "B 今晚沒空想去別天", "B 不喜歡 A", "B 明天不考試了"), 1,
                    "「改天再約」表示今天無法參加，希望另外找時間。",
                    "「改天再約」 nghĩa là hôm nay bận, hẹn dịp khác."
                )
            )
        ),

        // A2-7
        Lesson(
            id = "a2_l7",
            level = TocflLevel.A2,
            order = 7,
            titleZh = "運動與休閒娛樂",
            titleVi = "Thể thao & Giải trí hằng ngày",
            objectiveZh = "描述運動習慣、比賽輸贏及表達做某事的程度（得字句）。",
            objectiveVi = "Diễn tả thói quen thể thao, thắng thua và bổ ngữ mức độ với 「得」.",
            vocabList = listOf(
                VocabItem("v_a2_7_1", TocflLevel.A2, "a2_l7", "比賽", "bǐsài", "ㄅㄧˇ ㄙㄞˋ", "名・動 / N, V", "Cuộc thi / Trận đấu", "籃球比賽、羽球比賽。", "這場羽球比賽非常精彩！", "Zhè chǎng yǔqiú bǐsài fēicháng jīngcǎi!", "Trận đấu cầu lông này vô cùng hấp dẫn!"),
                VocabItem("v_a2_7_2", TocflLevel.A2, "a2_l7", "健身房", "jiànshēnfáng", "ㄐㄧㄢˋ ㄕㄣ ㄈㄤˊ", "名 / N", "Phòng tập gym", "台灣許多社區都有運動中心。", "我每週去三次健身房跑步。", "Wǒ měi zhōu qù sān cì jiànshēnfáng pǎobù.", "Mỗi tuần tôi tới phòng gym chạy bộ 3 lần."),
                VocabItem("v_a2_7_3", TocflLevel.A2, "a2_l7", "游泳", "yóuyǒng", "ㄧㄡˊ ㄩㄥˇ", "離合詞 / V", "Bơi lội", "游得很快。", "夏天去游泳池游泳最舒服。", "Xiàtiān qù yóuyǒngchí yóuyǒng zuì shūfu.", "Mùa hè đi hồ bơi là dễ chịu nhất."),
                VocabItem("v_a2_7_4", TocflLevel.A2, "a2_l7", "贏", "yíng", "ㄧㄥˊ", "動 / V", "Thắng", "反義詞：輸（shū / thua）。", "我們隊昨天贏了比賽。", "Wǒmen duì zuótiān yíng le bǐsài.", "Đội chúng tôi hôm qua thắng trận rồi."),
                VocabItem("v_a2_7_5", TocflLevel.A2, "a2_l7", "習慣", "xíguàn", "ㄒㄧˊ ㄍㄨㄢˋ", "名・動 / N, V", "Thói quen / Quen với", "好習慣、習慣早起。", "我已經習慣台北的天氣了。", "Wǒ yǐjīng xíguàn Táiběi de tiānqì le.", "Tôi đã quen với thời tiết Đài Bắc rồi."),
                VocabItem("v_a2_7_6", TocflLevel.A2, "a2_l7", "放鬆", "fàngsōng", "ㄈㄤˋ ㄙㄨㄥ", "動・形 / V, Adj", "Thư giãn", "聽音樂很放鬆。", "週末去郊外走走可以放鬆心情。", "Zhōumò qù jiāowài zǒuzou kěyǐ fàngsōng xīnqíng.", "Cuối tuần đi ngoại ô giúp thư giãn tâm trạng."),
                VocabItem("v_a2_7_7", TocflLevel.A2, "a2_l7", "練習", "liànxí", "ㄌㄧㄢˋ ㄒㄧˊ", "動・名 / V, N", "Luyện tập", "練習說中文、練習寫漢字。", "每天練習聽力，進步會很快。", "Měitiān liànxí tīnglì, jìnbù huì hěn kuài.", "Luyện nghe mỗi ngày sẽ tiến bộ rất nhanh.")
            ),
            grammarList = listOf(
                GrammarPoint(
                    id = "g_a2_7_1", level = TocflLevel.A2, lessonId = "a2_l7",
                    pattern = "V + 得 + (程度副詞) + Adj",
                    titleVi = "Bổ ngữ trạng thái với 「得」 (nói/làm rất tốt)",
                    explanationZh = "評價某個動作做得怎麼樣時用「得」連接動詞和形容詞。若動詞有賓語需重複動詞（如：寫字寫得很漂亮）。",
                    explanationVi = "Dùng để khen/nhận xét cách làm hành động nào đó. Nhớ dùng chữ 「得」, KHÔNG dùng 「的」!",
                    tipVi = "Lỗi phổ biến: 「他說中文很流利」 ❌ -> 「他說中文說得很流利」 ✅.",
                    examples = listOf(
                        GrammarExample("他中文說得比以前流利多了。", "Tā Zhōngwén shuō de bǐ yǐqián liúlì duō le.", "Anh ấy nói tiếng Trung lưu loát hơn trước nhiều rồi."),
                        GrammarExample("你今天跑得非常快！", "Nǐ jīntiān pǎo de fēicháng kuài!", "Hôm nay bạn chạy nhanh thật đấy!")
                    )
                )
            ),
            quizList = listOf(
                QuizQuestion(
                    "q_a2_7_1", TocflLevel.A2, "a2_l7", "文法判斷", "Chọn cấu trúc đúng", null,
                    "下列哪一個句子使用「得」最正確？",
                    "Nhớ cấu trúc lặp động từ trước 「得」",
                    listOf("他寫漢字得很好。", "他寫漢字寫得很好。", "他得寫漢字很好。", "他寫很好漢字。"), 1,
                    "有賓語時須重複動詞：V + O + V + 得 + Adj。",
                    "Khi có tân ngữ (漢字), cần lặp lại động từ (寫) trước 「得」."
                ),
                QuizQuestion(
                    "q_a2_7_2", TocflLevel.A2, "a2_l7", "詞彙選擇", "Chọn từ vựng", null,
                    "這場籃球比賽我們學校表現很好，最後（　）了！",
                    "Kết quả tích cực khi chơi tốt",
                    listOf("輸", "贏", "忘", "哭"), 1,
                    "表現很好因此是「贏了比賽」。",
                    "「贏」 nghĩa là chiến thắng."
                )
            )
        ),

        // A2-8
        Lesson(
            id = "a2_l8",
            level = TocflLevel.A2,
            order = 8,
            titleZh = "旅行住宿與行李",
            titleVi = "Du lịch, Khách sạn & Hành lý",
            objectiveZh = "辦理飯店入住退房（Check-in/out）、寄放行李與確認交通票券。",
            objectiveVi = "Biết cách nhận/trả phòng khách sạn, gửi hành lý và kiểm tra vé tàu xe.",
            vocabList = listOf(
                VocabItem("v_a2_8_1", TocflLevel.A2, "a2_l8", "行李", "xínglǐ", "ㄒㄧㄥˊ ㄌㄧˇ", "名 / N", "Hành lý", "量詞為「件」。寄放行李（gửi hành lý）。", "我的行李有點重，可以請你幫忙嗎？", "Wǒ de xínglǐ yǒudiǎn zhòng, kěyǐ qǐng nǐ bāngmáng ma?", "Hành lý của tôi hơi nặng, nhờ bạn giúp được không?"),
                VocabItem("v_a2_8_2", TocflLevel.A2, "a2_l8", "飯店", "fàndiàn", "ㄈㄢˋ ㄉㄧㄢˋ", "名 / N", "Khách sạn (từ chuẩn Đài Loan!)", "注意：台灣「飯店」指 khách sạn，非 quán ăn。", "我們訂了一間靠近夜市的新飯店。", "Wǒmen dìng le yì jiān kàojìn yèshì de xīn fàndiàn.", "Chúng tôi đặt một khách sạn mới gần chợ đêm."),
                VocabItem("v_a2_8_3", TocflLevel.A2, "a2_l8", "退房", "tuìfáng", "ㄊㄨㄟˋ ㄈㄤˊ", "離合詞 / V", "Trả phòng (Check-out)", "入住（rùzhù）為 Check-in。", "請問早上十一點以前要退房嗎？", "Qǐngwèn zǎoshang shíyī diǎn yǐqián yào tuìfáng ma?", "Xin hỏi trước 11 giờ sáng phải trả phòng không?"),
                VocabItem("v_a2_8_4", TocflLevel.A2, "a2_l8", "高鐵", "Gāotiě", "ㄍㄠ ㄊㄧㄝˇ", "名 / N", "Tàu cao tốc Đài Loan (THSR)", "台北到高雄搭高鐵約一個半小時。", "搭高鐵去台中只要四十五分鐘。", "Dā Gāotiě qù Táizhōng zhǐ yào sìshíwǔ fēnzhōng.", "Đi tàu cao tốc đến Đài Trung chỉ mất 45 phút."),
                VocabItem("v_a2_8_5", TocflLevel.A2, "a2_l8", "風景", "fēngjǐng", "ㄈㄥ ㄐㄧㄥˇ", "名 / N", "Phong cảnh", "花東地區風景非常美。", "日月潭早上的風景很漂亮。", "Rìyuètán zǎoshang de fēngjǐng hěn piàoliang.", "Phong cảnh hồ Nhật Nguyệt buổi sáng rất đẹp."),
                VocabItem("v_a2_8_6", TocflLevel.A2, "a2_l8", "紀念品", "jìniànpǐn", "ㄐㄧˋ ㄋㄧㄢˋ ㄆㄧㄣˇ", "名 / N", "Quà lưu niệm", "鳳梨酥是台灣熱門伴手禮。", "我想買一些台灣茶葉當紀念品。", "Wǒ xiǎng mǎi yìxiē Táiwān cháyè dāng jìniànpǐn.", "Tôi muốn mua một ít trà Đài Loan làm quà lưu niệm."),
                VocabItem("v_a2_8_7", TocflLevel.A2, "a2_l8", "來回票", "láihuípiào", "ㄌㄞˊ ㄏㄨㄟˊ ㄆㄧㄠˋ", "名 / N", "Vé khứ hồi", "單程票（dānchéngpiào）為 vé một chiều。", "我要買一張去高雄的高鐵來回票。", "Wǒ yào mǎi yì zhāng qù Gāoxióng de Gāotiě láihuípiào.", "Tôi muốn mua một vé khứ hồi tàu cao tốc đi Cao Hùng.")
            ),
            grammarList = listOf(
                GrammarPoint(
                    id = "g_a2_8_1", level = TocflLevel.A2, lessonId = "a2_l8",
                    pattern = "V + 過 (trải nghiệm quá khứ)",
                    titleVi = "Diễn tả trải nghiệm 「V + 過」",
                    explanationZh = "表示曾經有過某種經驗，否定用「沒(有) + V + 過」。",
                    explanationVi = "Tương đương 'đã từng...' trong tiếng Việt. Phủ định dùng 「沒」 (KHÔNG dùng 不!).",
                    tipVi = "Hỏi kinh nghiệm du lịch: 「你去過花蓮嗎？」 -> 「去過一次。」",
                    examples = listOf(
                        GrammarExample("我從來沒吃過台灣的臭豆腐。", "Wǒ cónglái méi chī guò Táiwān de chòudòufu.", "Tôi chưa bao giờ ăn thử đậu phụ thối Đài Loan."),
                        GrammarExample("你搭過高鐵嗎？速度真的很快！", "Nǐ dā guò Gāotiě ma? Sùdù zhēn de hěn kuài!", "Bạn từng đi tàu cao tốc chưa? Tốc độ nhanh lắm!")
                    )
                )
            ),
            quizList = listOf(
                QuizQuestion(
                    "q_a2_8_1", TocflLevel.A2, "a2_l8", "台灣用語", "Bẫy từ vựng Đài Loan", null,
                    "在台北，晚上想找地方睡覺休息，應該去訂哪一種地方？",
                    "Lưu ý nghĩa từ 「飯店」 ở Đài Loan!",
                    listOf("飯店", "診所", "郵局", "超商"), 0,
                    "台灣「飯店」指旅館、酒店（Hotel），與越南語不同。",
                    "Ở Đài Loan 「飯店」 nghĩa là khách sạn (Hotel), khác với nghĩa 'quán ăn'!"
                ),
                QuizQuestion(
                    "q_a2_8_2", TocflLevel.A2, "a2_l8", "文法選擇", "Điền trợ từ kinh nghiệm", null,
                    "請問你去（　）台灣南部的墾丁嗎？",
                    "Hỏi về trải nghiệm đã từng đi đâu chưa",
                    listOf("了", "過", "著", "得"), 1,
                    "詢問人生經驗是否曾發生用「過」。",
                    "Dùng 「過」 để hỏi trải nghiệm đã từng."
                )
            )
        ),

        // A2-9
        Lesson(
            id = "a2_l9",
            level = TocflLevel.A2,
            order = 9,
            titleZh = "手機網路與網購生活",
            titleVi = "Điện thoại, Internet & Mua sắm online",
            objectiveZh = "熟悉台灣網路、超商取貨付款及基本數位用語。",
            objectiveVi = "Hiểu từ vựng Wi-Fi, nạp data, nhận hàng tại cửa hàng tiện lợi Đài Loan.",
            vocabList = listOf(
                VocabItem("v_a2_9_1", TocflLevel.A2, "a2_l9", "網路", "wǎnglù", "ㄨㄤˇ ㄌㄨˋ", "名 / N", "Mạng Internet (chuẩn Đài Loan)", "中國大陸寫「網絡」，台灣固定用「網路」。", "這間咖啡廳的免費網路很快。", "Zhè jiān kāfēitīng de miǎnfèi wǎnglù hěn kuài.", "Wi-Fi miễn phí của quán cà phê này rất nhanh."),
                VocabItem("v_a2_9_2", TocflLevel.A2, "a2_l9", "密碼", "mìmǎ", "ㄇㄧˋ ㄇㄚˇ", "名 / N", "Mật khẩu", "Wi-Fi 密碼、輸入密碼。", "請問這裡的 Wi-Fi 密碼是多少？", "Qǐngwèn zhèlǐ de Wi-Fi mìmǎ shì duōshǎo?", "Xin hỏi mật khẩu Wi-Fi ở đây là gì ạ?"),
                VocabItem("v_a2_9_3", TocflLevel.A2, "a2_l9", "網購", "wǎnggòu", "ㄨㄤˇ ㄍㄡˋ", "動・名 / V, N", "Mua sắm trực tuyến", "在台灣網購非常方便。", "我喜歡網購衣服，比較便宜。", "Wǒ xǐhuan wǎnggòu yīfu, bǐjiào piányi.", "Tôi thích mua quần áo online, rẻ hơn."),
                VocabItem("v_a2_9_4", TocflLevel.A2, "a2_l9", "取貨", "qǔhuò", "ㄑㄩˇ ㄏㄨㄛˋ", "離合詞 / V", "Lấy hàng (tại siêu thị/bưu cục)", "超商「取貨付款」是台灣特有便利服務。", "手機收到簡訊說可以去超商取貨了。", "Shǒujī shōudào jiǎnxùn shuō kěyǐ qù chāoshāng qǔhuò le.", "Điện thoại nhận tin nhắn báo ra cửa hàng tiện lợi lấy hàng."),
                VocabItem("v_a2_9_5", TocflLevel.A2, "a2_l9", "充電", "chōngdiàn", "ㄔㄨㄥ ㄉㄧㄢˋ", "離合詞 / V", "Sạc pin", "行動電源（sạc dự phòng）。", "我的手機快沒電了，需要充電。", "Wǒ de shǒujī kuài méi diàn le, xūyào chōngdiàn.", "Điện thoại tôi sắp hết pin rồi, cần sạc."),
                VocabItem("v_a2_9_6", TocflLevel.A2, "a2_l9", "簡訊", "jiǎnxùn", "ㄐㄧㄢˇ ㄒㄩㄣˋ", "名 / N", "Tin nhắn SMS (chuẩn Đài Loan)", "驗證碼簡訊、到貨簡訊。", "請看手機簡訊裡的四位數密碼。", "Qǐng kàn shǒujī jiǎnxùn lǐ de sì wèi shù mìmǎ.", "Hãy xem mã 4 số trong tin nhắn điện thoại.")
            ),
            grammarList = listOf(
                GrammarPoint(
                    id = "g_a2_9_1", level = TocflLevel.A2, lessonId = "a2_l9",
                    pattern = "快(要) + V + 了",
                    titleVi = "Diễn tả việc sắp xảy ra 「快⋯⋯了」",
                    explanationZh = "「快要⋯⋯了」或「快⋯⋯了」表示動作或狀態很快就會發生。",
                    explanationVi = "Tương đương 'sắp... rồi!' trong tiếng Việt.",
                    tipVi = "Ví dụ: 「我的手機快沒電了！」 (Điện thoại tôi sắp hết pin rồi!).",
                    examples = listOf(
                        GrammarExample("公車快來了，我們走快一點！", "Gōngchē kuài lái le, wǒmen zǒu kuài yìdiǎn!", "Xe buýt sắp tới rồi, chúng mình đi nhanh chút!"),
                        GrammarExample("天氣變冷了，冬天快要到了。", "Tiānqì biàn lěng le, dōngtiān kuàiyào dào le.", "Trời trở lạnh rồi, mùa đông sắp đến rồi.")
                    )
                )
            ),
            quizList = listOf(
                QuizQuestion(
                    "q_a2_9_1", TocflLevel.A2, "a2_l9", "情境理解", "Đọc hiểu tin nhắn",
                    "超商通知：您訂購的商品已送達門市，請攜帶證件於七日內前往取貨。",
                    "這則簡訊要提醒客人做什麼？",
                    "Đọc thời hạn và hành động yêu cầu",
                    listOf("七天內帶證件去超商拿東西", "立刻寄回越南", "再多買一次商品", "去銀行領錢"), 0,
                    "「七日內前往取貨」表示一週內要去超商領取包裹。",
                    "Nhắc khách trong vòng 7 ngày mang giấy tờ ra cửa hàng lấy hàng."
                ),
                QuizQuestion(
                    "q_a2_9_2", TocflLevel.A2, "a2_l9", "詞彙選擇", "Chọn từ vựng", null,
                    "我想連店裡的 Wi-Fi，請問（　）是多少？",
                    "Cần nhập gì để kết nối Wi-Fi",
                    listOf("地址", "密碼", "發票", "護照"), 1,
                    "連 Wi-Fi 需要輸入「密碼」。",
                    "Kết nối Wi-Fi cần 「密碼」 (mật khẩu)."
                )
            )
        )
    )
}
