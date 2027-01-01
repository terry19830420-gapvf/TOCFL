package com.example.data.curriculum

import com.example.data.model.ListeningQuestion
import com.example.data.model.TocflLevel

object ListeningBankExtra {

    val allQuestions: List<ListeningQuestion> = a1 + a2 + b1 + b2 + c1 + c2

    private val a1: List<ListeningQuestion>
        get() = listOf(
            ListeningQuestion(
                id = "lis_a1_8", level = TocflLevel.A1, categoryZh = "點餐對話", categoryVi = "Gọi món",
                scenarioZh = "早餐店 / Quán ăn sáng", isDialogue = true,
                scriptZh = "店員：早安，請問要吃什麼？\n客人：我要一份蛋餅和一杯熱豆漿。\n店員：內用還是外帶？\n客人：外帶，謝謝。",
                promptZh = "客人打算在哪裡吃早餐？",
                options = listOf("在店裡吃", "外帶走", "請外送到家", "還沒決定"),
                correctIndex = 1,
                explanationZh = "客人回答「外帶，謝謝」。",
                explanationVi = "Khách chọn mang về (外帶)."
            ),
            ListeningQuestion(
                id = "lis_a1_9", level = TocflLevel.A1, categoryZh = "數字與價格", categoryVi = "Số & giá cả",
                scenarioZh = "買水果 / Mua trái cây", isDialogue = true,
                scriptZh = "男：老闆，請問這袋蘋果多少錢？\n女：一袋一百二十元，買兩袋兩百元。\n男：好，那我買兩袋。",
                promptZh = "男生一共要付多少錢？",
                options = listOf("一百元", "一百二十元", "兩百元", "兩百四十元"),
                correctIndex = 2,
                explanationZh = "買兩袋兩百元，男生決定買兩袋。",
                explanationVi = "Mua 2 túi giá 200 Đài tệ, anh ấy mua 2 túi."
            ),
            ListeningQuestion(
                id = "lis_a1_10", level = TocflLevel.A1, categoryZh = "學校生活", categoryVi = "Đời sống trường học",
                scenarioZh = "問老師位置 / Hỏi phòng thầy cô", isDialogue = true,
                scriptZh = "男：請問陳老師現在在辦公室嗎？\n女：他剛才去三樓教室上課了，大概下午四點才會回來。\n男：好的，那我四點半再來。",
                promptZh = "陳老師現在在哪裡？",
                options = listOf("在家休息", "在辦公室", "在三樓教室上課", "去台北車站"),
                correctIndex = 2,
                explanationZh = "女生說老師「剛才去三樓教室上課了」。",
                explanationVi = "Thầy Trần vừa lên lớp ở tầng 3 giảng bài."
            ),
            ListeningQuestion(
                id = "lis_a1_11", level = TocflLevel.A1, categoryZh = "日期星期", categoryVi = "Ngày tháng",
                scenarioZh = "預約剪頭髮 / Đặt lịch cắt tóc", isDialogue = true,
                scriptZh = "女：你好，我想約這個星期五晚上七點剪頭髮。\n男：不好意思，星期五晚上滿了，星期六下午兩點可以嗎？\n女：星期六下午兩點可以，謝謝！",
                promptZh = "女生最後預約什麼時候去剪頭髮？",
                options = listOf("星期五晚上七點", "星期六早上兩點", "星期六下午兩點", "星期日下午兩點"),
                correctIndex = 2,
                explanationZh = "星期五已滿，雙方改約「星期六下午兩點」。",
                explanationVi = "Thứ Sáu đã kín lịch nên đổi sang 2 giờ chiều thứ Bảy."
            ),
            ListeningQuestion(
                id = "lis_a1_12", level = TocflLevel.A1, categoryZh = "日常交通", categoryVi = "Đi lại hằng ngày",
                scenarioZh = "搭公車 / Đi xe buýt", isDialogue = false,
                scriptZh = "我每天早上七點半出門，先走路五分鐘到公車站，然後坐十五分鐘的公車到公司。如果下雨，我就改搭捷運。",
                promptZh = "天氣好的時候，講者怎麼去公司？",
                options = listOf("開車", "走路加坐公車", "只騎腳踏車", "搭高鐵"),
                correctIndex = 1,
                explanationZh = "平常走路五分鐘到站再坐十五分鐘公車，下雨才改搭捷運。",
                explanationVi = "Trời đẹp thì đi bộ 5 phút rồi đi xe buýt 15 phút."
            ),
            ListeningQuestion(
                id = "lis_a1_13", level = TocflLevel.A1, categoryZh = "家人活動", categoryVi = "Sinh hoạt gia đình",
                scenarioZh = "打電話回家 / Gọi về nhà", isDialogue = true,
                scriptZh = "男：媽，爸爸在家嗎？\n女：他去超市買菜了，弟弟在客廳寫功課。你晚上會回家吃飯嗎？\n男：會，我六點半到家。",
                promptZh = "爸爸現在正在做什麼？",
                options = listOf("在客廳寫功課", "去超市買菜", "在公司加班", "在房間睡覺"),
                correctIndex = 1,
                explanationZh = "媽媽說「他去超市買菜了」。",
                explanationVi = "Mẹ bảo bố đã ra siêu thị mua đồ ăn."
            )
        )

