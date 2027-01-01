package com.example.data.curriculum

import com.example.data.model.GrammarExample
import com.example.data.model.GrammarPoint
import com.example.data.model.Lesson
import com.example.data.model.QuizQuestion
import com.example.data.model.TocflLevel
import com.example.data.model.VocabItem

object BandCCurriculum {

    val lessons: List<Lesson> = listOf(
        // ==================== C1-1 ====================
        Lesson(
            id = "c1_l1",
            level = TocflLevel.C1,
            order = 1,
            titleZh = "時事評論與社會議題",
            titleVi = "Bình luận thời sự & Vấn đề xã hội",
            objectiveZh = "能閱讀新聞社論，掌握高齡化、移工權益與多元社會相關的書面詞彙。",
            objectiveVi = "Đọc hiểu xã luận báo chí về già hóa dân số, quyền lợi lao động và xã hội đa văn hóa.",
            vocabList = listOf(
                VocabItem(
                    id = "v_c1_1_1", level = TocflLevel.C1, lessonId = "c1_l1",
                    word = "高齡化", pinyin = "gāolínghuà", zhuyin = "ㄍㄠ ㄌㄧㄥˊ ㄏㄨㄚˋ",
                    partOfSpeech = "名 / Danh từ",
                    meaningVi = "Già hóa dân số",
                    noteZh = "常與「少子化」（tỷ lệ sinh thấp）並列討論。",
                    exampleZh = "台灣面臨少子化與高齡化的雙重挑戰。",
                    examplePinyin = "Táiwān miànlín shǎozǐhuà yǔ gāolínghuà de shuāngchóng tiǎozhàn.",
                    exampleVi = "Đài Loan đang đối mặt với thách thức kép từ tỷ lệ sinh thấp và già hóa dân số."
                ),
                VocabItem(
                    id = "v_c1_1_2", level = TocflLevel.C1, lessonId = "c1_l1",
                    word = "權衡", pinyin = "quánhéng", zhuyin = "ㄑㄩㄢˊ ㄏㄥˊ",
                    partOfSpeech = "動 / Động từ",
                    meaningVi = "Cân nhắc thiệt hơn / Đắn đo lợi hại",
                    noteZh = "常用搭配：權衡利弊、權衡輕重。",
                    exampleZh = "政府制定政策時，必須審慎權衡經濟發展與社會公平。",
                    examplePinyin = "Zhèngfǔ zhìdìng zhèngcè shí, bìxū shěnshèn quánhéng jīngjì fāzhǎn yǔ shèhuì gōngpíng.",
                    exampleVi = "Khi hoạch định chính sách, chính phủ phải thận trọng cân nhắc giữa phát triển kinh tế và công bằng xã hội."
                ),
                VocabItem(
                    id = "v_c1_1_3", level = TocflLevel.C1, lessonId = "c1_l1",
                    word = "共融", pinyin = "gòngróng", zhuyin = "ㄍㄨㄥˋ ㄖㄨㄥˊ",
                    partOfSpeech = "動・形 / Động từ & Tính từ",
                    meaningVi = "Hòa nhập cùng phát triển (Inclusion)",
                    noteZh = "常見於多元族群與新住民政策報導。",
                    exampleZh = "建立多元共融的社會，需要雙方的理解與尊重。",
                    examplePinyin = "Jiànlì duōyuán gòngróng de shèhuì, xūyào shuāngfāng de lǐjiě yǔ zūnzhòng.",
                    exampleVi = "Xây dựng xã hội đa dạng và hòa nhập cần sự thấu hiểu và tôn trọng từ hai phía."
                ),
                VocabItem(
                    id = "v_c1_1_4", level = TocflLevel.C1, lessonId = "c1_l1",
                    word = "顯著", pinyin = "xiǎnzhù", zhuyin = "ㄒㄧㄢˇ ㄓㄨˋ",
                    partOfSpeech = "形 / Tính từ",
                    meaningVi = "Rõ rệt / Đáng kể (văn viết trang trọng)",
                    noteZh = "可替代口語的「非常明顯」。",
                    exampleZh = "新住民子女在台灣語言教育上展現出顯著的優勢。",
                    examplePinyin = "Xīnzhùmín zǐnǚ zài Táiwān yǔyán jiàoyù shàng zhǎnxiàn chū xiǎnzhù de yōushì.",
                    exampleVi = "Con em gia đình đa văn hóa thể hiện lợi thế rõ rệt trong giáo dục ngôn ngữ tại Đài Loan."
                )
            ),
            grammarList = listOf(
                GrammarPoint(
                    id = "g_c1_1_1", level = TocflLevel.C1, lessonId = "c1_l1",
                    pattern = "與其 A，不如 B",
                    titleVi = "Thà rằng... còn hơn là... (選擇比較)",
                    explanationZh = "用於書面與深度評論，表示放棄較不理想的方案 A，轉而選擇更可行的方案 B。",
                    explanationVi = "Dùng trong văn viết và nghị luận để so sánh lựa chọn: thay vì chọn A (kém hơn), chi bằng chọn B (tối ưu hơn).",
                    tipVi = "Sau 「與其」 và 「不如」 có thể đặt động từ hoặc cả mệnh đề.",
                    examples = listOf(
                        GrammarExample("與其消極抱怨，不如主動提出具體的改善方案。", "Yǔqí xiāojí bàoyuàn, bùrú zhǔdòng tíchū jùtǐ de gǎishàn fāng'àn.", "Thay vì than phiền tiêu cực, chi bằng chủ động đề xuất phương án cải thiện cụ thể."),
                        GrammarExample("與其依賴短期補助，不如強化長期的職業培訓。", "Yǔqí yīlài duǎnqī bǔzhù, bùrú qiánghuà chángqī de zhíyè péixùn.", "Thay vì phụ thuộc trợ cấp ngắn hạn, thà tăng cường đào tạo nghề dài hạn.")
                    )
                )
            ),
            quizList = listOf(
                QuizQuestion(
                    id = "q_c1_1_1", level = TocflLevel.C1, lessonId = "c1_l1",
                    categoryZh = "句型選填", categoryVi = "Điền cấu trúc cao cấp",
                    promptZh = "面對勞動力短缺，（　）被動等待景氣回溫，（　）積極推動跨國人才交流。",
                    hintVi = "Cấu trúc biểu thị sự lựa chọn tích cực hơn giữa hai phương án",
                    options = listOf("即使⋯⋯也", "與其⋯⋯不如", "固然⋯⋯然而", "既然⋯⋯就"),
                    correctIndex = 1,
                    explanationZh = "句意比較「被動等待」與「積極推動」兩種對策，以「與其⋯⋯不如」最為精準。",
                    explanationVi = "So sánh 2 giải pháp để chọn phương án tốt hơn dùng 「與其⋯⋯不如」."
                )
            )
        ),

        // ==================== C1-2 ====================
        Lesson(
            id = "c1_l2",
            level = TocflLevel.C1,
            order = 2,
            titleZh = "商業談判與簡報",
            titleVi = "Đàm phán thương mại & Thuyết trình",
            objectiveZh = "精準表達合作共識、風險評估與策略佈局的專業商務中文。",
            objectiveVi = "Diễn đạt chuẩn xác đồng thuận hợp tác, đánh giá rủi ro và chiến lược kinh doanh.",
            vocabList = listOf(
                VocabItem(
                    id = "v_c1_2_1", level = TocflLevel.C1, lessonId = "c1_l2",
                    word = "雙贏", pinyin = "shuāngyíng", zhuyin = "ㄕㄨㄤ ㄧㄥˊ",
                    partOfSpeech = "形・名 / Tính từ & Danh từ",
                    meaningVi = "Đôi bên cùng có lợi (Win-win)",
                    noteZh = "談判收尾常用「共創雙贏」。",
                    exampleZh = "我們期盼透過長期合作，為雙方創造雙贏的局面。",
                    examplePinyin = "Wǒmen qīpàn tòuguò chángqī hézuò, wèi shuāngfāng chuàngzào shuāngyíng de júmiàn.",
                    exampleVi = "Chúng tôi kỳ vọng thông qua hợp tác dài hạn sẽ tạo ra cục diện đôi bên cùng thắng."
                ),
                VocabItem(
                    id = "v_c1_2_2", level = TocflLevel.C1, lessonId = "c1_l2",
                    word = "評估", pinyin = "pínggū", zhuyin = "ㄆㄧㄥˊ ㄍㄨ",
                    partOfSpeech = "動・名 / Động từ & Danh từ",
                    meaningVi = "Đánh giá / Thẩm định",
                    noteZh = "常用搭配：風險評估、效益評估。",
                    exampleZh = "在擴大投資前，我們必須先完成當地市場的風險評估。",
                    examplePinyin = "Zài kuòdà tóuzī qián, wǒmen bìxū xiān wánchéng dāngdì shìchǎng de fēngxiǎn pínggū.",
                    exampleVi = "Trước khi mở rộng đầu tư, chúng ta phải hoàn thành đánh giá rủi ro thị trường sở tại."
                ),
                VocabItem(
                    id = "v_c1_2_3", level = TocflLevel.C1, lessonId = "c1_l2",
                    word = "共識", pinyin = "gòngshí", zhuyin = "ㄍㄨㄥˋ ㄕˊ",
                    partOfSpeech = "名 / Danh từ",
                    meaningVi = "Sự đồng thuận",
                    noteZh = "常用搭配：達成共識、凝聚共識。",
                    exampleZh = "經過兩個小時的協商，兩家公司終於達成共識。",
                    examplePinyin = "Jīngguò liǎng gè xiǎoshí de xiéshāng, liǎng jiā gōngsī zhōngyú dáchéng gòngshí.",
                    exampleVi = "Sau 2 tiếng thương lượng, hai công ty cuối cùng cũng đạt được sự đồng thuận."
                )
            ),
            grammarList = listOf(
                GrammarPoint(
                    id = "g_c1_2_1", level = TocflLevel.C1, lessonId = "c1_l2",
                    pattern = "固然 A，然而／但 B",
                    titleVi = "Thừa nhận một mặt nhưng chuyển ý phản biện (固然)",
                    explanationZh = "先承認 A 的事實合理性，再指出 B 才是更關鍵的轉折論點，語氣客觀成熟。",
                    explanationVi = "Công nhận tính hợp lý của ý A, nhưng nhấn mạnh ý B mới là điểm mấu chốt cần chú ý (rất lịch sự khi phản biện trong họp).",
                    tipVi = "Mức độ trang trọng cao hơn 「雖然⋯⋯但是」.",
                    examples = listOf(
                        GrammarExample("降低成本固然重要，然而維持產品品質更是企業的根本。", "Jiàngdī chéngběn gùrán zhòngyào, rán'ér wéichí chǎnpǐn pǐnzhì gèng shì qǐyè de gēnběn.", "Giảm chi phí dĩ nhiên quan trọng, tuy nhiên duy trì chất lượng sản phẩm mới là nền tảng."),
                        GrammarExample("該方案固然具有創意，但執行時程仍顯過於緊迫。", "Gāi fāng'àn gùrán jùyǒu chuàngyì, dàn zhíxíng shíchéng réng xiǎn guòyú jǐnpò.", "Phương án này tuy sáng tạo nhưng tiến độ thực thi vẫn tỏ ra quá gấp rút.")
                    )
                )
            ),
            quizList = listOf(
                QuizQuestion(
                    id = "q_c1_2_1", level = TocflLevel.C1, lessonId = "c1_l2",
                    categoryZh = "商業閱讀", categoryVi = "Đọc hiểu thương mại",
                    promptZh = "經過多次會議討論，台越兩方代表終於對合作條款（　）共識。",
                    hintVi = "Động từ cố định kết hợp với 「共識」",
                    options = listOf("達成", "發現", "解決", "克服"),
                    correctIndex = 0,
                    explanationZh = "「達成共識」是標準的商務搭配詞。",
                    explanationVi = "Cụm từ chuẩn trong tiếng Trung thương mại là 「達成共識」 (đạt được đồng thuận)."
                )
            )
        ),

        // ==================== C2-1 ====================
        Lesson(
            id = "c2_l1",
            level = TocflLevel.C2,
            order = 1,
            titleZh = "學術寫作與成語典故",
            titleVi = "Viết học thuật & Thành ngữ điển tích",
            objectiveZh = "靈活運用四字成語與精煉書面語提升論述張力。",
            objectiveVi = "Vận dụng linh hoạt thành ngữ bốn chữ và văn viết súc tích để tăng sức thuyết phục.",
            vocabList = listOf(
                VocabItem(
                    id = "v_c2_1_1", level = TocflLevel.C2, lessonId = "c2_l1",
                    word = "循序漸進", pinyin = "xúnxù jiànjìn", zhuyin = "ㄒㄩㄣˊ ㄒㄩˋ ㄐㄧㄢˋ ㄐㄧㄣˋ",
                    partOfSpeech = "成語 / Thành ngữ",
                    meaningVi = "Tiến dần từng bước theo đúng trình tự",
                    noteZh = "強調學習或推動制度不可急功近利。",
                    exampleZh = "語言習得並無捷徑，唯有循序漸進方能融會貫通。",
                    examplePinyin = "Yǔyán xídé bìng wú jiéjìng, wéiyǒu xúnxù jiànjìn fāng néng rónghuì guàntōng.",
                    exampleVi = "Thụ đắc ngôn ngữ không có đường tắt, chỉ có tiến từng bước theo trình tự mới thông suốt."
                ),
                VocabItem(
                    id = "v_c2_1_2", level = TocflLevel.C2, lessonId = "c2_l1",
                    word = "潛移默化", pinyin = "qiányí mòhuà", zhuyin = "ㄑㄧㄢˊ ㄧˊ ㄇㄛˋ ㄏㄨㄚˋ",
                    partOfSpeech = "成語 / Thành ngữ",
                    meaningVi = "Ảnh hưởng âm thầm, mưa dầm thấm lâu",
                    noteZh = "常用於教育、環境與文化影響的論述。",
                    exampleZh = "雙語環境對學習者的語感具有潛移默化的作用。",
                    examplePinyin = "Shuāngyǔ huánjìng duì xuéxízhě de yǔgǎn jùyǒu qiányí mòhuà de zuòyòng.",
                    exampleVi = "Môi trường song ngữ có tác dụng thấm nhuần âm thầm lên cảm giác ngôn ngữ của người học."
                ),
                VocabItem(
                    id = "v_c2_1_3", level = TocflLevel.C2, lessonId = "c2_l1",
                    word = "相輔相成", pinyin = "xiāngfǔ xiāngchéng", zhuyin = "ㄒㄧㄤ ㄈㄨˇ ㄒㄧㄤ ㄔㄥˊ",
                    partOfSpeech = "成語 / Thành ngữ",
                    meaningVi = "Bổ trợ lẫn nhau để cùng thành công",
                    noteZh = "形容兩者缺一不可、彼此促進。",
                    exampleZh = "詞彙累積與語境運用相輔相成，缺一不可。",
                    examplePinyin = "Cíhuì lěijī yǔ yǔjìng yùnyòng xiāngfǔ xiāngchéng, quē yī bù kě.",
                    exampleVi = "Tích lũy từ vựng và vận dụng ngữ cảnh bổ trợ lẫn nhau, không thể thiếu một."
                ),
                VocabItem(
                    id = "v_c2_1_4", level = TocflLevel.C2, lessonId = "c2_l1",
                    word = "舉足輕重", pinyin = "jǔzú qīngzhòng", zhuyin = "ㄐㄩˇ ㄗㄨˊ ㄑㄧㄥ ㄓㄨㄥˋ",
                    partOfSpeech = "成語 / Thành ngữ",
                    meaningVi = "Có vị thế/tầm ảnh hưởng then chốt",
                    noteZh = "一舉一動皆能影響整體局勢。",
                    exampleZh = "台灣在全球半導體供應鏈中扮演舉足輕重的角色。",
                    examplePinyin = "Táiwān zài quánqiú bàndǎotǐ gōngyìngliàn zhōng bànyǎn jǔzú qīngzhòng de juésè.",
                    exampleVi = "Đài Loan đóng vai trò then chốt trong chuỗi cung ứng bán dẫn toàn cầu."
                )
            ),
            grammarList = listOf(
                GrammarPoint(
                    id = "g_c2_1_1", level = TocflLevel.C2, lessonId = "c2_l1",
                    pattern = "莫過於⋯⋯",
                    titleVi = "Không gì... bằng... (極致強調)",
                    explanationZh = "文言衍生書面結構，表示「沒有什麼比得上⋯⋯」，用於最高程度的評價或感嘆。",
                    explanationVi = "Cấu trúc văn viết cao cấp để nhấn mạnh mức độ cao nhất ('không có gì hơn...').",
                    tipVi = "Thường đứng sau danh từ trừu tượng: 最令人感動的，莫過於⋯⋯",
                    examples = listOf(
                        GrammarExample("學習外語最大的樂趣，莫過於能直接與當地人交流。", "Xuéxí wàiyǔ zuìdà de lèqù, mòguòyú néng zhíjiē yǔ dāngdì rén jiāoliú.", "Niềm vui lớn nhất khi học ngoại ngữ không gì bằng việc giao tiếp trực tiếp với người bản xứ."),
                        GrammarExample("學術研究中最忌諱者，莫過於斷章取義。", "Xuéshù yánjiū zhōng zuì jìhuì zhě, mòguòyú duànzhāng qǔyì.", "Điều tối kỵ nhất trong nghiên cứu học thuật không gì bằng cắt câu lấy nghĩa.")
                    )
                )
            ),
            quizList = listOf(
                QuizQuestion(
                    id = "q_c2_1_1", level = TocflLevel.C2, lessonId = "c2_l1",
                    categoryZh = "成語運用", categoryVi = "Vận dụng thành ngữ",
                    promptZh = "理論知識與實務操作若能（　），便能發揮最大效益。",
                    hintVi = "Hai yếu tố hỗ trợ, thúc đẩy lẫn nhau cùng hoàn thiện",
                    options = listOf("畫蛇添足", "相輔相成", "緣木求魚", "刻舟求劍"),
                    correctIndex = 1,
                    explanationZh = "「相輔相成」指兩者互相配合、補足，達成更好結果。",
                    explanationVi = "「相輔相成」 nghĩa là hỗ trợ lẫn nhau cùng thành công."
                )
            )
        ),

        // ==================== C2-2 ====================
        Lesson(
            id = "c2_l2",
            level = TocflLevel.C2,
            order = 2,
            titleZh = "文化深度與思辨表達",
            titleVi = "Chiều sâu văn hóa & Tư duy phản biện",
            objectiveZh = "能分析跨文化價值差異，並以嚴謹精準的修辭進行批判性論述。",
            objectiveVi = "Phân tích khác biệt giá trị liên văn hóa và lập luận phản biện chặt chẽ.",
            vocabList = listOf(
                VocabItem(
                    id = "v_c2_2_1", level = TocflLevel.C2, lessonId = "c2_l2",
                    word = "涵養", pinyin = "hányǎng", zhuyin = "ㄏㄢˊ ㄧㄤˇ",
                    partOfSpeech = "名 / Danh từ",
                    meaningVi = "Sự tu dưỡng nội tâm / Bản lĩnh văn hóa",
                    noteZh = "人文涵養、文化涵養。",
                    exampleZh = "真正的溝通能力不僅在於語法精確，更在於深厚的人文涵養。",
                    examplePinyin = "Zhēnzhèng de gōutōng nénglì bùjǐn zàiyú yǔfǎ jīngquè, gèng zàiyú shēnhòu de rénwén hányǎng.",
                    exampleVi = "Năng lực giao tiếp thực thụ không chỉ nằm ở ngữ pháp chính xác, mà còn ở nền tảng tu dưỡng nhân văn sâu sắc."
                ),
                VocabItem(
                    id = "v_c2_2_2", level = TocflLevel.C2, lessonId = "c2_l2",
                    word = "洞察", pinyin = "dòngchá", zhuyin = "ㄉㄨㄥˋ ㄔㄚˊ",
                    partOfSpeech = "動 / Động từ",
                    meaningVi = "Nhìn thấu / Thấu hiểu sâu sắc (Insight)",
                    noteZh = "常用搭配：洞察先機、深刻洞察。",
                    exampleZh = "唯有多方閱讀不同立場的觀點，方能洞察問題的核心本質。",
                    examplePinyin = "Wéiyǒu duōfāng yuèdú bùtóng lìchǎng de guāndiǎn, fāng néng dòngchá wèntí de héxīn běnzhì.",
                    exampleVi = "Chỉ khi đọc đa chiều từ các quan điểm khác nhau mới có thể nhìn thấu bản chất cốt lõi của vấn đề."
                ),
                VocabItem(
                    id = "v_c2_2_3", level = TocflLevel.C2, lessonId = "c2_l2",
                    word = "毋庸置疑", pinyin = "wúyōng zhìyí", zhuyin = "ㄨˊ ㄩㄥ ㄓˋ ㄧˊ",
                    partOfSpeech = "成語 / Thành ngữ",
                    meaningVi = "Không còn nghi ngờ gì nữa",
                    noteZh = "高階議論文中強而有力的開篇或轉折用語。",
                    exampleZh = "正體漢字在保存傳統文化脈絡上的價值，實屬毋庸置疑。",
                    examplePinyin = "Zhèngtǐ Hànzì zài bǎocún chuántǒng wénhuà màiluò shàng de jiàzhí, shíshǔ wúyōng zhìyí.",
                    exampleVi = "Giá trị của chữ Hán phồn thể trong việc bảo tồn mạch nguồn văn hóa truyền thống là điều không thể nghi ngờ."
                )
            ),
            grammarList = listOf(
                GrammarPoint(
                    id = "g_c2_2_1", level = TocflLevel.C2, lessonId = "c2_l2",
                    pattern = "唯恐⋯⋯ / 以免⋯⋯",
                    titleVi = "E rằng / Lo sợ rằng (唯恐)",
                    explanationZh = "「唯恐」語氣比「怕」更強烈且書面，表達深切擔憂某種不利後果發生。",
                    explanationVi = "「唯恐」 mang sắc thái lo sợ trang trọng, nhấn mạnh mối quan ngại sâu sắc trước hậu quả tiêu cực.",
                    tipVi = "Thường đi cùng các động từ cẩn trọng như 戰戰兢兢, 處處小心.",
                    examples = listOf(
                        GrammarExample("譯者逐字推敲上下文，唯恐曲解原作者的細微用意。", "Yìzhě zhúzì tuīqiāo shàngxiàwén, wéikǒng qūjiě yuán zuòzhě de xìwēi yòngyì.", "Dịch giả cân nhắc từng chữ theo ngữ cảnh, chỉ e hiểu sai dụng ý tinh tế của tác giả gốc."),
                        GrammarExample("保存地方語言的專家奔走多年，唯恐珍貴的口述歷史隨時間消逝。", "Bǎocún dìfāng yǔyán de zhuānjiā bēnzǒu duōnián, wéikǒng zhēnguì de kǒushù lìshǐ suí shíjiān xiāoshì.", "Chuyên gia bảo tồn ngôn ngữ địa phương nỗ lực nhiều năm, chỉ sợ lịch sử truyền miệng quý giá phai mờ theo thời gian.")
                    )
                )
            ),
            quizList = listOf(
                QuizQuestion(
                    id = "q_c2_2_1", level = TocflLevel.C2, lessonId = "c2_l2",
                    categoryZh = "閱讀思辨", categoryVi = "Đọc hiểu phản biện",
                    passageZh = "跨文化理解從非單純的語言翻譯，而是在認知差異中保持謙遜與洞察，唯恐以自身價值尺規輕易評判他者。",
                    promptZh = "作者認為跨文化理解最核心的態度是什麼？",
                    hintVi = "Chú ý hai yếu tố tác giả nhấn mạnh phía sau 「而是在⋯⋯」",
                    options = listOf("盡量消除所有文化差異", "只追求語法百分百正確", "面對差異保持謙遜並避免武斷評判", "完全放棄自己的文化背景"),
                    correctIndex = 2,
                    explanationZh = "文中指出跨文化理解應「保持謙遜與洞察」，避免以單一標準輕易評斷他人。",
                    explanationVi = "Tác giả nhấn mạnh sự khiêm tốn, thấu hiểu và tránh dùng thước đo chủ quan để phán xét văn hóa khác."
                )
            )
        )
    )
}
