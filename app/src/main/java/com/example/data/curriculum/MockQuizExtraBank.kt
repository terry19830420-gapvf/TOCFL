package com.example.data.curriculum

import com.example.data.model.QuizQuestion
import com.example.data.model.TocflLevel

object MockQuizExtraBank {

    val allQuestions: List<QuizQuestion> by lazy { a1 + a2 + b1 + b2 + c1 + c2 }

    private fun q(
        id: String, level: TocflLevel, catZh: String, catVi: String,
        prompt: String, hintVi: String, opts: List<String>, ans: Int, expZh: String, expVi: String
    ) = QuizQuestion(
        id = id, level = level, lessonId = "extra_${level.code.lowercase()}",
        categoryZh = catZh, categoryVi = catVi, passageZh = null,
        promptZh = prompt, hintVi = hintVi, options = opts, correctIndex = ans,
        explanationZh = expZh, explanationVi = expVi
    )

    private val a1 = listOf(
        q("mq_a1_1", TocflLevel.A1, "選詞填空", "Điền từ", "這家餐廳的牛肉麵＿＿＿很好吃。", "Chọn phó từ chỉ mức độ", listOf("非常", "多少", "昨天", "幾個"), 0, "「非常」修飾形容詞「好吃」。", "「非常」bổ nghĩa cho tính từ ngon."),
        q("mq_a1_2", TocflLevel.A1, "量詞測驗", "Lượng từ", "桌上有兩＿＿＿書。", "Lượng từ cho sách", listOf("杯", "本", "件", "隻"), 1, "書的量詞是「本」。", "Lượng từ của sách là 「本」."),
        q("mq_a1_3", TocflLevel.A1, "量詞測驗", "Lượng từ", "我想買三＿＿＿襯衫。", "Lượng từ cho áo", listOf("張", "位", "件", "條"), 2, "衣服類的量詞是「件」。", "Lượng từ của áo là 「件」."),
        q("mq_a1_4", TocflLevel.A1, "情境回應", "Phản hồi tình huống", "朋友說：「不好意思，我遲到了。」你應該怎麼回答？", "Nên đáp lại thế nào khi bạn xin lỗi đến trễ?", listOf("太貴了", "沒關係", "晚安", "歡迎光臨"), 1, "回應道歉常用「沒關係」。", "Đáp lại lời xin lỗi dùng 「沒關係」."),
        q("mq_a1_5", TocflLevel.A1, "選詞填空", "Điền từ", "請問你＿＿＿去過台北一零一？", "Đã từng đi chưa?", listOf("正在", "常常", "有", "會"), 2, "台灣口語問經歷常用「有沒有＋動詞＋過」。", "Khẩu ngữ Đài Loan dùng 「有…過」 hỏi trải nghiệm."),
        q("mq_a1_6", TocflLevel.A1, "疑問詞", "Từ để hỏi", "那個白色包包要＿＿＿錢？", "Hỏi giá tiền", listOf("幾", "哪裡", "多少", "怎麼"), 2, "詢問價格固定用「多少錢」。", "Hỏi giá dùng 「多少錢」."),
        q("mq_a1_7", TocflLevel.A1, "時間表達", "Thời gian", "現在是下午四點半，再過三十分鐘就是＿＿＿。", "Sau 30 phút nữa là mấy giờ?", listOf("四點", "五點", "五點半", "六點"), 1, "四點半加三十分鐘是五點。", "4h30 cộng 30 phút là 5 giờ."),
        q("mq_a1_8", TocflLevel.A1, "方位詞", "Phương vị", "銀行在超市的＿＿＿面，過馬路就到了。", "Qua đường là tới -> phía đối diện", listOf("裡", "對", "上", "下"), 1, "過馬路就在「對面」。", "Qua đường là ở 「對面」 (đối diện)."),
        q("mq_a1_9", TocflLevel.A1, "台灣用語", "Từ Đài Loan", "在台灣搭捷運，大家常用哪一張卡刷進站？", "Thẻ quẹt MRT Đài Bắc", listOf("信用卡", "健保卡", "悠遊卡", "學生證"), 2, "台北捷運最常用「悠遊卡」。", "Thẻ phổ biến nhất đi MRT là EasyCard (悠遊卡)."),
        q("mq_a1_10", TocflLevel.A1, "動詞搭配", "Kết hợp động từ", "下雨了，出門記得＿＿＿雨傘。", "Nhớ mang ô", listOf("穿", "喝", "帶", "開"), 2, "攜帶雨傘用動詞「帶」。", "Mang theo ô dùng động từ 「帶」.")
    )

