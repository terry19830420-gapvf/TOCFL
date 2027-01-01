package com.example.data.curriculum

import com.example.data.model.ReadingPassageQuestion
import com.example.data.model.ReadingPassageSet
import com.example.data.model.TocflLevel

object ReadingBank {

    val allSets: List<ReadingPassageSet> = a1 + a2 + b1 + b2 + c1 + c2

    fun setsForLevel(level: TocflLevel): List<ReadingPassageSet> =
        allSets.filter { it.level == level }

    private val a1: List<ReadingPassageSet>
        get() = listOf(
            ReadingPassageSet(
                id = "read_a1_1",
                level = TocflLevel.A1,
                titleZh = "週末的台北生活",
                titleVi = "Cuộc sống cuối tuần ở Đài Bắc",
                passageTypeZh = "生活短文",
                passageTypeVi = "Đoạn văn đời sống",
                paragraphs = listOf(
                    "我叫小蘭，是越南大學生。我現在住在台北的大安區，學校離我家不遠，每天早上我坐公車去上課，大概二十分鐘就到了。",
                    "今天是禮拜六，天氣很好，沒有下雨。早上我和台灣同學阿文去公園運動，然後我們一起去附近的早餐店吃蛋餅、喝豆漿。",
                    "下午我想去圖書館看中文書，因為下個星期三有中文考試。晚上我要打電話給越南的媽媽，告訴她我在台灣過得很好。"
                ),
                summaryVi = "Tiểu Lan kể về thói quen đi học ở Đài Bắc và kế hoạch thứ Bảy cùng bạn học Đài Loan.",
                questions = listOf(
                    ReadingPassageQuestion(
                        id = "rq_a1_1_1",
                        promptZh = "小蘭每天怎麼去學校？",
                        hintVi = "Tiểu Lan đi học hằng ngày bằng gì?",
                        options = listOf("走路", "坐公車", "騎腳踏車", "搭高鐵"),
                        correctIndex = 1,
                        explanationZh = "第一段提到「每天早上我坐公車去上課」。",
                        explanationVi = "Đoạn 1 nói rõ mỗi sáng đi xe buýt đến trường."
                    ),
                    ReadingPassageQuestion(
                        id = "rq_a1_1_2",
                        promptZh = "小蘭今天早上吃了什麼？",
                        hintVi = "Sáng nay Tiểu Lan ăn gì?",
                        options = listOf("牛肉麵", "便當", "蛋餅和豆漿", "漢堡和紅茶"),
                        correctIndex = 2,
                        explanationZh = "第二段說「一起去附近的早餐店吃蛋餅、喝豆漿」。",
                        explanationVi = "Đoạn 2 nói ăn bánh trứng cuộn (蛋餅) và uống sữa đậu nành (豆漿)."
                    ),
                    ReadingPassageQuestion(
                        id = "rq_a1_1_3",
                        promptZh = "小蘭為什麼下午要去圖書館？",
                        hintVi = "Tại sao chiều Tiểu Lan đi thư viện?",
                        options = listOf("因為要去見媽媽", "因為下星期三有中文考試", "因為外面下雨", "因為要去買東西"),
                        correctIndex = 1,
                        explanationZh = "第三段指出「因為下個星期三有中文考試」。",
                        explanationVi = "Đoạn 3 nêu rõ vì thứ Tư tuần sau có bài thi tiếng Trung."
                    )
                )
            ),
            ReadingPassageSet(
                id = "read_a1_2",
                level = TocflLevel.A1,
                titleZh = "飲料店的新活動",
                titleVi = "Chương trình mới của quán trà",
                passageTypeZh = "商店公告",
                passageTypeVi = "Thông báo cửa hàng",
                paragraphs = listOf(
                    "歡迎光臨「好茶小舖」！我們的新店就在中山捷運站二號出口旁邊，走路只要兩分鐘。營業時間是每天上午十點到晚上九點半。",
                    "這個星期一到星期五，下午兩點到五點，所有烏龍茶和紅茶第二杯半價。珍珠奶茶不參加這個活動，請客人注意。",
                    "如果您自己帶環保杯來買飲料，每一杯還可以再少五元。我們可以用現金、悠遊卡和手機付款。"
                ),
                summaryVi = "Thông báo vị trí, giờ mở cửa, khuyến mãi ly thứ 2 giảm nửa giá và giảm 5 tệ khi mang ly riêng.",
                questions = listOf(
                    ReadingPassageQuestion(
                        id = "rq_a1_2_1",
                        promptZh = "「好茶小舖」在哪裡？",
                        hintVi = "Quán nằm ở đâu?",
                        options = listOf("台北車站一號出口", "中山捷運站二號出口旁邊", "夜市裡面", "公園後面"),
                        correctIndex = 1,
                        explanationZh = "公告寫「新店就在中山捷運站二號出口旁邊」。",
                        explanationVi = "Thông báo ghi ngay cạnh lối ra số 2 ga Zhongshan."
                    ),
                    ReadingPassageQuestion(
                        id = "rq_a1_2_2",
                        promptZh = "星期三下午三點買兩杯紅茶，可以享什麼優惠？",
                        hintVi = "Chiều thứ Tư 3h mua 2 ly hồng trà được ưu đãi gì?",
                        options = listOf("完全免費", "第二杯半價", "送一個袋子", "沒有任何優惠"),
                        correctIndex = 1,
                        explanationZh = "星期一到五下午兩點到五點，紅茶第二杯半價。",
                        explanationVi = "Khung giờ 14h–17h thứ Hai đến thứ Sáu, hồng trà ly thứ 2 giảm 50%."
                    ),
                    ReadingPassageQuestion(
                        id = "rq_a1_2_3",
                        promptZh = "關於這家店的說明，哪一個是對的？",
                        hintVi = "Câu nào đúng về cửa hàng?",
                        options = listOf("珍珠奶茶也半價", "只能用現金付款", "自己帶杯子少五元", "早上八點開門"),
                        correctIndex = 2,
                        explanationZh = "第三段說「自己帶環保杯來買飲料，每一杯還可以再少五元」。",
                        explanationVi = "Đoạn 3 ghi mang ly bảo vệ môi trường được giảm 5 tệ mỗi ly."
                    )
                )
            )
        )

