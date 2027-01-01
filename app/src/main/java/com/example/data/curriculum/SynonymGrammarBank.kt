package com.example.data.curriculum

import com.example.data.model.QuizQuestion
import com.example.data.model.TocflLevel

/**
 * Dedicated B1–C2 Synonym & Advanced Grammar Discrimination Bank.
 * Focuses on high-frequency near-synonyms, collocations, and discourse connectors
 * where Vietnamese learners commonly lose points in official TOCFL exams.
 */
object SynonymGrammarBank {

    val allQuestions: List<QuizQuestion> by lazy { b1 + b2 + c1 + c2 }

    private fun q(
        id: String,
        level: TocflLevel,
        catZh: String,
        catVi: String,
        prompt: String,
        hintVi: String,
        opts: List<String>,
        ans: Int,
        expZh: String,
        expVi: String
    ) = QuizQuestion(
        id = id,
        level = level,
        lessonId = "syn_${level.code.lowercase()}",
        categoryZh = catZh,
        categoryVi = catVi,
        passageZh = null,
        promptZh = prompt,
        hintVi = hintVi,
        options = opts,
        correctIndex = ans,
        explanationZh = expZh,
        explanationVi = expVi
    )

    private val b1 = listOf(
        q(
            "syn_b1_1", TocflLevel.B1, "近義詞辨析", "Phân biệt từ gần nghĩa",
            "等了快兩個小時，最後一班公車＿＿＿來了。",
            "Phân biệt 「終於」 và 「果然」 / 「居然」",
            listOf("終於", "果然", "忽然", "當然"), 0,
            "「終於」表示經過長時間等待或努力後才實現的結果；「果然」則是印證先前的預期。",
            "「終於」 chỉ kết quả xảy ra sau thời gian dài chờ đợi/nỗ lực; 「果然」 là đúng như dự đoán."
        ),
        q(
            "syn_b1_2", TocflLevel.B1, "近義詞辨析", "Phân biệt từ gần nghĩa",
            "這間公寓離捷運站很近，＿＿＿房租比我原本想的便宜。",
            "Vừa... hơn nữa lại...",
            listOf("反而", "而且", "否則", "不然"), 1,
            "「而且」用來遞進補充同方向的優點；「反而」表示結果與預期相反。",
            "「而且」 dùng để bổ sung ý cùng chiều; 「反而」 chỉ kết quả trái ngược mong đợi."
        ),
        q(
            "syn_b1_3", TocflLevel.B1, "文法辨析", "Phân biệt ngữ pháp",
            "吃了這顆感冒藥以後，頭不但沒好，＿＿＿越來越痛了。",
            "Trái lại còn đau hơn",
            listOf("而且", "所以", "反而", "因此"), 2,
            "「反而」常用在「不但沒……反而……」句型中，強調情況往相反方向發展。",
            "「反而」 đi với 「不但沒…」 để nhấn mạnh tình huống diễn biến ngược lại mong đợi."
        ),
        q(
            "syn_b1_4", TocflLevel.B1, "近義詞辨析", "Phân biệt từ gần nghĩa",
            "你＿＿＿已經決定要換工作，就應該早點跟主管說。",
            "Phân biệt 「既然」 và 「雖然」",
            listOf("雖然", "既然", "即使", "除非"), 1,
            "「既然」用來提出已知的事實作為推論依據，後面常配「就」；「雖然」表示轉折。",
            "「既然」 nêu sự thật đã rõ để đưa ra kết luận (thường đi với 「就」); 「雖然」 mang nghĩa mặc dù."
        ),
        q(
            "syn_b1_5", TocflLevel.B1, "近義詞辨析", "Phân biệt từ gần nghĩa",
            "出國留學＿＿＿能學好語言，還能認識不同國家的朋友。",
            "Ngoài ra... còn có thể...",
            listOf("除了", "如果", "因為", "只要"), 0,
            "「除了……還……」表示排除或補充說明，這裡是補充多一項好處。",
            "Cấu trúc 「除了…還…」 dùng để bổ sung thêm một lợi ích hoặc thông tin."
        ),
        q(
            "syn_b1_6", TocflLevel.B1, "近義詞辨析", "Phân biệt từ gần nghĩa",
            "這次報告我準備得不夠充分，＿＿＿忘記把圖表放進去了。",
            "Thậm chí quên cả...",
            listOf("至少", "甚至", "究竟", "乾脆"), 1,
            "「甚至」強調程度更深或較極端的情況；「至少」則表示最低限度。",
            "「甚至」 nhấn mạnh mức độ cao/cực đoan hơn; 「至少」 nghĩa là ít nhất."
        ),
        q(
            "syn_b1_7", TocflLevel.B1, "近義詞辨析", "Phân biệt từ gần nghĩa",
            "這雙球鞋我穿起來剛剛好，大小非常＿＿＿。",
            "Phân biệt 「合適」 và 「適合」",
            listOf("適合", "合適", "舒服", "相當"), 1,
            "「合適」是形容詞，後面不接賓語（大小合適）；「適合」通常作動詞，後面要接對象（適合我）。",
            "「合適」 là tính từ (không kèm tân ngữ phía sau); 「適合」 thường là động từ (cần tân ngữ)."
        ),
        q(
            "syn_b1_8", TocflLevel.B1, "文法辨析", "Phân biệt ngữ pháp",
            "這份資料很機密，＿＿＿經過經理同意，否則不能帶出公司。",
            "Trừ phi... nếu không thì...",
            listOf("除非", "只要", "無論", "儘管"), 0,
            "「除非……否則……」表示唯一條件，只有滿足該條件才能避免後面的結果。",
            "「除非…否則…」 nêu điều kiện duy nhất (trừ phi... nếu không thì...)."
        ),
        q(
            "syn_b1_9", TocflLevel.B1, "近義詞辨析", "Phân biệt từ gần nghĩa",
            "他＿＿＿在高雄工作，後來因為結婚才搬到台北。",
            "Phân biệt 「本來」 và 「原來」",
            listOf("突然", "本來", "到底", "永遠"), 1,
            "「本來」強調過去最初的情況（常與「後來」對比）；這裡說他最初在高雄工作。",
            "「本來」 nhấn mạnh trạng thái ban đầu trước kia (hay đối chiếu với 「後來」)."
        ),
        q(
            "syn_b1_10", TocflLevel.B1, "近義詞辨析", "Phân biệt từ gần nghĩa",
            "媽媽告訴我，不管工作多忙，都＿＿＿記得吃晚餐。",
            "Phân biệt 「必須」 và 「必需」",
            listOf("必需", "必須", "自然", "故意"), 1,
            "「必須」是能願副詞，接在動詞前面（必須記得）；「必需」多修飾名詞（生活必需品）。",
            "「必須」 là phó từ đứng trước động từ; 「必需」 là tính từ/động từ bổ nghĩa cho danh từ."
        ),
        q(
            "syn_b1_11", TocflLevel.B1, "近義詞辨析", "Phân biệt từ gần nghĩa",
            "阿明每次都很準時，今天＿＿＿遲到了半個小時，真是奇怪。",
            "Không ngờ / Lại có thể",
            listOf("果然", "竟然", "一直", "已經"), 1,
            "「竟然」（同「居然」）表達出乎意料、令人驚訝的情況；「果然」則是完全符合預期。",
            "「竟然」 diễn tả sự việc ngoài dự đoán/bất ngờ; 「果然」 là đúng như dự liệu."
        ),
        q(
            "syn_b1_12", TocflLevel.B1, "近義詞辨析", "Phân biệt từ gần nghĩa",
            "週末我＿＿＿一個人在家滑手機，也想約朋友去河濱騎車。",
            "Tùy ngữ cảnh: 既…也… vs 一邊…一邊…",
            listOf("雖然", "除了", "不但", "與其"), 1,
            "「除了……也……」表示在某件事之外另外還有另一項活動或想法。",
            "「除了…也…」 nghĩa là ngoài việc này ra thì cũng muốn làm thêm việc khác."
        )
    )