    private val a2 = listOf(
        q("mq_a2_1", TocflLevel.A2, "文法填空", "Ngữ pháp", "＿＿＿今天下雨，我們還是決定去淡水玩。", "Mặc dù... nhưng vẫn...", listOf("因為", "雖然", "如果", "除了"), 1, "後句有「還是」，前句配「雖然」。", "Vế sau có 「還是」 đi với 「雖然」 (mặc dù)."),
        q("mq_a2_2", TocflLevel.A2, "副詞辨析", "Phó từ", "我明天要去郵局寄信，＿＿＿去銀行領錢。", "Nhân tiện/tiện thể", listOf("終於", "順便", "突然", "差點"), 1, "做一件事時連帶做另一件事用「順便」。", "Làm việc này tiện thể làm việc kia dùng 「順便」."),
        q("mq_a2_3", TocflLevel.A2, "比較句", "Câu so sánh", "台北的冬天＿＿＿高雄冷多了。", "So sánh hơn", listOf("跟", "一樣", "比", "有"), 2, "A 比 B + 形容詞 + 多了。", "Cấu trúc so sánh hơn dùng 「比」."),
        q("mq_a2_4", TocflLevel.A2, "補語測驗", "Bổ ngữ", "這家店的菜單都是中文，我＿＿＿。", "Nhìn không hiểu", listOf("看不見", "看不懂", "聽不懂", "找不到"), 1, "文字理解不了用結果補語「看不懂」。", "Đọc chữ không hiểu dùng 「看不懂」."),
        q("mq_a2_5", TocflLevel.A2, "情境回應", "Tình huống", "在飲料店點餐，你想喝不要太甜的，應該怎麼說？", "Chọn ít đường", listOf("正常甜", "微糖", "多冰", "加珍珠"), 1, "台灣飲料甜度「微糖」約三分甜。", "Đài Loan gọi 「微糖」 khoảng 30% đường."),
        q("mq_a2_6", TocflLevel.A2, "把字句", "Câu chữ 把", "請你＿＿＿桌上的書放到書架上。", "Đặt sách lên kệ", listOf("被", "把", "給", "讓"), 1, "處置受事賓語移動位置用「把」。", "Đưa đối tượng đi đâu dùng câu chữ 「把」."),
        q("mq_a2_7", TocflLevel.A2, "台灣讀音", "Phát âm Đài Loan", "在台灣，「垃圾」的正確讀音是什麼？", "Lưu ý cách đọc đặc trưng Đài Loan", listOf("lājī", "lèsè", "lācè", "lèjī"), 1, "台灣教育部標準讀音為「ㄌㄜˋ ㄙㄜˋ (lèsè)」。", "Chuẩn Đài Loan đọc là lèsè."),
        q("mq_a2_8", TocflLevel.A2, "連接詞", "Liên từ", "這間套房＿＿＿交通方便，＿＿＿房租也不貴。", "Vừa... lại vừa...", listOf("雖然…但是…", "不但…而且…", "因為…所以…", "不是…就是…"), 1, "兩個正面優點並存用「不但…而且…」。", "Nối hai ưu điểm dùng 「不但…而且…」."),
        q("mq_a2_9", TocflLevel.A2, "選詞填空", "Điền từ", "看醫生的時候，記得帶＿＿＿和掛號費。", "Thẻ bắt buộc khi đi khám ở Đài Loan", listOf("居留證", "悠遊卡", "健保卡", "駕照"), 2, "台灣就醫必備「健保卡」。", "Đi khám ở Đài Loan cần mang thẻ bảo hiểm 「健保卡」."),
        q("mq_a2_10", TocflLevel.A2, "時間副詞", "Phó từ thời gian", "我＿＿＿在門口等了二十分鐘，他還沒出現。", "Đã đợi suốt 20 phút", listOf("已經", "快要", "剛才", "馬上"), 0, "表示狀態已持續發生用「已經」。", "Chỉ hành động đã xảy ra và kéo dài dùng 「已經」.")
    )