    private val a2: List<ReadingPassageSet>
        get() = listOf(
            ReadingPassageSet(
                id = "read_a2_1",
                level = TocflLevel.A2,
                titleZh = "阿勇的看病經驗",
                titleVi = "Trải nghiệm đi khám bệnh của Dũng",
                passageTypeZh = "生活日記",
                passageTypeVi = "Nhật ký đời sống",
                paragraphs = listOf(
                    "上禮拜五晚上，我從公司騎車回家的時候淋了大雨。隔天早上起床，我覺得喉嚨很痛，頭也有點暈，量體溫發現發燒到三十八度五。",
                    "以前在越南，我常常先去藥局買藥吃，不過在台灣的朋友建議我去附近的耳鼻喉科診所看醫生。出門前，我帶了健保卡和兩百元掛號費。",
                    "醫生很親切地幫我檢查喉嚨，說我是感冒引起發炎，開了三天份的藥。護理師提醒我飯後吃藥，這幾天多喝溫水、不要吃太辣的東西，還要早點睡覺。休息兩天後，我就舒服多了。"
                ),
                summaryVi = "Dũng bị mưa cảm sốt, mang thẻ bảo hiểm đi khám phòng khám tai mũi họng và được dặn uống thuốc sau ăn.",
                questions = listOf(
                    ReadingPassageQuestion(
                        id = "rq_a2_1_1",
                        promptZh = "阿勇為什麼會生病？",
                        hintVi = "Vì sao Dũng bị bệnh?",
                        options = listOf("吃了太辣的晚餐", "騎車回家淋了大雨", "在冷氣房睡覺", "喝太多冰咖啡"),
                        correctIndex = 1,
                        explanationZh = "第一段寫「騎車回家的時候淋了大雨」。",
                        explanationVi = "Đoạn 1 ghi chạy xe về bị dính mưa lớn."
                    ),
                    ReadingPassageQuestion(
                        id = "rq_a2_1_2",
                        promptZh = "阿勇在台灣看醫生前準備了什麼？",
                        hintVi = "Trước khi đi khám Dũng chuẩn bị gì?",
                        options = listOf("護照和機票", "健保卡和兩百元", "公司名片和發票", "自己買的藥"),
                        correctIndex = 1,
                        explanationZh = "第二段說「帶了健保卡和兩百元掛號費」。",
                        explanationVi = "Đoạn 2 nói mang thẻ bảo hiểm y tế và 200 tệ phí đăng ký."
                    ),
                    ReadingPassageQuestion(
                        id = "rq_a2_1_3",
                        promptZh = "護理師給阿勇什麼建議？",
                        hintVi = "Điều dưỡng dặn Dũng điều gì?",
                        options = listOf("飯前吃藥、多喝冰水", "不用吃藥，去跑步流汗", "飯後吃藥、多喝溫水少吃辣", "每天去診所打針"),
                        correctIndex = 2,
                        explanationZh = "第三段提醒「飯後吃藥，這幾天多喝溫水、不要吃太辣的東西」。",
                        explanationVi = "Đoạn 3 dặn uống thuốc sau bữa ăn, uống nước ấm và kiêng đồ cay."
                    )
                )
            ),
            ReadingPassageSet(
                id = "read_a2_2",
                level = TocflLevel.A2,
                titleZh = "社區垃圾分類通知",
                titleVi = "Thông báo phân loại rác khu dân cư",
                passageTypeZh = "社區公告",
                passageTypeVi = "Thông báo cộng đồng",
                paragraphs = listOf(
                    "各位住戶大家好：為了讓我們的環境更乾淨，本社區從下個月一號開始，調整垃圾車與資源回收的地點，改在大樓後面的空地。",
                    "一般垃圾必須使用市政府規定的專用垃圾袋，請於每週一、二、四、五、六的晚上七點三十分準時出來倒垃圾。星期三和星期日沒有收垃圾。",
                    "紙箱、寶特瓶、玻璃瓶和金屬罐屬於資源回收，請先洗乾淨再放進藍色回收箱。如果有電池或壞掉的小家電，請交給一樓管理員另外處理。"
                ),
                summaryVi = "Thông báo thay đổi điểm tập kết rác, lịch thu gom (nghỉ thứ 4 và Chủ nhật) và cách phân loại rác tái chế.",
                questions = listOf(
                    ReadingPassageQuestion(
                        id = "rq_a2_2_1",
                        promptZh = "下個月開始，住戶應該在哪裡倒垃圾？",
                        hintVi = "Từ tháng sau cư dân đổ rác ở đâu?",
                        options = listOf("一樓大門旁邊", "地下停車場", "大樓後面的空地", "對面的公園"),
                        correctIndex = 2,
                        explanationZh = "第一段說明「改在大樓後面的空地」。",
                        explanationVi = "Đoạn 1 ghi chuyển sang bãi đất trống phía sau tòa nhà."
                    ),
                    ReadingPassageQuestion(
                        id = "rq_a2_2_2",
                        promptZh = "哪兩天沒有收一般垃圾？",
                        hintVi = "Hai ngày nào không thu rác thường?",
                        options = listOf("星期一和星期二", "星期三和星期日", "星期五和星期六", "星期四和星期日"),
                        correctIndex = 1,
                        explanationZh = "第二段明確寫「星期三和星期日沒有收垃圾」。",
                        explanationVi = "Đoạn 2 nói rõ thứ Tư và Chủ nhật không thu gom rác."
                    ),
                    ReadingPassageQuestion(
                        id = "rq_a2_2_3",
                        promptZh = "舊電池應該怎麼處理？",
                        hintVi = "Pin cũ nên xử lý thế nào?",
                        options = listOf("裝進專用垃圾袋一起丟", "丟進藍色回收箱", "交給一樓管理員處理", "放在陽台外面"),
                        correctIndex = 2,
                        explanationZh = "第三段提到「如果有電池……請交給一樓管理員另外處理」。",
                        explanationVi = "Đoạn 3 hướng dẫn giao pin cũ cho bảo vệ/quản lý tầng 1 xử lý riêng."
                    )
                )
            )
        )

