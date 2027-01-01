package com.example.data.curriculum

import com.example.data.model.ReadingPassageQuestion
import com.example.data.model.ReadingPassageSet
import com.example.data.model.TocflLevel

object ReadingBankExtra {

    val allSets: List<ReadingPassageSet> = a1 + a2 + b1 + b2 + c1 + c2

    private val a1: List<ReadingPassageSet>
        get() = listOf(
            ReadingPassageSet(
                id = "read_a1_3", level = TocflLevel.A1,
                titleZh = "阿豪的台灣一家人", titleVi = "Gia đình Đài Loan của Hào",
                passageTypeZh = "生活短文", passageTypeVi = "Đoạn văn đời sống",
                paragraphs = listOf(
                    "阿豪有一個很好的台灣朋友，叫作小傑。上個禮拜天，小傑請阿豪去他家吃午飯。",
                    "小傑的媽媽做了很多好吃的菜，有魚、有青菜，還有一大鍋雞湯。阿豪覺得台灣的雞湯非常好喝。",
                    "吃完飯以後，他們一起在客廳喝茶、看棒球比賽。阿豪說，希望下個月也可以請小傑來吃越南春捲。"
                ),
                summaryVi = "Bạn Hào được bạn Đài Loan mời về nhà ăn cơm trưa, uống trà xem bóng chày và hẹn tháng sau mời lại gỏi cuốn Việt Nam.",
                questions = listOf(
                    ReadingPassageQuestion("rq_a1_3_1", "小傑請阿豪去他家吃什麼？", "Tiểu Kiệt mời Hào ăn bữa nào?", listOf("早餐", "午飯", "消夜", "點心"), 1, "第一段說「請阿豪去他家吃午飯」。", "Đoạn 1 ghi mời ăn bữa trưa."),
                    ReadingPassageQuestion("rq_a1_3_2", "阿豪覺得小傑媽媽煮的哪一道菜最好喝？", "Hào thấy món nào rất ngon?", listOf("牛肉湯", "雞湯", "紅茶", "咖啡"), 1, "第二段說「阿豪覺得台灣的雞湯非常好喝」。", "Đoạn 2 nói canh gà rất ngon."),
                    ReadingPassageQuestion("rq_a1_3_3", "阿豪下個月想請小傑吃什麼？", "Tháng sau Hào muốn mời gì?", listOf("珍珠奶茶", "越南春捲", "牛肉麵", "臭豆腐"), 1, "第三段說「請小傑來吃越南春捲」。", "Đoạn 3 ghi mời gỏi cuốn Việt Nam.")
                )
            ),
            ReadingPassageSet(
                id = "read_a1_4", level = TocflLevel.A1,
                titleZh = "學校圖書館規則", titleVi = "Nội quy thư viện trường học",
                passageTypeZh = "校園公告", passageTypeVi = "Thông báo trường học",
                paragraphs = listOf(
                    "本館開放時間是星期一到星期六，上午八點半到晚上九點。星期日和國定假日不開門。",
                    "學生一次最多可以借十本書，可以借三十天。如果想繼續看，可以在電腦上再借一次。",
                    "圖書館裡面請安靜，不要講電話，也不可以吃東西。大家只能帶水瓶進來喝水。"
                ),
                summaryVi = "Giờ mở cửa thư viện (nghỉ Chủ nhật), mượn tối đa 10 cuốn trong 30 ngày, giữ yên tĩnh và chỉ mang bình nước.",
                questions = listOf(
                    ReadingPassageQuestion("rq_a1_4_1", "圖書館星期幾休息？", "Thư viện nghỉ thứ mấy?", listOf("星期一", "星期五", "星期六", "星期日"), 3, "第一段說「星期日和國定假日不開門」。", "Đoạn 1 ghi Chủ nhật và ngày lễ không mở cửa."),
                    ReadingPassageQuestion("rq_a1_4_2", "學生一次最多可以借幾本書？", "Sinh viên mượn tối đa mấy cuốn?", listOf("三本", "五本", "十本", "三十本"), 2, "第二段說「一次最多可以借十本書」。", "Đoạn 2 ghi tối đa 10 cuốn."),
                    ReadingPassageQuestion("rq_a1_4_3", "學生可以帶什麼進圖書館？", "Được mang gì vào thư viện?", listOf("便當", "珍珠奶茶", "水瓶", "大音響"), 2, "第三段說「只能帶水瓶進來喝水」。", "Đoạn 3 ghi chỉ được mang bình nước.")
                )
            )
        )