    private val b1 = listOf(
        q("mq_b1_1", TocflLevel.B1, "近義詞辨析", "Phân biệt từ", "他在這家科技公司工作五年，累積了豐富的＿＿＿。", "Kinh nghiệm nghề nghiệp tích lũy", listOf("經歷", "經驗", "經過", "經營"), 1, "專業能力累積用「經驗」，「經歷」偏向事件過程。", "Năng lực tích lũy dùng 「經驗」."),
        q("mq_b1_2", TocflLevel.B1, "關聯詞", "Liên từ cặp", "＿＿＿你提前寄出履歷，＿＿＿有機會參加第一輪面試。", "Chỉ cần... thì sẽ...", listOf("除非…才…", "只要…就…", "儘管…還是…", "既然…就…"), 1, "「只要…就…」表示充分條件。", "Chỉ điều kiện đủ dùng 「只要…就…」."),
        q("mq_b1_3", TocflLevel.B1, "租屋常識", "Thuê nhà", "簽約時房東通常會要求最多不超過兩個月的＿＿＿。", "Tiền đặt cọc", listOf("管理費", "押金", "罰金", "違約金"), 1, "台灣常見租屋「押金」最高不超過兩個月房租。", "Tiền cọc thuê nhà gọi là 「押金」."),
        q("mq_b1_4", TocflLevel.B1, "動詞搭配", "Collocation", "為了減少塑膠垃圾，大家應該多＿＿＿大眾運輸。", "Sử dụng phương tiện công cộng", listOf("搭乘", "駕駛", "騎乘", "搬運"), 0, "公車、捷運、高鐵固定搭配「搭乘」。", "Đi phương tiện công cộng dùng 「搭乘」."),
        q("mq_b1_5", TocflLevel.B1, "語氣詞辨析", "Trợ từ/Phó từ", "你＿＿＿要回越南了，要不要趁這禮拜跟大家聚個餐？", "Đã vậy thì / Sẵn tiện đã...", listOf("突然", "既然", "幸虧", "萬一"), 1, "根據已知事實推論下一步建議用「既然」。", "Căn cứ sự thật sẵn có đưa đề xuất dùng 「既然」."),
        q("mq_b1_6", TocflLevel.B1, "負面結構", "Cấu trúc", "＿＿＿他明天臨時加班，會議可能就要改期。", "Nhỡ may/lỡ như", listOf("幸虧", "萬一", "難怪", "畢竟"), 1, "假設不希望發生的意外情況用「萬一」。", "Giả sử tình huống bất ngờ không mong muốn dùng 「萬一」."),
        q("mq_b1_7", TocflLevel.B1, "選詞填空", "Điền từ", "這份合約內容非常詳細，我們需要先＿＿＿再簽名。", "Xác nhận kỹ lại", listOf("忽略", "確認", "取消", "放棄"), 1, "簽約前應先「確認」內容。", "Trước khi ký cần 「確認」 (xác nhận)."),
        q("mq_b1_8", TocflLevel.B1, "副詞辨析", "Phó từ", "剛才出門前你拿了傘，＿＿＿今天下這麼大的雨！", "Hèn gì / Hèn chi", listOf("果然", "難怪", "難道", "原來"), 1, "對已知結果恍然大悟用「難怪」。", "Hiểu ra lý do kết quả dùng 「難怪」."),
        q("mq_b1_9", TocflLevel.B1, "職場用語", "Từ công sở", "主管說這週專案進度超前，因此允許大家週五申請＿＿＿。", "Nghỉ bù", listOf("加班", "補休", "調薪", "報帳"), 1, "對應前期多付出的工作時間可用「補休」。", "Nghỉ bù gọi là 「補休」."),
        q("mq_b1_10", TocflLevel.B1, "書面語氣", "Văn phong", "活動因豪雨取消，造成各位不便，敬請＿＿＿。", "Câu thông báo lịch sự khi cáo lỗi", listOf("見諒", "客氣", "拒絕", "滿意"), 0, "正式公告歉意結尾固定用「敬請見諒」。", "Thông báo chính thức xin thông cảm dùng 「敬請見諒」.")
    )