    private val b1: List<ReadingPassageSet>
        get() = listOf(
            ReadingPassageSet(
                id = "read_b1_1",
                level = TocflLevel.B1,
                titleZh = "租屋合約注意事項",
                titleVi = "Lưu ý khi ký hợp đồng thuê nhà",
                passageTypeZh = "生活指南",
                passageTypeVi = "Cẩm nang đời sống",
                paragraphs = listOf(
                    "許多剛到台灣留學或工作的外籍朋友，第一步都會面臨租屋問題。雖然網路上有許多照片漂亮的套房，但在正式簽約之前，強烈建議親自到現場看房，並檢查白天與晚上的隔音、採光及周圍交通狀況。",
                    "簽訂租賃契約時，除了確認每月租金與押金金額（依台灣常見規定，押金最高不超過兩個月房租），更要看清楚水費、電費、網路費與管理費由誰負擔。如果房間內附有冷氣、洗衣機或冰箱等設備，最好拍照留存，並註明在契約附件中，避免日後退租產生修繕爭議。",
                    "此外，若因學業或工作變動需要提前解約，務必確認合約上寫明須提前幾天通知房東，以及違約金的計算方式。透過仔細閱讀條款與善用書面紀錄，不僅能保障自身權益，也能讓房東與房客的關係更長久順利。"
                ),
                summaryVi = "Hướng dẫn người nước ngoài xem phòng thực tế, kiểm tra tiền cọc tối đa 2 tháng, chụp ảnh thiết bị và điều khoản hủy hợp đồng sớm.",
                questions = listOf(
                    ReadingPassageQuestion(
                        id = "rq_b1_1_1",
                        promptZh = "作者建議簽約前要拍照留存什麼？",
                        hintVi = "Tác giả khuyên chụp ảnh lưu lại thứ gì?",
                        options = listOf("附近夜市的菜單", "房間內附有的家電設備", "管理員的值班表", "鄰居的機車車牌"),
                        correctIndex = 1,
                        explanationZh = "第二段說對房間內附的冷氣、洗衣機等設備「最好拍照留存，並註明在契約附件中」。",
                        explanationVi = "Đoạn 2 khuyên chụp ảnh thiết bị điện gia dụng đi kèm và ghi vào phụ lục hợp đồng."
                    ),
                    ReadingPassageQuestion(
                        id = "rq_b1_1_2",
                        promptZh = "依台灣常見規定，租屋押金最高是多少？",
                        hintVi = "Tiền cọc thuê nhà thường tối đa bao nhiêu?",
                        options = listOf("半個月房租", "一個月房租", "兩個月房租", "三個月房租"),
                        correctIndex = 2,
                        explanationZh = "第二段括號指出「押金最高不超過兩個月房租」。",
                        explanationVi = "Đoạn 2 nêu rõ tiền cọc tối đa không vượt quá 2 tháng tiền thuê."
                    ),
                    ReadingPassageQuestion(
                        id = "rq_b1_1_3",
                        promptZh = "這篇文章的主要目的是什麼？",
                        hintVi = "Mục đích chính của bài viết là gì?",
                        options = listOf("廣告台北最便宜的套房", "提醒外籍朋友租屋簽約的關鍵注意事項", "比較飯店與民宿的價格差異", "批評房東都不願意退押金"),
                        correctIndex = 1,
                        explanationZh = "全文圍繞看房、費用、設備紀錄與提前解約，旨在協助外籍朋友保障租屋權益。",
                        explanationVi = "Toàn bài hướng dẫn các lưu ý quan trọng khi ký hợp đồng thuê nhà tại Đài Loan."
                    )
                )
            ),
            ReadingPassageSet(
                id = "read_b1_2",
                level = TocflLevel.B1,
                titleZh = "國際處獎學金電子郵件",
                titleVi = "Email học bổng từ Phòng Quốc tế",
                passageTypeZh = "正式信件",
                passageTypeVi = "Email chính thức",
                paragraphs = listOf(
                    "各位國際學生您好：本學期「多元文化優秀人才獎學金」即日起開放申請，截止日期為十一月三十日下午五點整。本次名額共計十五名，獲獎者可獲得新台幣兩萬元獎勵金與榮譽證書。",
                    "申請資格為本校正式學位生，前一學期學業成績平均達八十分以上，且未受任何記過處分。此外，申請人須於過去一年內參與至少十二小時的志工服務或跨文化交流活動，並附上限五百字至八百字的中文學習心得。",
                    "請將所有電子檔案合併成一份 PDF，以「學號＋姓名＋獎學金申請」作為郵件主旨寄至國際處信箱。逾期或格式不符者將不予受理；初審名單預計於十二月中旬公告於學校網頁。"
                ),
                summaryVi = "Email thông báo học bổng 20.000 Đài tệ: hạn nộp 30/11, điểm >= 80, 12 giờ tình nguyện, gửi 1 file PDF.",
                questions = listOf(
                    ReadingPassageQuestion(
                        id = "rq_b1_2_1",
                        promptZh = "下列哪一項是這項獎學金的申請條件之一？",
                        hintVi = "Điều kiện nào bắt buộc để nộp học bổng?",
                        options = listOf("前一學期平均達八十分以上", "必須是大四應屆畢業生", "參加過至少三十小時打工", "繳交一千五百字英文論文"),
                        correctIndex = 0,
                        explanationZh = "第二段規定「前一學期學業成績平均達八十分以上」。",
                        explanationVi = "Đoạn 2 yêu cầu điểm trung bình kỳ trước đạt từ 80 điểm trở lên."
                    ),
                    ReadingPassageQuestion(
                        id = "rq_b1_2_2",
                        promptZh = "申請文件應該用什麼格式寄出？",
                        hintVi = "Hồ sơ phải gửi dưới định dạng nào?",
                        options = listOf("分開寄送五張照片", "合併成一份 PDF 電子檔", "直接列印寄紙本到台北", "貼在學校社群留言區"),
                        correctIndex = 1,
                        explanationZh = "第三段要求「將所有電子檔案合併成一份 PDF」。",
                        explanationVi = "Đoạn 3 ghi gộp toàn bộ tài liệu thành một file PDF duy nhất."
                    ),
                    ReadingPassageQuestion(
                        id = "rq_b1_2_3",
                        promptZh = "學校預計什麼時候公布初審結果？",
                        hintVi = "Khi nào trường công bố kết quả sơ tuyển?",
                        options = listOf("十一月三十日晚上", "十二月初", "十二月中旬", "隔年一月底"),
                        correctIndex = 2,
                        explanationZh = "文末說明「初審名單預計於十二月中旬公告於學校網頁」。",
                        explanationVi = "Cuối thư ghi dự kiến công bố giữa tháng 12."
                    )
                )
            )
        )