    private val a2: List<ReadingPassageSet>
        get() = listOf(
            ReadingPassageSet(
                id = "read_a2_3", level = TocflLevel.A2,
                titleZh = "台南兩天一夜小旅行", titleVi = "Chuyến đi Đài Nam 2 ngày 1 đêm",
                passageTypeZh = "旅遊遊記", passageTypeVi = "Nhật ký du lịch",
                paragraphs = listOf(
                    "上個週末，我和室友搭高鐵去台南玩。早上八點從台北出發，十點前就到達台南，天氣比台北晴朗溫暖多了。",
                    "我們租了兩台電動機車，先去赤崁樓和安平古堡拍照，中午吃了有名的蝦捲和牛肉湯。下午我們去神農街散步，那裡有很多老房子和小店，非常好逛。",
                    "晚上我們逛了花園夜市，雖然人很多、排隊要等一下，可是小吃都很便宜又美味。我們約好明年冬天要再來台南玩三天。"
                ),
                summaryVi = "Du lịch Đài Nam bằng tàu cao tốc: thuê xe máy điện thăm pháo đài An Bình, phố Thần Nông và chợ đêm Hoa Viên.",
                questions = listOf(
                    ReadingPassageQuestion("rq_a2_3_1", "他們在台南用什麼交通工具玩？", "Họ đi tham quan Đài Nam bằng gì?", listOf("高鐵", "公車", "電動機車", "計程車"), 2, "第二段說「我們租了兩台電動機車」。", "Đoạn 2 ghi thuê 2 chiếc xe máy điện."),
                    ReadingPassageQuestion("rq_a2_3_2", "哪裡有很多老房子和小店？", "Nơi nào có nhiều nhà cổ và quán nhỏ?", listOf("高鐵站", "神農街", "花園夜市", "台北車站"), 1, "第二段說「神農街……有很多老房子和小店」。", "Đoạn 2 nói phố Thần Nông có nhiều nhà cổ."),
                    ReadingPassageQuestion("rq_a2_3_3", "關於花園夜市的描述，哪一個正確？", "Câu nào đúng về chợ đêm Hoa Viên?", listOf("完全沒有客人", "東西非常貴", "人多要排隊但小吃便宜好吃", "下午一點就關門"), 2, "第三段說「雖然人很多、排隊要等一下，可是小吃都很便宜又美味」。", "Đoạn 3 nói đông phải xếp hàng nhưng đồ ăn rẻ và ngon.")
                )
            ),
            ReadingPassageSet(
                id = "read_a2_4", level = TocflLevel.A2,
                titleZh = "超商寄包裹與取貨教學", titleVi = "Hướng dẫn gửi và nhận hàng ở siêu thị tiện lợi",
                passageTypeZh = "生活指南", passageTypeVi = "Cẩm nang tiện ích",
                paragraphs = listOf(
                    "台灣的便利商店除了買飲料和便當，還能寄包裹、印文件和繳電費。很多留學生剛來的時候，都覺得這個服務特別方便。",
                    "如果你想寄衣服或書給住在別的城市的朋友，只要把東西裝進紙箱，在機器上輸入收件人的姓名、手機號碼和超商門市，印出單子貼在箱子上，再到櫃台付運費六十元就完成了。",
                    "包裹通常兩到三天會送到指定超商。收到手機簡訊以後，記得在七天內帶著身分證件去取貨；如果超過七天沒拿，包裹就會退回給寄件人。"
                ),
                summaryVi = "Hướng dẫn gửi hàng cửa hàng tiện lợi (60 tệ, 2-3 ngày tới) và lưu ý nhận trong 7 ngày kẻo bị hoàn trả.",
                questions = listOf(
                    ReadingPassageQuestion("rq_a2_4_1", "寄件人需要把什麼貼在紙箱上？", "Người gửi phải dán gì lên thùng?", listOf("朋友的照片", "機器印出來的單子", "自己的護照", "悠遊卡"), 1, "第二段說「印出單子貼在箱子上」。", "Đoạn 2 hướng dẫn in phiếu dán lên thùng."),
                    ReadingPassageQuestion("rq_a2_4_2", "包裹送到超商後，幾天內要去領取？", "Hàng tới nơi phải nhận trong mấy ngày?", listOf("兩天內", "三天內", "七天內", "三十天內"), 2, "第三段說「記得在七天內帶著身分證件去取貨」。", "Đoạn 3 ghi nhớ nhận trong 7 ngày."),
                    ReadingPassageQuestion("rq_a2_4_3", "如果超過期限沒有取貨會發生什麼事？", "Quá hạn không nhận thì sao?", listOf("超商會免費送給別人", "包裹會退回給寄件人", "必須多付一千元", "店員會幫忙送到家"), 1, "第三段最後說明「包裹就會退回給寄件人」。", "Cuối đoạn 3 nói sẽ hoàn trả lại người gửi.")
                )
            )
        )

