package com.example.data.curriculum

import com.example.data.model.GrammarExample
import com.example.data.model.GrammarPoint
import com.example.data.model.Lesson
import com.example.data.model.QuizQuestion
import com.example.data.model.TocflLevel
import com.example.data.model.VocabItem

object C2ExtraCurriculum {

    val lessons: List<Lesson> = listOf(
        // C2-3
        Lesson(
            id = "c2_l3",
            level = TocflLevel.C2,
            order = 3,
            titleZh = "歷史典故與經典成語",
            titleVi = "Điển tích lịch sử & Thành ngữ tinh hoa",
            objectiveZh = "辨析容易混淆的高頻成語，精準掌握褒貶義與語境限制。",
            objectiveVi = "Phân biệt sắc thái khen/chê của các thành ngữ dễ nhầm trong đề thi C2.",
            vocabList = listOf(
                VocabItem("v_c2_3_1", TocflLevel.C2, "c2_l3", "精益求精", "jīngyì qiújīng", "ㄐㄧㄥ ㄧˋ ㄑㄧㄡˊ ㄐㄧㄥ", "成語 / Idiom", "Đã tinh xảo còn muốn hoàn thiện hơn nữa", "褒義成語。", "工匠對每件作品都秉持精益求精的精神。", "Gōngjiàng duì měi jiàn zuòpǐn dōu bǐngchí jīngyì qiújīng de jīngshén.", "Người thợ luôn giữ tinh thần không ngừng hoàn thiện mỗi tác phẩm."),
                VocabItem("v_c2_3_2", TocflLevel.C2, "c2_l3", "按部就班", "ànbù jiùbān", "ㄢˋ ㄅㄨˋ ㄐㄧㄡˋ ㄅㄢ", "成語 / Idiom", "Làm đúng trình tự, bước nào ra bước nấy", "近義詞：循序漸進。", "複雜的系統測試必須按部就班執行，切忌跳過步驟。", "Fùzá de xìtǒng cèshì bìxū ànbù jiùbān zhíxíng, qièjì tiàoguò bùzhòu.", "Kiểm thử hệ thống phức tạp phải làm theo đúng trình tự."),
                VocabItem("v_c2_3_3", TocflLevel.C2, "c2_l3", "未雨綢繆", "wèiyǔ chóumóu", "ㄨㄟˋ ㄩˇ ㄔㄡˊ ㄇㄡˊ", "成語 / Idiom", "Lo xa phòng trước (chưa mưa đã sửa nhà)", "強調事前防範。", "企業應對市場變局必須懂得未雨綢繆。", "Qǐyè yìngduì shìchǎng biànjú bìxū dǒngde wèiyǔ chóumóu.", "Doanh nghiệp ứng phó biến động thị trường phải biết phòng xa."),
                VocabItem("v_c2_3_4", TocflLevel.C2, "c2_l3", "事半功倍", "shìbàn gōngbèi", "ㄕˋ ㄅㄢˋ ㄍㄨㄥ ㄅㄟˋ", "成語 / Idiom", "Làm ít mà hiệu quả gấp đôi", "反義詞：事倍功半。", "掌握正確讀書方法，往往能收事半功倍之效。", "Zhǎngwò zhèngquè dúshū fāngfǎ, wǎngwǎng néng shōu shìbàn gōngbèi zhī xiào.", "Nắm đúng phương pháp học giúp công sức bỏ ra ít mà hiệu quả gấp đôi."),
                VocabItem("v_c2_3_5", TocflLevel.C2, "c2_l3", "本末倒置", "běnmò dàozhì", "ㄅㄣˇ ㄇㄛˋ ㄉㄠˋ ㄓˋ", "成語 / Idiom", "Đảo lộn gốc ngọn / Sai thứ tự ưu tiên", "貶義成語。", "若為了考高分而忽略真實溝通，便是本末倒置。", "Ruò wèile kǎo gāofēn ér hūlüè zhēnshí gōutōng, biànshì běnmò dàozhì.", "Vì điểm cao mà bỏ quên giao tiếp thực tế là đảo lộn gốc ngọn."),
                VocabItem("v_c2_3_6", TocflLevel.C2, "c2_l3", "畫龍點睛", "huàlóng diǎnjīng", "ㄏㄨㄚˋ ㄌㄨㄥˊ ㄉㄧㄢˇ ㄐㄧㄥ", "成語 / Idiom", "Chấm nét bút quyết định làm cả tác phẩm sống động", "形容關鍵的一句或一筆。", "文章結尾這句提點，堪稱全篇畫龍點睛之筆。", "Wénzhāng jiéwěi zhè jù tídiǎn, kānchēng quánpiān huàlóng diǎnjīng zhī bǐ.", "Câu kết bài viết này xứng đáng là nét vẽ điểm nhãn rồng.")
            ),
            grammarList = listOf(
                GrammarPoint(
                    id = "g_c2_3_1", level = TocflLevel.C2, lessonId = "c2_l3",
                    pattern = "堪稱 / 譽為 + 高度評價",
                    titleVi = "Xứng đáng gọi là... / Được ví như... (堪稱)",
                    explanationZh = "文言衍生動詞，「堪稱」表示完全配得上某種極高稱譽。",
                    explanationVi = "Dùng trong bình luận văn học, nghệ thuật, kiến trúc để khen ngợi trang trọng.",
                    tipVi = "Ví dụ: 「堪稱經典之作」 (xứng đáng là tác phẩm kinh điển).",
                    examples = listOf(
                        GrammarExample("這座融合木構與現代美學的圖書館，堪稱建築典範。", "Zhè zuò rónghé mùgòu yǔ xiàndài měixué de túshūguǎn, kānchēng jiànzhù diǎnfàn.", "Thư viện kết hợp gỗ và thẩm mỹ hiện đại này xứng đáng là hình mẫu kiến trúc."),
                        GrammarExample("他的雙語譯本兼顧信達雅，堪稱業界標竿。", "Tā de shuāngyǔ yìběn jiāngù xìn dá yǎ, kānchēng yèjiè biāogān.", "Bản dịch song ngữ của ông ấy đảm bảo tín-đạt-nhã, xứng đáng chuẩn mực ngành.")
                    )
                )
            ),
            quizList = listOf(
                QuizQuestion("q_c2_3_1", TocflLevel.C2, "c2_l3", "成語辨析", "Phân biệt thành ngữ tinh tế", null,
                    "學習語言如果只背誦冷僻成語，卻連日常問候都說不順暢，未免太（　）了。",
                    "Coi trọng tiểu tiết mà bỏ quên cốt lõi",
                    listOf("未雨綢繆", "本末倒置", "精益求精", "畫龍點睛"), 1,
                    "「本末倒置」形容輕重緩急顛倒，忽略了最根本的目的。",
                    "「本末倒置」 nghĩa là đảo lộn chính phụ."
                ),
                QuizQuestion("q_c2_3_2", TocflLevel.C2, "c2_l3", "成語運用", "Vận dụng thành ngữ", null,
                    "防範颱風災害不能等風雨來了才行動，平時就應（　），檢查排水系統。",
                    "Chuẩn bị trước khi biến cố xảy ra",
                    listOf("事半功倍", "未雨綢繆", "斷章取義", "本末倒置"), 1,
                    "比喻事先做好準備以防患未然，用「未雨綢繆」。",
                    "「未雨綢繆」 = lo xa, phòng trước khi mưa."
                )
            )
        ),

        // C2-4
        Lesson(
            id = "c2_l4",
            level = TocflLevel.C2,
            order = 4,
            titleZh = "哲學思辨與倫理兩難",
            titleVi = "Tư duy triết học & Lưỡng nan đạo đức",
            objectiveZh = "探討科技倫理、自由與責任邊界，以及精鍊議論文轉折句型。",
            objectiveVi = "Phân tích đạo đức công nghệ, ranh giới tự do – trách nhiệm và cấu trúc nghị luận C2.",
            vocabList = listOf(
                VocabItem("v_c2_4_1", TocflLevel.C2, "c2_l4", "悖論", "bèilùn", "ㄅㄟˋ ㄌㄨㄣˋ", "名 / N", "Nghịch lý (Paradox)", "效率悖論。", "資訊越多反而讓人越難抉擇，正是當代著名的選擇悖論。", "Zīxùn yuè duō fǎn'ér ràng rén yuè nán juézé, zhèngshì dāngdài zhùmíng de xuǎnzé bèilùn.", "Thông tin càng nhiều càng khó chọn — chính là nghịch lý lựa chọn."),
                VocabItem("v_c2_4_2", TocflLevel.C2, "c2_l4", "兩難", "liǎngnán", "ㄌㄧㄤˇ ㄋㄢˊ", "名・形 / N, Adj", "Tiến thoái lưỡng nan / Khó xử", "道德兩難。", "自動駕駛車在緊急狀況下的決策引發深層倫理兩難。", "Zìdòng jiàshǐchē zài jǐnjí zhuàngkuàng xià de juécè yǐnfā shēncéng lúnlǐ liǎngnán.", "Quyết định của xe tự lái khi khẩn cấp gây ra lưỡng nan đạo đức sâu sắc."),
                VocabItem("v_c2_4_3", TocflLevel.C2, "c2_l4", "權宜之計", "quányí zhī jì", "ㄑㄩㄢˊ ㄧˊ ㄓ ㄐㄧˋ", "慣用語 / Phrase", "Giải pháp tình thế tạm thời", "非長久之策。", "臨時補助僅屬權宜之計，根本之道仍在產業升級。", "Línshí bǔzhù jǐn shǔ quányí zhī jì, gēnběn zhī dào réng zài chǎnyè shēngjí.", "Trợ cấp tạm thời chỉ là giải pháp tình thế, gốc rễ vẫn là nâng cấp ngành."),
                VocabItem("v_c2_4_4", TocflLevel.C2, "c2_l4", "省思", "xǐngsī", "ㄒㄧㄥˇ ㄙ", "動・名 / V, N", "Tự suy ngẫm sâu sắc", "深切省思。", "這部作品引領觀眾對科技發展與人性價值展開省思。", "Zhè bù zuòpǐn yǐnlǐng guānzhòng duì kējì fāzhǎn yǔ rénxìng jiàzhí zhǎnkāi xǐngsī.", "Tác phẩm dẫn dắt khán giả suy ngẫm sâu về công nghệ và giá trị nhân văn."),
                VocabItem("v_c2_4_5", TocflLevel.C2, "c2_l4", "兼顧", "jiāngù", "ㄐㄧㄢ ㄍㄨˋ", "動 / V", "Quan tâm song hành cả hai mặt", "兼顧效率與公平。", "理想政策應設法兼顧創新自由與公共安全。", "Lǐxiǎng zhèngcè yīng shèfǎ jiāngù chuàngxīn zìyóu yǔ gōnggòng ānquán.", "Chính sách lý tưởng cần cân bằng tự do sáng tạo và an toàn công cộng."),
                VocabItem("v_c2_4_6", TocflLevel.C2, "c2_l4", "詰問", "jiéwèn", "ㄐㄧㄝˊ ㄨㄣˋ", "動 / V", "Chất vấn gay gắt / Truy vấn", "自我詰問。", "哲學家的職責在於不斷詰問那些被視為理所當然的前提。", "Zhéxuéjiā de zhízé zàiyú búduàn jiéwèn nàxiē bèi shìwéi lǐsuǒdāngrán de qiántí.", "Trách nhiệm của triết gia là chất vấn những tiền đề tưởng chừng hiển nhiên.")
            ),
            grammarList = listOf(
                GrammarPoint(
                    id = "g_c2_4_1", level = TocflLevel.C2, lessonId = "c2_l4",
                    pattern = "非但⋯⋯，且／反倒⋯⋯",
                    titleVi = "Không những không... mà ngược lại còn... (非但)",
                    explanationZh = "「不但」的典雅文言升級版，強化反差效果。",
                    explanationVi = "Cấu trúc nghị luận đỉnh cao của C2 (thay cho 不但).",
                    tipVi = "Ví dụ: 「此舉非但無助於釐清真相，反倒加劇對立。」",
                    examples = listOf(
                        GrammarExample("倉促立法非但難以止紛，反倒衍生新的爭議。", "Cāngcù lìfǎ fēidàn nányǐ zhǐfēn, fǎndào yǎnshēng xīn de zhēngyì.", "Lập pháp vội vã chẳng những khó dập tranh cãi mà còn sinh thêm mâu thuẫn."),
                        GrammarExample("過度簡化複雜議題，非但失之偏頗，且易誤導公眾。", "Guòdù jiǎnhuà fùzá yìtí, fēidàn shīzhī piānpō, qiě yì wùdǎo gōngzhòng.", "Đơn giản hóa quá mức chẳng những phiến diện mà còn dễ dẫn dắt sai.")
                    )
                ),
                GrammarPoint(
                    id = "g_c2_4_2", level = TocflLevel.C2, lessonId = "c2_l4",
                    pattern = "無非是⋯⋯ / 不外乎⋯⋯",
                    titleVi = "Chẳng qua chỉ là / Không ngoài... (歸納本質)",
                    explanationZh = "用以總結複雜現象背後的根本原因或核心動機，語氣冷靜精闢。",
                    explanationVi = "Tóm gọn bản chất cốt lõi của một vấn đề (thường gặp trong đề tìm ý chính C2).",
                    tipVi = "Ví dụ: 「爭議核心無非在於權利與義務的分配。」",
                    examples = listOf(
                        GrammarExample("各方爭辯的焦點，無非是個人隱私與公共利益如何劃界。", "Gèfāng zhēngbiàn de jiāodiǎn, wúfēi shì gèrén yǐnsī yǔ gōnggòng lìyì rúhé huàjiè.", "Tiêu điểm tranh luận chẳng qua nằm ở ranh giới giữa riêng tư và lợi ích công."),
                        GrammarExample("語言學習的根本關鍵，不外乎持續輸入與真實輸出。", "Yǔyán xuéxí de gēnběn guānjiàn, búwàihū chíxù shūrù yǔ zhēnshí shūchū.", "Chìa khóa học ngôn ngữ không ngoài việc tiếp thu liên tục và thực hành thật.")
                    )
                )
            ),
            quizList = listOf(
                QuizQuestion("q_c2_4_1", TocflLevel.C2, "c2_l4", "詞彙選擇", "Chọn cụm từ học thuật", null,
                    "在面臨財政赤字時，刪減教育經費充其量只是應急的（　），絕非百年樹人之策。",
                    "Giải pháp đối phó tạm thời không bền vững",
                    listOf("權宜之計", "畫龍點睛", "相輔相成", "潛移默化"), 0,
                    "「權宜之計」指為應付眼前情況而採取的暫時辦法。",
                    "「權宜之計」 nghĩa là giải pháp tình thế."
                ),
                QuizQuestion("q_c2_4_2", TocflLevel.C2, "c2_l4", "篇章閱讀", "Đọc hiểu triết luận",
                    "自由若脫離自我節制，便可能侵蝕他人自由；然而過度強調規範，又恐扼殺創造活力。如何在兩者間取得動態平衡，考驗著社會的集體智慧。",
                    "根據短文，作者對「自由」與「規範」的關係抱持何種立場？", "Chú ý câu kết 「如何在兩者間取得動態平衡」",
                    listOf("規範越嚴格越好", "完全取消所有規則", "應追求兩者間的動態平衡", "自由與規範毫無關聯"), 2,
                    "作者明確指出需要「取得動態平衡」。",
                    "Tác giả chủ trương tìm điểm cân bằng động giữa tự do và quy tắc."
                )
            )
        ),

        // C2-5
        Lesson(
            id = "c2_l5",
            level = TocflLevel.C2,
            order = 5,
            titleZh = "現代文學與修辭賞析",
            titleVi = "Văn học hiện đại & Phân tích tu từ",
            objectiveZh = "欣賞象徵、反諷、留白與隱喻等文學表現手法。",
            objectiveVi = "Thưởng thức biểu tượng, châm biếm, khoảng lặng (留白) và ẩn dụ trong văn học Hoa ngữ.",
            vocabList = listOf(
                VocabItem("v_c2_5_1", TocflLevel.C2, "c2_l5", "隱喻", "yǐnyù", "ㄧㄣˇ ㄩˋ", "名・動 / N, V", "Ẩn dụ (Metaphor)", "文學隱喻。", "小說以不斷漲潮的海岸線隱喻時代無法抗拒的變遷。", "Xiǎoshuō yǐ búduàn zhǎngcháo de hǎi'ànxiàn yǐnyù shídài wúfǎ kàngjù de biànqiān.", "Tiểu thuyết dùng bờ biển triều lên ẩn dụ sự đổi thay không thể cưỡng."),
                VocabItem("v_c2_5_2", TocflLevel.C2, "c2_l5", "反諷", "fǎnfěng", "ㄈㄢˇ ㄈㄥˇ", "名・動 / N, V", "Châm biếm / Nghịch lý mỉa mai (Irony)", "辛辣的反諷。", "作者運用輕快筆調描寫荒謬場景，形成強烈反諷。", "Zuòzhě yùnyòng qīngkuài bǐdiào miáoxiě huāngmiù chǎngjǐng, xíngchéng qiángliè fǎnfěng.", "Tác giả dùng giọng văn nhẹ nhàng tả cảnh phi lý tạo sự mỉa mai sâu."),
                VocabItem("v_c2_5_3", TocflLevel.C2, "c2_l5", "留白", "liúbái", "ㄌㄧㄡˊ ㄅㄞˊ", "名・動 / N, V", "Khoảng lặng / Chừa khoảng trống nghệ thuật", "山水畫的留白美學。", "結局刻意留白，賦予讀者無限的想像與解讀空間。", "Jiéjú kèyì liúbái, fùyǔ dúzhě wúxiàn de xiǎngxiàng yǔ jiědú kōngjiān.", "Cái kết cố ý bỏ lửng trao cho độc giả không gian tưởng tượng vô hạn."),
                VocabItem("v_c2_5_4", TocflLevel.C2, "c2_l5", "細膩", "xìnì", "ㄒㄧˋ ㄋㄧˋ", "形 / Adj", "Tinh tế / Tỉ mỉ (cảm xúc, miêu tả)", "筆觸細膩。", "這篇散文對祖孫情誼的描摹極為細膩動人。", "Zhè piān sǎnwén duì zǔsūn qíngyì de miáomó jíwéi xìnì dòngrén.", "Bài tản văn này khắc họa tình cảm ông cháu vô cùng tinh tế cảm động."),
                VocabItem("v_c2_5_5", TocflLevel.C2, "c2_l5", "共鳴", "gòngmíng", "ㄍㄨㄥˋ ㄇㄧㄥˊ", "名・動 / N, V", "Sự đồng cảm / Cộng hưởng", "引起強烈共鳴。", "平實真摯的語言往往比華麗辭藻更能引發讀者共鳴。", "Píngshí zhēnzhì de yǔyán wǎngwǎng bǐ huálì cízǎo gèng néng yǐnfā dúzhě gòngmíng.", "Ngôn ngữ mộc mạc chân thành dễ tạo đồng cảm hơn lời hoa mỹ."),
                VocabItem("v_c2_5_6", TocflLevel.C2, "c2_l5", "淬鍊", "cuìliàn", "ㄘㄨㄟˋ ㄌㄧㄢˋ", "動 / V", "Tôi luyện / Rèn giũa tinh hoa", "時間淬鍊出的文字。", "經歷歲月淬鍊的作品，愈發散發溫潤的光澤。", "Jīnglì suìyuè cuìliàn de zuòpǐn, yùfā sànfā wēnrùn de guāngzé.", "Tác phẩm được thời gian tôi luyện càng tỏa sáng dịu dàng.")
            ),
            grammarList = listOf(
                GrammarPoint(
                    id = "g_c2_5_1", level = TocflLevel.C2, lessonId = "c2_l5",
                    pattern = "愈發 / 愈加 + Adj",
                    titleVi = "Càng lúc càng... (văn học tinh tế 「愈發」)",
                    explanationZh = "「越來越」的古典優雅形式，常見於散文與藝文評論。",
                    explanationVi = "Tương đương 'ngày càng...' với sắc thái giàu tính văn chương.",
                    tipVi = "Ví dụ: 「夜色愈發深沉，思鄉之情油然而生。」",
                    examples = listOf(
                        GrammarExample("這座老城在細雨籠罩下顯得愈發靜謐。", "Zhè zuò lǎochéng zài xìyǔ lǒngzhào xià xiǎnde yùfā jìngmì.", "Thành phố cổ dưới làn mưa phùn trở nên càng thêm tĩnh mịch."),
                        GrammarExample("經過反覆閱讀，我愈發體會到文字背後的深意。", "Jīngguò fǎnfù yuèdú, wǒ yùfā tǐhuì dào wénzì bèihòu de shēnyì.", "Sau khi đọc đi đọc lại, tôi càng thấm thía ý sâu sau con chữ.")
                    )
                )
            ),
            quizList = listOf(
                QuizQuestion("q_c2_5_1", TocflLevel.C2, "c2_l5", "文學賞析", "Cảm thụ văn học",
                    "這部小說在最高潮處戛然而止，並未交代主角最終命運，讓讀者久久沉浸在餘韻之中。",
                    "作者採用了哪一種藝術手法？", "Chưa kể hết để độc giả tự cảm nhận",
                    listOf("畫蛇添足", "留白", "反詰", "誇飾"), 1,
                    "刻意不說滿、留出空間讓讀者自行體會即「留白」。",
                    "Kỹ pháp bỏ lửng gợi dư âm gọi là 「留白」."
                ),
                QuizQuestion("q_c2_5_2", TocflLevel.C2, "c2_l5", "詞彙選擇", "Chọn từ văn học", null,
                    "離鄉背井多年的作家以質樸筆觸書寫故鄉味覺記憶，深深引發海外遊子的（　）。",
                    "Cảm giác đồng điệu trong lòng người đọc",
                    listOf("悖論", "共鳴", "詰問", "權衡"), 1,
                    "觸動讀者內心產生相同情感稱為「共鳴」。",
                    "「共鳴」 nghĩa là sự đồng cảm cộng hưởng."
                )
            )
        ),

        // C2-6
        Lesson(
            id = "c2_l6",
            level = TocflLevel.C2,
            order = 6,
            titleZh = "翻譯理論與語用微妙",
            titleVi = "Lý thuyết dịch thuật & Ngữ dụng tinh tế",
            objectiveZh = "探討中越互譯的「信、達、雅」、語氣轉折與文化負載詞處理。",
            objectiveVi = "Tìm hiểu nguyên tắc dịch Trung–Việt (Tín–Đạt–Nhã) và xử lý từ văn hóa đặc thù.",
            vocabList = listOf(
                VocabItem("v_c2_6_1", TocflLevel.C2, "c2_l6", "語境", "yǔjìng", "ㄩˇ ㄐㄧㄥˋ", "名 / N", "Ngữ cảnh (Context)", "依語境判讀詞義。", "同一個詞彙在不同語境中往往蘊含截然不同的情感。", "Tóng yí gè cíhuì zài bùtóng yǔjìng zhōng wǎngwǎng yùnhán jiérán bùtóng de qínggǎn.", "Cùng một từ trong ngữ cảnh khác nhau có thể mang cảm xúc trái ngược."),
                VocabItem("v_c2_6_2", TocflLevel.C2, "c2_l6", "契合", "qìhé", "ㄑㄧˋ ㄏㄜˊ", "動・形 / V, Adj", "Phù hợp khít khao / Hòa hợp", "高度契合。", "優秀譯者總能找到與原文精神最契合的目標語表達。", "Yōuxiù yìzhě zǒng néng zhǎodào yǔ yuánwén jīngshén zuì qìhé de mùbiāoyǔ biǎodá.", "Dịch giả giỏi luôn tìm cách diễn đạt khớp nhất với tinh thần bản gốc."),
                VocabItem("v_c2_6_3", TocflLevel.C2, "c2_l6", "蘊含", "yùnhán", "ㄩㄣˋ ㄏㄢˊ", "動 / V", "Chứa đựng / Hàm chứa (ý nghĩa sâu)", "蘊含哲理。", "這句越南俗諺蘊含著豐富的生活智慧。", "Zhè jù Yuènán súyàn yùnhán zhe fēngfù de shēnghuó zhìhuì.", "Câu tục ngữ Việt Nam này hàm chứa trí tuệ đời sống phong phú."),
                VocabItem("v_c2_6_4", TocflLevel.C2, "c2_l6", "曲解", "qūjiě", "ㄑㄩ ㄐㄧㄝˇ", "動 / V", "Bóp méo / Hiểu sai ý", "避免曲解。", "若忽略文化典故而逐字硬譯，極易曲解原意。", "Ruò hūlüè wénhuà diǎngù ér zhúzì yìngyì, jíyì qūjiě yuányì.", "Bỏ qua điển tích mà dịch từng chữ dễ làm sai lệch ý gốc."),
                VocabItem("v_c2_6_5", TocflLevel.C2, "c2_l6", "截然不同", "jiérán bùtóng", "ㄐㄧㄝˊ ㄖㄢˊ ㄅㄨˋ ㄊㄨㄥˊ", "成語 / Idiom", "Khác biệt hoàn toàn", "強烈對比。", "同一漢字詞在台越兩地的日常聯想有時截然不同。", "Tóng yì Hànzì cí zài Tái-Yuè liǎngdì de rìcháng liánxiǎng yǒushí jiérán bùtóng.", "Cùng một từ Hán Việt nhưng liên tưởng ở Đài và Việt đôi khi khác hẳn."),
                VocabItem("v_c2_6_6", TocflLevel.C2, "c2_l6", "斟酌", "zhēnzhuó", "ㄓㄣ ㄓㄨㄛˊ", "動 / V", "Cân nhắc kỹ lưỡng (từng từ, ý tứ)", "反覆斟酌。", "這份外交聲明每一措辭皆經過專家再三斟酌。", "Zhè fèn wàijiāo shēngmíng měi yī cuòcí jiē jīngguò zhuānjiā zàisān zhēnzhuó.", "Từng từ ngữ trong tuyên bố ngoại giao đều được chuyên gia cân nhắc kỹ.")
            ),
            grammarList = listOf(
                GrammarPoint(
                    id = "g_c2_6_1", level = TocflLevel.C2, lessonId = "c2_l6",
                    pattern = "與之相比 / 截然不同",
                    titleVi = "So với điều đó... (與之相比)",
                    explanationZh = "「之」代指前文提及的對象，簡潔凝鍊，廣泛用於學術論文對比段落。",
                    explanationVi = "「之」 đại diện cho đối tượng đã nêu ở câu trước, tránh lặp từ dài dòng.",
                    tipVi = "Ví dụ: 「口譯著重即時反應；與之相比，筆譯更講究推敲。」",
                    examples = listOf(
                        GrammarExample("直譯重視字面忠實；與之相比，意譯更著眼於讀者感受。", "Zhíyì zhòngshì zìmiàn zhōngshí; yǔ zhī xiāngbǐ, yìyì gèng zhuóyǎn yú dúzhě gǎnshòu.", "Dịch thẳng trọng sát chữ; so với đó, dịch ý chú trọng cảm nhận độc giả."),
                        GrammarExample("台語與華語的語調系統截然不同。", "Táiyǔ yǔ Huáyǔ de yǔdiào xìtǒng jiérán bùtóng.", "Hệ thống thanh điệu tiếng Đài và tiếng Hoa khác biệt hoàn toàn.")
                    )
                )
            ),
            quizList = listOf(
                QuizQuestion("q_c2_6_1", TocflLevel.C2, "c2_l6", "翻譯實務", "Thực hành dịch Trung–Việt", null,
                    "台灣說的「飯店」與越南語對應詞語意（　），翻譯時不可貿然直譯。",
                    "Khác nhau rõ rệt hoàn toàn",
                    listOf("如出一轍", "截然不同", "大同小異", "異曲同工"), 1,
                    "兩者分別指旅館與餐廳，語義差距極大，故用「截然不同」。",
                    "「截然不同」 nghĩa là hoàn toàn khác biệt."
                ),
                QuizQuestion("q_c2_6_2", TocflLevel.C2, "c2_l6", "詞彙選擇", "Chọn động từ chính xác", null,
                    "寫作正式演講稿時，作者對每一個形容詞都反覆（　），力求精準傳神。",
                    "Suy nghĩ cân nhắc kỹ từng câu chữ",
                    listOf("詰問", "斟酌", "曲解", "驅使"), 1,
                    "反覆推敲措辭是否恰當稱為「斟酌」。",
                    "「斟酌」 nghĩa là cân nhắc thận trọng."
                )
            )
        ),

        // C2-7
        Lesson(
            id = "c2_l7",
            level = TocflLevel.C2,
            order = 7,
            titleZh = "建築美學與文化資產保存",
            titleVi = "Thẩm mỹ kiến trúc & Bảo tồn di sản",
            objectiveZh = "探討古蹟修復、老屋活化、空間記憶與高階人文論述。",
            objectiveVi = "Đọc hiểu bài luận về trùng tu di tích, hồi sinh nhà cổ và ký ức đô thị.",
            vocabList = listOf(
                VocabItem("v_c2_7_1", TocflLevel.C2, "c2_l7", "活化", "huóhuà", "ㄏㄨㄛˊ ㄏㄨㄚˋ", "動 / V", "Làm sống lại / Tái sinh công năng di sản", "老屋活化再利用。", "團隊透過老屋活化計畫，讓百年街屋重現生機。", "Tuánduì tòuguò lǎowū huóhuà jìhuà, ràng bǎinián jiēwū chóngxiàn shēngjī.", "Nhóm thông qua dự án hồi sinh nhà cổ giúp dãy phố trăm năm sống lại."),
                VocabItem("v_c2_7_2", TocflLevel.C2, "c2_l7", "修復", "xiūfù", "ㄒㄧㄡ ㄈㄨˋ", "動 / V", "Trùng tu / Phục chế", "古蹟修復。", "文資修復秉持修舊如舊原則，尊重歷史痕跡。", "Wénzī xiūfù bǐngchí xiūjiù rújiù yuánzé, zūnzhòng lìshǐ hénjī.", "Trùng tu di sản giữ nguyên tắc 'sửa cũ như cũ', tôn trọng dấu vết lịch sử."),
                VocabItem("v_c2_7_3", TocflLevel.C2, "c2_l7", "脈絡", "màiluò", "ㄇㄞˋ ㄌㄨㄛˋ", "名 / N", "Mạch nguồn / Bối cảnh lịch sử", "歷史脈絡、文化脈絡。", "城市規劃若割裂歷史脈絡，容易淪為千篇一律的水泥叢林。", "Chéngshì guīhuà ruò gēliè lìshǐ màiluò, róngyì lúnwéi qiānpiān yílǜ de shuǐní cónglín.", "Quy hoạch cắt đứt mạch lịch sử dễ biến thành rừng bê tông na ná nhau."),
                VocabItem("v_c2_7_4", TocflLevel.C2, "c2_l7", "底蘊", "dǐyùn", "ㄉㄧˇ ㄩㄣˋ", "名 / N", "Chiều sâu nội lực / Nền tảng văn hóa", "文化底蘊。", "府城台南以深厚的人文底蘊與工藝傳承聞名。", "Fǔchéng Táinán yǐ shēnhòu de rénwén dǐyùn yǔ gōngyì chuánchéng wénmíng.", "Đài Nam nổi tiếng với chiều sâu văn hóa và nghề thủ công truyền thống."),
                VocabItem("v_c2_7_5", TocflLevel.C2, "c2_l7", "千篇一律", "qiānpiān yílǜ", "ㄑㄧㄢ ㄆㄧㄢ ㄧ ㄌㄩˋ", "成語 / Idiom", "Rập khuôn giống hệt nhau / Nhàm chán", "貶義成語。", "觀光老街若只賣同款紀念品，難免顯得千篇一律。", "Guānguāng lǎojiē ruò zhǐ mài tóngkuǎn jìniànpǐn, nánmiǎn xiǎnde qiānpiān yílǜ.", "Phố cổ chỉ bán cùng một loại quà dễ trở nên rập khuôn nhàm chán."),
                VocabItem("v_c2_7_6", TocflLevel.C2, "c2_l7", "傳承", "chuánchéng", "ㄔㄨㄢˊ ㄔㄥˊ", "動・名 / V, N", "Kế thừa & truyền nối qua thế hệ", "文化傳承。", "年輕匠師的投入為傳統木雕工藝帶來新的傳承契機。", "Niánqīng jiàngshī de tóurù wèi chuántǒng mùdiāo gōngyì dàilái xīn de chuánchéng qìjī.", "Sự dấn thân của nghệ nhân trẻ mở ra cơ hội kế thừa nghề điêu khắc gỗ.")
            ),
            grammarList = listOf(
                GrammarPoint(
                    id = "g_c2_7_1", level = TocflLevel.C2, lessonId = "c2_l7",
                    pattern = "唯有⋯⋯，方能⋯⋯",
                    titleVi = "Chỉ có... mới có thể... (唯…方…)",
                    explanationZh = "「只有⋯⋯才⋯⋯」的最高級書面形式，常作為社論與學術論文的收束金句。",
                    explanationVi = "Tương đương 'chỉ duy nhất... mới có thể...' (tạo khí thế đanh thép cho đoạn kết bài).",
                    tipVi = "Ví dụ: 「唯有兼顧保存與創新，老城方能永續。」",
                    examples = listOf(
                        GrammarExample("唯有尊重過去的記憶，城市方能走出獨特的未來。", "Wéiyǒu zūnzhòng guòqù de jìyì, chéngshì fāng néng zǒuchū dútè de wèilái.", "Chỉ khi tôn trọng ký ức quá khứ, thành phố mới tạo nên tương lai độc đáo."),
                        GrammarExample("唯有跨世代對話，傳統技藝方能綿延不絕。", "Wéiyǒu kuà shìdài duìhuà, chuántǒng jìyì fāng néng miányán bùjué.", "Chỉ khi đối thoại giữa các thế hệ, nghề truyền thống mới trường tồn.")
                    )
                )
            ),
            quizList = listOf(
                QuizQuestion("q_c2_7_1", TocflLevel.C2, "c2_l7", "成語選擇", "Chọn thành ngữ phù hợp", null,
                    "各地夜市若皆照搬同一套商業模式，失去地方故事，最終將變得（　）。",
                    "Trở nên rập khuôn, mất bản sắc riêng",
                    listOf("精益求精", "千篇一律", "未雨綢繆", "循序漸進"), 1,
                    "形容事物毫無變化與創意用「千篇一律」。",
                    "「千篇一律」 nghĩa là rập khuôn giống nhau."
                ),
                QuizQuestion("q_c2_7_2", TocflLevel.C2, "c2_l7", "閱讀理解", "Đọc hiểu văn hóa",
                    "古蹟修復並非將歷史凍結於真空，而是透過審慎的當代介入，使其在現代日常生活中重新獲得呼吸的空間。",
                    "這句話的核心精神為何？", "Chú ý cụm từ 「重新獲得呼吸的空間」",
                    listOf("把所有老建築全部拆除重建", "完全禁止民眾靠近歷史建築", "讓古蹟融入當代生活並延續生命力", "只能按照外國風格裝修"), 2,
                    "作者主張「活化」古蹟，讓歷史建築在當代生活中延續價值。",
                    "Bảo tồn không phải đóng băng mà để di sản sống lại trong đời sống hiện đại."
                )
            )
        ),

        // C2-8
        Lesson(
            id = "c2_l8",
            level = TocflLevel.C2,
            order = 8,
            titleZh = "生態倫理與人類世反思",
            titleVi = "Đạo đức sinh thái & Suy ngẫm kỷ nhân sinh",
            objectiveZh = "掌握生物多樣性、環境正義、反噬效應等高階科學人文詞彙。",
            objectiveVi = "Đọc hiểu bài luận về đa dạng sinh học, công lý môi trường và hệ lụy sinh thái.",
            vocabList = listOf(
                VocabItem("v_c2_8_1", TocflLevel.C2, "c2_l8", "反噬", "fǎnshì", "ㄈㄢˇ ㄕˋ", "動 / V", "Phản tác dụng / Quay lại cắn ngược (Backlash)", "大自然的反噬。", "無止境地掠奪自然資源，終將招致生態系統的劇烈反噬。", "Wú zhǐjìng de lüèduó zìrán zīyuán, zhōngjiāng zhāozhì shēngtài xìtǒng de jùliè fǎnshì.", "Khai thác vô tận tài nguyên cuối cùng sẽ chịu sự phản đòn của sinh thái."),
                VocabItem("v_c2_8_2", TocflLevel.C2, "c2_l8", "共存共榮", "gòngcún gòngróng", "ㄍㄨㄥˋ ㄘㄨㄣˊ ㄍㄨㄥˋ ㄖㄨㄥˊ", "成語 / Idiom", "Cùng tồn tại và cùng phát triển phồn vinh", "人與自然共存共榮。", "保育政策旨在探尋經濟生計與野生動物共存共榮之道。", "Bǎoyù zhèngcè zhǐzài tànxún jīngjì shēngjì yǔ yěshēng dòngwù gòngcún gòngróng zhī dào.", "Chính sách bảo tồn hướng tới sự chung sống hài hòa."),
                VocabItem("v_c2_8_3", TocflLevel.C2, "c2_l8", "掠奪", "lüèduó", "ㄌㄩㄝˋ ㄉㄨㄛˊ", "動 / V", "Vơ vét / Khai thác cạn kiệt", "過度掠奪。", "人類應從掠奪式的開發轉向循環再生的永續思維。", "Rénlèi yīng cóng lüèduó shì de kāifā zhuǎnxiàng xúnhuán zàishēng de yǒngxù sīwéi.", "Loài người cần chuyển từ khai thác cạn kiệt sang tư duy tuần hoàn."),
                VocabItem("v_c2_8_4", TocflLevel.C2, "c2_l8", "棲地", "qīdì", "ㄑㄧ ㄉㄧˋ", "名 / N", "Môi trường sống tự nhiên (Habitat)", "保育野生動物棲地。", "濕地開發計畫必須審慎評估對候鳥棲地的長期衝擊。", "Shīdì kāifā jìhuà bìxū shěnshèn pínggū duì hòuniǎo qīdì de chángqī chōngjí.", "Dự án vùng đất ngập nước cần đánh giá tác động lên nơi ở chim di trú."),
                VocabItem("v_c2_8_5", TocflLevel.C2, "c2_l8", "脆弱", "cuìruò", "ㄘㄨㄟˋ ㄖㄨㄛˋ", "形 / Adj", "Mong manh / Dễ tổn thương", "脆弱的生態鏈。", "珊瑚礁生態系對海水升溫極度脆弱。", "Shānhújiāo shēngtài xì duì hǎishuǐ shēngwēn jídù cuìruò.", "Hệ sinh thái san hô cực kỳ mong manh trước nhiệt độ biển tăng.")
            ),
            grammarList = listOf(
                GrammarPoint(
                    id = "g_c2_8_1", level = TocflLevel.C2, lessonId = "c2_l8",
                    pattern = "旨在 + V / 目的",
                    titleVi = "Nhằm mục đích... (旨在)",
                    explanationZh = "「目的是在於」的高雅書面動詞，常用於報告摘要、政策介紹與學術文章。",
                    explanationVi = "Cấu trúc chuẩn học thuật C2 thay cho 「目的是為了」.",
                    tipVi = "Ví dụ: 「本研究旨在釐清城市熱島效應的成因。」",
                    examples = listOf(
                        GrammarExample("這項跨國保育倡議旨在守護即將消失的紅樹林棲地。", "Zhè xiàng kuàguó bǎoyù chàngyì zhǐzài shǒuhù jíjiāng xiāoshī de hóngshùlín qīdì.", "Sáng kiến bảo tồn này nhằm bảo vệ rừng ngập mặn sắp biến mất."),
                        GrammarExample("該法案旨在追究高排放企業的環境修復責任。", "Gāi fǎ'àn zhǐzài zhuījiū gāo páifàng qǐyè de huánjìng xiūfù zérèn.", "Đạo luật này nhằm truy cứu trách nhiệm phục hồi môi trường của doanh nghiệp.")
                    )
                )
            ),
            quizList = listOf(
                QuizQuestion("q_c2_8_1", TocflLevel.C2, "c2_l8", "詞彙選擇", "Chọn từ vựng chính xác", null,
                    "人類對森林與海洋無節制地消耗，最終必將面臨極端氣候帶來的（　）。",
                    "Hậu quả nghiêm trọng quay ngược lại trừng phạt",
                    listOf("共鳴", "反噬", "斟酌", "留白"), 1,
                    "不良行為最終引發自身承受的嚴重惡果稱為「反噬」。",
                    "「反噬」 nghĩa là hệ lụy quay ngược lại tấn công chính mình."
                ),
                QuizQuestion("q_c2_8_2", TocflLevel.C2, "c2_l8", "書面語辨析", "Dùng từ trang trọng", null,
                    "這份研究計畫（　）分析台灣南部沿海濕地的鳥類遷徙路徑。",
                    "Cụm từ học thuật nghĩa là 'nhằm mục đích'",
                    listOf("旨在", "唯恐", "莫過於", "反而"), 0,
                    "「旨在」用於說明計畫、研究或制度的根本宗旨。",
                    "「旨在」 nghĩa là 'nhằm mục đích'."
                )
            )
        ),

        // C2-9
        Lesson(
            id = "c2_l9",
            level = TocflLevel.C2,
            order = 9,
            titleZh = "藝術評論與美學視野",
            titleVi = "Phê bình nghệ thuật & Tầm nhìn mỹ học",
            objectiveZh = "以精準優雅的評論語言分析音樂、電影、繪畫與當代創作。",
            objectiveVi = "Phân tích phim ảnh, âm nhạc, mỹ thuật bằng ngôn ngữ phê bình tinh tế.",
            vocabList = listOf(
                VocabItem("v_c2_9_1", TocflLevel.C2, "c2_l9", "張力", "zhānglì", "ㄓㄤ ㄌㄧˋ", "名 / N", "Sức căng nghệ thuật / Kịch tính (Tension)", "戲劇張力。", "該片透過長鏡頭凝視沉寂，營造出令人屏息的戲劇張力。", "Gāi piàn tòuguò cháng jìngtóu níngshì chénjì, yíngzào chū lìng rén bǐngxī de xìjù zhānglì.", "Bộ phim dùng cú máy dài tạo nên sức căng kịch tính nghẹt thở."),
                VocabItem("v_c2_9_2", TocflLevel.C2, "c2_l9", "格局", "géjú", "ㄍㄜˊ ㄐㄩˊ", "名 / N", "Tầm vóc / Quy mô tư tưởng", "視野與格局。", "這部史詩紀錄片展現了罕見的歷史格局與人文關懷。", "Zhè bù shǐshī jìlùpiàn zhǎnxiàn le hǎnjiàn de lìshǐ géjú yǔ rénwén guānhuái.", "Phim tài liệu sử thi này thể hiện tầm vóc lịch sử hiếm thấy."),
                VocabItem("v_c2_9_3", TocflLevel.C2, "c2_l9", "蘊藉", "yùnjiè", "ㄩㄣˋ ㄐㄧㄝˋ", "形 / Adj", "Sâu lắng, hàm súc không phô trương", "含蓄蘊藉。", "台灣新浪潮電影往往帶有蘊藉而內斂的情感氣質。", "Táiwān xīnlàngcháo diànyǐng wǎngwǎng dàiyǒu yùnjiè ér nèiliǎn de qínggǎn qìzhì.", "Phim làn sóng mới Đài Loan thường mang cảm xúc hàm súc sâu lắng."),
                VocabItem("v_c2_9_4", TocflLevel.C2, "c2_l9", "獨樹一幟", "dúshù yízhì", "ㄉㄨˊ ㄕㄨˋ ㄧ ㄓˋ", "成語 / Idiom", "Một phong cách riêng biệt độc đáo", "風格鮮明。", "他在色彩運用上獨樹一幟，一眼便能辨識其作品。", "Tā zài sècǎi yùnyòng shàng dúshù yízhì, yìyǎn biàn néng biànshì qí zuòpǐn.", "Cách dùng màu của ông ấy độc đáo riêng biệt, nhìn là nhận ra ngay."),
                VocabItem("v_c2_9_5", TocflLevel.C2, "c2_l9", "匠心獨具", "jiàngxīn dújù", "ㄐㄧㄤˋ ㄒㄧㄣ ㄉㄨˊ ㄐㄩˋ", "成語 / Idiom", "Sáng tạo tinh xảo đầy tâm huyết", "設計巧思。", "此場地燈光與動線安排匠心獨具，令人讚嘆。", "Cǐ chǎngdì dēngguāng yǔ dòngxiàn ānpái jiàngxīn dújù, lìng rén zàntàn.", "Ánh sáng và bố cục không gian này thiết kế cực kỳ tinh xảo.")
            ),
            grammarList = listOf(
                GrammarPoint(
                    id = "g_c2_9_1", level = TocflLevel.C2, lessonId = "c2_l9",
                    pattern = "與其謂之 A，毋寧稱之為 B",
                    titleVi = "Thay vì gọi là A, thà gọi là B còn xác đáng hơn",
                    explanationZh = "「與其說⋯⋯不如說⋯⋯」的最高階文言形式，展現精湛中文修養。",
                    explanationVi = "Phiên bản văn chương tinh tế bậc nhất của 「與其說⋯⋯不如說⋯⋯」.",
                    tipVi = "Đọc hiểu C2 hay kiểm tra sự tương đương của 「毋寧」 = 「不如」.",
                    examples = listOf(
                        GrammarExample("這座空間與其謂之美術館，毋寧稱之為城市心靈的避難所。", "Zhè zuò kōngjiān yǔqí wèi zhī měishùguǎn, wúníng chēng zhī wéi chéngshì xīnlíng de bìnànsuǒ.", "Không gian này nói là bảo tàng không bằng gọi là nơi trú ẩn tâm hồn."),
                        GrammarExample("他的創作與其謂之紀實，毋寧稱之為詩意的記憶重組。", "Tā de chuàngzuò yǔqí wèi zhī jìshí, wúníng chēng zhī wéi shīyì de jìyì chóngzǔ.", "Tác phẩm của anh ấy nói là ghi chép không bằng tái dựng ký ức đầy thơ.")
                    )
                )
            ),
            quizList = listOf(
                QuizQuestion("q_c2_9_1", TocflLevel.C2, "c2_l9", "成語選擇", "Chọn thành ngữ nghệ thuật", null,
                    "這位年輕導演在敘事節奏上（　），成功走出不同於商業大片的個人美學。",
                    "Tạo được phong cách riêng biệt khó lẫn",
                    listOf("獨樹一幟", "本末倒置", "千篇一律", "斷章取義"), 0,
                    "「獨樹一幟」形容自成一家，風格鮮明獨特。",
                    "「獨樹一幟」 nghĩa là tạo phong cách độc đáo riêng biệt."
                ),
                QuizQuestion("q_c2_9_2", TocflLevel.C2, "c2_l9", "文言句型理解", "Hiểu cấu trúc văn viết C2", null,
                    "「這段旋律與其謂之哀傷，毋寧稱之為對歲月的溫柔告別。」句中「毋寧」的意思最接近何者？",
                    "Liên hệ với cấu trúc 「與其說⋯⋯不如說⋯⋯」",
                    listOf("千萬不要", "不如", "因此", "難免"), 1,
                    "「與其⋯⋯毋寧⋯⋯」等同「與其⋯⋯不如⋯⋯」。",
                    "「毋寧」 mang nghĩa là 'chẳng bằng / thà rằng' (tương đương 不如)."
                )
            )
        ),

        // C2-10
        Lesson(
            id = "c2_l10",
            level = TocflLevel.C2,
            order = 10,
            titleZh = "全真考場策略與綜合演練",
            titleVi = "Chiến thuật phòng thi & Tổng ôn C2",
            objectiveZh = "統整長篇閱讀跳讀技巧、干擾選項辨識與寫作邏輯銜接。",
            objectiveVi = "Tổng hợp chiến lược đọc lướt bài dài, nhận diện đáp án bẫy và liên kết bài luận.",
            vocabList = listOf(
                VocabItem("v_c2_10_1", TocflLevel.C2, "c2_l10", "脈絡清晰", "màiluò qīngxī", "ㄇㄞˋ ㄌㄨㄛˋ ㄑㄧㄥ ㄒㄧ", "片語 / Phrase", "Mạch lập luận rõ ràng", "結構嚴謹。", "論說文若能做到脈絡清晰、舉證翔實，便易獲高分。", "Lùnshuōwén ruò néng zuòdào màiluò qīngxī, jǔzhèng xiángshí, biàn yì huò gāofēn.", "Bài nghị luận mạch lạc rõ ràng, dẫn chứng xác thực sẽ dễ điểm cao."),
                VocabItem("v_c2_10_2", TocflLevel.C2, "c2_l10", "去蕪存菁", "qùwú cúnjīng", "ㄑㄩˋ ㄨˊ ㄘㄨㄣˊ ㄐㄧㄥ", "成語 / Idiom", "Gạn đục khơi trong / Lọc bỏ rườm rà giữ tinh hoa", "閱讀摘要必備。", "整理長篇文獻必須學會去蕪存菁，抓住核心命題。", "Zhěnglǐ chángpiān wénxiàn bìxū xuéhuì qùwú cúnjīng, zhuāzhù héxīn mìngtí.", "Tóm tắt tài liệu dài phải biết lọc bỏ tạp chất giữ tinh hoa."),
                VocabItem("v_c2_10_3", TocflLevel.C2, "c2_l10", "洞若觀火", "dòngruò guānhuǒ", "ㄉㄨㄥˋ ㄖㄨㄛˋ ㄍㄨㄢ ㄏㄨㄛˇ", "成語 / Idiom", "Nhìn rõ rành rành như xem lửa cháy", "形容洞察透徹。", "經過反覆研讀歷屆考題，她對命題邏輯早已洞若觀火。", "Jīngguò fǎnfù yándú lìjiè kǎotí, tā duì mìngtí luójí zǎoyǐ dòngruò guānhuǒ.", "Nhờ nghiền ngẫm đề các năm, cô nắm rõ logic ra đề như lòng bàn tay."),
                VocabItem("v_c2_10_4", TocflLevel.C2, "c2_l10", "迎刃而解", "yíngrèn érjiě", "ㄧㄥˊ ㄖㄣˋ ㄦˊ ㄐㄧㄝˇ", "成語 / Idiom", "Khó khăn được giải quyết dễ dàng suôn sẻ", "信心鼓舞用語。", "打穩詞彙與文法根基後，複雜的長難句自能迎刃而解。", "Dǎwěn cíhuì yǔ wénfǎ gēnjī hòu, fùzá de chángnánjù zì néng yíngrèn érjiě.", "Xây vững gốc từ vựng ngữ pháp rồi, câu dài khó tự khắc giải quyết dễ dàng."),
                VocabItem("v_c2_10_5", TocflLevel.C2, "c2_l10", "融會貫通", "rónghuì guàntōng", "ㄖㄨㄥˊ ㄏㄨㄟˋ ㄍㄨㄢˋ ㄊㄨㄥ", "成語 / Idiom", "Thấu hiểu xuyên suốt và kết hợp linh hoạt", "最高學習境界。", "祝你從 A1 到 C2 循序漸進，最終達成融會貫通之境！", "Zhù nǐ cóng A1 dào C2 xúnxù jiànjìn, zuìzhōng dáchéng rónghuì guàntōng zhī jìng!", "Chúc bạn tiến từng bước từ A1 đến C2, cuối cùng thông suốt toàn diện!")
            ),
            grammarList = listOf(
                GrammarPoint(
                    id = "g_c2_10_1", level = TocflLevel.C2, lessonId = "c2_l10",
                    pattern = "綜上所述，⋯⋯ / 歸根究柢，⋯⋯",
                    titleVi = "Tóm lại / Xét đến tận cùng gốc rễ... (總結句型)",
                    explanationZh = "「綜上所述」總結前述各項論點；「歸根究柢」追朔問題最核心本質。",
                    explanationVi = "Hai cụm chuyển tiếp vàng để chốt đoạn kết bài thi viết & đọc hiểu C2.",
                    tipVi = "Chú ý câu hỏi tìm 「段落主旨」 thường ẩn ngay sau 「綜上所述」!",
                    examples = listOf(
                        GrammarExample("綜上所述，雙語人才在未來區域合作中將扮演核心角色。", "Zōng shàng suǒ shù, shuāngyǔ réncái zài wèilái qūyù hézuò zhōng jiāng bànyǎn héxīn juésè.", "Tóm lại, nhân tài song ngữ sẽ đóng vai trò cốt lõi trong hợp tác khu vực."),
                        GrammarExample("歸根究柢，語言測驗高分的關鍵仍在於長期的真實閱讀。", "Guīgēn jiūdǐ, yǔyán cèyàn gāofēn de guānjiàn réng zàiyú chángqī de zhēnshí yuèdú.", "Xét đến tận cùng, chìa khóa điểm cao vẫn nằm ở đọc thực chất lâu dài.")
                    )
                )
            ),
            quizList = listOf(
                QuizQuestion("q_c2_10_1", TocflLevel.C2, "c2_l10", "綜合閱讀", "Chiến thuật đọc hiểu C2",
                    "綜上所述，考生在面對長篇社論時，若能先辨識轉折詞與結論句，往往能去蕪存菁，迅速鎖定作者立場。",
                    "這句話建議考生如何解題？", "Đọc phương pháp xử lý bài xã luận dài",
                    listOf("從頭到尾逐字背誦", "先抓住轉折詞與總結句掌握主旨", "只看最後一個單字就作答", "遇到成語立刻跳過整篇文章"), 1,
                    "抓住「轉折詞」與「結論句」能快速釐清作者真正觀點。",
                    "Nắm bắt từ chuyển ý và câu kết giúp khóa nhanh quan điểm tác giả."
                ),
                QuizQuestion("q_c2_10_2", TocflLevel.C2, "c2_l10", "成語綜合", "Thành ngữ tổng hợp", null,
                    "當你將 A1 到 C2 的核心文法與詞彙徹底（　）後，面對真實考題必能從容應對。",
                    "Hấp thụ và vận dụng thông suốt mọi kiến thức",
                    listOf("融會貫通", "本末倒置", "千篇一律", "曲解原意"), 0,
                    "把不同知識徹底結合理解並靈活運用叫「融會貫通」。",
                    "「融會貫通」 nghĩa là thông suốt và vận dụng linh hoạt."
                )
            )
        )
    )
}
