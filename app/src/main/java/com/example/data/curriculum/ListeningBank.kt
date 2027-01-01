package com.example.data.curriculum

import com.example.data.model.ListeningQuestion
import com.example.data.model.TocflLevel

object ListeningBank {

    val allQuestions: List<ListeningQuestion> = a1 + a2 + b1 + b2 + c1 + c2

    fun forLevel(level: TocflLevel): List<ListeningQuestion> =
        allQuestions.filter { it.level == level }

    private val a1: List<ListeningQuestion>
        get() = listOf(
            ListeningQuestion(
                id = "lis_a1_1",
                level = TocflLevel.A1,
                categoryZh = "簡短對話",
                categoryVi = "Hội thoại ngắn",
                scenarioZh = "飲料店點餐 / Gọi đồ uống",
                isDialogue = true,
                scriptZh = "店員：您好，請問要點什麼？\n客人：我要一杯珍珠奶茶，去冰、微糖。\n店員：好的，大杯六十元，請問要買袋子嗎？\n客人：不用，謝謝，我有帶環保袋。",
                promptZh = "請問客人點了什麼飲料？",
                options = listOf("大杯珍珠奶茶，去冰微糖", "中杯紅茶，少冰無糖", "大杯烏龍茶，正常甜", "熱咖啡加牛奶"),
                correctIndex = 0,
                explanationZh = "客人說「我要一杯珍珠奶茶，去冰、微糖」，店員確認是「大杯六十元」。",
                explanationVi = "Khách nói gọi 1 ly trà sữa trân châu, không đá ít đường; nhân viên xác nhận ly lớn 60 Đài tệ."
            ),
            ListeningQuestion(
                id = "lis_a1_2",
                level = TocflLevel.A1,
                categoryZh = "時間與約會",
                categoryVi = "Thời gian & hẹn gặp",
                scenarioZh = "約見面時間 / Hẹn giờ gặp mặt",
                isDialogue = true,
                scriptZh = "男：小芳，我們明天幾點在台北車站見面？\n女：明天是禮拜六，我想九點半太早了，改十一點怎麼樣？\n男：好啊，十一點在南二門見，我們順便去吃午飯。",
                promptZh = "他們決定明天幾點見面？",
                options = listOf("早上九點", "早上九點半", "上午十一點", "下午兩點"),
                correctIndex = 2,
                explanationZh = "女生覺得九點半太早，提議「改十一點」，男生答應了。",
                explanationVi = "Bạn nữ thấy 9 giờ rưỡi sớm quá nên đề nghị đổi sang 11 giờ, bạn nam đồng ý."
            ),
            ListeningQuestion(
                id = "lis_a1_3",
                level = TocflLevel.A1,
                categoryZh = "單句理解",
                categoryVi = "Nghe hiểu câu đơn",
                scenarioZh = "介紹家人 / Giới thiệu gia đình",
                isDialogue = false,
                scriptZh = "我叫阿明，是越南人。我家有四個人：爸爸、媽媽、一個姊姊和我。我姊姊現在在高雄當老師。",
                promptZh = "阿明的姊姊住在哪裡，做什麼工作？",
                options = listOf("在台北當學生", "在高雄當老師", "在台中當醫生", "在越南當店員"),
                correctIndex = 1,
                explanationZh = "講者明確說「我姊姊現在在高雄當老師」。",
                explanationVi = "Người nói cho biết rõ chị gái hiện làm giáo viên ở Cao Hùng."
            ),
            ListeningQuestion(
                id = "lis_a1_4",
                level = TocflLevel.A1,
                categoryZh = "購物結帳",
                categoryVi = "Mua sắm thanh toán",
                scenarioZh = "便利商店 / Cửa hàng tiện lợi",
                isDialogue = true,
                scriptZh = "店員：您好，一個便當加一瓶水，一共一百零五元。\n客人：好的，我刷悠遊卡。請問需要發票嗎？\n店員：已經幫您存載具裡了，微波好了請稍等一下。",
                promptZh = "客人用什麼方式付款？",
                options = listOf("付現金", "刷悠遊卡", "用信用卡分期", "請朋友代付"),
                correctIndex = 1,
                explanationZh = "客人說「我刷悠遊卡」。",
                explanationVi = "Khách thanh toán bằng thẻ EasyCard (悠遊卡)."
            ),
            ListeningQuestion(
                id = "lis_a1_5",
                level = TocflLevel.A1,
                categoryZh = "交通問路",
                categoryVi = "Hỏi đường",
                scenarioZh = "問捷運站 / Hỏi trạm MRT",
                isDialogue = true,
                scriptZh = "男：不好意思，請問這附近有捷運站嗎？\n女：有喔，你往前走兩個路口，看到銀行以後右轉，就在對面。\n男：走路大概要幾分鐘？\n女：很近，大概五分鐘就到了。",
                promptZh = "從這裡走到捷運站大概要多久？",
                options = listOf("兩分鐘", "五分鐘", "十五分鐘", "半小時"),
                correctIndex = 1,
                explanationZh = "女生回答「大概五分鐘就到了」。",
                explanationVi = "Bạn nữ trả lời đi bộ khoảng 5 phút là tới."
            ),
            ListeningQuestion(
                id = "lis_a1_6",
                level = TocflLevel.A1,
                categoryZh = "天氣與行程",
                categoryVi = "Thời tiết & lịch trình",
                scenarioZh = "出門前提醒 / Nhắc nhở trước khi ra ngoài",
                isDialogue = true,
                scriptZh = "媽媽：小華，外面開始下雨了，今天天氣也有點冷。\n小華：真的嗎？那我拿一把雨傘，再穿一件外套。\n媽媽：好，騎腳踏車要小心一點，別騎太快。",
                promptZh = "今天外面的天氣怎麼樣？",
                options = listOf("晴天而且很熱", "刮大風沒有雨", "下雨而且有點冷", "天氣非常溫暖"),
                correctIndex = 2,
                explanationZh = "媽媽說「外面開始下雨了，今天天氣也有點冷」。",
                explanationVi = "Mẹ nhắc trời bắt đầu mưa và hơi lạnh."
            ),
            ListeningQuestion(
                id = "lis_a1_7",
                level = TocflLevel.A1,
                categoryZh = "電話留言",
                categoryVi = "Tin nhắn thoại",
                scenarioZh = "餐廳訂位 / Đặt bàn nhà hàng",
                isDialogue = false,
                scriptZh = "您好，這裡是好味牛肉麵店。陳先生您好，您訂的是今天晚上六點半、四位大人的座位。因為六點半以後客人比較多，麻煩您準時到場，謝謝您。",
                promptZh = "陳先生訂了幾點、幾個人的位置？",
                options = listOf("晚上六點、兩個人", "晚上六點半、四個人", "晚上七點、四個人", "中午十二點、三個人"),
                correctIndex = 1,
                explanationZh = "店家提醒「今天晚上六點半、四位大人的座位」。",
                explanationVi = "Nhà hàng xác nhận bàn 4 người lớn lúc 6 giờ 30 tối nay."
            )
        )

