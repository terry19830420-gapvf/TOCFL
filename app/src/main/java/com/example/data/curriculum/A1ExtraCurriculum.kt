package com.example.data.curriculum

import com.example.data.model.GrammarExample
import com.example.data.model.GrammarPoint
import com.example.data.model.Lesson
import com.example.data.model.QuizQuestion
import com.example.data.model.TocflLevel
import com.example.data.model.VocabItem

object A1ExtraCurriculum {

    val lessons: List<Lesson> = listOf(
        // A1-4
        Lesson(
            id = "a1_l4",
            level = TocflLevel.A1,
            order = 4,
            titleZh = "家庭成員與職業",
            titleVi = "Gia đình & Nghề nghiệp",
            objectiveZh = "介紹家人稱謂與常見職業，掌握量詞「口」「個」「位」。",
            objectiveVi = "Giới thiệu thành viên gia đình, nghề nghiệp và lượng từ 口, 個, 位.",
            vocabList = listOf(
                VocabItem("v_a1_4_1", TocflLevel.A1, "a1_l4", "家人", "jiārén", "ㄐㄧㄚ ㄖㄣˊ", "名 / N", "Người nhà / Gia đình", "指共同生活的家族成員。", "我的家人都住在越南。", "Wǒ de jiārén dōu zhù zài Yuènán.", "Gia đình tôi đều sống ở Việt Nam."),
                VocabItem("v_a1_4_2", TocflLevel.A1, "a1_l4", "父母", "fùmǔ", "ㄈㄨˋ ㄇㄨˇ", "名 / N", "Cha mẹ", "口語常說「爸爸媽媽」。", "我每天晚上都會打電話給父母。", "Wǒ měitiān wǎnshang dōu huì dǎ diànhuà gěi fùmǔ.", "Mỗi tối tôi đều gọi điện cho bố mẹ."),
                VocabItem("v_a1_4_3", TocflLevel.A1, "a1_l4", "哥哥", "gēge", "ㄍㄜ ㄍㄜ˙", "名 / N", "Anh trai", "弟弟（dìdi）指 em trai。", "我哥哥在台北當工程師。", "Wǒ gēge zài Táiběi dāng gōngchéngshī.", "Anh trai tôi làm kỹ sư ở Đài Bắc."),
                VocabItem("v_a1_4_4", TocflLevel.A1, "a1_l4", "工程師", "gōngchéngshī", "ㄍㄨㄥ ㄔㄥˊ ㄕ", "名 / N", "Kỹ sư", "台灣科技業常見職業。", "這家公司有很多年輕的工程師。", "Zhè jiā gōngsī yǒu hěn duō niánqīng de gōngchéngshī.", "Công ty này có nhiều kỹ sư trẻ."),
                VocabItem("v_a1_4_5", TocflLevel.A1, "a1_l4", "護理師", "hùlǐshī", "ㄏㄨˋ ㄌㄧˇ ㄕ", "名 / N", "Điều dưỡng / Y tá (chuẩn Đài Loan)", "台灣禮貌尊稱為「護理師」，非「護士」。", "姊姊在醫院當護理師。", "Jiějie zài yīyuàn dāng hùlǐshī.", "Chị gái làm điều dưỡng ở bệnh viện."),
                VocabItem("v_a1_4_6", TocflLevel.A1, "a1_l4", "上班族", "shàngbānzú", "ㄕㄤˋ ㄅㄢ ㄗㄨˊ", "名 / N", "Nhân viên văn phòng", "泛指朝九晚五的公司員工。", "捷運上早上很多上班族。", "Jiéyùn shàng zǎoshang hěn duō shàngbānzú.", "Buổi sáng trên MRT có rất nhiều nhân viên văn phòng."),
                VocabItem("v_a1_4_7", TocflLevel.A1, "a1_l4", "結婚", "jiéhūn", "ㄐㄧㄝˊ ㄏㄨㄣ", "動 / V", "Kết hôn", "離合詞：結了婚、還沒結婚。", "我姊姊去年已經結婚了。", "Wǒ jiějie qùnián yǐjīng jiéhūn le.", "Chị gái tôi đã kết hôn năm ngoái.")
            ),
            grammarList = listOf(
                GrammarPoint(
                    id = "g_a1_4_1", level = TocflLevel.A1, lessonId = "a1_l4",
                    pattern = "你家有幾口人？／ S + 有 + 數量詞",
                    titleVi = "Hỏi số thành viên gia đình bằng lượng từ 「口」 / 「位」",
                    explanationZh = "詢問家庭人數用「口」；介紹長輩或客人用敬稱量詞「位」。",
                    explanationVi = "Dùng 「口」 hoặc 「個人」 khi đếm thành viên gia đình; dùng 「位」 khi nói lịch sự về thầy cô, khách.",
                    tipVi = "Không bao giờ nói 「我有三個家人」 thiếu lượng từ phù hợp!",
                    examples = listOf(
                        GrammarExample("我家有四口人：爸媽、妹妹和我。", "Wǒ jiā yǒu sì kǒu rén: bàmā, mèimei hé wǒ.", "Nhà tôi có 4 người: bố mẹ, em gái và tôi."),
                        GrammarExample("我們辦公室有五位台灣同事。", "Wǒmen bàngōngshì yǒu wǔ wèi Táiwān tóngshì.", "Văn phòng chúng tôi có 5 đồng nghiệp Đài Loan.")
                    )
                ),
                GrammarPoint(
                    id = "g_a1_4_2", level = TocflLevel.A1, lessonId = "a1_l4",
                    pattern = "都 (dōu) — tất cả đều",
                    titleVi = "Phó từ 「都」 luôn đặt TRƯỚC động từ",
                    explanationZh = "「都」表示前面提到的所有對象皆如此，不可放在句尾。",
                    explanationVi = "Khác với tiếng Việt (tất cả đều), 「都」 trong tiếng Trung luôn đứng SAU chủ ngữ và TRƯỚC động từ/tính từ.",
                    tipVi = "Sai: 「他們是學生都」. Đúng: 「他們都是學生」.",
                    examples = listOf(
                        GrammarExample("我的朋友都喜歡台灣小吃。", "Wǒ de péngyou dōu xǐhuan Táiwān xiǎochī.", "Bạn bè tôi đều thích đồ ăn vặt Đài Loan."),
                        GrammarExample("爸媽每天都很忙。", "Bàmā měitiān dōu hěn máng.", "Bố mẹ mỗi ngày đều rất bận.")
                    )
                )
            ),
            quizList = listOf(
                QuizQuestion(
                    "q_a1_4_1", TocflLevel.A1, "a1_l4", "量詞填空", "Chọn lượng từ", null,
                    "請問你們家有幾（　）人？",
                    "Lượng từ cố định hỏi số nhân khẩu trong gia đình",
                    listOf("本", "杯", "口", "件"), 2,
                    "問家庭人數固定用量詞「口」或「個」。",
                    "Dùng lượng từ 「口」 khi hỏi số người trong gia đình."
                ),
                QuizQuestion(
                    "q_a1_4_2", TocflLevel.A1, "a1_l4", "語序判斷", "Trật tự từ", null,
                    "下面哪一個句子是正確的？",
                    "Chú ý vị trí phó từ 「都」",
                    listOf("我們都喜歡學中文。", "都我們喜歡學中文。", "我們喜歡都學中文。", "我們喜歡學中文都。"), 0,
                    "「都」必須放在主語後、動詞前。",
                    "「都」 phải đứng sau chủ ngữ 「我們」 và trước động từ 「喜歡」."
                )
            )
        ),

        // A1-5
        Lesson(
            id = "a1_l5",
            level = TocflLevel.A1,
            order = 5,
            titleZh = "顏色、衣服與外觀",
            titleVi = "Màu sắc, Quần áo & Ngoại hình",
            objectiveZh = "學會描述顏色、衣物量詞「件」「雙」「條」與天氣穿著。",
            objectiveVi = "Mô tả màu sắc, lượng từ quần áo (件, 雙, 條) và cách nói mặc đồ.",
            vocabList = listOf(
                VocabItem("v_a1_5_1", TocflLevel.A1, "a1_l5", "衣服", "yīfu", "ㄧ ㄈㄨ˙", "名 / N", "Quần áo", "量詞用「件」（一件衣服）。", "這件衣服的顏色很漂亮。", "Zhè jiàn yīfu de yánsè hěn piàoliang.", "Màu sắc chiếc áo này rất đẹp."),
                VocabItem("v_a1_5_2", TocflLevel.A1, "a1_l5", "外套", "wàitào", "ㄨㄞˋ ㄊㄠˋ", "名 / N", "Áo khoác", "台灣冬天及冷氣房必備。", "今天風很大，記得穿外套。", "Jīntiān fēng hěn dà, jìde chuān wàitào.", "Hôm nay gió lớn, nhớ mặc áo khoác."),
                VocabItem("v_a1_5_3", TocflLevel.A1, "a1_l5", "褲子", "kùzi", "ㄎㄨˋ ㄗ˙", "名 / N", "Quần", "量詞用「條」或「件」（一條褲子）。", "這條黑色的褲子很便宜。", "Zhè tiáo hēisè de kùzi hěn piányi.", "Chiếc quần màu đen này rất rẻ."),
                VocabItem("v_a1_5_4", TocflLevel.A1, "a1_l5", "球鞋", "qiúxié", "ㄑㄧㄡˊ ㄒㄧㄝˊ", "名 / N", "Giày thể thao", "量詞用「雙」（一雙鞋）。", "我想買一雙白色的球鞋。", "Wǒ xiǎng mǎi yì shuāng báisè de qiúxié.", "Tôi muốn mua một đôi giày thể thao màu trắng."),
                VocabItem("v_a1_5_5", TocflLevel.A1, "a1_l5", "紅色", "hóngsè", "ㄏㄨㄥˊ ㄙㄜˋ", "名 / N", "Màu đỏ", "過年常穿紅色衣服討喜。", "媽媽喜歡紅色的包包。", "Māma xǐhuan hóngsè de bāobāo.", "Mẹ thích túi xách màu đỏ."),
                VocabItem("v_a1_5_6", TocflLevel.A1, "a1_l5", "藍色", "lánsè", "ㄌㄢˊ ㄙㄜˋ", "名 / N", "Màu xanh dương", "綠色（lǜsè）是 màu xanh lá。", "天空今天是漂亮的藍色。", "Tiānkōng jīntiān shì piàoliang de lánsè.", "Bầu trời hôm nay màu xanh dương rất đẹp."),
                VocabItem("v_a1_5_7", TocflLevel.A1, "a1_l5", "戴", "dài", "ㄉㄞˋ", "動 / V", "Đeo / Đội (mũ, kính, khẩu trang)", "穿（quần áo/giày）≠ 戴（phụ kiện）。", "搭捷運時很多人會戴口罩。", "Dā jiéyùn shí hěn duō rén huì dài kǒuzhào.", "Khi đi MRT nhiều người sẽ đeo khẩu trang.")
            ),
            grammarList = listOf(
                GrammarPoint(
                    id = "g_a1_5_1", level = TocflLevel.A1, lessonId = "a1_l5",
                    pattern = "這件 / 那雙 / 哪條 + N",
                    titleVi = "Phân biệt lượng từ quần áo: 「件」「條」「雙」",
                    explanationZh = "上衣外套用「件」；長條狀如褲子裙子用「條」；成對的鞋襪用「雙」。",
                    explanationVi = "Áo/áo khoác dùng 「件」; quần/váy dài dùng 「條」; giày/tất (theo đôi) dùng 「雙」.",
                    tipVi = "Với phụ kiện như kính, mũ, khẩu trang phải dùng động từ 「戴」, không dùng 「穿」.",
                    examples = listOf(
                        GrammarExample("這雙鞋太小了，有沒有大一點的？", "Zhè shuāng xié tài xiǎo le, yǒu méiyǒu dà yìdiǎn de?", "Đôi giày này nhỏ quá, có đôi lớn hơn chút không?"),
                        GrammarExample("他今天穿著一件黃色外套。", "Tā jīntiān chuānzhe yí jiàn huángsè wàitào.", "Hôm nay anh ấy mặc một chiếc áo khoác màu vàng.")
                    )
                ),
                GrammarPoint(
                    id = "g_a1_5_2", level = TocflLevel.A1, lessonId = "a1_l5",
                    pattern = "太 + Adj + 了！ / 不太 + Adj",
                    titleVi = "Biểu thị mức độ cảm thán 「太⋯⋯了」 (quá... rồi!)",
                    explanationZh = "「太⋯⋯了」表達程度很高或帶有感嘆語氣，否定則用「不太 + Adj」（不加「了」）。",
                    explanationVi = "Tương đương 'quá... rồi!' (vd: 太貴了!). Khi phủ định nói 「不太」 (không... lắm) và BỎ 「了」.",
                    tipVi = "Lỗi thường gặp: 「不太貴了」 ❌ -> 「不太貴」 ✅.",
                    examples = listOf(
                        GrammarExample("這件外套太貴了，可以便宜一點嗎？", "Zhè jiàn wàitào tài guì le, kěyǐ piányi yìdiǎn ma?", "Chiếc áo khoác này đắt quá, bớt một chút được không?"),
                        GrammarExample("今天的天氣不太冷，很舒服。", "Jīntiān de tiānqì bú tài lěng, hěn shūfu.", "Thời tiết hôm nay không lạnh lắm, rất dễ chịu.")
                    )
                )
            ),
            quizList = listOf(
                QuizQuestion(
                    "q_a1_5_1", TocflLevel.A1, "a1_l5", "詞彙搭配", "Chọn động từ đúng", null,
                    "出門騎機車的時候，要記得（　）安全帽。",
                    "Động từ dùng cho mũ bảo hiểm / khẩu trang / kính",
                    listOf("穿", "戴", "拿", "開"), 1,
                    "帽子、眼鏡、口罩與安全帽固定用動詞「戴」。",
                    "Các phụ kiện đội/đeo trên đầu hoặc mặt luôn dùng 「戴」."
                ),
                QuizQuestion(
                    "q_a1_5_2", TocflLevel.A1, "a1_l5", "量詞選擇", "Chọn lượng từ", null,
                    "妹妹想在夜市買一（　）新的運動鞋。",
                    "Giày luôn đi theo đôi",
                    listOf("雙", "件", "本", "支"), 0,
                    "成對的鞋子固定用量詞「雙」。",
                    "Đôi giày/tất dùng lượng từ 「雙」."
                )
            )
        ),

        // A1-6
        Lesson(
            id = "a1_l6",
            level = TocflLevel.A1,
            order = 6,
            titleZh = "方位與房間家具",
            titleVi = "Phương hướng & Đồ dùng trong phòng",
            objectiveZh = "用「在⋯⋯上面／裡面／旁邊」清楚表達物品位置。",
            objectiveVi = "Dùng 在...上面/裡面/旁邊 để mô tả vị trí đồ vật chính xác.",
            vocabList = listOf(
                VocabItem("v_a1_6_1", TocflLevel.A1, "a1_l6", "桌子", "zhuōzi", "ㄓㄨㄛ ㄗ˙", "名 / N", "Cái bàn", "量詞為「張」。", "我的手機放在桌子上。", "Wǒ de shǒujī fàng zài zhuōzi shàng.", "Điện thoại của tôi đặt trên bàn."),
                VocabItem("v_a1_6_2", TocflLevel.A1, "a1_l6", "椅子", "yǐzi", "ㄧˇ ㄗ˙", "名 / N", "Cái ghế", "量詞為「張」或「把」。", "這把椅子坐起來很舒服。", "Zhè bǎ yǐzi zuò qǐlái hěn shūfu.", "Chiếc ghế này ngồi rất thoải mái."),
                VocabItem("v_a1_6_3", TocflLevel.A1, "a1_l6", "鑰匙", "yàoshi", "ㄧㄠˋ ㄕ˙", "名 / N", "Chìa khóa", "量詞用「把」。", "我找不到房間的鑰匙了。", "Wǒ zhǎobúdào fángjiān de yàoshi le.", "Tôi tìm không thấy chìa khóa phòng nữa."),
                VocabItem("v_a1_6_4", TocflLevel.A1, "a1_l6", "旁邊", "pángbiān", "ㄆㄤˊ ㄅㄧㄢ", "方位 / Phương vị", "Bên cạnh", "對面（duìmiàn）為 đối diện。", "銀行在超商的旁邊。", "Yínháng zài chāoshāng de pángbiān.", "Ngân hàng nằm bên cạnh cửa hàng tiện lợi."),
                VocabItem("v_a1_6_5", TocflLevel.A1, "a1_l6", "裡面", "lǐmiàn", "ㄌㄧˇ ㄇㄧㄢˋ", "方位 / Phương vị", "Bên trong", "外面（wàimiàn）為 bên ngoài。", "你的課本在書包裡面。", "Nǐ de kèběn zài shūbāo lǐmiàn.", "Sách giáo khoa của bạn ở trong cặp."),
                VocabItem("v_a1_6_6", TocflLevel.A1, "a1_l6", "冷氣", "lěngqì", "ㄌㄥˇ ㄑㄧˋ", "名 / N", "Máy lạnh / Điều hòa (chuẩn Đài Loan)", "台灣稱「冷氣」，不說「空調」。", "夏天房間裡很熱，請開冷氣。", "Xiàtiān fángjiān lǐ hěn rè, qǐng kāi lěngqì.", "Mùa hè trong phòng nóng quá, hãy bật máy lạnh."),
                VocabItem("v_a1_6_7", TocflLevel.A1, "a1_l6", "冰箱", "bīngxiāng", "ㄅㄧㄥ ㄒㄧㄤ", "名 / N", "Tủ lạnh", "冰水、水果放在冰箱裡。", "牛奶在冰箱裡面，你自己拿。", "Niúnǎi zài bīngxiāng lǐmiàn, nǐ zìjǐ ná.", "Sữa tươi ở trong tủ lạnh, bạn tự lấy nhé.")
            ),
            grammarList = listOf(
                GrammarPoint(
                    id = "g_a1_6_1", level = TocflLevel.A1, lessonId = "a1_l6",
                    pattern = "A + 在 + B + (的) + 方位詞",
                    titleVi = "Cấu trúc chỉ vị trí: A ở (trên/dưới/trong) B",
                    explanationZh = "中文說「在＋名詞＋方位」，如「在書包裡面」。不可放在名詞前面。",
                    explanationVi = "Ngược với tiếng Việt! Tiếng Việt nói 'bên trong cặp', tiếng Trung phải nói '書包裡面' (cặp bên trong).",
                    tipVi = "Sai: 「在裡面書包」. Đúng: 「在書包裡面」.",
                    examples = listOf(
                        GrammarExample("小貓睡在椅子下面。", "Xiǎomāo shuì zài yǐzi xiàmiàn.", "Con mèo nhỏ ngủ ở dưới ghế."),
                        GrammarExample("眼鏡就在電腦旁邊。", "Yǎnjìng jiù zài diànnǎo pángbiān.", "Kính mắt ở ngay bên cạnh máy tính.")
                    )
                )
            ),
            quizList = listOf(
                QuizQuestion(
                    "q_a1_6_1", TocflLevel.A1, "a1_l6", "台灣用語", "Từ vựng chuẩn Đài Loan", null,
                    "夏天很熱的時候，台灣人進房間會先打開（　）。",
                    "Thiết bị làm mát trong phòng theo cách gọi Đài Loan",
                    listOf("冷氣", "冰箱", "垃圾車", "熱水器"), 0,
                    "台灣日常口語把 air conditioner 稱作「冷氣」。",
                    "Ở Đài Loan máy lạnh gọi là 「冷氣」."
                ),
                QuizQuestion(
                    "q_a1_6_2", TocflLevel.A1, "a1_l6", "閱讀理解", "Đọc hiểu ngắn",
                    "桌子上有一杯咖啡和一本書，咖啡在書的右邊，手機在咖啡的旁邊。",
                    "請問什麼東西在桌子最左邊？",
                    "Vẽ thứ tự từ trái sang phải: 書 -> 咖啡 -> 手機",
                    listOf("咖啡", "手機", "書", "不知道"), 2,
                    "咖啡在書的右邊，表示書在咖啡左邊。",
                    "Cà phê ở bên phải sách nên sách nằm bên trái nhất."
                )
            )
        ),

        // A1-7
        Lesson(
            id = "a1_l7",
            level = TocflLevel.A1,
            order = 7,
            titleZh = "天氣與季節",
            titleVi = "Thời tiết & Bốn mùa",
            objectiveZh = "描述冷熱下雨、認識台灣四季與「會」「要」表達推測。",
            objectiveVi = "Diễn tả nóng lạnh, mưa nắng và dùng 「會」 để dự đoán thời tiết.",
            vocabList = listOf(
                VocabItem("v_a1_7_1", TocflLevel.A1, "a1_l7", "天氣", "tiānqì", "ㄊㄧㄢ ㄑㄧˋ", "名 / N", "Thời tiết", "常用：今天天氣怎麼樣？", "今天台北的天氣很涼快。", "Jīntiān Táiběi de tiānqì hěn liángkuai.", "Thời tiết Đài Bắc hôm nay rất mát mẻ."),
                VocabItem("v_a1_7_2", TocflLevel.A1, "a1_l7", "下雨", "xiàyǔ", "ㄒㄧㄚˋ ㄩˇ", "離合詞 / V", "Trời mưa", "出門記得帶雨傘。", "外面正在下雨，別忘了帶雨傘。", "Wàimiàn zhèngzài xiàyǔ, bié wàngle dài yǔsǎn.", "Bên ngoài đang mưa, đừng quên mang ô."),
                VocabItem("v_a1_7_3", TocflLevel.A1, "a1_l7", "雨傘", "yǔsǎn", "ㄩˇ ㄙㄢˇ", "名 / N", "Cái ô / Dù", "量詞用「把」。", "我把雨傘放在門口了。", "Wǒ bǎ yǔsǎn fàng zài ménkǒu le.", "Tôi để ô ở cửa rồi."),
                VocabItem("v_a1_7_4", TocflLevel.A1, "a1_l7", "舒服", "shūfu", "ㄕㄨ ㄈㄨ˙", "形 / Adj", "Thoải mái / Dễ chịu", "也可以說身體「不舒服」。", "秋天的風吹起來非常舒服。", "Qiūtiān de fēng chuī qǐlái fēicháng shūfu.", "Gió mùa thu thổi rất dễ chịu."),
                VocabItem("v_a1_7_5", TocflLevel.A1, "a1_l7", "冬天", "dōngtiān", "ㄉㄨㄥ ㄊㄧㄢ", "名 / N", "Mùa đông", "台灣北部的冬天比較濕冷。", "台北冬天常常十度左右。", "Táiběi dōngtiān chángcháng shí dù zuǒyòu.", "Mùa đông Đài Bắc thường khoảng 10 độ."),
                VocabItem("v_a1_7_6", TocflLevel.A1, "a1_l7", "熱", "rè", "ㄖㄜˋ", "形 / Adj", "Nóng", "反義詞為「冷」（lěng）。", "南部夏天比北部更熱。", "Nánbù xiàtiān bǐ běibù gèng rè.", "Mùa hè miền Nam nóng hơn miền Bắc."),
                VocabItem("v_a1_7_7", TocflLevel.A1, "a1_l7", "度", "dù", "ㄉㄨˋ", "量 / M", "Độ (nhiệt độ)", "攝氏二十五度（25°C）。", "明天氣溫只有十四度。", "Míngtiān qìwēn zhǐ yǒu shísì dù.", "Nhiệt độ ngày mai chỉ có 14 độ.")
            ),
            grammarList = listOf(
                GrammarPoint(
                    id = "g_a1_7_1", level = TocflLevel.A1, lessonId = "a1_l7",
                    pattern = "正在 + V (đang...)",
                    titleVi = "Thì hiện tại tiếp diễn 「正在⋯⋯」",
                    explanationZh = "「在」或「正在」放在動詞前，表示動作此刻正在進行中，句尾常加「呢」。",
                    explanationVi = "Dùng để diễn tả hành động đang diễn ra ngay lúc nói (tương đương 'đang...').",
                    tipVi = "Với 「下雨」 (trời đang mưa): 「外面正在下雨」.",
                    examples = listOf(
                        GrammarExample("我現在正在準備 TOCFL 考試。", "Wǒ xiànzài zhèngzài zhǔnbèi TOCFL kǎoshì.", "Bây giờ tôi đang chuẩn bị kỳ thi TOCFL."),
                        GrammarExample("妹妹正在房間裡聽音樂呢。", "Mèimei zhèngzài fángjiān lǐ tīng yīnyuè ne.", "Em gái đang nghe nhạc trong phòng đấy.")
                    )
                )
            ),
            quizList = listOf(
                QuizQuestion(
                    "q_a1_7_1", TocflLevel.A1, "a1_l7", "對話理解", "Hội thoại ngắn",
                    "A：外面天氣怎麼樣？\nB：風很大，而且好像快下雨了。",
                    "A 出門前應該帶什麼？",
                    "Sắp có mưa thì cần mang gì?",
                    listOf("雨傘", "課本", "飲料", "手機"), 0,
                    "快下雨時最適合帶「雨傘」。",
                    "Khi trời sắp mưa cần mang theo 「雨傘」 (ô/dù)."
                ),
                QuizQuestion(
                    "q_a1_7_2", TocflLevel.A1, "a1_l7", "詞彙填空", "Điền từ", null,
                    "今天氣溫三十六（　），真的非常熱！",
                    "Đơn vị đo nhiệt độ",
                    listOf("點", "塊", "度", "歲"), 2,
                    "表示溫度用「度」。",
                    "Đơn vị đo nhiệt độ là 「度」."
                )
            )
        ),

        // A1-8
        Lesson(
            id = "a1_l8",
            level = TocflLevel.A1,
            order = 8,
            titleZh = "興趣與週末活動",
            titleVi = "Sở thích & Hoạt động cuối tuần",
            objectiveZh = "談論運動、電影、唱歌等休閒活動與頻率詞「常常」「有時候」。",
            objectiveVi = "Nói về sở thích và các trạng từ tần suất 常常, 有時候, 很少.",
            vocabList = listOf(
                VocabItem("v_a1_8_1", TocflLevel.A1, "a1_l8", "喜歡", "xǐhuan", "ㄒㄧˇ ㄏㄨㄢ˙", "動 / V", "Thích", "否定為「不喜歡」。", "我很喜歡吃台灣的芒果冰。", "Wǒ hěn xǐhuan chī Táiwān de mángguǒbīng.", "Tôi rất thích ăn đá bào xoài Đài Loan."),
                VocabItem("v_a1_8_2", TocflLevel.A1, "a1_l8", "運動", "yùndòng", "ㄩㄣˋ ㄉㄨㄥˋ", "名・動 / N, V", "Thể thao / Tập thể dục", "週末常常去公園運動。", "每天運動三十分鐘對身體好。", "Měitiān yùndòng sānshí fēnzhōng duì shēntǐ hǎo.", "Tập thể dục 30 phút mỗi ngày tốt cho sức khỏe."),
                VocabItem("v_a1_8_3", TocflLevel.A1, "a1_l8", "電影", "diànyǐng", "ㄉㄧㄢˋ ㄧㄥˇ", "名 / N", "Phim điện ảnh", "看電影（xem phim）、電影院（rạp chiếu）。", "這週末我們一起去看電影吧！", "Zhè zhōumò wǒmen yìqǐ qù kàn diànyǐng ba!", "Cuối tuần này chúng mình cùng đi xem phim nhé!"),
                VocabItem("v_a1_8_4", TocflLevel.A1, "a1_l8", "唱歌", "chànggē", "ㄔㄤˋ ㄍㄜ", "離合詞 / V", "Hát / Đi karaoke (KTV)", "台灣人週末非常喜歡去 KTV 唱歌。", "他中文歌唱得非常好聽。", "Tā Zhōngwén gē chàng de fēicháng hǎotīng.", "Anh ấy hát nhạc tiếng Trung rất hay."),
                VocabItem("v_a1_8_5", TocflLevel.A1, "a1_l8", "爬山", "páshān", "ㄆㄚˊ ㄕㄢ", "離合詞 / V", "Leo núi", "陽明山、象山是熱門景點。", "天氣好的時候我喜歡去象山爬山。", "Tiānqì hǎo de shíhòu wǒ xǐhuan qù Xiàngshān páshān.", "Trời đẹp tôi thích đi leo núi Tượng Sơn."),
                VocabItem("v_a1_8_6", TocflLevel.A1, "a1_l8", "常常", "chángcháng", "ㄔㄤˊ ㄔㄤˊ", "副 / Adv", "Thường xuyên", "否定為「不常」。", "我常常在網路上學中文。", "Wǒ chángcháng zài wǎnglù shàng xué Zhōngwén.", "Tôi thường xuyên học tiếng Trung trên mạng."),
                VocabItem("v_a1_8_7", TocflLevel.A1, "a1_l8", "有時候", "yǒu shíhòu", "ㄧㄡˇ ㄕˊ ㄏㄡˋ", "副 / Adv", "Thỉnh thoảng / Đôi khi", "可放句首或主語後。", "有時候我會自己做越南河粉。", "Yǒu shíhòu wǒ huì zìjǐ zuò Yuènán héfěn.", "Đôi khi tôi tự nấu phở Việt Nam.")
            ),
            grammarList = listOf(
                GrammarPoint(
                    id = "g_a1_8_1", level = TocflLevel.A1, lessonId = "a1_l8",
                    pattern = "一起 + V + 吧！",
                    titleVi = "Lời rủ rê thân mật 「一起⋯⋯吧！」",
                    explanationZh = "「一起」放動詞前表示共同做某事，句尾加「吧」表示溫和建議或邀請。",
                    explanationVi = "Dùng khi rủ bạn bè cùng làm gì đó: 'chúng ta cùng... nhé!'.",
                    tipVi = "Không nói 「我們去一起」! 「一起」 luôn đứng TRƯỚC động từ.",
                    examples = listOf(
                        GrammarExample("下課後我們一起去逛夜市吧！", "Xiàkè hòu wǒmen yìqǐ qù guàng yèshì ba!", "Tan học chúng mình cùng đi dạo chợ đêm nhé!"),
                        GrammarExample("星期日一起去圖書館念書好嗎？", "Xīngqírì yìqǐ qù túshūguǎn niànshū hǎo ma?", "Chủ nhật cùng tới thư viện học bài được không?")
                    )
                )
            ),
            quizList = listOf(
                QuizQuestion(
                    "q_a1_8_1", TocflLevel.A1, "a1_l8", "語序選擇", "Trật tự từ", null,
                    "你想約朋友週末一起去爬山，應該怎麼說？",
                    "「一起」 đứng trước động từ 「去」",
                    listOf("週末我們去爬山一起吧！", "週末我們一起去爬山吧！", "一起週末我們去爬山吧！", "我們去週末一起爬山吧！"), 1,
                    "「時間＋主語＋一起＋動作＋吧」。",
                    "Cấu trúc chuẩn: Thời gian + Chủ ngữ + 一起 + Động từ + 吧."
                ),
                QuizQuestion(
                    "q_a1_8_2", TocflLevel.A1, "a1_l8", "詞彙理解", "Hiểu nghĩa từ", null,
                    "台灣人週末常約朋友去「KTV」，主要是做什麼？",
                    "Hoạt động giải trí phổ biến ở KTV",
                    listOf("看書", "唱歌", "睡覺", "看醫生"), 1,
                    "KTV 就是唱卡拉 OK 的地方。",
                    "KTV là nơi tụ tập đi hát karaoke (「唱歌」)."
                )
            )
        ),

        // A1-9
        Lesson(
            id = "a1_l9",
            level = TocflLevel.A1,
            order = 9,
            titleZh = "學校生活與電話號碼",
            titleVi = "Đời sống học đường & Số điện thoại",
            objectiveZh = "能詢問上課教室、借東西、打電話與使用「可以⋯⋯嗎？」請求幫忙。",
            objectiveVi = "Hỏi phòng học, mượn đồ, đọc số điện thoại và xin phép lịch sự.",
            vocabList = listOf(
                VocabItem("v_a1_9_1", TocflLevel.A1, "a1_l9", "教室", "jiàoshì", "ㄐㄧㄠˋ ㄕˋ", "名 / N", "Phòng học", "量詞用「間」。", "我們的中文教室在三樓。", "Wǒmen de Zhōngwén jiàoshì zài sān lóu.", "Phòng học tiếng Trung của chúng tôi ở tầng 3."),
                VocabItem("v_a1_9_2", TocflLevel.A1, "a1_l9", "功課", "gōngkè", "ㄍㄨㄥ ㄎㄜˋ", "名 / N", "Bài tập về nhà", "寫功課（làm bài tập）。", "今天的功課很多，我要早點寫完。", "Jīntiān de gōngkè hěn duō, wǒ yào zǎodiǎn xiěwán.", "Bài tập hôm nay nhiều quá, tôi phải làm xong sớm."),
                VocabItem("v_a1_9_3", TocflLevel.A1, "a1_l9", "考試", "kǎoshì", "ㄎㄠˇ ㄕˋ", "名・離合詞 / N, V", "Thi / Kỳ thi", "準備考試（ôn thi）。", "下個禮拜五有聽力考試。", "Xià gè lǐbàiwǔ yǒu tīnglì kǎoshì.", "Thứ Sáu tuần sau có bài thi nghe."),
                VocabItem("v_a1_9_4", TocflLevel.A1, "a1_l9", "電話", "diànhuà", "ㄉㄧㄢˋ ㄏㄨㄚˋ", "名 / N", "Điện thoại / Số điện thoại", "台灣手機號碼通常以 09 開頭。", "請問你的電話號碼是幾號？", "Qǐngwèn nǐ de diànhuà hàomǎ shì jǐ hào?", "Xin hỏi số điện thoại của bạn là gì?"),
                VocabItem("v_a1_9_5", TocflLevel.A1, "a1_l9", "借", "jiè", "ㄐㄧㄝˋ", "動 / V", "Mượn / Cho mượn", "「借我」là cho tôi mượn; 「借給」là cho ai mượn。", "不好意思，可以借我一支筆嗎？", "Bù hǎoyìsi, kěyǐ jiè wǒ yì zhī bǐ ma?", "Xin lỗi, có thể cho tôi mượn một cây bút không?"),
                VocabItem("v_a1_9_6", TocflLevel.A1, "a1_l9", "懂", "dǒng", "ㄉㄨㄥˇ", "動 / V", "Hiểu", "看懂（đọc hiểu）、聽懂（nghe hiểu）。", "老師，這句話我不太懂。", "Lǎoshī, zhè jù huà wǒ bú tài dǒng.", "Thầy ơi, câu này em không hiểu lắm."),
                VocabItem("v_a1_9_7", TocflLevel.A1, "a1_l9", "再說一次", "zài shuō yícì", "ㄗㄞˋ ㄕㄨㄛ ㄧˊ ㄘˋ", "片語 / Cụm từ", "Nói lại lần nữa", "聽不懂時非常有用的句子。", "請你再說一次，好嗎？", "Qǐng nǐ zài shuō yícì, hǎo ma?", "Bạn vui lòng nói lại lần nữa được không?")
            ),
            grammarList = listOf(
                GrammarPoint(
                    id = "g_a1_9_1", level = TocflLevel.A1, lessonId = "a1_l9",
                    pattern = "可以 + V + 嗎？ / 不可以",
                    titleVi = "Xin phép lịch sự với 「可以⋯⋯嗎？」",
                    explanationZh = "請求對方允許或幫忙時常用「可以⋯⋯嗎？」。回答可以說「可以」「沒問題」或「不行／不好意思」。",
                    explanationVi = "Dùng khi muốn xin phép làm gì đó hoặc nhờ ai giúp đỡ một cách lịch sự.",
                    tipVi = "Trong lớp học hay dùng: 「請問我可以去洗手間嗎？」",
                    examples = listOf(
                        GrammarExample("請問這裡可以拍照嗎？", "Qǐngwèn zhèlǐ kěyǐ pāizhào ma?", "Xin hỏi ở đây có được chụp ảnh không?"),
                        GrammarExample("教室裡面不可以吃東西。", "Jiàoshì lǐmiàn bù kěyǐ chī dōngxi.", "Trong phòng học không được ăn đồ ăn.")
                    )
                )
            ),
            quizList = listOf(
                QuizQuestion(
                    "q_a1_9_1", TocflLevel.A1, "a1_l9", "對話回應", "Phản hồi hội thoại",
                    "學生：老師，您說得太快了，我沒聽懂。",
                    "學生接下來最可能會說什麼？",
                    "Khi nghe chưa kịp sẽ lịch sự xin giáo viên làm gì?",
                    listOf("請再說一次。", "我們下課吧。", "我不喜歡考試。", "恭喜你！"), 0,
                    "沒聽懂時可禮貌請求「請再說一次」。",
                    "Chưa nghe rõ thì nói 「請再說一次」 (xin nói lại lần nữa)."
                ),
                QuizQuestion(
                    "q_a1_9_2", TocflLevel.A1, "a1_l9", "詞彙選擇", "Chọn từ vựng", null,
                    "我忘記帶課本了，可以跟你（　）一下嗎？",
                    "Hành động mượn sách từ bạn học",
                    listOf("買", "借", "送", "賣"), 1,
                    "向別人暫時拿東西來用是「借」。",
                    "Mượn tạm từ người khác dùng động từ 「借」."
                )
            )
        )
    )
}