    private val a2: List<ListeningQuestion>
        get() = listOf(
            ListeningQuestion(
                id = "lis_a2_8", level = TocflLevel.A2, categoryZh = "商店廣播", categoryVi = "Loa siêu thị",
                scenarioZh = "超級市場 / Siêu thị", isDialogue = false,
                scriptZh = "各位顧客您好，晚間八點半起，生鮮熟食區的所有便當與壽司一律七折優惠，數量有限，售完為止。歡迎需要的顧客前往選購。",
                promptZh = "八點半以後買便當有什麼優惠？",
                options = listOf("免費贈送", "打五折", "打七折", "買一送一"),
                correctIndex = 2,
                explanationZh = "廣播說「一律七折優惠」。",
                explanationVi = "Giảm 30% (tức còn 70% giá gốc - 七折)."
            ),
            ListeningQuestion(
                id = "lis_a2_9", level = TocflLevel.A2, categoryZh = "問路指引", categoryVi = "Chỉ đường",
                scenarioZh = "去夜市 / Đường ra chợ đêm", isDialogue = true,
                scriptZh = "男：請問從這裡怎麼去饒河夜市？\n女：你可以坐捷運松山新店線到松山站，從五號出口出來就會看到夜市的牌樓了。",
                promptZh = "應該從松山站幾號出口出去？",
                options = listOf("一號出口", "二號出口", "三號出口", "五號出口"),
                correctIndex = 3,
                explanationZh = "女生說「從五號出口出來就會看到夜市的牌樓」。",
                explanationVi = "Đi ra ở lối ra số 5 ga Songshan."
            ),
            ListeningQuestion(
                id = "lis_a2_10", level = TocflLevel.A2, categoryZh = "銀行辦事", categoryVi = "Giao dịch ngân hàng",
                scenarioZh = "開戶準備 / Mở tài khoản", isDialogue = true,
                scriptZh = "男：我想開一個台灣的銀行帳戶，要帶什麼？\n女：請帶護照、居留證和印章，還有最少一千元現金開戶。我們的營業時間到下午三點半。",
                promptZh = "開戶不需要帶下面哪一樣東西？",
                options = listOf("護照", "居留證", "印章", "大學畢業證書"),
                correctIndex = 3,
                explanationZh = "行員要求護照、居留證、印章及一千元現金，沒提到畢業證書。",
                explanationVi = "Nhân viên không yêu cầu bằng tốt nghiệp đại học."
            ),
            ListeningQuestion(
                id = "lis_a2_11", level = TocflLevel.A2, categoryZh = "天氣穿搭", categoryVi = "Thời tiết",
                scenarioZh = "出差提醒 / Nhắc công tác", isDialogue = true,
                scriptZh = "女：你明天要去台中出差嗎？\n男：對，聽說台中白天有二十七度，比台北暖和多了，不過晚上風有點涼。\n女：那你帶短袖，再多放一件薄外套在行李箱裡吧。",
                promptZh = "明天台中的天氣怎麼樣？",
                options = listOf("整天都很冷", "白天暖和，晚上偏涼", "整天都在下大雨", "比台北冷很多"),
                correctIndex = 1,
                explanationZh = "男生提到白天27度暖和，晚上風涼。",
                explanationVi = "Đài Trung ban ngày ấm 27 độ nhưng tối gió hơi lạnh."
            ),
            ListeningQuestion(
                id = "lis_a2_12", level = TocflLevel.A2, categoryZh = "社區修繕", categoryVi = "Bảo trì tòa nhà",
                scenarioZh = "電梯保養 / Bảo trì thang máy", isDialogue = false,
                scriptZh = "各位住戶請注意，本大樓東側電梯預計於本週四上午十點到十二點進行定期保養，屆時請暫時改搭西側電梯或走樓梯，造成不便敬請見諒。",
                promptZh = "星期四上午十一點，住戶可以怎麼下樓？",
                options = listOf("搭東側電梯", "改搭西側電梯或走樓梯", "完全不能離開家", "打電話叫計程車上樓"),
                correctIndex = 1,
                explanationZh = "十點到十二點東側保養，請改搭西側電梯或走樓梯。",
                explanationVi = "Trong lúc thang máy phía Đông bảo trì, dùng thang phía Tây hoặc cầu thang bộ."
            ),
            ListeningQuestion(
                id = "lis_a2_13", level = TocflLevel.A2, categoryZh = "網購客服", categoryVi = "Mua hàng trực tuyến",
                scenarioZh = "查配送進度 / Kiểm tra giao hàng", isDialogue = true,
                scriptZh = "男：您好，我前天訂的書怎麼還沒送到？\n女：幫您查一下，包裹已經在今天早上抵達您選擇的便利商店了，請在七天內帶著證件去取貨付款。",
                promptZh = "男生應該怎麼拿他訂的書？",
                options = listOf("去郵局領免費包裹", "去超商帶證件取貨付款", "回家等快遞按門鈴", "再等一個月"),
                correctIndex = 1,
                explanationZh = "客服說包裹已抵達便利商店，「請在七天內帶著證件去取貨付款」。",
                explanationVi = "Gói hàng đã tới cửa hàng tiện lợi, mang giấy tờ ra nhận và thanh toán trong 7 ngày."
            )
        )