    private val b2: List<ReadingPassageSet>
        get() = listOf(
            ReadingPassageSet(
                id = "read_b2_1",
                level = TocflLevel.B2,
                titleZh = "混合辦公時代的新挑戰",
                titleVi = "Thách thức mới thời làm việc kết hợp",
                passageTypeZh = "專題報導",
                passageTypeVi = "Bài báo chuyên đề",
                paragraphs = listOf(
                    "疫情改變了全球企業對「工作場所」的想像，如今「混合辦公」（部分天數進公司、部分天數遠距）已成為許多科技與服務業的新常態。調查顯示，超過七成受訪上班族認為省去通勤時間能明顯提升生活品質，也讓他們更容易平衡家庭與職涯。",
                    "然而，遠距協作並非毫無隱憂。不少新進員工反映，缺乏面對面的觀察與即時請教機會，讓他們較難快速融入團隊文化；管理階層則擔心跨部門的創意發想減少，資訊傳遞也容易因過度依賴文字訊息而產生語氣誤解。",
                    "面對這些課題，成功轉型的企業大多採取「有意識的進辦策略」：他們不再強制要求每天打卡，而是將進辦公室的日子定位為「合作日」，專門安排腦力激盪、客戶接待與跨團隊檢討；至於需要高度專注的分析與撰寫工作，則留給員工在家完成。這種彈性制度或許正是未來職場維持凝聚力與競爭力的關鍵。"
                ),
                summaryVi = "Bài báo phân tích lợi ích/nhược điểm của mô hình hybrid working và giải pháp 'ngày cộng tác' tại văn phòng.",
                questions = listOf(
                    ReadingPassageQuestion(
                        id = "rq_b2_1_1",
                        promptZh = "根據第二段，新進員工在遠距工作時最常遇到什麼困難？",
                        hintVi = "Nhân viên mới gặp khó khăn gì khi làm từ xa?",
                        options = listOf("家裡沒有買電腦", "缺乏面對面觀察，較難融入團隊文化", "薪水比資深員工少一半", "公司不發放網路費補助"),
                        correctIndex = 1,
                        explanationZh = "第二段提到新進員工「缺乏面對面的觀察與即時請教機會，較難快速融入團隊文化」。",
                        explanationVi = "Đoạn 2 chỉ ra thiếu quan sát trực tiếp khiến nhân viên mới khó hòa nhập văn hóa nhóm."
                    ),
                    ReadingPassageQuestion(
                        id = "rq_b2_1_2",
                        promptZh = "企業如何定義所謂的「合作日」？",
                        hintVi = "Doanh nghiệp định nghĩa 'ngày cộng tác' thế nào?",
                        options = listOf("大家各自在家安靜寫報告", "安排創意發想、接待客戶與跨部門檢討", "專門用來加班補齊進度", "完全不開任何會議的日子"),
                        correctIndex = 1,
                        explanationZh = "第三段說明合作日「專門安排腦力激盪、客戶接待與跨團隊檢討」。",
                        explanationVi = "Đoạn 3 nêu rõ ngày cộng tác dành cho brainstorm, tiếp khách và họp liên phòng ban."
                    ),
                    ReadingPassageQuestion(
                        id = "rq_b2_1_3",
                        promptZh = "作者對「混合辦公」的整體立場最接近下列何者？",
                        hintVi = "Quan điểm tổng thể của tác giả về hybrid work?",
                        options = listOf("完全反對，應立刻恢復全面進辦", "認為只有善加規劃彈性制度才能兼顧效率與凝聚力", "預測三年內所有辦公室都會倒閉", "覺得對年輕人毫無任何優點"),
                        correctIndex = 1,
                        explanationZh = "文章同時分析優缺點，最後指出有意識的彈性策略才是維持凝聚力與競爭力的關鍵。",
                        explanationVi = "Tác giả nhìn nhận cân bằng và nhấn mạnh chiến lược linh hoạt hợp lý là chìa khóa."
                    )
                )
            ),
            ReadingPassageSet(
                id = "read_b2_2",
                level = TocflLevel.B2,
                titleZh = "台灣的循環杯與減塑行動",
                titleVi = "Ly tuần hoàn và phong trào giảm nhựa tại Đài Loan",
                passageTypeZh = "環境專欄",
                passageTypeVi = "Chuyên mục môi trường",
                paragraphs = listOf(
                    "台灣人熱愛手搖飲料，每年消耗的一次性飲料杯數量相當驚人。為了解決垃圾問題，環保主管機關除了規定連鎖業者提供自備環保杯折價至少五元的誘因外，也積極推動「循環杯」借還服務，讓忘記帶杯子的消費者也能減少塑膠浪費。",
                    "這套服務的運作方式十分直覺：消費者在合作門市透過手機掃碼即可免費借用潔淨的循環杯，喝完後不必急著返回原店，只要在期限內投入鄰近的便利商店或捷運站歸還機即可。所有杯具收回後，皆會送往專業清洗廠經過高溫殺菌與檢驗，確保衛生無虞。",
                    "儘管如此，普及過程中仍面臨消費習慣的考驗。部分民眾對共用杯具的衛生仍有疑慮，業者則必須承擔系統整合與物流清洗的額外成本。唯有政府持續完善法規標準、商家透明公開消毒流程，並讓借還據點更加密集，永續消費才能從口號真正融入日常。"
                ),
                summaryVi = "Chuyên mục phân tích mô hình mượn-trả ly tuần hoàn ở Đài Loan, quy trình tiệt trùng và rào cản thói quen tiêu dùng.",
                questions = listOf(
                    ReadingPassageQuestion(
                        id = "rq_b2_2_1",
                        promptZh = "消費者歸還循環杯時必須遵守什麼做法？",
                        hintVi = "Khi trả ly tuần hoàn người dùng làm thế nào?",
                        options = listOf("一定要回到原本購買的那一家店", "期限內投入合作的超商或捷運站歸還機", "自己在家洗乾淨後寄回環保署", "必須付五十元清洗費才能歸還"),
                        correctIndex = 1,
                        explanationZh = "第二段說「不必急著返回原店，只要在期限內投入鄰近的便利商店或捷運站歸還機即可」。",
                        explanationVi = "Đoạn 2 nói không cần quay lại quán cũ, chỉ cần bỏ vào máy trả ở cửa hàng tiện lợi hoặc MRT."
                    ),
                    ReadingPassageQuestion(
                        id = "rq_b2_2_2",
                        promptZh = "推動循環杯服務目前面臨哪項挑戰？",
                        hintVi = "Dịch vụ ly tuần hoàn gặp thách thức gì?",
                        options = listOf("沒有任何一家超商願意合作", "民眾擔心衛生且業者需承擔物流清洗成本", "台灣沒有生產環保杯的工廠", "法律禁止飲料店使用手機掃碼"),
                        correctIndex = 1,
                        explanationZh = "第三段列舉「部分民眾對共用杯具的衛生仍有疑慮，業者則必須承擔系統整合與物流清洗的額外成本」。",
                        explanationVi = "Đoạn 3 nêu rõ người dân lo ngại vệ sinh và doanh nghiệp gánh thêm chi phí hậu cần, rửa tiệt trùng."
                    ),
                    ReadingPassageQuestion(
                        id = "rq_b2_2_3",
                        promptZh = "作者認為怎樣才能讓永續消費真正融入日常？",
                        hintVi = "Làm sao để tiêu dùng bền vững thực sự đi vào đời sống?",
                        options = listOf("徹底禁止台灣人喝手搖飲料", "完善法規、公開消毒流程並加密借還據點", "只要求觀光客使用循環杯", "大幅提高每杯飲料售價三倍"),
                        correctIndex = 1,
                        explanationZh = "第三段末句明確提出「完善法規標準、透明公開消毒流程，並讓借還據點更加密集」。",
                        explanationVi = "Câu cuối nêu 3 giải pháp: hoàn thiện quy chuẩn, công khai quy trình khử khuẩn và mở rộng điểm trả."
                    )
                )
            )
        )