    private val b2 = listOf(
        q("mq_b2_1", TocflLevel.B2, "動詞搭配", "Collocation", "這項調查結果＿＿＿出年輕世代對高房價的焦慮。", "Phản ánh hiện thực", listOf("反映", "反對", "違反", "反思"), 0, "顯現某種現象或民意用「反映」。", "Phản ánh tình trạng dùng 「反映」."),
        q("mq_b2_2", TocflLevel.B2, "因果辨析", "Nhân quả", "長期缺乏溝通，最終＿＿＿專案進度嚴重延誤。", "Dẫn đến hậu quả xấu", listOf("導致", "獲得", "推動", "克服"), 0, "「導致」多用於引出負面後果。", "「導致」dẫn tới kết quả tiêu cực."),
        q("mq_b2_3", TocflLevel.B2, "關聯詞", "Liên từ cặp", "＿＿＿預算有限，團隊依然完成了高品質的宣傳影片。", "Mặc dù... vẫn...", listOf("寧可…也…", "儘管…依然…", "與其…不如…", "與此同時…"), 1, "轉折讓步書面結構用「儘管…依然…」。", "Quan hệ nhượng bộ văn viết dùng 「儘管…依然…」."),
        q("mq_b2_4", TocflLevel.B2, "詞義選擇", "Chọn từ", "這家品牌靠著優良的售後服務在業界建立了良好＿＿＿。", "Danh tiếng truyền miệng", listOf("口碑", "口音", "口號", "口頭"), 0, "消費者之間的正面評價稱為「口碑」。", "Uy tín truyền miệng gọi là 「口碑」."),
        q("mq_b2_5", TocflLevel.B2, "邏輯選擇", "Logic câu", "＿＿＿被動等待機會，＿＿＿主動進修提升自己的語言能力。", "Thay vì... chi bằng...", listOf("不僅…而且…", "與其…不如…", "只要…就…", "雖然…但是…"), 1, "權衡兩者推薦後者用「與其…不如…」。", "Cân nhắc hai lựa chọn dùng 「與其…不如…」."),
        q("mq_b2_6", TocflLevel.B2, "職場專業", "Công sở", "我們必須針對客戶回報的問題提出具體的＿＿＿方案。", "Phương án cải thiện", listOf("浪費", "惡化", "改善", "拖延"), 2, "處理問題配「改善方案」。", "Giải pháp cải tiến gọi là 「改善方案」."),
        q("mq_b2_7", TocflLevel.B2, "經濟詞彙", "Kinh tế", "原料價格上漲大幅壓縮了製造業的＿＿＿空間。", "Biên lợi nhuận", listOf("利潤", "失業", "隱私", "版權"), 0, "成本升高會壓縮「利潤」。", "Chi phí tăng làm giảm 「利潤」 (lợi nhuận)."),
        q("mq_b2_8", TocflLevel.B2, "選詞填空", "Điền từ", "這套軟體的操作介面相當直覺，降低了新手的使用＿＿＿。", "Rào cản tiếp cận", listOf("門檻", "指標", "傾向", "背景"), 0, "進入或上手的難度稱「門檻」。", "Ngưỡng/rào cản gọi là 「門檻」."),
        q("mq_b2_9", TocflLevel.B2, "詞性辨析", "Từ loại", "公司規定所有主管皆須＿＿＿跨部門協調與風險評估能力。", "Sở hữu năng lực", listOf("具備", "準備", "備妥", "預備"), 0, "擁有抽象資格或能力固定用「具備」。", "Có sẵn năng lực dùng 「具備」."),
        q("mq_b2_10", TocflLevel.B2, "環保用語", "Môi trường", "推廣循環杯與大眾運輸皆是城市邁向＿＿＿發展的重要措施。", "Phát triển bền vững", listOf("短視", "永續", "萎縮", "飽和"), 1, "「永續發展」即 sustainable development.", "Phát triển bền vững gọi là 「永續發展」.")
    )