    private val b1: List<ListeningQuestion>
        get() = listOf(
            ListeningQuestion(
                id = "lis_b1_8", level = TocflLevel.B1, categoryZh = "工作面試", categoryVi = "Phỏng vấn việc làm",
                scenarioZh = "人資電話通知 / Điện thoại phòng nhân sự", isDialogue = false,
                scriptZh = "阮先生您好，這裡是誠信科技人資部。我們看過您的履歷，對您的越中雙語能力印象深刻，想邀請您下週二下午兩點進行線上面試，約四十分鐘。確認時間後請回信告知。",
                promptZh = "公司想透過什麼方式面試阮先生？",
                options = listOf("直接到公司總部", "線上面試", "電話口試", "寫一篇中文論文"),
                correctIndex = 1,
                explanationZh = "人資明確邀請「下週二下午兩點進行線上面試」。",
                explanationVi = "Công ty mời phỏng vấn trực tuyến lúc 2h chiều thứ Ba tuần sau."
            ),
            ListeningQuestion(
                id = "lis_b1_9", level = TocflLevel.B1, categoryZh = "旅遊訂房", categoryVi = "Đặt phòng khách sạn",
                scenarioZh = "更改入住日期 / Đổi ngày nhận phòng", isDialogue = true,
                scriptZh = "男：不好意思，我本來訂了這個週末兩晚的雙人房，可是臨時要加班，可以往後延一個禮拜嗎？\n女：只要在入住三天前提出都可以免費更改一次。下週五還有空房，價格一樣是每晚兩千八百元，我馬上幫您修改。",
                promptZh = "男生更改入住日期需要另外付手續費嗎？",
                options = listOf("要付五百元", "要付一半房價", "可以免費更改一次", "不能更改只能取消"),
                correctIndex = 2,
                explanationZh = "櫃檯說「入住三天前提出都可以免費更改一次」。",
                explanationVi = "Báo trước 3 ngày được đổi lịch miễn phí một lần."
            ),
            ListeningQuestion(
                id = "lis_b1_10", level = TocflLevel.B1, categoryZh = "健康管理", categoryVi = "Chăm sóc sức khỏe",
                scenarioZh = "藥師衛教 / Dược sĩ tư vấn", isDialogue = true,
                scriptZh = "女：藥師，請問這包感冒藥一天要吃幾次？\n男：早中晚三餐飯後各吃一包，每次配溫開水。另外裡面有讓人想睡覺的成分，吃藥後請盡量不要騎機車或開車喔。",
                promptZh = "藥師特別提醒吃這種藥之後不要做什麼？",
                options = listOf("不要喝溫開水", "不要吃午餐", "不要騎車或開車", "不要在家睡覺"),
                correctIndex = 2,
                explanationZh = "藥物會引起嗜睡，藥師提醒「吃藥後請盡量不要騎機車或開車」。",
                explanationVi = "Thuốc gây buồn ngủ nên tránh lái xe máy hoặc ô tô sau khi uống."
            ),
            ListeningQuestion(
                id = "lis_b1_11", level = TocflLevel.B1, categoryZh = "校園通知", categoryVi = "Thông báo đại học",
                scenarioZh = "圖書館調整時間 / Đổi giờ thư viện", isDialogue = false,
                scriptZh = "各位同學注意，配合期中考週需求，本館自下週一起將延長三樓自習室開放時間至凌晨兩點，並提供免費熱茶。提醒同學離開前務必帶走個人物品，禁止佔位。",
                promptZh = "圖書館在期中考週有什麼新措施？",
                options = listOf("整館關閉一週", "三樓自習室延長開放至凌晨兩點", "取消借書功能", "全面改為收費入場"),
                correctIndex = 1,
                explanationZh = "通知說「延長三樓自習室開放時間至凌晨兩點」。",
                explanationVi = "Phòng tự học tầng 3 mở cửa kéo dài đến 2 giờ sáng."
            ),
            ListeningQuestion(
                id = "lis_b1_12", level = TocflLevel.B1, categoryZh = "職場請假", categoryVi = "Xin nghỉ phép",
                scenarioZh = "同事交接工作 / Bàn giao công việc", isDialogue = true,
                scriptZh = "女：我明天要回南部參加哥哥的婚禮，已經跟主管請好特休了。客戶的報價單我先寄給你，如果有問題再跟我說。\n男：沒問題，婚禮祝你們一家開心，報價單我下午會再幫你確認一次。",
                promptZh = "女生明天為什麼請假？",
                options = listOf("感冒去看醫生", "回南部參加哥哥的婚禮", "出國旅遊", "去考駕照"),
                correctIndex = 1,
                explanationZh = "女生說明要「回南部參加哥哥的婚禮」。",
                explanationVi = "Cô ấy xin nghỉ về miền Nam dự đám cưới anh trai."
            ),
            ListeningQuestion(
                id = "lis_b1_13", level = TocflLevel.B1, categoryZh = "公共運輸", categoryVi = "Giao thông công cộng",
                scenarioZh = "台鐵延誤廣播 / Thông báo tàu trễ", isDialogue = false,
                scriptZh = "各位旅客抱歉，因前方區間號誌異常，北上一二四次自強號預計晚點二十分鐘。若您因此不及轉乘高鐵，可憑票根至服務台申請全額退費或改搭其他班次。",
                promptZh = "趕不上轉乘高鐵的旅客可以怎麼處理？",
                options = listOf("只能自己重新買票", "憑票根至服務台全額退費或改班次", "留在月台等明天", "打電話報警"),
                correctIndex = 1,
                explanationZh = "廣播說明可憑票根至服務台申請全額退費或改搭其他班次。",
                explanationVi = "Có thể mang cuống vé đến quầy dịch vụ hoàn tiền 100% hoặc đổi chuyến."
            )
        )