    private val b1: List<ReadingPassageSet>
        get() = listOf(
            ReadingPassageSet(
                id = "read_b1_3", level = TocflLevel.B1,
                titleZh = "外籍生在台打工須知", titleVi = "Quy định làm thêm cho du học sinh tại Đài Loan",
                passageTypeZh = "法規宣導", passageTypeVi = "Thông tin pháp lý",
                paragraphs = listOf(
                    "許多外籍留學生希望利用課餘時間打工，不但能補貼生活費，還能更快練習中文與了解台灣職場文化。不過，在正式上班之前，一定要先確認自己是否符合合法工作的條件。",
                    "根據台灣勞動法規，外籍大學生必須先向學校及相關機關申請「工作許可證」。學期期間，每週最長工時不得超過二十小時；寒假和暑假期間則不受此限，但仍應遵守基本工資與加班費規定。若在未取得許可證的情況下私自打工，可能會面臨高額罰款，甚至影響居留資格。",
                    "建議同學在應徵時主動確認雇主是否有投保勞健保，並保留排班紀錄與薪資明細，以確保自身權益。一旦遇上薪資爭議，也可以撥打一九五五勞工諮詢專線尋求多語協助。"
                ),
                summaryVi = "Lưu ý giấy phép lao động cho du học sinh: tối đa 20 giờ/tuần trong học kỳ, tránh phạt tiền và lưu số hỗ trợ 1955.",
                questions = listOf(
                    ReadingPassageQuestion("rq_b1_3_1", "學期中，外籍學生每週最多可以打工幾小時？", "Trong học kỳ tối đa làm thêm mấy giờ/tuần?", listOf("十小時", "十五小時", "二十小時", "四十小時"), 2, "第二段規定「每週最長工時不得超過二十小時」。", "Đoạn 2 nêu rõ tối đa 20 giờ/tuần."),
                    ReadingPassageQuestion("rq_b1_3_2", "如果沒申請工作許可證就打工，會有什麼風險？", "Làm chui không giấy phép gặp rủi ro gì?", listOf("沒有任何影響", "會被罰款甚至影響居留資格", "只能拿一半薪水", "需要多修兩門中文課"), 1, "第二段指出「可能面臨高額罰款，甚至影響居留資格」。", "Đoạn 2 cảnh báo bị phạt cao và ảnh hưởng quyền cư trú."),
                    ReadingPassageQuestion("rq_b1_3_3", "遇上薪資問題可以撥打哪支專線？", "Gặp tranh chấp lương gọi số nào?", listOf("119", "1955", "165", "1999"), 1, "第三段提到「撥打一九五五勞工諮詢專線」。", "Đoạn 3 ghi đường dây nóng đa ngôn ngữ 1955.")
                )
            ),
            ReadingPassageSet(
                id = "read_b1_4", level = TocflLevel.B1,
                titleZh = "公司教育訓練通知信", titleVi = "Email thông báo đào tạo nội bộ công ty",
                passageTypeZh = "職場信件", passageTypeVi = "Email công sở",
                paragraphs = listOf(
                    "各位同仁大家好：為了協助大家熟悉公司下季即將導入的新版專案管理系統，資訊部將於本月二十二日（週四）下午一點半至四點，在八樓大會議室舉辦實體教育訓練，同時提供線上直播給台中與高雄分部的夥伴。",
                    "本次課程重點包含：任務分派流程、進度警示設定以及跨部門文件權限管理。請所有參與者提前攜帶筆記型電腦，並於週二下班前完成測試帳號登入；若忘記密碼或無法登入，請先洽詢資訊部小吳協助重設。",
                    "無法於當天出席的同事，請務必在本週五前透過內部系統請假，並於訓練結束後一週內觀看錄影檔完成測驗。感謝大家的配合！"
                ),
                summaryVi = "Email mời tập huấn hệ thống quản lý dự án ngày 22, mang laptop, kiểm tra tài khoản trước thứ Ba, vắng mặt xem lại video.",
                questions = listOf(
                    ReadingPassageQuestion("rq_b1_4_1", "台中與高雄分部的員工怎麼參加這次訓練？", "Nhân viên chi nhánh Đài Trung, Cao Hùng học bằng cách nào?", listOf("一定要坐高鐵來台北", "透過線上直播參加", "等到明年才參加", "不用參加直接考試"), 1, "第一段說「同時提供線上直播給台中與高雄分部的夥伴」。", "Đoạn 1 ghi phát trực tiếp online cho chi nhánh khác."),
                    ReadingPassageQuestion("rq_b1_4_2", "員工在訓練前必須先完成什麼準備？", "Trước buổi học phải làm gì?", listOf("買一台新電腦", "週二下班前測試帳號登入", "先寫五千字心得", "發信給所有客戶"), 1, "第二段要求「於週二下班前完成測試帳號登入」。", "Đoạn 2 nhắc đăng nhập thử trước giờ tan làm thứ Ba."),
                    ReadingPassageQuestion("rq_b1_4_3", "如果當天不能出席應該怎麼做？", "Nếu bận không tham dự được thì sao?", listOf("直接不去即可", "週五前請假並一週內看錄影補測驗", "請同事代為簽名", "扣一天薪水"), 1, "第三段要求「本週五前……請假，並於一週內觀看錄影檔完成測驗」。", "Đoạn 3 ghi xin nghỉ trước thứ Sáu và xem lại video làm bài test.")
                )
            )
        )