    private val c1: List<ReadingPassageSet>
        get() = listOf(
            ReadingPassageSet(
                id = "read_c1_1",
                level = TocflLevel.C1,
                titleZh = "少子化浪潮下的大學轉型",
                titleVi = "Sự chuyển mình của đại học trước làn sóng giảm sinh",
                passageTypeZh = "時事社論",
                passageTypeVi = "Xã luận thời sự",
                paragraphs = listOf(
                    "過去二十年間，台灣高等教育迅速擴張，但近年隨著出生率持續探底，多所大專校院面臨招生缺額與經營危機。許多人直覺地將問題歸咎於學校數量過多，主張應透過大規模退場機制解決；然而，若僅止於量的縮減而忽視質的重塑，恐怕錯失了高等教育重新定位的契機。",
                    "事實上，人口結構改變同時也催生了新的學習需求。一方面，產業數位轉型加速，在職人士迫切需要模組化的終身學習與跨域證照；另一方面，越來越多來自東南亞及世界各地的國際學生選擇來台深造。大學若能打破過往「僅服務十八至二十二歲本地生」的單一思維，便有機會開拓全新的教育版圖。",
                    "當然，國際化並非只是把看板換成雙語或盲目招收生源。真正具競爭力的大學，必須同步健全跨文化輔導機制、產學實習管道與合理的師生比，讓本地生與國際生在共學中培養全球視野。唯有從根本強化教育內涵，台灣的學府方能在少子化的逆風中穩健前行。"
                ),
                summaryVi = "Bài xã luận phân tích đại học Đài Loan cần tái định vị thay vì chỉ đóng cửa, mở rộng học tập suốt đời và quốc tế hóa thực chất.",
                questions = listOf(
                    ReadingPassageQuestion(
                        id = "rq_c1_1_1",
                        promptZh = "作者對「僅透過大規模退場解決少子化危機」的看法為何？",
                        hintVi = "Tác giả nghĩ gì về việc chỉ đóng cửa trường đại học?",
                        options = listOf("是唯一且最完美的解方", "若忽視質的重塑，恐錯失重新定位的契機", "完全不可能在任何國家實施", "能立刻讓出生率倍增"),
                        correctIndex = 1,
                        explanationZh = "第一段末句指出「若僅止於量的縮減而忽視質的重塑，恐怕錯失了高等教育重新定位的契機」。",
                        explanationVi = "Tác giả cho rằng nếu chỉ thu hẹp số lượng mà quên nâng cấp chất lượng sẽ lỡ cơ hội tái định vị."
                    ),
                    ReadingPassageQuestion(
                        id = "rq_c1_1_2",
                        promptZh = "第二段指出大學除了招收本地年輕學生外，還應開拓哪兩大需求？",
                        hintVi = "Ngoài sinh viên trẻ trong nước, đại học cần khai thác 2 nhóm nào?",
                        options = listOf("幼兒園與退休旅遊", "在職者終身學習與國際學生", "軍事訓練與短期夜市導覽", "股票投資與房地產課程"),
                        correctIndex = 1,
                        explanationZh = "第二段分別提出「在職人士……終身學習與跨域證照」及「東南亞及世界各地的國際學生」。",
                        explanationVi = "Đoạn 2 chỉ rõ người đi làm cần học tập suốt đời và sinh viên quốc tế."
                    ),
                    ReadingPassageQuestion(
                        id = "rq_c1_1_3",
                        promptZh = "作者認為「真正的國際化」最應該重視什麼？",
                        hintVi = "Quốc tế hóa thực chất cần chú trọng gì nhất?",
                        options = listOf("全面停開所有中文課程", "健全跨文化輔導、實習管道與師生比", "把校園標誌換成十種語言", "無條件降低入學門檻"),
                        correctIndex = 1,
                        explanationZh = "第三段強調「同步健全跨文化輔導機制、產學實習管道與合理的師生比」。",
                        explanationVi = "Đoạn 3 nhấn mạnh hoàn thiện hỗ trợ đa văn hóa, thực tập doanh nghiệp và tỷ lệ thầy trò."
                    )
                )
            ),
            ReadingPassageSet(
                id = "read_c1_2",
                level = TocflLevel.C1,
                titleZh = "演算法時代的閱讀危機與轉機",
                titleVi = "Khủng hoảng và cơ hội đọc hiểu thời thuật toán",
                passageTypeZh = "評論散文",
                passageTypeVi = "Tản văn bình luận",
                paragraphs = listOf(
                    "智慧型手機普及後，碎片化閱讀逐漸取代了長篇深讀。許多人在通勤時滑過數十則標題聳動的短文與影音，看似獲取了海量資訊，實則大腦始終停留在淺層刺激，一旦面對結構複雜的論述或需要耐心的原典，便容易產生注意力潰散與理解疲勞。",
                    "更值得警惕的是，社群演算法習慣根據使用者過往的點擊紀錄推送同質內容，久而久之構築起堅固的資訊繭房。人們誤以為自己閱覽了整個世界，實質上只是不斷在鏡像裡重複確認既有偏見。當公共議題缺乏共同的事實基礎，理性對話自然愈發困難。",
                    "然而，將問題完全歸罪於科技顯然有失公允。數位工具亦大幅降低了知識獲取的門檻，只要讀者有意識地建立「慢讀」與「查證」的習慣——例如每週安排不受干擾的長文閱讀時間、主動追蹤立場相異的優質專欄——我們依然能夠在訊息洪流中奪回思辨的主導權。"
                ),
                summaryVi = "Bài bình luận cảnh báo đọc phân mảnh và kén thông tin từ thuật toán, nhưng khẳng định người đọc có thể chủ động 'đọc chậm và kiểm chứng'.",
                questions = listOf(
                    ReadingPassageQuestion(
                        id = "rq_c1_2_1",
                        promptZh = "文中「不斷在鏡像裡重複確認既有偏見」是在形容什麼現象？",
                        hintVi = "Cụm từ 'lặp lại định kiến trong gương' miêu tả hiện tượng gì?",
                        options = listOf("網路購物買到瑕疵品", "身處同溫層與資訊繭房的狀況", "使用濾鏡拍攝人像照片", "紙本書排版印刷錯誤"),
                        correctIndex = 1,
                        explanationZh = "該句緊接在演算法構築「資訊繭房」之後，形容只看見與自己立場相同的訊息。",
                        explanationVi = "Câu này nối tiếp khái niệm 'cái kén thông tin', chỉ việc chỉ tiếp nhận quan điểm giống mình."
                    ),
                    ReadingPassageQuestion(
                        id = "rq_c1_2_2",
                        promptZh = "作者對數位科技本身的態度是什麼？",
                        hintVi = "Thái độ của tác giả đối với công nghệ số?",
                        options = listOf("全盤否定，呼籲回到無網路時代", "客觀持平，認為科技降低門檻但也需自律", "極度盲目崇拜，毫無擔憂", "主張政府關閉所有新聞網站"),
                        correctIndex = 1,
                        explanationZh = "第三段說「將問題完全歸罪於科技顯然有失公允。數位工具亦大幅降低了知識獲取的門檻」。",
                        explanationVi = "Tác giả khách quan: không đổ lỗi hoàn toàn cho công nghệ vì nó cũng hạ thấp rào cản tiếp cận tri thức."
                    ),
                    ReadingPassageQuestion(
                        id = "rq_c1_2_3",
                        promptZh = "作者建議讀者採取什麼方法奪回思辨主導權？",
                        hintVi = "Tác giả khuyên làm gì để giành lại quyền chủ động tư duy?",
                        options = listOf("每天滑更多短影音來訓練速度", "安排專心讀長文並追蹤不同立場的專欄", "只閱讀自己完全同意的文章", "從此不再查看任何時事新聞"),
                        correctIndex = 1,
                        explanationZh = "第三段具體建議「每週安排不受干擾的長文閱讀時間、主動追蹤立場相異的優質專欄」。",
                        explanationVi = "Đoạn 3 gợi ý dành thời gian đọc dài không bị quấy rầy và theo dõi chuyên mục đa góc nhìn."
                    )
                )
            )
        )