    private val b2: List<ListeningQuestion>
        get() = listOf(
            ListeningQuestion(
                id = "lis_b2_8", level = TocflLevel.B2, categoryZh = "消費趨勢", categoryVi = "Xu hướng tiêu dùng",
                scenarioZh = "訂閱制經濟討論 / Thảo luận mô hình đăng ký", isDialogue = true,
                scriptZh = "男：你算過自己每個月在串流影音、雲端空間和外送會員上花多少錢嗎？\n女：以前沒注意，上個月記帳嚇一跳，光是訂閱費就快兩千塊！而且有好幾個平台我已經三個月沒打開了。\n男：所以我現在每季都會定期檢查一次扣款清單，把用不到的服務馬上退訂。",
                promptZh = "男生用什麼方法控制訂閱費支出？",
                options = listOf("全部改用免費盜版網站", "每季檢查扣款清單並取消不用的服務", "直接把信用卡剪掉", "請朋友幫忙分攤全部費用"),
                correctIndex = 1,
                explanationZh = "男生說「每季都會定期檢查一次扣款清單，把用不到的服務馬上退訂」。",
                explanationVi = "Anh ấy kiểm tra danh sách trừ tiền mỗi quý và hủy dịch vụ không dùng."
            ),
            ListeningQuestion(
                id = "lis_b2_9", level = TocflLevel.B2, categoryZh = "職場管理", categoryVi = "Quản trị công sở",
                scenarioZh = "跨文化團隊協作 / Làm việc nhóm đa văn hóa", isDialogue = false,
                scriptZh = "不少台灣企業在越南設廠後發現，管理上最大的挑戰往往不是語言翻譯，而是對「委婉表達」與「直接回饋」的文化理解差異。建立清楚的書面標準流程，加上定期的雙向溝通會議，能大幅降低雙方因期待落差而產生的誤會。",
                promptZh = "講者認為在跨文化管理中最容易引起誤會的原因是什麼？",
                options = listOf("兩國時差太長", "溝通風格與文化理解的差異", "當地沒有網路設備", "員工不願意領加班費"),
                correctIndex = 1,
                explanationZh = "講者指出關鍵在於「對委婉表達與直接回饋的文化理解差異」。",
                explanationVi = "Sự khác biệt về phong cách giao tiếp gián tiếp và phản hồi trực tiếp dễ gây hiểu lầm."
            ),
            ListeningQuestion(
                id = "lis_b2_10", level = TocflLevel.B2, categoryZh = "房市評論", categoryVi = "Bình luận nhà ở",
                scenarioZh = "社會住宅政策 / Chính sách nhà ở xã hội", isDialogue = false,
                scriptZh = "面對都會區房價居高不下，政府近年加速興建社會住宅，希望以低於市價的租金減輕年輕族群與弱勢家庭的負擔。然而學者指出，社宅除了數量要跟上需求，更應重視與捷運路網及托育設施的整合，才能真正提升居住品質。",
                promptZh = "學者認為社會住宅除了增加數量，還應該重視什麼？",
                options = listOf("蓋在沒有交通的偏遠山區", "整合交通路網與托育等生活機能", "規定只有退休人員能申請", "完全取消租金限制"),
                correctIndex = 1,
                explanationZh = "學者強調「更應重視與捷運路網及托育設施的整合」。",
                explanationVi = "Học giả nhấn mạnh cần kết nối với mạng lưới MRT và cơ sở giữ trẻ."
            ),
            ListeningQuestion(
                id = "lis_b2_11", level = TocflLevel.B2, categoryZh = "食品標示", categoryVi = "Nhãn thực phẩm",
                scenarioZh = "營養師節目 / Chương trình dinh dưỡng", isDialogue = true,
                scriptZh = "主持：很多人看到包裝上寫「無糖」就以為熱量一定很低，這是真的嗎？\n來賓：不一定喔！所謂無糖只代表沒有另外添加蔗糖，但如果成分裡有大量澱粉或油脂，總熱量還是可能非常高，選購時一定要翻到背面看營養標示。",
                promptZh = "營養師建議選購標榜「無糖」的食品時應該怎麼做？",
                options = listOf("放心一次買十包", "翻看背面的完整營養標示", "完全不要吃任何穀物", "只看包裝顏色是否健康"),
                correctIndex = 1,
                explanationZh = "營養師提醒無糖仍可能含高澱粉或油脂，「選購時一定要翻到背面看營養標示」。",
                explanationVi = "Không đường vẫn có thể nhiều tinh bột hoặc dầu mỡ, cần xem bảng dinh dưỡng phía sau."
            ),
            ListeningQuestion(
                id = "lis_b2_12", level = TocflLevel.B2, categoryZh = "旅遊永續", categoryVi = "Du lịch bền vững",
                scenarioZh = "環保旅宿政策 / Chính sách khách sạn xanh", isDialogue = false,
                scriptZh = "為了減少一次性塑膠垃圾，台灣多數旅宿業者已不再主動提供牙刷、梳子與刮鬍刀等小包裝備品。旅遊局呼籲旅客養成自備盥洗用品的習慣，若臨時忘記攜帶，部分飯店仍會在櫃檯提供付費或可重複使用的替代選擇。",
                promptZh = "如果旅客忘了帶牙刷入住飯店，可以怎麼辦？",
                options = listOf("只能放棄刷牙", "向櫃檯詢問付費或環保替代品", "要求飯店退還全額房費", "必須立刻離開台灣"),
                correctIndex = 1,
                explanationZh = "廣播說明「部分飯店仍會在櫃檯提供付費或可重複使用的替代選擇」。",
                explanationVi = "Một số khách sạn vẫn cung cấp tại quầy lễ tân dưới dạng trả phí hoặc đồ tái sử dụng."
            ),
            ListeningQuestion(
                id = "lis_b2_13", level = TocflLevel.B2, categoryZh = "教育選擇", categoryVi = "Lựa chọn học tập",
                scenarioZh = "討論留學準備 / Bàn chuyện du học", isDialogue = true,
                scriptZh = "女：你現在已經在準備碩士申請了，怎麼還每天花兩小時練聽力？\n男：我覺得考過門檻只是第一步，如果聽不懂教授上課的討論或分組報告，入學後壓力會非常大。先打好底子，未來才不會手忙腳亂。",
                promptZh = "男生每天加強聽力練習的真正原因是什麼？",
                options = listOf("純粹為了消磨無聊時間", "希望入學後能順利跟上課堂討論", "打算放棄申請碩士", "因為朋友要求他比賽"),
                correctIndex = 1,
                explanationZh = "男生怕入學後「聽不懂教授上課的討論或分組報告」，因此提前打基礎。",
                explanationVi = "Anh ấy muốn sau khi nhập học có thể theo kịp bài giảng và thảo luận nhóm."
            )
        )