    private val a2: List<ListeningQuestion>
        get() = listOf(
            ListeningQuestion(
                id = "lis_a2_1",
                level = TocflLevel.A2,
                categoryZh = "公共廣播",
                categoryVi = "Thông báo công cộng",
                scenarioZh = "台北捷運廣播 / Loa tàu MRT Đài Bắc",
                isDialogue = false,
                scriptZh = "各位旅客您好，本列車開往淡水方向。下一站是台北車站，轉乘板南線及台灣高鐵、台鐵的旅客，請在本站下車。下車時請記得攜帶您的隨身行李，謝謝您的搭乘。",
                promptZh = "想要轉乘高鐵的旅客應該怎麼做？",
                options = listOf("在淡水站下車", "在下一站台北車站下車", "留在車上等廣播", "換到對面月台買票"),
                correctIndex = 1,
                explanationZh = "廣播說下一站是台北車站，轉乘板南線、高鐵與台鐵請在本站下車。",
                explanationVi = "Thông báo nói ga tiếp theo là Đài Bắc, khách chuyển sang tuyến Bannan/HSR/TRA xuống ga này."
            ),
            ListeningQuestion(
                id = "lis_a2_2",
                level = TocflLevel.A2,
                categoryZh = "就醫情境",
                categoryVi = "Tình huống khám bệnh",
                scenarioZh = "診所掛號 / Đăng ký phòng khám",
                isDialogue = true,
                scriptZh = "護理師：您好，第一次來本診所嗎？\n病人：不是，我上個月來過一次，最近這兩天一直咳嗽又流鼻水。\n護理師：好的，麻煩您把健保卡給我，掛號費兩百元。前面還有四個人，請先坐在旁邊等一下。",
                promptZh = "這位病人今天需要付多少錢？",
                options = listOf("一百元", "一百五十元", "兩百元", "免費"),
                correctIndex = 2,
                explanationZh = "護理師說明「掛號費兩百元」。",
                explanationVi = "Điều dưỡng thông báo phí đăng ký khám là 200 Đài tệ."
            ),
            ListeningQuestion(
                id = "lis_a2_3",
                level = TocflLevel.A2,
                categoryZh = "生活對話",
                categoryVi = "Hội thoại đời sống",
                scenarioZh = "租屋看房 / Xem phòng trọ",
                isDialogue = true,
                scriptZh = "房客：房東太太，這間套房一個月房租是多少呢？\n房東：月租九千五百元，包含水費和網路費，電費一度五元另外計算。\n房客：那請問樓下有可以停機車的地方嗎？\n房東：有，一樓騎樓可以停，不用另外付錢。",
                promptZh = "哪一項費用不包含在每月房租裡？",
                options = listOf("水費", "網路費", "電費", "一樓停機車費"),
                correctIndex = 2,
                explanationZh = "房東說包含水費和網路費，但「電費一度五元另外計算」。",
                explanationVi = "Tiền thuê bao gồm nước và internet, còn tiền điện tính riêng 5 tệ/số."
            ),
            ListeningQuestion(
                id = "lis_a2_4",
                level = TocflLevel.A2,
                categoryZh = "郵局辦事",
                categoryVi = "Giao dịch bưu điện",
                scenarioZh = "寄包裹 / Gửi bưu kiện",
                isDialogue = true,
                scriptZh = "客人：小姐，請問我想寄這個包裹去台南，明天會到嗎？\n行員：現在已經下午四點半了，今天的郵車已經收走了。如果您用限時包裹，後天早上會送到。\n客人：好，那就麻煩幫我寄限時的，謝謝。",
                promptZh = "包裹最快什麼時候會送到台南？",
                options = listOf("今天晚上", "明天早上", "後天早上", "下個星期"),
                correctIndex = 2,
                explanationZh = "因為已過下午四點半，郵車收走，改寄限時包裹「後天早上會送到」。",
                explanationVi = "Do đã quá 4h30 chiều nên gửi chuyển phát nhanh sẽ đến vào sáng ngày kia."
            ),
            ListeningQuestion(
                id = "lis_a2_5",
                level = TocflLevel.A2,
                categoryZh = "活動通知",
                categoryVi = "Thông báo sự kiện",
                scenarioZh = "學校社團通知 / Thông báo câu lạc bộ",
                isDialogue = false,
                scriptZh = "各位同學大家好，原訂這個星期五晚上七點在活動中心舉辦的越南文化之夜，因為颱風可能影響交通，學校決定延期到下星期五同一個時間、同一個地點舉行，請大家通知還沒收到消息的朋友。",
                promptZh = "越南文化之夜為什麼延期？",
                options = listOf("活動中心正在整修", "參加的人數太少", "颱風可能影響交通", "表演的同學感冒了"),
                correctIndex = 2,
                explanationZh = "廣播說明延期的原因是「颱風可能影響交通」。",
                explanationVi = "Sự kiện bị dời sang thứ Sáu tuần sau do bão có thể ảnh hưởng giao thông."
            ),
            ListeningQuestion(
                id = "lis_a2_6",
                level = TocflLevel.A2,
                categoryZh = "退換貨",
                categoryVi = "Đổi trả hàng",
                scenarioZh = "服飾店對話 / Cửa hàng quần áo",
                isDialogue = true,
                scriptZh = "客人：不好意思，我昨天在這裡買了一件白色的襯衫，回家試穿發現太小了。\n店員：請問您有帶發票和吊牌還沒剪嗎？\n客人：發票在這邊，吊牌也還在，我想換大一號的。\n店員：沒問題，我去倉庫幫您拿大一號的藍色或白色，您要原本的顏色嗎？",
                promptZh = "客人為什麼來店裡？",
                options = listOf("想退貨拿現金", "想換大一號的襯衫", "襯衫有破洞想修理", "忘了拿發票"),
                correctIndex = 1,
                explanationZh = "客人說回家試穿覺得太小，「我想換大一號的」。",
                explanationVi = "Khách mua áo sơ mi trắng nhưng thử ở nhà thấy chật nên muốn đổi size lớn hơn."
            ),
            ListeningQuestion(
                id = "lis_a2_7",
                level = TocflLevel.A2,
                categoryZh = "旅遊計畫",
                categoryVi = "Kế hoạch du lịch",
                scenarioZh = "討論周末行程 / Bàn lịch trình cuối tuần",
                isDialogue = true,
                scriptZh = "女：週末我們去花蓮玩兩天好不好？聽說太魯閣風景很美。\n男：火車票不好買耶，現在已經禮拜三了，改去宜蘭泡溫泉怎麼樣？坐客運一個小時就到了。\n女：宜蘭也不錯，那我們明天先上網查一下溫泉飯店的評價。",
                promptZh = "他們最後決定去哪裡玩？",
                options = listOf("花蓮", "宜蘭", "台南", "墾丁"),
                correctIndex = 1,
                explanationZh = "因為花蓮火車票不好買，女生最後同意改去「宜蘭」泡溫泉。",
                explanationVi = "Vì vé tàu đi Hoa Liên khó mua nên hai người đổi sang đi suối nước nóng ở Nghi Lan."
            )
        )