    private val c2: List<ReadingPassageSet>
        get() = listOf(
            ReadingPassageSet(
                id = "read_c2_1",
                level = TocflLevel.C2,
                titleZh = "翻譯的邊界與文化再生",
                titleVi = "Biên giới dịch thuật và tái sinh văn hóa",
                passageTypeZh = "學術評論",
                passageTypeVi = "Phê bình học thuật",
                paragraphs = listOf(
                    "長期以來，傳統譯論常以「忠實」作為衡量譯作優劣的最高準繩，彷彿原文是一座固定不變的紀念碑，而譯者僅是戰戰兢兢的臨摹者。然當代跨文化研究早已挑戰這項預設：語言從非透明的玻璃容器，每一個詞彙皆攜帶著特定歷史語境的沉積與情感共鳴，絕對的「對等」在實踐中幾近烏托邦。",
                    "正因如此，翻譯的本質毋寧是一種創造性的再書寫。面對異質文本中的雙關、隱喻或地方俗諺，譯者須在「歸化」與「異化」的張力中反覆權衡。若一味迎合目標語讀者的流暢審美，往往不自覺地削弱了原作的陌生感與批判鋒芒；反之，若執著於逐字對應，則易令文本流於生硬晦澀，阻斷讀者情感的進入。",
                    "是以，真正令人擊節的譯本，非但沒有掩蓋原作與譯語之間的裂縫，反而善用這道裂縫作為對話的起點。透過靈動的節奏調度與審慎的註解策略，譯者讓兩種看似隔絕的文化記憶彼此碰撞、互為觀照，進而在新的語言土壤中完成一場意義的再生。"
                ),
                summaryVi = "Bài học thuật bác bỏ quan niệm 'dịch trung thực tuyệt đối' và đề cao sự cân bằng giữa thuần hóa/ngoại hóa để tái sinh ý nghĩa văn hóa.",
                questions = listOf(
                    ReadingPassageQuestion(
                        id = "rq_c2_1_1",
                        promptZh = "第一段將語言比喻為「從非透明的玻璃容器」，意在強調什麼？",
                        hintVi = "Ẩn dụ 'không phải bình thủy tinh trong suốt' nhấn mạnh điều gì?",
                        options = listOf("語言非常脆弱容易摔破", "詞彙帶有歷史與情感沉積，難以絕對對等翻譯", "玻璃工藝是翻譯研究的核心", "所有語言的文法結構完全相同"),
                        correctIndex = 1,
                        explanationZh = "第一段緊接著解釋「每一個詞彙皆攜帶著特定歷史語境的沉積與情感共鳴，絕對的『對等』幾近烏托邦」。",
                        explanationVi = "Vì mỗi từ ngữ đều mang trầm tích lịch sử và cảm xúc nên không thể tương đương tuyệt đối."
                    ),
                    ReadingPassageQuestion(
                        id = "rq_c2_1_2",
                        promptZh = "作者認為「過度歸化」與「過度逐字對應」各自有何弊端？",
                        hintVi = "Tác hại của thuần hóa quá mức và dịch từng chữ là gì?",
                        options = listOf("兩者都會讓書籍無法印刷", "前者削弱原作鋒芒，後者導致生硬晦澀", "前者違反文法，後者失去押韻", "兩者皆能完美還原原作意境"),
                        correctIndex = 1,
                        explanationZh = "第二段指出迎合流暢會「削弱原作的陌生感與批判鋒芒」，執著逐字對應則「流於生硬晦澀」。",
                        explanationVi = "Thuần hóa quá mức làm mất nét sắc bén; dịch từng chữ lại khiến câu văn cứng nhắc tối nghĩa."
                    ),
                    ReadingPassageQuestion(
                        id = "rq_c2_1_3",
                        promptZh = "文末「善用這道裂縫作為對話的起點」最貼近下列何種意涵？",
                        hintVi = "Ý nghĩa câu 'tận dụng khe nứt làm khởi điểm đối thoại' là gì?",
                        options = listOf("刻意忽略原文的所有文化差異", "把語言與文化的差異轉化為跨文化理解的契機", "承認翻譯完全沒有存在的價值", "只翻譯完全沒有難度的商業廣告"),
                        correctIndex = 1,
                        explanationZh = "第三段強調讓兩種文化記憶彼此碰撞、互為觀照，於新土壤中完成意義再生。",
                        explanationVi = "Biến khác biệt ngôn ngữ văn hóa thành cầu nối đối thoại và tái sinh ý nghĩa mới."
                    )
                )
            ),
            ReadingPassageSet(
                id = "read_c2_2",
                level = TocflLevel.C2,
                titleZh = "城市記憶與老建築的活化難題",
                titleVi = "Ký ức đô thị và bài toán hồi sinh nhà cổ",
                passageTypeZh = "文化論述",
                passageTypeVi = "Nghị luận văn hóa",
                paragraphs = listOf(
                    "一座城市之所以令人流連，往往不在於其天際線多麼高聳炫目，而在於街巷間是否保留了時間層累的紋理。台灣歷經數十年的高速現代化，早年常將都市更新簡化為「推倒重來」，許多承載常民記憶的騎樓、戲院與舊市場遂在開發浪潮中蕩然無存，令城市面貌日益趨同。",
                    "所幸近十餘年來，民間保存意識逐步抬頭，老屋活化成為熱門顯學。然而，熱潮之下亦潛藏隱憂：不少改造案僅止於複製網美風格的裝潢，擺上復古道具與高價咖啡，表面看似繁榮，實則抽空了空間原有的生活脈絡與社區關係，流於「保存皮相、消解靈魂」的商業布景。",
                    "真正成熟的修復哲學，理應超越懷舊消費與僵化冷凍的二元對立。唯有釐清產權與法規障礙、引入具備長期經營思維的在地團隊，並讓周邊居民真正參與空間用途的規劃，歷史建築方能免於淪為門可羅雀的空殼，而在當代生活中續寫屬於這座城市的下一章。"
                ),
                summaryVi = "Bài viết phê phán cả lối đập bỏ xây mới lẫn trào lưu 'tân trang sống ảo rỗng hồn', đề xuất hồi sinh nhà cổ gắn kết cộng đồng địa phương.",
                questions = listOf(
                    ReadingPassageQuestion(
                        id = "rq_c2_2_1",
                        promptZh = "第一段認為早年台灣都市更新造成了什麼後果？",
                        hintVi = "Đô thị hóa giai đoạn đầu gây hậu quả gì?",
                        options = listOf("所有高樓都無法通過防震檢查", "常民記憶空間消失，城市面貌日益趨同", "老市場租金暴漲十倍", "觀光客只願意參觀現代大樓"),
                        correctIndex = 1,
                        explanationZh = "第一段指出舊空間蕩然無存，「令城市面貌日益趨同」。",
                        explanationVi = "Các không gian ký ức bị xóa sổ khiến diện mạo đô thị ngày càng giống nhau, thiếu bản sắc."
                    ),
                    ReadingPassageQuestion(
                        id = "rq_c2_2_2",
                        promptZh = "第二段批判的「保存皮相、消解靈魂」是指什麼現象？",
                        hintVi = "Câu 'bảo tồn lớp vỏ, đánh mất linh hồn' chỉ hiện tượng gì?",
                        options = listOf("政府完全禁止私人修繕老屋", "只做復古商業裝潢卻抽空原有社區生活脈絡", "老屋內沒有安裝冷氣設備", "修復時不小心用錯油漆顏色"),
                        correctIndex = 1,
                        explanationZh = "第二段批評僅複製網美裝潢與高價咖啡，「抽空了空間原有的生活脈絡與社區關係」。",
                        explanationVi = "Chỉ chạy theo decor hoài cổ và quán cà phê đắt tiền nhưng tách rời khỏi cộng đồng gốc."
                    ),
                    ReadingPassageQuestion(
                        id = "rq_c2_2_3",
                        promptZh = "關於作者提出的老建築活化方向，下列敘述何者正確？",
                        hintVi = "Nhận định nào đúng với hướng giải quyết tác giả đề xuất?",
                        options = listOf("應全部冷凍封閉不准任何人進入", "須結合產權釐清、在地經營與社區居民參與", "只需要多請名人幫忙拍照宣傳", "應該拆除並全部改建為停車場"),
                        correctIndex = 1,
                        explanationZh = "第三段明列「釐清產權與法規障礙、引入在地團隊、讓周邊居民參與規劃」。",
                        explanationVi = "Đoạn 3 nêu cần giải quyết pháp lý, đội ngũ địa phương và sự tham gia của cư dân."
                    )
                )
            )
        )
}