    private val c1: List<ListeningQuestion>
        get() = listOf(
            ListeningQuestion(
                id = "lis_c1_8", level = TocflLevel.C1, categoryZh = "科技倫理", categoryVi = "Đạo đức công nghệ",
                scenarioZh = "醫療 AI 講座 / Hội thảo AI y tế", isDialogue = false,
                scriptZh = "人工智慧輔助診斷在影像判讀上已展現驚人準確率，但法律責任歸屬卻仍是懸而未決的灰區。當演算法出現誤判時，究竟應由研發廠商、醫院還是主治醫師承擔責任？在法規尚未完備之前，醫界普遍主張 AI 僅能扮演輔助角色，最終決策仍須由人類醫師把關。",
                promptZh = "目前醫界對人工智慧診斷的主流立場是什麼？",
                options = listOf("應完全取代人類醫師看診", "僅作為輔助工具，最終須由醫師把關", "全面禁止醫院使用任何電腦", "所有誤判皆由病患自行承擔"),
                correctIndex = 1,
                explanationZh = "醫界主張在法規完備前「AI 僅能扮演輔助角色，最終決策仍須由人類醫師把關」。",
                explanationVi = "Giới y khoa cho rằng AI chỉ đóng vai trò hỗ trợ, quyết định cuối cùng vẫn thuộc về bác sĩ."
            ),
            ListeningQuestion(
                id = "lis_c1_9", level = TocflLevel.C1, categoryZh = "文化經濟", categoryVi = "Kinh tế văn hóa",
                scenarioZh = "獨立書店專訪 / Phỏng vấn nhà sách độc lập", isDialogue = true,
                scriptZh = "主持：在網購折扣戰的夾擊下，獨立書店究竟靠什麼活下來？\n來賓：如果只拚價格，我們絕不可能贏過電商巨頭。獨立書店的價值在於選書品味與人情連結——透過舉辦讀書會、講座與在地議題對話，讓書店從單純的賣場轉變為社區的文化客廳。",
                promptZh = "來賓認為獨立書店最核心的生存策略是什麼？",
                options = listOf("把書價降得比電商更低", "經營選書品味與社區文化交流", "完全停止販賣任何書籍", "只靠政府每個月發薪水"),
                correctIndex = 1,
                explanationZh = "來賓強調不拚價格，而是靠「選書品味與人情連結」轉型為社區文化客廳。",
                explanationVi = "Giá trị cốt lõi là gu chọn sách và kết nối cộng đồng qua các buổi tọa đàm."
            ),
            ListeningQuestion(
                id = "lis_c1_10", level = TocflLevel.C1, categoryZh = "國際貿易", categoryVi = "Thương mại quốc tế",
                scenarioZh = "區域經濟分析 / Phân tích kinh tế khu vực", isDialogue = false,
                scriptZh = "近年東南亞市場憑藉人口紅利與中產階級崛起，成為台商佈局全球的重要板塊。然而，單純將低階製程外移已難複製過往成功模式，企業更需深化在地夥伴合作、理解法規與文化脈絡，方能從代工思維成功轉向品牌深耕。",
                promptZh = "講者認為台商進軍東南亞應該避免哪種過時思維？",
                options = listOf("與在地夥伴合作", "理解當地法規與文化", "單純把低階製程外移", "經營自有品牌"),
                correctIndex = 2,
                explanationZh = "講者指出「單純將低階製程外移已難複製過往成功模式」。",
                explanationVi = "Không thể chỉ chuyển đơn thuần khâu sản xuất giá trị thấp mà cần hướng tới xây dựng thương hiệu."
            ),
            ListeningQuestion(
                id = "lis_c1_11", level = TocflLevel.C1, categoryZh = "環境政策", categoryVi = "Chính sách môi trường",
                scenarioZh = "碳費制度座談 / Tọa đàm phí carbon", isDialogue = true,
                scriptZh = "甲：企業擔心徵收碳費會大幅墊高營運成本，削弱國際競爭力。\n乙：但從另一角度看，歐盟碳邊境調整機制已經上路，若國內不先建立透明的定價與減碳誘因，出口商品屆時仍得在海外繳交更高的費用。與其被動挨打，不如趁早轉型搶占綠能先機。",
                promptZh = "乙方支持推動國內碳費制度的主要理由是什麼？",
                options = listOf("為了讓所有工廠立刻倒閉", "因應國際碳關稅趨勢，提早轉型較具優勢", "因為國內電價太便宜", "讓進口商品完全買不到"),
                correctIndex = 1,
                explanationZh = "乙方指出歐盟碳邊境機制已上路，國內不早做減碳仍須在海外繳費。",
                explanationVi = "Do cơ chế điều chỉnh biên giới carbon của EU đã vận hành nên chuyển đổi sớm sẽ chủ động hơn."
            ),
            ListeningQuestion(
                id = "lis_c1_12", level = TocflLevel.C1, categoryZh = "心理社會", categoryVi = "Tâm lý xã hội",
                scenarioZh = "職場倦怠專題 / Chuyên đề kiệt sức công sở", isDialogue = false,
                scriptZh = "現代職場常見的「安靜離職」，並非真的遞出辭呈，而是員工不再投入額外心力、僅完成合約上的最低要求。管理顧問指出，這現象往往折射出組織內部長期缺乏合理升遷管道與價值認同。單靠加薪未必能根治，建立心理安全感與尊重界線才是留才關鍵。",
                promptZh = "根據這段評論，「安靜離職」反映出什麼問題？",
                options = listOf("員工突然忘記公司地址", "組織長期缺乏認同感與合理發展空間", "上班時間太短讓人太無聊", "所有公司都已經破產"),
                correctIndex = 1,
                explanationZh = "評論指出安靜離職「折射出組織內部長期缺乏合理升遷管道與價值認同」。",
                explanationVi = "Nghỉ việc trong im lặng phản ánh sự thiếu vắng lộ trình thăng tiến và sự ghi nhận giá trị."
            ),
            ListeningQuestion(
                id = "lis_c1_13", level = TocflLevel.C1, categoryZh = "新聞媒體", categoryVi = "Truyền thông báo chí",
                scenarioZh = "事實查核演講 / Diễn thuyết kiểm chứng tin", isDialogue = false,
                scriptZh = "假訊息之所以能迅速擴散，往往不在於邏輯有多嚴密，而是精準操弄了大眾的恐懼與憤怒情緒。一旦閱聽人急著按下轉傳鍵，情緒便壓過了理性查證。面對似是而非的標題，停頓十秒鐘、追問原始出處，往往是阻斷謠言最有效的一道防線。",
                promptZh = "講者認為假訊息容易快速傳播的關鍵因素是什麼？",
                options = listOf("內容都是長篇學術論文", "刻意操弄大眾的恐懼與憤怒情緒", "只有紙本報紙會刊登", "讀者非常習慣查證原始出處"),
                correctIndex = 1,
                explanationZh = "講者說關鍵是「精準操弄了大眾的恐懼與憤怒情緒」。",
                explanationVi = "Tin giả lan nhanh vì đánh trúng nỗi sợ hãi và sự phẫn nộ của đám đông."
            )
        )