    private val c1 = listOf(
        q("mq_c1_1", TocflLevel.C1, "書面動詞", "Văn viết", "面對國際關稅波動，出口業者正擬定多元策略以＿＿＿風險。", "Ứng phó/đối phó", listOf("因應", "應酬", "迎合", "敷衍"), 0, "正式書面語面對變局採取行動用「因應」。", "Từ trang trọng Đài Loan chỉ ứng phó: 「因應」."),
        q("mq_c1_2", TocflLevel.C1, "成語運用", "Thành ngữ", "任何制度在推動初期都不可能＿＿＿，須給予市場適應緩衝期。", "Có hiệu quả tức thì", listOf("立竿見影", "門可羅雀", "本末倒置", "南轅北轍"), 0, "「立竿見影」形容立刻見到成效。", "「立竿見影」= thấy hiệu quả ngay lập tức."),
        q("mq_c1_3", TocflLevel.C1, "詞語辨析", "Phân biệt", "數據顯示這兩項政策之間存在＿＿＿的關聯性。", "Khác biệt/rõ rệt đáng kể", listOf("顯著", "微弱", "模糊", "偏頗"), 0, "統計與論文常用「顯著」表示明確明顯。", "Học thuật dùng 「顯著」 chỉ rõ rệt đáng kể."),
        q("mq_c1_4", TocflLevel.C1, "政策邏輯", "Logic chính sách", "都市開發若只顧眼前的商業獲利，恐將＿＿＿生態保育的長遠利益。", "Hi sinh/bỏ qua vế còn lại", listOf("兼顧", "犧牲", "鞏固", "奠定"), 1, "「若只顧……恐將犧牲……」。", "Chỉ lo lợi trước mắt dễ hy sinh (犧牲) lợi ích dài hạn."),
        q("mq_c1_5", TocflLevel.C1, "書面語", "Văn viết", "該報告指出，缺乏透明的＿＿＿機制是弊端叢生的根本原因。", "Trách nhiệm giải trình", listOf("問責", "哄抬", "壟斷", "剝削"), 0, "公共治理核心用語為「問責機制」。", "Cơ chế giải trình = 「問責機制」."),
        q("mq_c1_6", TocflLevel.C1, "轉折銜接", "Liên kết câu", "許多研究證實此方案具經濟效益；＿＿＿，社會接受度仍待觀察。", "Tuy nhiên (văn viết)", listOf("然而", "因此", "譬如", "換言之"), 0, "前後語意轉折用「然而」。", "Chuyển ý trang trọng dùng 「然而」."),
        q("mq_c1_7", TocflLevel.C1, "成語搭配", "Thành ngữ", "防災工程講求＿＿＿，不能等到災害來襲才匆忙補強。", "Phòng xa khi chưa có chuyện", listOf("未雨綢繆", "亡羊補牢", "見微知著", "嗤之以鼻"), 0, "強調事前預防用「未雨綢繆」。", "Chuẩn bị sớm trước rủi ro = 「未雨綢繆」."),
        q("mq_c1_8", TocflLevel.C1, "動詞精選", "Động từ", "發言人立即召開記者會，逐條＿＿＿網路上的不實謠言。", "Bác bỏ mạnh mẽ", listOf("駁斥", "佐證", "闡明", "默許"), 0, "針對謠言予以反擊否認用「駁斥」。", "Bác bỏ tin đồn dùng 「駁斥」."),
        q("mq_c1_9", TocflLevel.C1, "社會用語", "Xã hội", "演算法推播同質內容，容易使閱聽人深陷＿＿＿而不自知。", "Buồng vang/kén thông tin", listOf("同溫層", "護城河", "緩衝區", "轉捩點"), 0, "只看到相同意見的群體環境稱「同溫層」。", "Buồng vang thông tin = 「同溫層」."),
        q("mq_c1_10", TocflLevel.C1, "抽象名詞", "Danh từ trừu tượng", "找到問題的真正＿＿＿，才能避免治標不治本的政策反覆。", "Căn nguyên mấu chốt", listOf("癥結", "表象", "枝節", "口徑"), 0, "「癥結」指問題最核心的關鍵所在。", "Căn nguyên mấu chốt = 「癥結」.")
    )