    private val b2: List<ReadingPassageSet>
        get() = listOf(
            ReadingPassageSet(
                id = "read_b2_3", level = TocflLevel.B2,
                titleZh = "無現金社會的便利與隱憂", titleVi = "Tiện ích và nỗi lo của xã hội không tiền mặt",
                passageTypeZh = "社會觀察", passageTypeVi = "Bình luận xã hội",
                paragraphs = listOf(
                    "走進今日的台灣街頭，從連鎖超商、咖啡廳到傳統夜市，掃碼支付與電子票證已隨處可見。對商家而言，無現金交易不僅省去清點零錢與防範偽鈔的麻煩，也能透過會員數據精準掌握消費偏好，提升行銷轉換效率。",
                    "然而，快速數位化的背後仍伴隨不可忽視的社會成本。對於不熟悉智慧型手機操作的長輩或數位弱勢族群來說，全面取消現金支付無形中築起了一道生活高牆。此外，每一次消費紀錄都可能被平台分析追蹤，若缺乏嚴密的資安控管與隱私法規，個人資料外洩與網路詐騙的風險亦隨之升高。",
                    "因此，推動多元支付不應等同於一刀切地消滅現金。理想的公共服務應保留「數位優先、現金並行」的彈性，既享受科技帶來的效率紅利，也不遺落任何一位需要協助的市民。"
                ),
                summaryVi = "Phân tích ưu điểm thanh toán không tiền mặt ở Đài Loan và rủi ro bỏ rơi người lớn tuổi, lộ dữ liệu cá nhân.",
                questions = listOf(
                    ReadingPassageQuestion("rq_b2_3_1", "第一段認為無現金交易對商家有什麼額外好處？", "Thanh toán không tiền mặt có lợi ích gì thêm cho chủ quán?", listOf("完全免繳任何稅金", "能利用會員數據掌握消費偏好", "讓商品自動變便宜", "不再需要任何員工"), 1, "第一段指出「能透過會員數據精準掌握消費偏好，提升行銷轉換效率」。", "Đoạn 1 nói giúp nắm rõ sở thích khách hàng qua dữ liệu."),
                    ReadingPassageQuestion("rq_b2_3_2", "作者擔憂全面取消現金會造成什麼問題？", "Tác giả lo ngại điều gì nếu bỏ hẳn tiền mặt?", listOf("鈔票印刷廠沒人拍照", "長輩與數位弱勢難以適應且隱私風險升高", "手機電池太容易壞", "遊客會忘記帶護照"), 1, "第二段提到長輩面對生活高牆及個資外洩風險升高。", "Đoạn 2 nêu người lớn tuổi khó thích nghi và rủi ro bảo mật tăng."),
                    ReadingPassageQuestion("rq_b2_3_3", "作者主張的理想政策原則是什麼？", "Nguyên tắc lý tưởng tác giả đề xuất?", listOf("立即禁止使用紙鈔", "完全禁止行動支付", "數位優先、現金並行", "只有觀光客能用現金"), 2, "第三段明確主張「數位優先、現金並行」的彈性。", "Đoạn 3 đề xuất linh hoạt 'ưu tiên số hóa, song hành tiền mặt'.")
                )
            ),
            ReadingPassageSet(
                id = "read_b2_4", level = TocflLevel.B2,
                titleZh = "地方創生與青年返鄉潮", titleVi = "Tái sinh địa phương và làn sóng người trẻ về quê",
                passageTypeZh = "專題報導", passageTypeVi = "Phóng sự chuyên đề",
                paragraphs = listOf(
                    "過去數十年，台灣年輕人為了追求更高的薪資與升遷機會，普遍選擇「北漂」湧向大都會區，導致許多鄉鎮面臨人口外流與產業凋零。然而近年越來越多具備設計、行銷與數位技能的青年決定返鄉，嘗試為家鄉注入新活力。",
                    "這些返鄉團隊不再單純販售傳統農產品，而是結合在地歷史故事、友善耕作與體驗旅遊，打造具辨識度的區域品牌。例如將廢棄穀倉改造成共創咖啡廳，或透過社群電商把產地水果直送都會消費者餐桌，有效拉高了農產附加價值。",
                    "不過，理想終究必須面對現實考驗。偏鄉醫療交通資源不足、初期現金流吃緊以及長輩對新想法的觀望，仍是許多創生團隊難以為繼的主因。唯有公部門建立長期的育成輔導機制，並搭配在地居民共同參與，青年返鄉才能從一時話題化為永續趨勢。"
                ),
                summaryVi = "Người trẻ Đài Loan về quê kết hợp thương hiệu số và du lịch trải nghiệm, nhưng vẫn cần hỗ trợ dài hạn về hạ tầng và dòng tiền.",
                questions = listOf(
                    ReadingPassageQuestion("rq_b2_4_1", "返鄉青年如何提高傳統農產品的附加價值？", "Người trẻ nâng giá trị nông sản thế nào?", listOf("不斷降低售價促銷", "結合故事、品牌與體驗旅遊及電商直送", "全部運到國外丟掉", "只靠發放紙本傳單"), 1, "第二段說明結合歷史故事、友善耕作、體驗旅遊與社群電商。", "Đoạn 2 nói kết hợp câu chuyện bản địa, trải nghiệm và bán hàng online."),
                    ReadingPassageQuestion("rq_b2_4_2", "哪一項不是返鄉團隊面臨的主要困難？", "Điều nào không phải khó khăn của đội ngũ về quê?", listOf("初期資金吃緊", "偏鄉醫療交通不便", "長輩對新點子觀望", "農地完全不能種植作物"), 3, "第三段列舉醫療交通不足、資金吃緊與長輩觀望，未說農地不能耕作。", "Đoạn 3 không nói đất nông nghiệp không trồng được."),
                    ReadingPassageQuestion("rq_b2_4_3", "作者認為怎樣才能讓地方創生永續發展？", "Làm sao để phát triển địa phương bền vững?", listOf("只靠短暫網路打卡熱潮", "公部門長期育成輔導並結合居民參與", "要求所有都會人立刻搬回鄉下", "取消所有電商平台"), 1, "末句強調「建立長期的育成輔導機制，並搭配在地居民共同參與」。", "Câu cuối nhấn mạnh cơ chế ươm tạo dài hạn và cư dân cùng tham gia.")
                )
            )
        )