    private val c2: List<ListeningQuestion>
        get() = listOf(
            ListeningQuestion(
                id = "lis_c2_8", level = TocflLevel.C2, categoryZh = "人文思想", categoryVi = "Tư tưởng nhân văn",
                scenarioZh = "哲學播客 / Podcast triết học", isDialogue = false,
                scriptZh = "我們常將「效率」奉為現代社會至高無上的準則，彷彿任何無法被量化計算的經驗皆無足輕重。然誠如不少思想家所警示，過度工具理性化的結果，會令原本作為手段的效率反客為主，壓縮了人對美感、友情與自我反思的感知空間，最終令人陷入一種富足卻空虛的悖論。",
                promptZh = "講者警告過度追求「效率」可能導致何種後果？",
                options = listOf("人類完全不用再工作", "手段反客為主，壓縮人文與反思空間", "經濟體系必然在一夜之間崩潰", "科技研發將徹底停止"),
                correctIndex = 1,
                explanationZh = "講者指出過度工具理性化會使「效率反客為主，壓縮了人對美感、友情與自我反思的感知空間」。",
                explanationVi = "Chạy theo hiệu quả quá mức khiến công cụ lấn át mục tiêu và bóp nghẹt đời sống tinh thần."
            ),
            ListeningQuestion(
                id = "lis_c2_9", level = TocflLevel.C2, categoryZh = "學術方法", categoryVi = "Phương pháp học thuật",
                scenarioZh = "研究倫理研討 / Hội thảo đạo đức nghiên cứu", isDialogue = true,
                scriptZh = "學者甲：為了提高問卷回收率，我們是否可以篩掉立場過於極端的異常值，讓圖表看起來更平穩？\n學者乙：萬萬不可。除非能明確證明該份數據源自填答錯誤或儀器故障，否則恣意剔除離群值無異於削足適履，不僅折損研究公信力，更可能掩蓋真正值得深究的結構現象。",
                promptZh = "學者乙用「削足適履」批評什麼行為？",
                options = listOf("花太多時間校對問卷格式", "隨意剔除不符合預期的極端數據", "公開發表研究原始資料", "重複確認實驗儀器故障"),
                correctIndex = 1,
                explanationZh = "學者乙嚴詞反對「恣意剔除離群值」來迎合平穩圖表。",
                explanationVi = "Học giả B phê phán việc tùy tiện loại bỏ dữ liệu ngoại lai để làm đẹp biểu đồ."
            ),
            ListeningQuestion(
                id = "lis_c2_10", level = TocflLevel.C2, categoryZh = "藝術評論", categoryVi = "Phê bình nghệ thuật",
                scenarioZh = "策展人訪談 / Phỏng vấn giám tuyển", isDialogue = false,
                scriptZh = "一檔優秀的當代藝術展，絕非將名家作品羅列於白牆之上便大功告成。策展的真諦在於「編織問題意識」：透過空間動線、光影層次與跨媒材並置，激發觀者重新審視習以為常的日常秩序。當觀眾帶走的不再是標準答案，而是一連串揮之不去的提問，展覽才算真正完成了使命。",
                promptZh = "根據這位策展人的看法，衡量展覽成功的關鍵標準是什麼？",
                options = listOf("作品售價是否突破歷史新高", "是否能引發觀者持續思考與提問", "是否只展出百年以前的古畫", "入場人數是否打破世界紀錄"),
                correctIndex = 1,
                explanationZh = "策展人認為「當觀眾帶走的……是一連串揮之不去的提問，展覽才算真正完成了使命」。",
                explanationVi = "Thành công của triển lãm là khơi dậy những câu hỏi và suy ngẫm nơi người xem."
            ),
            ListeningQuestion(
                id = "lis_c2_11", level = TocflLevel.C2, categoryZh = "公共治理", categoryVi = "Quản trị công",
                scenarioZh = "都市交通論壇 / Diễn đàn giao thông đô thị", isDialogue = false,
                scriptZh = "拓寬道路果真能解決塞車問題嗎？交通經濟學著名的「誘發需求」理論給出了令人警醒的答案：道路容量一旦增加，短期內雖可紓緩擁擠，卻也會吸引更多原本搭大眾運輸的民眾改開車上路，不出數年便重返飽和狀態。故治本之道仍在於強化軌道運輸與人本步行環境。",
                promptZh = "「誘發需求」理論解釋了什麼交通現象？",
                options = listOf("公車票價越貴越多人搭乘", "拓寬道路反而會吸引更多車流再度塞車", "腳踏車永遠比高鐵快", "下雨天人們都不出門"),
                correctIndex = 1,
                explanationZh = "理論指出增加道路容量會吸引更多駕駛改開車，最終再度陷入壅塞。",
                explanationVi = "Mở rộng đường xá kích thích thêm lượng xe cá nhân khiến tình trạng kẹt xe tái diễn."
            ),
            ListeningQuestion(
                id = "lis_c2_12", level = TocflLevel.C2, categoryZh = "經濟思辨", categoryVi = "Tư duy kinh tế",
                scenarioZh = "全球化與韌性 / Toàn cầu hóa & sức chống chịu", isDialogue = true,
                scriptZh = "主持：過去三十年企業追求極致精實、零庫存，如今這套邏輯是否已然過時？\n來賓：倒非全盤作廢，而是思維從「極致效率」轉向「策略韌性」。面對地緣政治與極端氣候等黑天鵝事件，適度保留安全庫存與多元供應節點，雖在平日看似徒增成本，關鍵時刻卻是避免斷鏈停擺的護身符。",
                promptZh = "來賓認為當代企業為何願意承擔適度庫存成本？",
                options = listOf("因為倉庫租金已經完全免費", "在突發衝擊時避免供應鏈斷裂停擺", "為了囤積商品刻意製造恐慌", "因為預測全球再也沒有風險"),
                correctIndex = 1,
                explanationZh = "來賓說明安全庫存與多元節點在「關鍵時刻卻是避免斷鏈停擺的護身符」。",
                explanationVi = "Lưu kho an toàn giúp tránh đứt gãy chuỗi cung ứng khi xảy ra biến cố bất ngờ."
            ),
            ListeningQuestion(
                id = "lis_c2_13", level = TocflLevel.C2, categoryZh = "語言文化", categoryVi = "Ngôn ngữ & văn hóa",
                scenarioZh = "母語保存演說 / Diễn thuyết bảo tồn tiếng mẹ đẻ", isDialogue = false,
                scriptZh = "一種語言的消亡，遠不只是少了一套溝通符號，更是失去了一種理解世界與自然肌理的獨特視角。許多原住民族語裡細緻區分了潮汐、風向與山林植被的細微變化，這些千百年累積的生態智慧一旦斷裂，再龐大的譯典也難以復原。保存語言多元性，實質上是守護人類集體記憶的寶庫。",
                promptZh = "講者為什麼將語言消亡視為重大損失？",
                options = listOf("會讓翻譯軟體變得沒有用處", "會同時失去獨特的世界觀與累積的生態智慧", "會導致國際觀光人數歸零", "會讓所有書籍變得太厚"),
                correctIndex = 1,
                explanationZh = "講者強調失去語言代表失去了「理解世界的獨特視角」與「千百年累積的生態智慧」。",
                explanationVi = "Mất đi một ngôn ngữ đồng nghĩa đánh mất góc nhìn thế giới và kho tri thức sinh thái độc đáo."
            )
        )
}