    private val b1: List<ListeningQuestion>
        get() = listOf(
            ListeningQuestion(
                id = "lis_b1_1",
                level = TocflLevel.B1,
                categoryZh = "職場溝通",
                categoryVi = "Giao tiếp công sở",
                scenarioZh = "同事協調會議 / Đồng nghiệp đổi lịch họp",
                isDialogue = true,
                scriptZh = "男：雅婷，下午兩點的產品提案會議，經理臨時要去見客戶，可能會晚半小時回來。\n女：這樣啊，那我們是等他回來再開，還是改到明天早上十點？\n男：明天早上我們跟設計部還有另一個會議。經理說如果大家有空，今天就延到兩點半，先由我把數據報告簡報一次。\n女：好，那我馬上發信通知會議室的使用時間順延。",
                promptZh = "下午的產品提案會議最後怎麼安排？",
                options = listOf("取消不再召開", "延後到兩點半，先報告數據", "改到明天早上十點", "完全由設計部接手"),
                correctIndex = 1,
                explanationZh = "經理建議今天延到兩點半，並先由男同事報告數據，女同事發信通知延後。",
                explanationVi = "Cuộc họp lùi sang 2h30 chiều nay và bạn nam sẽ trình bày số liệu trước."
            ),
            ListeningQuestion(
                id = "lis_b1_2",
                level = TocflLevel.B1,
                categoryZh = "公共服務",
                categoryVi = "Dịch vụ công cộng",
                scenarioZh = "停水通知廣播 / Thông báo tạm ngưng cấp nước",
                isDialogue = false,
                scriptZh = "各位社區住戶請注意，因本大樓頂樓水塔進行年度清洗與設備檢修，明天上午九點至下午四點將暫停供水。提醒住戶提前儲水備用，並在停水期間關閉加壓馬達電源，以免設備空轉損壞。若工程提早完成，將立即恢復供水，造成不便敬請見諒。",
                promptZh = "社區提醒住戶在停水期間要注意什麼？",
                options = listOf("把大門打開通風", "關閉加壓馬達電源", "到管理室領取免費水桶", "明天一整天不可搭電梯"),
                correctIndex = 1,
                explanationZh = "廣播提醒「關閉加壓馬達電源，以免設備空轉損壞」。",
                explanationVi = "Ban quản lý nhắc cư dân tắt nguồn máy bơm tăng áp để tránh máy chạy không nước bị hỏng."
            ),
            ListeningQuestion(
                id = "lis_b1_3",
                level = TocflLevel.B1,
                categoryZh = "租屋權益",
                categoryVi = "Quyền lợi thuê nhà",
                scenarioZh = "退租交屋 / Trả phòng trọ",
                isDialogue = true,
                scriptZh = "房客：張先生，我下個月底就要畢業回越南了，想跟您確認退租和押金的事。\n房東：謝謝你提前一個月說。到時候我們一起檢查冷氣、熱水器和牆壁，沒有人為損壞的話，扣除最後一個月的電費，剩下的兩個月押金我會當場轉帳給你。\n房客：太好了，冷氣濾網我上禮拜才剛洗過，那請問鑰匙要交給管理員嗎？\n房東：不用，當天我會親自過去跟你點交。",
                promptZh = "房東會在什麼情況下退還押金？",
                options = listOf("必須先找到新房客", "檢查無損壞並扣除最後電費後", "房客回越南一個月後", "由管理員決定扣款比例"),
                correctIndex = 1,
                explanationZh = "房東說明只要沒有人為損壞，扣除最後電費後就當場轉帳退還押金。",
                explanationVi = "Chủ nhà sẽ chuyển khoản hoàn tiền cọc ngay sau khi kiểm tra không hư hại và trừ tiền điện tháng cuối."
            ),
            ListeningQuestion(
                id = "lis_b1_4",
                level = TocflLevel.B1,
                categoryZh = "校園與獎學金",
                categoryVi = "Học đường & học bổng",
                scenarioZh = "外籍生事務處電話 / Điện thoại phòng sinh viên quốc tế",
                isDialogue = false,
                scriptZh = "喂，請問是阮同學嗎？這裡是國際事務處。關於您申請的下學期優秀外籍生獎學金，我們已經收到成績單和教授推薦信，不過還缺少一份中文學習計畫書。請您在本週五下午五點之前補寄到我們的電子信箱，逾期就會視同放棄資格喔。",
                promptZh = "阮同學還需要補交哪份文件？",
                options = listOf("成績單", "教授推薦信", "中文學習計畫書", "居留證影本"),
                correctIndex = 2,
                explanationZh = "對方說已收到成績單與推薦信，但「還缺少一份中文學習計畫書」。",
                explanationVi = "Sinh viên đã nộp bảng điểm và thư giới thiệu, còn thiếu kế hoạch học tập bằng tiếng Trung."
            ),
            ListeningQuestion(
                id = "lis_b1_5",
                level = TocflLevel.B1,
                categoryZh = "消費與環保",
                categoryVi = "Tiêu dùng & môi trường",
                scenarioZh = "環保杯優惠對話 / Thảo luận ưu đãi ly cá nhân",
                isDialogue = true,
                scriptZh = "女：你怎麼每天上班都自己帶保溫杯買咖啡？不會覺得很重嗎？\n男：一開始確實覺得有點麻煩，可是現在台灣規定自備飲料杯至少折價五元，一個月下來也能省一百多塊，而且喝起來比較保溫，也能減少塑膠垃圾。\n女：聽你這麼一說蠻划算的耶，我下週也來買一個輕一點的杯子放在包包裡。",
                promptZh = "男生自己帶飲料杯的主要優點是什麼？",
                options = listOf("可以免費加珍珠", "能省錢、保溫又減少垃圾", "咖啡店會優先幫忙外送", "可以換成大杯容量"),
                correctIndex = 1,
                explanationZh = "男生提到自備環保杯可折價五元省錢、保溫效果好，還能減少塑膠垃圾。",
                explanationVi = "Mang ly cá nhân giúp giảm giá 5 tệ mỗi ly, giữ nhiệt tốt và giảm rác thải nhựa."
            ),
            ListeningQuestion(
                id = "lis_b1_6",
                level = TocflLevel.B1,
                categoryZh = "客服留言",
                categoryVi = "Chăm sóc khách hàng",
                scenarioZh = "高鐵遺失物中心 / Trung tâm đồ thất lạc HSR",
                isDialogue = false,
                scriptZh = "林小姐您好，這裡是台灣高鐵左營站遺失物中心。我們在昨天八一五車次第六節車廂找到一個深藍色的後背包，裡面有一本護照和一本筆記本，名字與您登記的資料相符。請您於一週內攜帶身分證件前來領取；若不方便親自前來，也可以申請付費宅配寄回。",
                promptZh = "如果林小姐沒辦法親自去領背包，可以怎麼做？",
                options = listOf("請警察免費送到家", "申請付費宅配寄回", "讓高鐵直接銷毀", "等明年再過去領"),
                correctIndex = 1,
                explanationZh = "語音留言說若不方便親領，「也可以申請付費宅配寄回」。",
                explanationVi = "Nếu không tiện đến nhận trực tiếp, có thể đăng ký chuyển phát nhanh trả phí về nhà."
            ),
            ListeningQuestion(
                id = "lis_b1_7",
                level = TocflLevel.B1,
                categoryZh = "生活新聞",
                categoryVi = "Tin tức đời sống",
                scenarioZh = "氣象主播預報 / Dự báo thời tiết",
                isDialogue = false,
                scriptZh = "受到東北季風增強的影響，明天北部和東北部地區降雨機率提高到百分之八十，早晚低溫大約十六度，感覺偏濕涼；至於中南部則維持多雲到晴的天氣，白天高溫可達二十六度，不過日夜溫差大，建議外出民眾採取洋蔥式穿搭。",
                promptZh = "明天哪個地區的日夜溫差比較大？",
                options = listOf("北部", "東北部", "中南部", "山區"),
                correctIndex = 2,
                explanationZh = "主播提到「中南部則維持多雲到晴的天氣……日夜溫差大」。",
                explanationVi = "Miền Trung và Nam có nắng ráo nhưng chênh lệch nhiệt độ ngày và đêm lớn."
            )
        )