    private val b2 = listOf(
        q(
            "syn_b2_1", TocflLevel.B2, "近義詞辨析", "Phân biệt từ gần nghĩa",
            "公司＿＿＿這次客戶抱怨的服務流程，提出了具體的改善方案。",
            "Phân biệt 「針對」 và 「對於」",
            listOf("針對", "關於", "由於", "按照"), 0,
            "「針對」強調對準特定問題或對象採取行動（如提出方案）；「對於」泛指態度或立場。",
            "「針對」 nhấn mạnh nhắm thẳng vào vấn đề cụ thể để hành động; 「對於」 chỉ thái độ chung."
        ),
        q(
            "syn_b2_2", TocflLevel.B2, "近義詞辨析", "Phân biệt từ gần nghĩa",
            "天氣預報說今天午後有雷陣雨，下午三點＿＿＿下起傾盆大雨。",
            "Đúng như dự đoán",
            listOf("居然", "果然", "仍然", "未必"), 1,
            "「果然」指事實與先前的預測或說法一致；「居然」則指與預期相反。",
            "「果然」 dùng khi thực tế khớp hoàn toàn với dự báo trước đó."
        ),
        q(
            "syn_b2_3", TocflLevel.B2, "近義詞辨析", "Phân biệt từ gần nghĩa",
            "這部紀錄片讓我深刻＿＿＿到台灣原住民文化保存的重要性。",
            "Phân biệt 「體會」 và 「體驗」",
            listOf("體會", "體驗", "體格", "體諒"), 0,
            "「體會」側重內心的領悟與感受（常配「深刻」）；「體驗」側重親身經歷活動。",
            "「體會」 nhấn mạnh sự cảm nhận/thấu hiểu trong tâm; 「體驗」 là trực tiếp trải nghiệm."
        ),
        q(
            "syn_b2_4", TocflLevel.B2, "高階文法辨析", "Phân biệt ngữ pháp cao cấp",
            "＿＿＿花大錢買來路不明的產品，＿＿＿多存一點買有保固的品牌。",
            "Thà... còn hơn...",
            listOf("寧可…也…", "與其…不如…", "即使…也…", "無論…都…"), 1,
            "「與其……不如……」用於比較兩個選項並建議放棄前者、選擇後者。",
            "「與其…不如…」 dùng để so sánh hai lựa chọn, khuyên bỏ vế trước chọn vế sau."
        ),
        q(
            "syn_b2_5", TocflLevel.B2, "近義詞辨析", "Phân biệt từ gần nghĩa",
            "這家老字號餐廳對食材的新鮮度要求非常＿＿＿，絕不妥協。",
            "Phân biệt 「嚴格」 và 「嚴厲」",
            listOf("嚴厲", "嚴格", "嚴重", "嚴密"), 1,
            "「嚴格」多用於標準、規定、要求；「嚴厲」多形容批評、懲罰或神情兇猛。",
            "「嚴格」 dùng cho tiêu chuẩn/yêu cầu; 「嚴厲」 dùng cho phê bình/trừng phạt/vẻ mặt."
        ),
        q(
            "syn_b2_6", TocflLevel.B2, "高階文法辨析", "Phân biệt ngữ pháp cao cấp",
            "長期熬夜加班難免影響健康，但因此完全放棄運動＿＿＿太可惜了。",
            "Phân biệt 「難免」 và 「未免」",
            listOf("難免", "未免", "以免", "避免"), 1,
            "「未免」表示對某種做法或說法覺得太過分、不太合理（未免太……）。",
            "「未免」 diễn tả cảm giác hơi quá/không thỏa đáng (thường đi với 「太…了」)."
        ),
        q(
            "syn_b2_7", TocflLevel.B2, "近義詞辨析", "Phân biệt từ gần nghĩa",
            "老師的這一番話，對我未來的職涯規劃有很大的＿＿＿。",
            "Phân biệt 「啟發」 và 「啟事」",
            listOf("啟事", "啟發", "啟程", "啟用"), 1,
            "「啟發」指打開思路、給予靈感；「啟事」則是公開張貼的公告（如尋人啟事）。",
            "「啟發」 nghĩa là khơi gợi/truyền cảm hứng; 「啟事」 là thông báo niêm yết."
        ),
        q(
            "syn_b2_8", TocflLevel.B2, "近義詞辨析", "Phân biệt từ gần nghĩa",
            "雖然他解釋得頭頭是道，但我們＿＿＿覺得細節還有待查證。",
            "Vẫn cảm thấy...",
            listOf("當然", "仍然", "頓時", "索性"), 1,
            "「仍然」表示情況或態度沒有改變；「頓時」指立刻、突然之間。",
            "「仍然」 nghĩa là vẫn như cũ, chưa thay đổi thái độ."
        ),
        q(
            "syn_b2_9", TocflLevel.B2, "近義詞辨析", "Phân biệt từ gần nghĩa",
            "為了＿＿＿誤會擴大，雙方決定明天上午坐下來當面溝通。",
            "Phân biệt 「避免」 và 「免得」",
            listOf("難免", "避免", "免得", "未免"), 1,
            "「避免」是動詞，後面直接接名詞或動賓片語（避免誤會）；「免得」後多接子句。",
            "「避免」 là động từ nhận trực tiếp danh từ/cụm động từ; 「免得」 thường nối mệnh đề."
        ),
        q(
            "syn_b2_10", TocflLevel.B2, "高階文法辨析", "Phân biệt ngữ pháp cao cấp",
            "你連這麼簡單的規矩都不知道，＿＿＿太讓人失望了。",
            "Nói như vậy quả thật hơi...",
            listOf("未免", "難道", "何況", "總算"), 0,
            "「未免」帶有委婉責備或評估「程度過頭」的語氣。",
            "「未免」 mang sắc thái đánh giá là hơi quá mức, hơi thất vọng."
        ),
        q(
            "syn_b2_11", TocflLevel.B2, "近義詞辨析", "Phân biệt từ gần nghĩa",
            "這筆預算必須＿＿＿用在改善偏鄉學校的網路設備上。",
            "Chuyên dùng vào việc...",
            listOf("特地", "專門", "特別", "刻意"), 1,
            "「專門」表示用途單一、針對特定領域或目的；「特地」強調專程去做某件事。",
            "「專門」 chỉ mục đích/công dụng chuyên biệt; 「特地」 nhấn mạnh cất công làm riêng."
        ),
        q(
            "syn_b2_12", TocflLevel.B2, "高階文法辨析", "Phân biệt ngữ pháp cao cấp",
            "既然大家意見僵持不下，不如＿＿＿先休息十分鐘再繼續討論。",
            "Thôi thì / dứt khoát",
            listOf("姑且", "乾脆", "難怪", "難道"), 1,
            "「乾脆」表示果斷採取某個簡單直接的做法，不再猶豫。",
            "「乾脆」 nghĩa là dứt khoát làm luôn phương án đơn giản hơn."
        )
    )