    private val c1: List<ReadingPassageSet>
        get() = listOf(
            ReadingPassageSet(
                id = "read_c1_3", level = TocflLevel.C1,
                titleZh = "AI 生成內容與著作權的邊界", titleVi = "Nội dung do AI tạo ra và biên giới bản quyền",
                passageTypeZh = "法政評論", passageTypeVi = "Bình luận pháp lý",
                paragraphs = listOf(
                    "生成式人工智慧能在數秒內產出文章、插畫與樂曲，大幅降低了創作門檻，卻也將既有的智慧財產權體系推向前所未有的困境。爭論核心在於兩端：其一，模型訓練時大量抓取網路上的受保護作品，是否構成合理使用？其二，僅透過文字指令生成的產出物，究竟是否具備受著作權保障的「人類創作性」？",
                    "各國司法與主管機關目前仍處於摸索階段。多數法院傾向認為，缺乏人類實質創意介入的純 AI 輸出物難以享有著作權保護，但對訓練資料授權問題則莫衷一是。創作者團體呼籲強制揭露訓練資料並建立分潤機制，科技業者則憂心過度嚴苛的管制恐將拖慢創新步伐，使本土產業落居下風。",
                    "要打破這場零和僵局，立法者必須跳脫「全面封殺」與「放任不管」的二元思維，轉而建立透明的資料授權標記、合理補償基金及分級規範，在保障原創勞動價值與維繫科技動能之間尋得可持續的制度平衡。"
                ),
                summaryVi = "Bài viết mổ xẻ tranh cãi bản quyền AI ở hai đầu: dữ liệu huấn luyện và tính sáng tạo của con người.",
                questions = listOf(
                    ReadingPassageQuestion("rq_c1_3_1", "第一段指出 AI 著作權爭議的核心包含哪兩個問題？", "Hai trọng tâm tranh cãi bản quyền AI là gì?", listOf("電費太高與電腦當機", "訓練資料是否合理使用，及產出物是否具人類創作性", "翻譯準確率與字體美觀", "硬碟價格與網速快慢"), 1, "第一段明確以「其一……其二……」並列兩大核心問題。", "Đoạn 1 nêu rõ: sử dụng hợp lý dữ liệu huấn luyện và tính sáng tạo con người."),
                    ReadingPassageQuestion("rq_c1_3_2", "科技業者最擔心過度嚴格的版權管制帶來什麼後果？", "Doanh nghiệp công nghệ lo ngại gì?", listOf("創作者會停止使用電腦", "拖慢創新速度並削弱產業競爭力", "所有程式碼都會消失", "消費者不再上網"), 1, "第二段說「憂心過度嚴苛的管制恐將拖慢創新步伐，使本土產業落居下風」。", "Đoạn 2 nói lo làm chậm đổi mới và tụt hậu."),
                    ReadingPassageQuestion("rq_c1_3_3", "作者建議立法者採取什麼方向解決僵局？", "Tác giả đề xuất hướng lập pháp nào?", listOf("永久禁用所有 AI 工具", "完全取消創作者著作權", "建立透明授權標記、合理補償與分級規範", "全權交由單一軟體公司決定"), 2, "第三段提出「透明的資料授權標記、合理補償基金及分級規範」。", "Đoạn 3 đề xuất dán nhãn cấp phép minh bạch, quỹ bồi thường và quy chuẩn phân cấp.")
                )
            ),
            ReadingPassageSet(
                id = "read_c1_4", level = TocflLevel.C1,
                titleZh = "遠距醫療如何縮短城鄉落差", titleVi = "Y tế từ xa thu hẹp khoảng cách thành thị - nông thôn",
                passageTypeZh = "政策分析", passageTypeVi = "Phân tích chính sách",
                paragraphs = listOf(
                    "受限於地理條件與醫師人力分布不均，台灣許多偏鄉與離島居民往往必須長途跋涉才能獲得專科診斷。對行動不便的長者而言，舟車勞頓不僅耗費時間與金錢，更可能延誤黃金治療時機。",
                    "隨著高速行動網路與穿戴式感測設備日趨成熟，遠距醫療正逐步從緊急應變選項轉型為常態化照護。偏鄉衛生所的護理師可透過高畫質視訊與連線聽診器，即時與都會區醫院專科醫師共同會診，並在電子處方箋與在地配送配合下完成領藥，大幅減少無謂的往返負擔。",
                    "然而，硬體設備到位並不等於服務自然成功。如何強化長輩對數位問診的信任感、明確界定遠距診療的健保給付標準與醫療責任，以及確保跨院病歷資料的資安防護，仍是推動下一階段醫療平權不可迴避的課題。"
                ),
                summaryVi = "Y tế từ xa giúp người vùng sâu khám chuyên khoa kịp thời, nhưng cần hoàn thiện bảo hiểm, trách nhiệm pháp lý và niềm tin.",
                questions = listOf(
                    ReadingPassageQuestion("rq_c1_4_1", "偏鄉居民過去就醫最大的困境是什麼？", "Khó khăn lớn nhất trước đây của người vùng sâu?", listOf("沒有任何衛生所存在", "專科醫師不足且就醫路途遙遠耗時", "當地人從不生病", "藥局開得太多難以選擇"), 1, "第一段提到「醫師人力分布不均」與「長途跋涉才能獲得專科診斷」。", "Đoạn 1 nêu bác sĩ phân bố không đều và đi lại xa xôi."),
                    ReadingPassageQuestion("rq_c1_4_2", "遠距醫療除了視訊會診，還搭配了什麼機制減輕病患負擔？", "Ngoài khám video còn kết hợp cơ chế nào?", listOf("免費機票接送", "電子處方箋與在地藥物配送", "取消健保制度", "請志工背病患下山"), 1, "第二段提及「電子處方箋與在地配送配合下完成領藥」。", "Đoạn 2 nói kết hợp đơn thuốc điện tử và giao thuốc tại chỗ."),
                    ReadingPassageQuestion("rq_c1_4_3", "作者認為下一步推動遠距醫療還需處理哪項挑戰？", "Thách thức tiếp theo cần giải quyết?", listOf("停止採購所有網路設備", "病患信任、健保給付責任界定與病歷資安", "將偏鄉醫院全部關閉", "規定只有年輕人可以使用"), 1, "第三段點出信任感、給付與醫療責任、病歷資安防護。", "Đoạn 3 nêu niềm tin người già, chuẩn chi trả BHYT và bảo mật hồ sơ.")
                )
            )
        )