    private val b2: List<ListeningQuestion>
        get() = listOf(
            ListeningQuestion(
                id = "lis_b2_1",
                level = TocflLevel.B2,
                categoryZh = "職場專題",
                categoryVi = "Chủ đề công sở",
                scenarioZh = "討論遠距工作 / Thảo luận làm việc từ xa",
                isDialogue = true,
                scriptZh = "女：自從公司實施每週兩天居家辦公之後，我發現自己處理報表時專注度提高了不少，也省下將近兩小時的通勤時間。\n男：確實如此，但我也注意到跨部門溝通變得沒那麼即時。以前轉個頭就能確認的小問題，現在往往要等對方回訊息或另外開視訊。\n女：這也是管理層最近在檢討的重點，或許把需要腦力激盪的會議都集中到進辦公室的日子，效率會更高。",
                promptZh = "女生提出什麼辦法來解決遠距工作的缺點？",
                options = listOf("取消居家辦公制度", "要求員工加班回訊息", "把需要討論的會議集中在進公司的日子", "改用書面信件代替視訊"),
                correctIndex = 2,
                explanationZh = "女生建議把「需要腦力激盪的會議都集中到進辦公室的日子」。",
                explanationVi = "Cô ấy đề nghị gom các cuộc họp cần trao đổi sáng tạo vào những ngày đến văn phòng."
            ),
            ListeningQuestion(
                id = "lis_b2_2",
                level = TocflLevel.B2,
                categoryZh = "科技趨勢",
                categoryVi = "Xu hướng công nghệ",
                scenarioZh = "廣播電台訪問 / Phỏng vấn đài phát thanh",
                isDialogue = false,
                scriptZh = "近年許多台灣零售業者開始導入自助結帳系統，主要原因除了消費習慣改變之外，少子化帶來的基層人力短缺更是關鍵。不過專家提醒，自動化雖然能分攤尖峰時段的人流，對長輩或複雜的退換貨情境卻仍需要現場人員提供協助，因此「人機協作」才是較穩健的轉型方向。",
                promptZh = "專家對零售業全面自動化的看法是什麼？",
                options = listOf("應立即裁撤所有店員", "自助結帳完全沒有好處", "長輩與複雜狀況仍需要人力協助", "消費者不願意使用電子支付"),
                correctIndex = 2,
                explanationZh = "專家指出「對長輩或複雜的退換貨情境仍需要現場人員提供協助」，應走向人機協作。",
                explanationVi = "Chuyên gia nhận định người lớn tuổi và tình huống đổi trả phức tạp vẫn cần nhân viên hỗ trợ trực tiếp."
            ),
            ListeningQuestion(
                id = "lis_b2_3",
                level = TocflLevel.B2,
                categoryZh = "文化節慶",
                categoryVi = "Văn hóa lễ hội",
                scenarioZh = "導覽介紹 / Thuyết minh du lịch",
                isDialogue = false,
                scriptZh = "每逢端午節，除了吃粽子、立蛋之外，各地河岸也會舉辦龍舟競賽。其實台灣南北部的粽子做法頗具特色：北部粽通常先將糯米與配料炒熟再包起來蒸，口感粒粒分明；南部粽則是將生糯米包入竹葉後整顆水煮，吃起來較為軟黏，也常搭配花生粉與醬油膏一起享用。",
                promptZh = "北部粽和南部粽最大的差別是什麼？",
                options = listOf("北部粽只能吃甜的", "北部粽先炒再蒸，南部粽包生米水煮", "南部粽不使用竹葉包裹", "北部粽一定要配花生粉"),
                correctIndex = 1,
                explanationZh = "導覽清楚比較北部粽先炒再蒸（粒粒分明），南部粽生米水煮（軟黏）。",
                explanationVi = "Bánh chưng miền Bắc xào chín rồi hấp; bánh miền Nam gói gạo sống rồi luộc trong nước."
            ),
            ListeningQuestion(
                id = "lis_b2_4",
                level = TocflLevel.B2,
                categoryZh = "商業簡報",
                categoryVi = "Thuyết trình thương mại",
                scenarioZh = "行銷策略討論 / Thảo luận tiếp thị",
                isDialogue = true,
                scriptZh = "男：這次新品上市，我們把預算集中在短影音廣告，點擊率雖然很高，可是實際轉換成購買的比率卻不如預期。\n女：我分析了後台數據，發現大多數觀看者在十秒內就滑掉了，而且影片只強調幽默效果，並沒有清楚說明產品怎麼解決痛點。\n男：那下一波文案應該調整策略，除了縮短開場鋪陳，還要加入真實使用者的見證與試用優惠。",
                promptZh = "這支短影音廣告成效不如預期的主要原因是什麼？",
                options = listOf("投放平台完全沒有年輕人", "太強調幽默，沒說清楚產品優勢", "預算太少沒人點擊", "產品價格突然翻倍"),
                correctIndex = 1,
                explanationZh = "數據顯示觀看者很快滑掉，且影片「只強調幽默效果，沒清楚說明產品怎麼解決痛點」。",
                explanationVi = "Video chỉ tập trung yếu tố hài hước mà chưa nêu rõ sản phẩm giải quyết vấn đề gì."
            ),
            ListeningQuestion(
                id = "lis_b2_5",
                level = TocflLevel.B2,
                categoryZh = "健康議題",
                categoryVi = "Chủ đề sức khỏe",
                scenarioZh = "醫師衛教講座 / Bài nói chuyện bác sĩ",
                isDialogue = false,
                scriptZh = "很多上班族習慣靠週末補眠來彌補平日熬夜的疲勞，但睡眠醫學研究指出，過度打亂作息反而會造成所謂的「社交時差」，讓人禮拜一更難集中精神。比較理想的方法是每天固定時間起床，若真的睡眠不足，午休時小睡十五到二十分鐘，效果比週末睡到中午更好。",
                promptZh = "根據醫師的說法，哪種方式最有助於改善疲勞？",
                options = listOf("週末睡到下午三點", "每天固定起床，午休短暫小睡", "靠喝三杯黑咖啡撐住", "平日完全不睡午覺"),
                correctIndex = 1,
                explanationZh = "醫師建議「每天固定時間起床」，並利用「午休小睡十五到二十分鐘」補充精力。",
                explanationVi = "Bác sĩ khuyên thức dậy đúng giờ mỗi ngày và ngủ trưa ngắn 15–20 phút."
            ),
            ListeningQuestion(
                id = "lis_b2_6",
                level = TocflLevel.B2,
                categoryZh = "消費申訴",
                categoryVi = "Khiếu nại khách hàng",
                scenarioZh = "客服應對 / Xử lý khiếu nại",
                isDialogue = true,
                scriptZh = "客人：我上禮拜訂的沙發今天送到了，可是外箱破損，拆開來發現扶手邊緣也有一道明顯的刮痕。\n客服：真的非常抱歉讓您有不好的體驗。麻煩您先拍照傳到我們的官方帳號，我們確認後會在三天內免費安排換新，舊的破損商品也會由物流直接收回。另外再提供您一張五百元的折價券作為補償。",
                promptZh = "客服要求客人先做哪件事？",
                options = listOf("自己把沙發搬去倉庫", "拍照傳到官方帳號", "先付運費重新下單", "打電話給銀行止付"),
                correctIndex = 1,
                explanationZh = "客服請客人「先拍照傳到我們的官方帳號」以利確認與後續免費換新。",
                explanationVi = "Nhân viên CSKH nhờ khách chụp ảnh gửi qua tài khoản chính thức để xác nhận đổi mới miễn phí."
            ),
            ListeningQuestion(
                id = "lis_b2_7",
                level = TocflLevel.B2,
                categoryZh = "環境永續",
                categoryVi = "Môi trường bền vững",
                scenarioZh = "能源轉型報告 / Báo cáo chuyển đổi năng lượng",
                isDialogue = false,
                scriptZh = "台灣四面環海，擁有相當優異的離岸風電潛力，但再生能源發電量容易受季節與天氣波動影響。因此政府與產業界正同步投資儲能設備與智慧電網，希望在發電過剩時先儲存電力，並在用電尖峰時即時調度，藉此兼顧減碳目標與供電穩定。",
                promptZh = "投資儲能設備與智慧電網的主要目的是什麼？",
                options = listOf("完全淘汰家用冷氣", "平衡再生能源波動並穩定供電", "降低外銷出口的關稅", "讓離岸風電不再依賴海風"),
                correctIndex = 1,
                explanationZh = "報告指出儲能與智慧電網可在發電過剩時存電、尖峰時調度，以穩定供電。",
                explanationVi = "Thiết bị lưu trữ và lưới điện thông minh giúp cân bằng dao động năng lượng tái tạo và ổn định điện."
            )
        )