    private val c1 = listOf(
        q(
            "syn_c1_1", TocflLevel.C1, "高階近義詞辨析", "Phân biệt từ cao cấp",
            "他因長期缺乏團隊溝通，＿＿＿整項跨部門專案在截止日前被迫停擺。",
            "Phân biệt 「以致」 và 「以至」",
            listOf("以致", "以至", "以及", "以便"), 0,
            "「以致」引出負面、不良的結果；「以至」多用於範圍或程度延伸到某地步。",
            "「以致」 dẫn đến kết quả xấu/tiêu cực; 「以至」 chỉ mức độ/phạm vi lan đến."
        ),
        q(
            "syn_c1_2", TocflLevel.C1, "高階近義詞辨析", "Phân biệt từ cao cấp",
            "目前資料尚未齊全，我們＿＿＿假設他的推論是合理的，等明天再複核。",
            "Tạm thời / tạm cứ",
            listOf("姑且", "終究", "勢必", "何必"), 0,
            "「姑且」表示先暫時承認或採用某種說法／做法，保留日後修正的餘地。",
            "「姑且」 nghĩa là tạm thời chấp nhận/làm thử trước, còn chờ xem xét lại."
        ),
        q(
            "syn_c1_3", TocflLevel.C1, "高階語用辨析", "Phân biệt ngữ dụng cao cấp",
            "你連基本事實都沒搞清楚就急著批評，＿＿＿也太武斷了吧？",
            "Chẳng phải / há chẳng phải",
            listOf("豈不是", "莫非", "否則", "儘管"), 0,
            "「豈不是」用於書面或正式反問，加強「這顯然就是……」的語氣。",
            "「豈不是」 dùng trong câu hỏi tu từ trang trọng để nhấn mạnh sự hiển nhiên."
        ),
        q(
            "syn_c1_4", TocflLevel.C1, "高階近義詞辨析", "Phân biệt từ cao cấp",
            "面對高齡化與少子化的雙重衝擊，政府＿＿＿得提前調整長照與財政政策。",
            "Tất yếu / chắc chắn sẽ",
            listOf("勢必", "幸好", "偶爾", "未免"), 0,
            "「勢必」指依照趨勢發展，必然會出現某種結果。",
            "「勢必」 nghĩa là theo xu thế tất yếu chắc chắn sẽ xảy ra."
        ),
        q(
            "syn_c1_5", TocflLevel.C1, "高階近義詞辨析", "Phân biệt từ cao cấp",
            "該項政策實施後雖帶動短期消費，卻也＿＿＿了物價上漲的隱憂。",
            "Phân biệt 「衍生」 và 「產生」",
            listOf("衍生", "發生", "誕生", "復甦"), 0,
            "「衍生」指從原有事物中派生、演化出新的問題或附屬結果，常見於財經與評論文本。",
            "「衍生」 chỉ việc phát sinh/sinh ra vấn đề phụ từ sự việc gốc (rất hay gặp trong bài báo)."
        ),
        q(
            "syn_c1_6", TocflLevel.C1, "高階近義詞辨析", "Phân biệt từ cao cấp",
            "這項研究報告的數據來源不明，結論自然＿＿＿站得住腳。",
            "Chưa chắc đã",
            listOf("未必", "務必", "切勿", "索性"), 0,
            "「未必」等同「不一定」，多用於較書面、客觀的保留語氣。",
            "「未必」 nghĩa là chưa chắc/không hẳn, mang sắc thái văn viết khách quan."
        ),
        q(
            "syn_c1_7", TocflLevel.C1, "高階近義詞辨析", "Phân biệt từ cao cấp",
            "聽完受害者家屬的陳述，在場眾人＿＿＿流下了感動與不捨的眼淚。",
            "Không kìm được / bất giác",
            listOf("不禁", "不免", "不惜", "不愧"), 0,
            "「不禁」強調情感自然流露、無法克制（後面常接動詞，如不禁流淚）。",
            "「不禁」 diễn tả cảm xúc dâng trào không kìm được (như bất giác rơi nước mắt)."
        ),
        q(
            "syn_c1_8", TocflLevel.C1, "高階近義詞辨析", "Phân biệt từ cao cấp",
            "身為主管，面對重大失誤應該勇於承擔責任，而不是一味＿＿＿給基層員工。",
            "Đổ lỗi / đùn đẩy trách nhiệm",
            listOf("推卸", "推銷", "推動", "推薦"), 0,
            "「推卸」專指逃避責任並將之推給他人（常搭「責任」）。",
            "「推卸」 chuyên dùng cho việc đùn đẩy/né tránh trách nhiệm."
        ),
        q(
            "syn_c1_9", TocflLevel.C1, "高階文法辨析", "Phân biệt ngữ pháp cao cấp",
            "這座歷史建築歷經百年風雨，＿＿＿保存完整，實屬難得。",
            "Vẫn còn (văn viết)",
            listOf("尚且", "依然", "否則", "何況"), 1,
            "「依然」強調歷經時間或變化後仍保持原狀；「尚且」常用於遞進反問（尚且如此，何況……）。",
            "「依然」 nghĩa là vẫn giữ nguyên trạng thái dù trải qua thời gian/biến động."
        ),
        q(
            "syn_c1_10", TocflLevel.C1, "高階近義詞辨析", "Phân biệt từ cao cấp",
            "他對市場趨勢的分析十分＿＿＿，總能在眾人猶豫時點出關鍵盲點。",
            "Sắc bén / sâu sắc",
            listOf("精闢", "精緻", "精簡", "精明"), 0,
            "「精闢」形容見解、論述深刻獨到、切中要害。",
            "「精闢」 miêu tả nhận định/phân tích sâu sắc và trúng trọng tâm."
        ),
        q(
            "syn_c1_11", TocflLevel.C1, "高階文法辨析", "Phân biệt ngữ pháp cao cấp",
            "連資深工程師＿＿＿難以在一天內排除這項系統異常，更何況是剛報到的新人。",
            "Còn huống chi là...",
            listOf("尚且", "既然", "即使", "哪怕"), 0,
            "「尚且……更何況……」用於遞進對比，強調前者都如此了，後者更不用說。",
            "「尚且…更何況…」: ngay cả trường hợp dễ/mạnh hơn còn vậy, huống chi trường hợp sau."
        ),
        q(
            "syn_c1_12", TocflLevel.C1, "高階近義詞辨析", "Phân biệt từ cao cấp",
            "面對各界質疑，他並沒有直接回應，而是刻意＿＿＿了爭議的核心。",
            "Né tránh",
            listOf("迴避", "逃避", "回顧", "駁回"), 0,
            "「迴避」指刻意避開敏感話題、利益衝突或正面提問；「逃避」側重心理或行動上的躲避責任/現實。",
            "「迴避」 là chủ động né tránh chủ đề nhạy cảm/câu hỏi trực diện."
        )
    )