    private val c2 = listOf(
        q("mq_c2_1", TocflLevel.C2, "典故成語", "Thành ngữ", "若不從源頭打擊詐騙金流，僅取締車手無異於＿＿＿，難以根除。", "Không giải quyết tận gốc", listOf("揚湯止沸", "釜底抽薪", "對症下藥", "一勞永逸"), 0, "「揚湯止沸」比喻只治標不治本、難以根除問題；「釜底抽薪」則指從根本解決。", "Câu có 'khó diệt tận gốc' nên hành động tạm bợ giống 「揚湯止沸」 (múc nước sôi đổ lại)."),
        q("mq_c2_2", TocflLevel.C2, "語氣辨析", "Sắc thái", "在缺乏客觀數據佐證之前，媒體不宜對此事件下＿＿＿的結論。", "Kết luận võ đoán vội vàng", listOf("審慎", "武斷", "精闢", "曠達"), 1, "「武斷」指沒有依據就妄下論斷。", "Kết luận thiếu căn cứ = 「武斷」."),
        q("mq_c2_3", TocflLevel.C2, "成語精準", "Thành ngữ", "這份政策檢討報告僅羅列亮點卻迴避失敗原因，根本是＿＿＿。", "Tô hồng che đậy sự thật", listOf("粉飾太平", "實事求是", "高瞻遠矚", "集思廣益"), 0, "隱瞞問題誇飾繁榮稱為「粉飾太平」。", "Tô hồng che giấu khuyết điểm = 「粉飾太平」."),
        q("mq_c2_4", TocflLevel.C2, "詞彙搭配", "Collocation", "學術寫作應力求邏輯嚴密、用詞精準，切忌流於＿＿＿。", "Tối nghĩa khó hiểu", listOf("晦澀", "凝鍊", "雋永", "靈動"), 0, "「晦澀」指文意深奧難懂、表達不清。", "Tránh văn phong tối nghĩa 「晦澀」."),
        q("mq_c2_5", TocflLevel.C2, "成語判斷", "Thành ngữ", "若為了追求短期流量而犧牲新聞查證原則，無疑是＿＿＿。", "Đảo ngược gốc ngọn / Nhầm ưu tiên", listOf("本末倒置", "相得益彰", "殊途同歸", "不謀而合"), 0, "忽略根本原則去追逐次要目標即「本末倒置」。", "Nhầm giữa gốc và ngọn = 「本末倒置」."),
        q("mq_c2_6", TocflLevel.C2, "書面動詞", "Văn viết", "政策執行時若各單位權責不清，往往造成互踢皮球、彼此＿＿＿。", "Kìm chân gây trở ngại nhau", listOf("掣肘", "砥礪", "契合", "醞釀"), 0, "「掣肘」比喻從旁牽制、阻撓行事。", "Kìm chân lẫn nhau = 「掣肘」."),
        q("mq_c2_7", TocflLevel.C2, "邏輯辨識", "Tư duy logic", "針對這項極具爭議的稅制改革，學界至今仍是＿＿＿，難以定奪。", "Ý kiến phân tán chưa thống nhất", listOf("莫衷一是", "不約而同", "無庸置疑", "一針見血"), 0, "「莫衷一是」指眾人看法分歧、無一致結論。", "Chưa thể thống nhất quan điểm = 「莫衷一是」."),
        q("mq_c2_8", TocflLevel.C2, "評論文風", "Phê bình văn học", "作者以短短三百字便勾勒出時代變遷，文筆可謂＿＿＿。", "Ngắn gọn mà ý tứ sâu đủ", listOf("言簡意賅", "曠日廢時", "冗長繁瑣", "南轅北轍"), 0, "「言簡意賅」形容辭簡而意豐。", "Lời ngắn gọn mà đủ ý = 「言簡意賅」."),
        q("mq_c2_9", TocflLevel.C2, "進階動詞", "Động từ nâng cao", "數位工具若能結合在地教育，或許有機會＿＿＿城鄉學習落差。", "Xóa bỏ / San lấp khoảng cách", listOf("消弭", "加劇", "滋生", "衍伸"), 0, "「消弭」指消除、彌平（衝突或落差）。", "Xóa bỏ khoảng cách = 「消弭」."),
        q("mq_c2_10", TocflLevel.C2, "典故成語", "Thành ngữ", "這兩種教學法雖出發點迥異，最終目標卻是＿＿＿。", "Khác đường nhưng cùng đích đến", listOf("殊途同歸", "相形見絀", "各執一詞", "迫在眉睫"), 0, "「殊途同歸」指方法不同但達成相同結果。", "Đường khác nhau cùng về một đích = 「殊途同歸」.")
    )
}