    private val c1: List<ListeningQuestion>
        get() = listOf(
            ListeningQuestion(
                id = "lis_c1_1",
                level = TocflLevel.C1,
                categoryZh = "時事評論",
                categoryVi = "Bình luận thời sự",
                scenarioZh = "人口老化與長照 / Già hóa dân số & chăm sóc dài hạn",
                isDialogue = false,
                scriptZh = "隨著台灣邁入超高齡社會，外界往往將焦點放在健保財務壓力與勞動力萎縮，卻忽略了另一個正悄悄成形的趨勢——「橘色經濟」。許多健康且具專業經驗的熟齡族群，退休後並非完全退出市場，反而渴望投入彈性工作與終身學習。若企業能善加調整職務設計，或許能把人口結構的危機轉化為銀髮創新的契機。",
                promptZh = "講者對超高齡社會的核心觀點是什麼？",
                options = listOf("應全面削減退休福利", "除了挑戰之外，也蘊含熟齡市場與彈性就業的機會", "健保制度已經沒有改善空間", "熟齡族群不願意學習新科技"),
                correctIndex = 1,
                explanationZh = "講者強調若能善用熟齡人才並調整職務設計，可「把人口結構的危機轉化為銀髮創新的契機」。",
                explanationVi = "Diễn giả nhấn mạnh ngoài áp lực, xã hội siêu già hóa còn mở ra cơ hội 'kinh tế cam' và việc làm linh hoạt."
            ),
            ListeningQuestion(
                id = "lis_c1_2",
                level = TocflLevel.C1,
                categoryZh = "媒體識讀",
                categoryVi = "Đọc hiểu truyền thông",
                scenarioZh = "Podcast 訪談 / Phỏng vấn Podcast",
                isDialogue = true,
                scriptZh = "主持：社群平台的演算法是不是加劇了社會對立？\n來賓：平心而論，演算法本身沒有立場，它只是忠實地放大最能引發情緒與互動的內容。問題在於，當使用者長期身處同溫層，久而久之便會誤以為自己的觀點代表多數。培養查證習慣與主動接觸不同聲音，才是打破資訊繭房的根本之道。",
                promptZh = "來賓認為演算法造成對立的關鍵機制是什麼？",
                options = listOf("工程師刻意刪除和平的文章", "平台會優先放大引發情緒與互動的內容", "政府禁止不同意見留言", "年輕人不喜歡使用網路"),
                correctIndex = 1,
                explanationZh = "來賓指出演算法「忠實地放大最能引發情緒與互動的內容」，使用戶陷入同溫層。",
                explanationVi = "Thuật toán khuếch đại nội dung dễ gây cảm xúc và tương tác, khiến người dùng rơi vào buồng vang thông tin."
            ),
            ListeningQuestion(
                id = "lis_c1_3",
                level = TocflLevel.C1,
                categoryZh = "商業談判",
                categoryVi = "Đàm phán thương mại",
                scenarioZh = "雙邊供應鏈會議 / Họp chuỗi cung ứng",
                isDialogue = true,
                scriptZh = "甲：就交期而言，貴方提出的四週確實比我們原本預估的緊湊，不過考量原物料近期上漲，若不調整單價，我們很難吸收全部成本。\n乙：我們理解市場波動，如果貴方能保證前三季的準時交貨率維持在九成八以上，我方可以考慮分攤一半的原物料漲幅，並延長合約期限到兩年。\n甲：聽起來相當有誠意，我會把這項折衷方案帶回總部評估，週五前給您正式回覆。",
                promptZh = "乙方提出什麼交換條件來分攤原物料漲幅？",
                options = listOf("要求立即降價三成", "甲方需維持高準時交貨率並延長合約", "甲方必須派人駐點免費維修", "取消所有違約罰款"),
                correctIndex = 1,
                explanationZh = "乙方要求「前三季準時交貨率維持九成八以上」，才考慮分攤漲幅並簽兩年合約。",
                explanationVi = "Bên B đồng ý chia sẻ một nửa chi phí tăng thêm nếu bên A đảm bảo giao đúng hạn trên 98%."
            ),
            ListeningQuestion(
                id = "lis_c1_4",
                level = TocflLevel.C1,
                categoryZh = "教育思辨",
                categoryVi = "Tư duy giáo dục",
                scenarioZh = "學術論壇引言 / Mở đầu diễn đàn học thuật",
                isDialogue = false,
                scriptZh = "生成式人工智慧迅速普及後，不少教師憂心學生會濫用工具代寫報告，進而削弱獨立思考能力。然而回顧歷史，無論是計算機或搜尋引擎問世之初，都曾引發類似恐慌。與其一味禁止，教育界更應重新界定評量標準，將重點從「記憶標準答案」轉向「提出好問題、驗證資訊與整合跨領域觀點」。",
                promptZh = "講者舉出計算機與搜尋引擎的例子，主要是為了說明什麼？",
                options = listOf("新科技最後都會被淘汰", "應全面禁用人工智慧", "面對科技變革，教育更該調整評量而非一味禁止", "學生已經不需要學習寫作"),
                correctIndex = 2,
                explanationZh = "講者借歷史經驗說明與其禁止，不如重新界定評量標準與培養高階思辨能力。",
                explanationVi = "Ví dụ nhằm nhấn mạnh thay vì cấm đoán, giáo dục nên đổi mới tiêu chí đánh giá."
            ),
            ListeningQuestion(
                id = "lis_c1_5",
                level = TocflLevel.C1,
                categoryZh = "都市發展",
                categoryVi = "Phát triển đô thị",
                scenarioZh = "老屋保存專訪 / Phỏng vấn bảo tồn nhà cổ",
                isDialogue = false,
                scriptZh = "老建築保存最棘手的難題，往往不是修復技術不足，而是產權複雜與後續維護資金匱乏。許多案例顯示，若只是把老屋整修成靜態展覽館，熱潮退去後很容易門可羅雀。唯有引入在地創生團隊，結合社區日常機能與永續商業模式，老建築才能真正融入現代城市脈絡。",
                promptZh = "講者認為老建築活化成功的關鍵是什麼？",
                options = listOf("拆除重建成現代大樓", "改成只開放假日參觀的展覽館", "結合在地團隊、社區機能與永續經營模式", "全面仰賴政府每年補貼"),
                correctIndex = 2,
                explanationZh = "講者主張「引入在地創生團隊，結合社區日常機能與永續商業模式」。",
                explanationVi = "Chìa khóa là kết nối đội ngũ địa phương, công năng cộng đồng và mô hình kinh doanh bền vững."
            ),
            ListeningQuestion(
                id = "lis_c1_6",
                level = TocflLevel.C1,
                categoryZh = "法律與勞動",
                categoryVi = "Pháp luật & lao động",
                scenarioZh = "勞資講座問答 / Hỏi đáp pháp luật lao động",
                isDialogue = true,
                scriptZh = "聽眾：請問律師，公司如果臨時要求我們在家使用手機處理緊急客訴，這算不算加班？\n律師：原則上只要員工在下班時間處於「隨時待命並接受指揮監督」的狀態，且實質履行工作義務，就應認定為延長工時。建議員工保留對話紀錄與處理時間截圖，以便後續協商補休或加班費。",
                promptZh = "律師建議員工保留對話紀錄的主要目的是什麼？",
                options = listOf("方便在社群媒體抱怨公司", "作為後續協商加班費或補休的依據", "向客戶要求額外小費", "用來申請離職證明"),
                correctIndex = 1,
                explanationZh = "律師提醒保留紀錄是「以便後續協商補休或加班費」。",
                explanationVi = "Luật sư khuyên lưu bằng chứng để tiện thương lượng nghỉ bù hoặc tiền làm thêm giờ."
            ),
            ListeningQuestion(
                id = "lis_c1_7",
                level = TocflLevel.C1,
                categoryZh = "經濟分析",
                categoryVi = "Phân tích kinh tế",
                scenarioZh = "財經晨報 / Điểm tin tài chính sáng",
                isDialogue = false,
                scriptZh = "儘管央行連續兩季維持利率不變，部分出口導向產業仍面臨匯率波動與終端需求放緩的雙重壓力。分析師指出，短期內庫存調整已接近尾聲，但企業若想在全球供應鏈重組中站穩腳步，必須同步深化高附加價值研發並分散單一市場風險。",
                promptZh = "分析師認為出口企業中長期應採取何種策略？",
                options = listOf("停止研發以節省成本", "只押注單一大型市場", "深化高附加價值研發並分散市場風險", "等待匯率永遠固定不變"),
                correctIndex = 2,
                explanationZh = "財經分析強調企業應「深化高附加價值研發並分散單一市場風險」。",
                explanationVi = "Chuyên gia khuyên đầu tư nghiên cứu giá trị gia tăng cao và đa dạng hóa thị trường."
            )
        )