    private val c2 = listOf(
        q(
            "syn_c2_1", TocflLevel.C2, "精通級詞義辨析", "Phân biệt từ tinh thông",
            "此一草案看似立意良善，實則＿＿＿了基層勞工在實際執行面的困境。",
            "Bỏ qua / xem nhẹ (văn viết)",
            listOf("忽略", "漠視", "省略", "怠慢"), 1,
            "「漠視」帶有冷淡、不放在心上且輕忽的貶義，語氣比單純忘記或未注意的「忽略」更強。",
            "「漠視」 mang sắc thái thờ ơ/coi nhẹ cố ý, nặng hơn 「忽略」 (sơ suất bỏ quên)."
        ),
        q(
            "syn_c2_2", TocflLevel.C2, "精通級詞義辨析", "Phân biệt từ tinh thông",
            "學者提醒，在援引跨國統計數據時，切忌＿＿＿，以免誤導政策方向。",
            "Hiểu sai/cắt xén theo ngữ cảnh",
            listOf("斷章取義", "循序漸進", "一舉兩得", "實事求是"), 0,
            "「斷章取義」指不顧整體脈絡，只截取隻字片語加以曲解。",
            "「斷章取義」 chỉ việc cắt xén câu chữ ngoài ngữ cảnh để hiểu sai ý."
        ),
        q(
            "syn_c2_3", TocflLevel.C2, "精通級語氣辨析", "Phân biệt sắc thái tinh thông",
            "與其說他反對這項改革，＿＿＿說他擔憂配套措施尚未周延。",
            "Thà nói là... còn đúng hơn",
            listOf("毋寧", "免得", "幸虧", "姑且"), 0,
            "「與其說……毋寧說……」為經典書面語句式，意近「不如說」，用於更精準地界定觀點。",
            "「與其說…毋寧說…」 là cấu trúc văn viết cao cấp mang nghĩa 'thà nói là... còn đúng hơn'."
        ),
        q(
            "syn_c2_4", TocflLevel.C2, "精通級詞義辨析", "Phân biệt từ tinh thông",
            "他在公開場合的言論前後＿＿＿，令媒體難以判斷其真正立場。",
            "Tự mâu thuẫn",
            listOf("齟齬", "牴觸", "相得益彰", "言簡意賅"), 1,
            "「牴觸」指言論、規定或利益相互衝突、矛盾；「齟齬」多形容人際意見不合、鬧彆扭。",
            "「牴觸」 chỉ sự mâu thuẫn/xung đột giữa lời nói, quy định hoặc lợi ích."
        ),
        q(
            "syn_c2_5", TocflLevel.C2, "精通級詞義辨析", "Phân biệt từ tinh thông",
            "若僅靠短期補貼而未從結構面調整，無異於＿＿＿，難以根除弊端。",
            "Chữa phần ngọn không trị tận gốc",
            listOf("揚湯止沸", "未雨綢繆", "對症下藥", "迎刃而解"), 0,
            "「揚湯止沸」比喻辦法不徹底，只能暫時緩解而無法解決根本問題。",
            "「揚湯止沸」 ví với cách giải quyết tạm bợ, không trị tận gốc rễ vấn đề."
        ),
        q(
            "syn_c2_6", TocflLevel.C2, "精通級詞義辨析", "Phân biệt từ tinh thông",
            "兩位講者觀點各異，但在辯論中＿＿＿，為聽眾激盪出許多新思維。",
            "Bổ sung làm nổi bật nhau",
            listOf("相得益彰", "適得其反", "本末倒置", "南轅北轍"), 0,
            "「相得益彰」指兩者互相配合補充，使優點更加顯著。",
            "「相得益彰」 nghĩa là hai bên bổ trợ cho nhau khiến ưu điểm càng nổi bật."
        ),
        q(
            "syn_c2_7", TocflLevel.C2, "精通級詞義辨析", "Phân biệt từ tinh thông",
            "這份社論雖僅千餘字，卻＿＿＿地剖析了當前能源轉型的兩難。",
            "Ngắn gọn súc tích",
            listOf("言簡意賅", "長篇大論", "語無倫次", "含糊其辭"), 0,
            "「言簡意賅」形容言語簡潔而意義完備深刻。",
            "「言簡意賅」 miêu tả lời văn ngắn gọn mà hàm chứa đầy đủ ý nghĩa."
        ),
        q(
            "syn_c2_8", TocflLevel.C2, "精通級語氣辨析", "Phân biệt sắc thái tinh thông",
            "這項技術的突破固然可喜，但倫理規範若未能同步跟進，恐將＿＿＿。",
            "Dẫn đến hậu quả khôn lường",
            listOf("後患無窮", "水落石出", "功成身退", "實至名歸"), 0,
            "「後患無窮」指日後可能留下無止境的禍害或嚴重問題。",
            "「後患無窮」 chỉ việc để lại hậu quả/rắc rối lớn về sau."
        ),
        q(
            "syn_c2_9", TocflLevel.C2, "精通級詞義辨析", "Phân biệt từ tinh thông",
            "地方創生計畫若未能與在地社群＿＿＿，很容易淪為一次性的煙火活動。",
            "Gắn kết chặt chẽ",
            listOf("休戚與共", "契合", "敷衍", "隔閡"), 1,
            "「契合」指理念、需求或條件高度符合一致；「休戚與共」偏指同甘共苦的關係。",
            "「契合」 chỉ sự ăn khớp, phù hợp cao độ giữa kế hoạch và nhu cầu địa phương."
        ),
        q(
            "syn_c2_10", TocflLevel.C2, "精通級詞義辨析", "Phân biệt từ tinh thông",
            "面對突如其來的產業震盪，他依然＿＿＿，冷靜地重新部署資源。",
            "Bình tĩnh không hoảng loạn",
            listOf("泰然自若", "手足無措", "心浮氣躁", "杞人憂天"), 0,
            "「泰然自若」形容遇到變故時鎮定自如、毫不驚慌。",
            "「泰然自若」 miêu tả thái độ điềm tĩnh tự tại trước biến cố."
        ),
        q(
            "syn_c2_11", TocflLevel.C2, "精通級詞義辨析", "Phân biệt từ tinh thông",
            "這份研究在實驗設計上存在明顯漏洞，因此其推論＿＿＿令人信服。",
            "Khó mà",
            listOf("難以", "足以", "加以", "予以"), 0,
            "「難以」表示客觀上很難做到；「足以」則表示完全足夠，語意正好相反。",
            "「難以」 nghĩa là khó mà (làm người khác tin phục); trái ngược với 「足以」 (đủ để)."
        ),
        q(
            "syn_c2_12", TocflLevel.C2, "精通級詞義辨析", "Phân biệt từ tinh thông",
            "此項法案歷經三年朝野協商，終於凝聚共識，正式＿＿＿實施。",
            "Ban hành/được đưa vào thực thi",
            listOf("頒布", "宣洩", "流傳", "散播"), 0,
            "「頒布」專指政府或機關正式公布法令、政策並付諸實施。",
            "「頒布」 chuyên dùng khi cơ quan nhà nước chính thức công bố luật/chính sách."
        )
    )
}