    private val c2: List<ReadingPassageSet>
        get() = listOf(
            ReadingPassageSet(
                id = "read_c2_3", level = TocflLevel.C2,
                titleZh = "記憶政治與公共紀念碑的詮釋", titleVi = "Chính trị ký ức và cách diễn giải tượng đài công cộng",
                passageTypeZh = "學術論述", passageTypeVi = "Nghị luận học thuật",
                paragraphs = listOf(
                    "人們常誤以為歷史紀念碑是凝固於石材之中的客觀真理，實則每一座矗立於廣場中央的雕像，皆是特定時代權力關係與價值選擇的產物。紀念什麼、遺忘什麼，從來不僅是史學考據的結果，更牽涉集體認同的建構與再詮釋。",
                    "當代轉型正義討論愈發成熟後，許多社會正面臨棘手課題：對於承載爭議歷史記憶的舊有地標，究竟應毅然拆除，還是原地保留？主張拆除者認為，持續供奉象徵壓迫的符號無異於延續傷害；主張保留者則擔心，抹除歷史痕跡反會令後人喪失反思與警惕的具體參照。",
                    "愈來愈多學者傾向跳脫非此即彼的抉擇，提出「脈絡化再展示」的第三條道路——或將雕像移置歷史園區，並增設多重視角的解說碑文與當代藝術對話。如此既不回避過往傷痕，亦不盲目美化歷史，使公共空間從單向的權威宣告，轉化為持續思辨的民主教室。"
                ),
                summaryVi = "Bài học thuật phân tích tượng đài lịch sử phản ánh giá trị từng thời đại, đề xuất 'tái trưng bày theo bối cảnh' thay vì chỉ phá bỏ hoặc giữ nguyên.",
                questions = listOf(
                    ReadingPassageQuestion("rq_c2_3_1", "作者對「歷史紀念碑代表客觀真理」此一觀點的態度為何？", "Thái độ của tác giả về câu 'tượng đài là chân lý khách quan'?", listOf("完全認同並讚揚", "加以駁斥，認為它反映特定時代價值選擇", "覺得與史學毫不相干", "表示從未思考過此問題"), 1, "第一段以「人們常誤以為……實則……」明確反駁此假設。", "Đoạn 1 bác bỏ: tượng đài phản ánh chọn lựa giá trị từng thời đại."),
                    ReadingPassageQuestion("rq_c2_3_2", "主張保留爭議紀念碑者的核心顧慮是什麼？", "Nỗi lo chính của phe giữ lại tượng đài?", listOf("拆除施工費用過低", "抹除痕跡會使後人失去反思參照", "會導致觀光飯店立刻倒閉", "新廣場缺乏遮陽樹蔭"), 1, "第二段說「擔心抹除歷史痕跡反會令後人喪失反思與警惕的具體參照」。", "Đoạn 2 nói xóa dấu vết khiến thế hệ sau mất điểm tựa phản tỉnh."),
                    ReadingPassageQuestion("rq_c2_3_3", "文中「脈絡化再展示」的精神最貼近下列何者？", "Tinh thần 'tái trưng bày theo bối cảnh' là gì?", listOf("隱藏所有歷史說明文字", "將單向宣告轉化為多重視角的民主思辨空間", "每年不斷重建更大的雕像", "把爭議史料全部銷毀"), 1, "第三段結語指出使公共空間「轉化為持續思辨的民主教室」。", "Cuối đoạn 3 nhấn mạnh biến không gian công thành nơi đối thoại đa góc nhìn.")
                )
            ),
            ReadingPassageSet(
                id = "read_c2_4", level = TocflLevel.C2,
                titleZh = "注意力經濟時代的慢思考", titleVi = "Tư duy chậm giữa thời đại kinh tế sự chú ý",
                passageTypeZh = "深度散文", passageTypeVi = "Tản văn chuyên sâu",
                paragraphs = listOf(
                    "在免費數位服務普及的年代，用戶往往產生一種「不花一毛錢便享有資訊」的錯覺。然而正如經濟學界所言：當商品免費時，你自己便是被交易的產品。演算法日夜競逐的稀缺資源，既非金錢亦非算力，而是人類有限而脆弱的注意力。",
                    "為了最大化停留時間與廣告變現，平台介面愈發傾向刺激多巴胺分泌：無限捲動、紅點通知與煽情推播，皆精準利用了大腦偏好即時回饋的演化弱點。長此以往，深層閱讀與延遲滿足的能力不斷退化，使人們面對需要反覆咀嚼的難題時，動輒感到焦躁不耐。",
                    "重拾思考主體性，無須上演絕跡數位的苦行戲碼，卻需要有意識的邊界設計——關閉非必要推播、留出不受螢幕割裂的專注時段、重返紙本與長篇論述。唯有學會主動節流稀缺的注意力，人方能免於淪為演算法牽引的被動節點。"
                ),
                summaryVi = "Bài viết cảnh tỉnh bản chất kinh tế sự chú ý và đề xuất thiết lập ranh giới số có ý thức để giữ tư duy sâu.",
                questions = listOf(
                    ReadingPassageQuestion("rq_c2_4_1", "作者指出免費數位平台實際上爭奪的核心資源是什麼？", "Tài nguyên cốt lõi các nền tảng miễn phí tranh giành?", listOf("紙張與油墨", "人類有限的注意力", "電信基地台土地", "傳統電視頻寬"), 1, "第一段末尾明確指出「演算法日夜競逐的稀缺資源……是人類有限而脆弱的注意力」。", "Đoạn 1 chỉ rõ là sự chú ý hữu hạn của con người."),
                    ReadingPassageQuestion("rq_c2_4_2", "文中批評「無限捲動與煽情推播」長期會造成什麼影響？", "Tác hại lâu dài của cuộn vô tận và thông báo giật gân?", listOf("大幅提升延遲滿足能力", "削弱深層閱讀耐心並讓人易感焦躁", "讓所有人愛上紙本字典", "使廣告公司完全失業"), 1, "第二段指出「深層閱讀與延遲滿足的能力不斷退化……動輒感到焦躁不耐」。", "Đoạn 2 nói làm suy giảm khả năng đọc sâu và dễ sốt ruột."),
                    ReadingPassageQuestion("rq_c2_4_3", "作者是否主張現代人應完全放棄使用數位工具？", "Tác giả có khuyên bỏ hẳn công nghệ số?", listOf("是的，應立即丟棄所有手機", "否，而是提倡有意識地設立使用邊界", "只有老師需要放棄使用", "完全沒有提出任何建議"), 1, "第三段說「無須上演絕跡數位的苦行戲碼，卻需要有意識的邊界設計」。", "Đoạn 3 nói không cần cực đoan bỏ hẳn mà nên thiết lập ranh giới chủ động.")
                )
            )
        )
}