    private val c2: List<ListeningQuestion>
        get() = listOf(
            ListeningQuestion(
                id = "lis_c2_1",
                level = TocflLevel.C2,
                categoryZh = "文化哲思",
                categoryVi = "Triết lý văn hóa",
                scenarioZh = "文學講座 / Diễn thuyết văn học",
                isDialogue = false,
                scriptZh = "翻譯從來不是字面意義的機械搬運，而是一場跨越語境與歷史記憶的協商。優秀的譯者往往游走於「歸化」與「異化」之間：若過度遷就目標語讀者的閱讀習慣，固然流暢卻易抹平原作的異質肌理；反之，若一味保留原文結構，則難免顯得生硬晦澀。如何在信實與靈動之間取得微妙平衡，正是譯者功力之所在。",
                promptZh = "講者認為過度「歸化」翻譯會帶來什麼問題？",
                options = listOf("讀起來完全看不懂", "可能抹平原作獨特的文化與語言肌理", "會讓譯本篇幅暴增三倍", "違反國際著作權法"),
                correctIndex = 1,
                explanationZh = "講者指出過度歸化「固然流暢卻易抹平原作的異質肌理」。",
                explanationVi = "Diễn giả cho rằng thuần hóa quá mức tuy trôi chảy nhưng dễ làm mất đi chất liệu dị biệt của nguyên tác."
            ),
            ListeningQuestion(
                id = "lis_c2_2",
                level = TocflLevel.C2,
                categoryZh = "政策辯論",
                categoryVi = "Tranh luận chính sách",
                scenarioZh = "公共治理座談 / Tọa đàm quản trị công",
                isDialogue = true,
                scriptZh = "學者甲：這項補貼政策雖能立竿見影地紓緩中小企業燃眉之急，但若缺乏退場機制與轉型誘因，恐將滋生依賴心態，反而延緩產業汰弱留強的進程。\n學者乙：我同意不該長期撒幣，然而在外部衝擊尚未平息前驟然抽銀根，無異於釜底抽薪。較務實的作法是分階段縮減補貼額度，並將補助與數位轉型指標掛鉤。",
                promptZh = "學者乙認為最務實的政策調整方式為何？",
                options = listOf("永久維持最高額度補貼", "立即停止所有補助", "分階段縮減補助並結合轉型指標", "完全改由民間銀行自行吸收"),
                correctIndex = 2,
                explanationZh = "學者乙主張「分階段縮減補貼額度，並將補助與數位轉型指標掛鉤」。",
                explanationVi = "Học giả B đề xuất cắt giảm theo lộ trình và gắn trợ cấp với chỉ số chuyển đổi số."
            ),
            ListeningQuestion(
                id = "lis_c2_3",
                level = TocflLevel.C2,
                categoryZh = "科學人文",
                categoryVi = "Khoa học & nhân văn",
                scenarioZh = "科普廣播專欄 / Chuyên mục khoa học",
                isDialogue = false,
                scriptZh = "科學研究講究可驗證與可重複，但許多人在解讀統計數據時，卻容易陷入「將相關性等同於因果性」的謬誤。好比夏季冰淇淋銷量上升時，溺水事故亦隨之增加，兩者雖呈現高度正相關，卻非冰淇淋惹禍，背後真正的干擾變項其實是高溫天氣。具備批判性思維，方能避免見風就是雨。",
                promptZh = "講者舉「冰淇淋銷量與溺水事故」的例子是為了闡釋什麼？",
                options = listOf("吃冰淇淋容易引起抽筋", "高相關性未必代表因果關係", "統計學完全無法反映現實", "政府應禁止夏季販售冰品"),
                correctIndex = 1,
                explanationZh = "此例用來說明「將相關性等同於因果性」的統計謬誤，真正的干擾變項是氣溫。",
                explanationVi = "Ví dụ nhằm phân biệt rõ giữa tương quan thống kê và quan hệ nhân quả."
            ),
            ListeningQuestion(
                id = "lis_c2_4",
                level = TocflLevel.C2,
                categoryZh = "歷史建築",
                categoryVi = "Kiến trúc lịch sử",
                scenarioZh = "藝術評論節目 / Chương trình phê bình nghệ thuật",
                isDialogue = false,
                scriptZh = "一座城市的文化厚度，往往體現在它如何對待過去的層累。台灣早年推動都市更新時，常將「現代化」狹隘地理解為推倒重來，導致許多見證常民生活紋理的街屋蕩然無存。所幸近年修復理念漸趨成熟，從單純「保存皮相」轉向「延續精神」，讓歷史空間得以與當代美學對話，而非淪為懷舊布景。",
                promptZh = "作者對台灣近年建築保存理念的轉變抱持何種態度？",
                options = listOf("嗤之以鼻", "謹慎肯定", "極度悲觀", "毫不在意"),
                correctIndex = 1,
                explanationZh = "作者使用「所幸近年修復理念漸趨成熟」，顯示對現階段轉向延續精神持肯定態度。",
                explanationVi = "Tác giả dùng từ 'may mắn thay' và đánh giá tích cực sự chuyển biến sang bảo tồn tinh thần không gian."
            ),
            ListeningQuestion(
                id = "lis_c2_5",
                level = TocflLevel.C2,
                categoryZh = "企業倫理",
                categoryVi = "Đạo đức doanh nghiệp",
                scenarioZh = "高階主管專訪 / Phỏng vấn lãnh đạo",
                isDialogue = true,
                scriptZh = "記者：您認為企業推動永續發展，會不會只是增加短期成本、削弱競爭力？\n執行長：若僅將其視為公關包裝，那確實流於粉飾太平，既浪費資源又難逃市場檢驗。但若能從源頭重新審視製程與能源效率，看似沉沒成本的投入，長期下來反而能築起技術護城河，降低法規合規風險，這才是真正的未雨綢繆。",
                promptZh = "執行長所謂「粉飾太平」是指哪種做法？",
                options = listOf("徹底改造製程降低能耗", "僅將永續發展當成公關包裝", "提前佈局低碳技術", "主動揭露供應鏈風險"),
                correctIndex = 1,
                explanationZh = "執行長說「若僅將其視為公關包裝，那確實流於粉飾太平」。",
                explanationVi = "CEO cảnh báo nếu chỉ coi phát triển bền vững là lớp vỏ PR thì chẳng khác nào tô hồng hình ảnh."
            ),
            ListeningQuestion(
                id = "lis_c2_6",
                level = TocflLevel.C2,
                categoryZh = "社會觀察",
                categoryVi = "Quan sát xã hội",
                scenarioZh = "專欄評論 / Bình luận chuyên mục",
                isDialogue = false,
                scriptZh = "當代人常將「忙碌」視作勤奮與價值的勳章，甚至對片刻的留白感到坐立難安。然而心理學家提醒，創造力的萌芽往往並非來自高壓衝刺，而是源於大腦適度放鬆時的「漫遊模式」。適時卸下無休止的訊息焦慮，為心靈留出一隅喘息之所，才能免於在盲目追逐中迷失方向。",
                promptZh = "根據這段評論，「適度留白」對個人有什麼意義？",
                options = listOf("代表缺乏上進心", "有助於激發創造力並避免迷失方向", "會讓人完全忘記工作責任", "只適合退休人士嘗試"),
                correctIndex = 1,
                explanationZh = "評論指出留白與大腦漫遊模式有助創造力萌芽，並免於在盲目追逐中迷失。",
                explanationVi = "Khoảng lặng giúp não bộ sáng tạo hơn và tránh đánh mất phương hướng vì chạy theo sự bận rộn."
            ),
            ListeningQuestion(
                id = "lis_c2_7",
                level = TocflLevel.C2,
                categoryZh = "法律與科技",
                categoryVi = "Pháp luật & công nghệ",
                scenarioZh = "跨國論壇演說 / Phát biểu diễn đàn quốc tế",
                isDialogue = false,
                scriptZh = "資料治理正面臨一項兩難：若過度強調隱私封鎖，可能阻礙公共衛生與基礎科學的跨界協作；然若毫無節制地開放存取，個人權益與數位安全又將門戶洞開。因此，立法者須避免非黑即白的僵化思維，轉而建立分級授權與可問責的透明機制，方能在創新動能與權利保障之間求得動態平衡。",
                promptZh = "講者主張資料治理應採取何種原則？",
                options = listOf("全面封鎖所有跨界研究", "完全取消隱私保護規範", "建立分級授權與可問責的透明機制", "只由單一科技巨頭制定規則"),
                correctIndex = 2,
                explanationZh = "講者強調須建立「分級授權與可問責的透明機制」，以兼顧創新與隱私保障。",
                explanationVi = "Diễn giả đề xuất cơ chế phân cấp cấp phép và minh bạch có trách nhiệm giải trình."
            )
        )
}
