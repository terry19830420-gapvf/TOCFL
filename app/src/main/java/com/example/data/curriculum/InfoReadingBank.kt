package com.example.data.curriculum

import com.example.data.model.ReadingInfoKind
import com.example.data.model.ReadingInfoRow
import com.example.data.model.ReadingPassageQuestion
import com.example.data.model.ReadingPassageSet
import com.example.data.model.TocflLevel

/**
 * Real-world Taiwanese structured information reading sets (non-essay formats):
 * timetables, convenience store notices, receipts, clinic schedules, event posters,
 * rental contract summaries, MRT passes, and official administrative tables.
 */
object InfoReadingBank {

    val allSets: List<ReadingPassageSet> by lazy { a1 + a2 + b1 + b2 + c1 + c2 }

    private val a1 = listOf(
        ReadingPassageSet(
            id = "info_a1_1",
            level = TocflLevel.A1,
            titleZh = "超商飲料收據明細",
            titleVi = "Hóa đơn cửa hàng tiện lợi",
            passageTypeZh = "實境收據",
            passageTypeVi = "Hóa đơn thực tế",
            infoKind = ReadingInfoKind.RECEIPT,
            infoHeader = "好鄰居便利商店 • 台北信義門市",
            infoRows = listOf(
                ReadingInfoRow("日期時間", "2025/05/12 18:25", "週一晚上 / Tối thứ Hai"),
                ReadingInfoRow("大杯冰美式咖啡 × 2", "NT$ 90", "第二杯半價優惠"),
                ReadingInfoRow("茶葉蛋 × 2", "NT$ 26", "每顆 13 元"),
                ReadingInfoRow("排骨便當 × 1", "NT$ 89", "晚上八點前原價"),
                ReadingInfoRow("自備環保杯折扣", "- NT$ 10", "兩杯各折 5 元"),
                ReadingInfoRow("實付總金額", "NT$ 195", "付款方式：悠遊卡")
            ),
            infoFootnote = "備註：發票可於次月 25 日對獎，請妥善保存。",
            paragraphs = listOf(
                "這是一張在台北信義區超商結帳的消費明細。顧客自己帶了兩個環保杯買咖啡，並使用悠遊卡付款。"
            ),
            summaryVi = "Hóa đơn mua cà phê, trứng trà và cơm hộp tại cửa hàng tiện lợi ở Đài Bắc, có giảm giá bình cá nhân.",
            questions = listOf(
                ReadingPassageQuestion(
                    id = "iq_a1_1_1",
                    promptZh = "這位顧客總共付了多少錢？",
                    hintVi = "Khách hàng trả tổng cộng bao nhiêu tiền?",
                    options = listOf("90 元", "185 元", "195 元", "205 元"),
                    correctIndex = 2,
                    explanationZh = "明細最後一行寫著「實付總金額：NT$ 195」。",
                    explanationVi = "Dòng tổng tiền thanh toán ghi rõ NT$ 195."
                ),
                ReadingPassageQuestion(
                    id = "iq_a1_1_2",
                    promptZh = "為什麼可以少付 10 元？",
                    hintVi = "Vì sao được giảm 10 Đài tệ?",
                    options = listOf("用了信用卡", "自備兩個環保杯", "晚上八點以後買", "買了三個便當"),
                    correctIndex = 1,
                    explanationZh = "表中寫明「自備環保杯折扣 - NT$ 10（兩杯各折 5 元）」。",
                    explanationVi = "Do tự mang theo 2 bình đựng nước thân thiện môi trường."
                ),
                ReadingPassageQuestion(
                    id = "iq_a1_1_3",
                    promptZh = "顧客是用什麼方式付款的？",
                    hintVi = "Khách thanh toán bằng hình thức nào?",
                    options = listOf("現金", "悠遊卡", "信用卡", "LINE Pay"),
                    correctIndex = 1,
                    explanationZh = "明細下方註明「付款方式：悠遊卡」。",
                    explanationVi = "Thanh toán bằng thẻ EasyCard (悠遊卡)."
                )
            )
        ),
        ReadingPassageSet(
            id = "info_a1_2",
            level = TocflLevel.A1,
            titleZh = "社區小診所看診時間表",
            titleVi = "Lịch khám bệnh phòng khám",
            passageTypeZh = "生活公告",
            passageTypeVi = "Thông báo đời sống",
            infoKind = ReadingInfoKind.TIMETABLE,
            infoHeader = "仁愛家醫診所 • 門診時刻表",
            infoRows = listOf(
                ReadingInfoRow("早診 (週一至週六)", "08:30 – 12:00", "請於 11:45 前掛號"),
                ReadingInfoRow("午診 (週一至週五)", "14:00 – 17:30", "週六下午休診"),
                ReadingInfoRow("晚診 (週一、三、五)", "18:30 – 21:00", "週二、四晚上休診"),
                ReadingInfoRow("固定休診時間", "每週日全日休診", "國定假日另行公告"),
                ReadingInfoRow("看診必帶證件", "健保卡", "初診請多帶居留證或身分證")
            ),
            infoFootnote = "掛號費：NT$ 150；電話預約：(02) 2345-6789。",
            paragraphs = listOf(
                "仁愛診所位於捷運站出口旁。看病時請先到櫃檯掛號，如果忘記帶健保卡，要先付押金。"
            ),
            summaryVi = "Bảng giờ mở cửa khám sáng, chiều, tối của phòng khám đa khoa Nhân Ái và giấy tờ cần mang.",
            questions = listOf(
                ReadingPassageQuestion(
                    id = "iq_a1_2_1",
                    promptZh = "星期六下午可以去這間診所看病嗎？",
                    hintVi = "Chiều thứ Bảy có thể đi khám ở đây không?",
                    options = listOf("可以，開到五點半", "可以，開到九點", "不行，週六下午休診", "要打電話問"),
                    correctIndex = 2,
                    explanationZh = "午診欄寫明「週六下午休診」。",
                    explanationVi = "Mục khám chiều ghi rõ chiều thứ Bảy nghỉ."
                ),
                ReadingPassageQuestion(
                    id = "iq_a1_2_2",
                    promptZh = "星期四晚上診所有看診嗎？",
                    hintVi = "Tối thứ Năm phòng khám có mở không?",
                    options = listOf("有，到九點", "沒有，週二、四晚上休診", "有，但要多付錢", "表上沒寫"),
                    correctIndex = 1,
                    explanationZh = "晚診只開週一、三、五，週二、四晚上休診。",
                    explanationVi = "Ca tối chỉ mở thứ 2, 4, 6 (không mở thứ 3 và thứ 5)."
                ),
                ReadingPassageQuestion(
                    id = "iq_a1_2_3",
                    promptZh = "早診最晚要幾點以前完成掛號？",
                    hintVi = "Ca sáng muộn nhất mấy giờ phải đăng ký?",
                    options = listOf("08:30", "11:45", "12:00", "14:00"),
                    correctIndex = 1,
                    explanationZh = "早診欄說明「請於 11:45 前掛號」。",
                    explanationVi = "Cần đăng ký khám trước 11:45."
                )
            )
        )
    )

    private val a2 = listOf(
        ReadingPassageSet(
            id = "info_a2_1",
            level = TocflLevel.A2,
            titleZh = "台鐵區間車與自強號時刻表",
            titleVi = "Bảng giờ tàu TRA Đài Loan",
            passageTypeZh = "交通時刻表",
            passageTypeVi = "Lịch trình tàu xe",
            infoKind = ReadingInfoKind.TIMETABLE,
            infoHeader = "台北車站 ➝ 新竹車站 南下班次",
            infoRows = listOf(
                ReadingInfoRow("115 次 自強號", "08:00 開車 → 09:08 到", "票價 NT$ 177（可劃位）"),
                ReadingInfoRow("1133 次 區間車", "08:15 開車 → 09:42 到", "票價 NT$ 114（可刷悠遊卡）"),
                ReadingInfoRow("117 次 新自強 3000", "08:30 開車 → 09:32 到", "票價 NT$ 177（全車對號，無站票）"),
                ReadingInfoRow("1139 次 區間車", "08:45 開車 → 10:15 到", "票價 NT$ 114（沿途停靠小站）")
            ),
            infoFootnote = "提醒：新自強 3000 不可刷悠遊卡或持無座票搭乘，違規需加收 50% 票價。",
            paragraphs = listOf(
                "阿華想在星期六早上九點半以前趕到新竹參加同學聚會，但他昨天晚上忘記先買對號座車票了。"
            ),
            summaryVi = "Bảng giờ tàu đi từ Đài Bắc đến Tân Trúc và quy định không dùng EasyCard trên tàu New Tze-Chiang 3000.",
            questions = listOf(
                ReadingPassageQuestion(
                    id = "iq_a2_1_1",
                    promptZh = "哪一班車行車時間最短？",
                    hintVi = "Chuyến tàu nào chạy nhanh nhất?",
                    options = listOf("115 次 自強號", "1133 次 區間車", "117 次 新自強 3000", "1139 次 區間車"),
                    correctIndex = 2,
                    explanationZh = "117 次 08:30 發車、09:32 抵達，只需 62 分鐘，是最快的。",
                    explanationVi = "Chuyến 117 chỉ mất 62 phút."
                ),
                ReadingPassageQuestion(
                    id = "iq_a2_1_2",
                    promptZh = "如果阿華沒買票，只拿悠遊卡搭哪一班會被罰加收票價？",
                    hintVi = "Quẹt EasyCard đi chuyến nào sẽ bị phạt thêm tiền?",
                    options = listOf("1133 次 區間車", "1139 次 區間車", "117 次 新自強 3000", "全部都不行"),
                    correctIndex = 2,
                    explanationZh = "表格下方提醒：新自強 3000 不可刷悠遊卡，違規加收 50%。",
                    explanationVi = "Tàu 117 (新自強 3000) bắt buộc có vé ghế ngồi, không được quẹt EasyCard."
                ),
                ReadingPassageQuestion(
                    id = "iq_a2_1_3",
                    promptZh = "搭區間車從台北到新竹，比搭自強號便宜多少錢？",
                    hintVi = "Tàu địa phương rẻ hơn tàu nhanh bao nhiêu tiền?",
                    options = listOf("50 元", "63 元", "77 元", "114 元"),
                    correctIndex = 1,
                    explanationZh = "177 元減去 114 元等於 63 元。",
                    explanationVi = "177 − 114 = 63 Đài tệ."
                )
            )
        ),
        ReadingPassageSet(
            id = "info_a2_2",
            level = TocflLevel.A2,
            titleZh = "超商網購取貨通知簡訊",
            titleVi = "Thông báo nhận hàng ở siêu thị",
            passageTypeZh = "生活公告",
            passageTypeVi = "Thông báo dịch vụ",
            infoKind = ReadingInfoKind.NOTICE,
            infoHeader = "全家便利商店 • 包裹到店通知",
            infoRows = listOf(
                ReadingInfoRow("取貨門市", "和平東路店（台北市大安區）", "24 小時營業"),
                ReadingInfoRow("取貨期限", "即日起至 06/20 23:59 止", "逾期將直接退回賣家"),
                ReadingInfoRow("取件金額", "NT$ 0（已線上刷卡付清）", "取貨時不需再付現金"),
                ReadingInfoRow("核對資訊", "手機末三碼 582 ＋ 證件", "因已付款，必須出示有照片證件")
            ),
            infoFootnote = "請注意：請本人攜帶健保卡、駕照或居留證領取，不可只報電話號碼。",
            paragraphs = listOf(
                "你網購的中文教科書已經送達超商了。由於採用「取貨不付款」，領取時店員必須核對你的證件姓名是否與收件人相同。"
            ),
            summaryVi = "Thông báo đơn hàng đã thanh toán online đến cửa hàng tiện lợi, hạn chót nhận và yêu cầu mang giấy tờ tùy thân có ảnh.",
            questions = listOf(
                ReadingPassageQuestion(
                    id = "iq_a2_2_1",
                    promptZh = "去門市拿包裹時，還需要付多少錢？",
                    hintVi = "Lúc ra nhận hàng có cần trả tiền nữa không?",
                    options = listOf("582 元", "0 元，已經付清了", "運費 60 元", "現金 100 元"),
                    correctIndex = 1,
                    explanationZh = "「取件金額：NT$ 0（已線上刷卡付清）」。",
                    explanationVi = "Đã thanh toán online rồi nên số tiền phải trả là 0 đồng."
                ),
                ReadingPassageQuestion(
                    id = "iq_a2_2_2",
                    promptZh = "為什麼領這個包裹必須帶證件？",
                    hintVi = "Vì sao bắt buộc phải mang giấy tờ tùy thân?",
                    options = listOf("因為超過 23:59", "因為已經線上付款", "因為門市只有早上開", "因為買的是書"),
                    correctIndex = 1,
                    explanationZh = "台灣超商規定「已付款不取款」包裹需核對本人有照片證件。",
                    explanationVi = "Vì đơn hàng đã thanh toán trước nên phải đối chiếu giấy tờ có ảnh."
                ),
                ReadingPassageQuestion(
                    id = "iq_a2_2_3",
                    promptZh = "如果 06/21 才去拿包裹，會發生什麼事？",
                    hintVi = "Nếu ngày 21/06 mới đi lấy thì sao?",
                    options = listOf("多付 30 元保管費", "包裹會被退回賣家", "改成現金付款", "繼續放七天"),
                    correctIndex = 1,
                    explanationZh = "取貨期限只到 06/20 23:59，「逾期將直接退回賣家」。",
                    explanationVi = "Quá hạn sẽ bị hoàn trả lại cho người bán."
                )
            )
        )
    )

    private val b1 = listOf(
        ReadingPassageSet(
            id = "info_b1_1",
            level = TocflLevel.B1,
            titleZh = "獨立套房租屋條款摘要",
            titleVi = "Tóm tắt điều khoản thuê phòng",
            passageTypeZh = "契約須知",
            passageTypeVi = "Điều khoản hợp đồng",
            infoKind = ReadingInfoKind.NOTICE,
            infoHeader = "房東出租須知 • 淡水捷運站步行 6 分鐘",
            infoRows = listOf(
                ReadingInfoRow("每月租金", "NT$ 9,500 / 月", "含網路與第四台，不含水電"),
                ReadingInfoRow("押金規定", "兩個月租金（NT$ 19,000）", "退租點交無損壞後全額退還"),
                ReadingInfoRow("水電計費", "水費每月 100 元／電費一度 5 元", "獨立電表，每月月初抄表"),
                ReadingInfoRow("最短租期", "一年（12 個月）", "提前解約需扣一個月押金"),
                ReadingInfoRow("生活公約", "禁養寵物、室內禁菸", "垃圾須使用專用袋交由大樓集中處")
            ),
            infoFootnote = "可申請政府租屋補助，簽約時房東提供正式契約書與身分證明影本。",
            paragraphs = listOf(
                "這間套房位於電梯大樓五樓，配有冷氣、冰箱、洗衣機與書桌。房東特別提醒，如果要提前搬走，必須至少提前三十天告知，否則無法辦理退租手續。"
            ),
            summaryVi = "Tóm tắt chi phí tiền nhà, tiền cọc 2 tháng, giá điện nước, nội quy không nuôi thú cưng và điều kiện chấm dứt hợp đồng sớm.",
            questions = listOf(
                ReadingPassageQuestion(
                    id = "iq_b1_1_1",
                    promptZh = "租客第一次簽約搬進去時（含第一個月房租與押金），至少需要準備多少現金？",
                    hintVi = "Lúc mới ký hợp đồng (gồm tháng đầu + tiền cọc) cần ít nhất bao nhiêu?",
                    options = listOf("9,500 元", "19,000 元", "28,500 元", "30,000 元"),
                    correctIndex = 2,
                    explanationZh = "第一個月租金 9,500 元加上兩個月押金 19,000 元，總共 28,500 元。",
                    explanationVi = "9.500 (tháng đầu) + 19.000 (cọc 2 tháng) = 28.500 Đài tệ."
                ),
                ReadingPassageQuestion(
                    id = "iq_b1_1_2",
                    promptZh = "下列哪一項費用「已經包含」在房租裡？",
                    hintVi = "Khoản chi phí nào đã bao gồm trong tiền thuê nhà?",
                    options = listOf("電費", "水費", "網路費", "垃圾袋費用"),
                    correctIndex = 2,
                    explanationZh = "「每月租金：含網路與第四台，不含水電」。",
                    explanationVi = "Tiền thuê đã gồm internet và truyền hình cáp."
                ),
                ReadingPassageQuestion(
                    id = "iq_b1_1_3",
                    promptZh = "如果租客只住了八個月就想搬走，會遇到什麼情況？",
                    hintVi = "Nếu mới ở 8 tháng đã chuyển đi thì sao?",
                    options = listOf("可以拿回全部押金", "會被扣除一個月押金", "須多繳半年水電費", "房東會免費解約"),
                    correctIndex = 1,
                    explanationZh = "最短租期為一年，「提前解約需扣一個月押金」。",
                    explanationVi = "Chấm dứt trước hạn 12 tháng sẽ bị trừ 1 tháng tiền cọc."
                )
            )
        ),
        ReadingPassageSet(
            id = "info_b1_2",
            level = TocflLevel.B1,
            titleZh = "臺南國際文化美食節活動海報",
            titleVi = "Áp phích lễ hội văn hóa ẩm thực Đài Nam",
            passageTypeZh = "活動海報",
            passageTypeVi = "Áp phích sự kiện",
            infoKind = ReadingInfoKind.POSTER,
            infoHeader = "2025 府城多元文化夜市節 • 免費入場",
            infoRows = listOf(
                ReadingInfoRow("活動日期", "10/18（六）– 10/19（日）", "每日 15:00 – 21:30"),
                ReadingInfoRow("活動地點", "臺南市立文化中心戶外廣場", "建議搭乘市區公車或 Ubike"),
                ReadingInfoRow("早鳥優惠", "每日 16:00 前完成線上報到", "送 NT$ 100 園遊券（限量 300 張）"),
                ReadingInfoRow("特色攤位", "台灣小吃、越南河粉、手作工藝", "集滿 5 枚印章可抽住宿券")
            ),
            infoFootnote = "響應環保，現場不提供免洗餐具；自備環保袋與餐具可兌換紅茶一杯。",
            paragraphs = listOf(
                "本活動結合在地美食與新住民文化表演，週六晚間七點有越南傳統奧黛走秀與樂團演出。若遇豪雨警報，活動將順延一週舉辦，並於官網公告。"
            ),
            summaryVi = "Thông tin thời gian, địa điểm, ưu đãi phiếu mua hàng 100 tệ khi check-in sớm và quy định mang dụng cụ ăn uống cá nhân.",
            questions = listOf(
                ReadingPassageQuestion(
                    id = "iq_b1_2_1",
                    promptZh = "想領取 100 元園遊券需要符合哪兩個條件？",
                    hintVi = "Cần đáp ứng điều kiện gì để nhận phiếu 100 tệ?",
                    options = listOf("買五份餐點並抽獎", "16:00 前完成線上報到且在前 300 名內", "穿奧黛並搭公車", "自備環保袋與發票"),
                    correctIndex = 1,
                    explanationZh = "早鳥優惠說明：「每日 16:00 前完成線上報到，送 NT$ 100 園遊券（限量 300 張）」。",
                    explanationVi = "Check-in online trước 16:00 và nằm trong giới hạn 300 suất."
                ),
                ReadingPassageQuestion(
                    id = "iq_b1_2_2",
                    promptZh = "現場自備環保餐具與環保袋的人可以得到什麼？",
                    hintVi = "Tự mang túi vải và dụng cụ ăn uống sẽ được gì?",
                    options = listOf("免費門票", "住宿券一張", "紅茶一杯", "折價 100 元"),
                    correctIndex = 2,
                    explanationZh = "備註寫明「自備環保袋與餐具可兌換紅茶一杯」。",
                    explanationVi = "Được đổi một ly hồng trà miễn phí."
                ),
                ReadingPassageQuestion(
                    id = "iq_b1_2_3",
                    promptZh = "如果活動當天下大雨，主辦單位會怎麼處理？",
                    hintVi = "Nếu trời mưa to thì ban tổ chức xử lý thế nào?",
                    options = listOf("直接取消退款", "改到室內體育館", "順延一週舉辦", "提早到中午結束"),
                    correctIndex = 2,
                    explanationZh = "文中提到「若遇豪雨警報，活動將順延一週舉辦」。",
                    explanationVi = "Sự kiện sẽ hoãn sang tuần kế tiếp."
                )
            )
        )
    )

    private val b2 = listOf(
        ReadingPassageSet(
            id = "info_b2_1",
            level = TocflLevel.B2,
            titleZh = "北北基桃都會通定期票方案比較",
            titleVi = "So sánh gói vé tháng giao thông TPASS",
            passageTypeZh = "交通資訊表",
            passageTypeVi = "Bảng thông tin giao thông",
            infoKind = ReadingInfoKind.TABLE,
            infoHeader = "大眾運輸月票方案比較表（30 日無限次）",
            infoRows = listOf(
                ReadingInfoRow("TPASS 1200 月票", "NT$ 1,200 / 30 天", "含雙北捷運、公車、台鐵區間車、機場捷運、YouBike 前30分鐘免費"),
                ReadingInfoRow("雙北單區公車捷運", "無獨立低價版（已整合）", "建議通勤跨縣市者直接購買 1200 方案"),
                ReadingInfoRow("不適用項目", "高鐵、台鐵對號座（普悠瑪/太魯閣/新自強）", "誤刷或無票搭乘須另行補票並受罰"),
                ReadingInfoRow("購買與啟用", "首次感應進站起算 30 日", "須於購買後 30 日內啟用，否則失效需退票")
            ),
            infoFootnote = "小提醒：退票時須扣除已使用的天數（依實際原價計算），並酌收手續費 NT$ 20。",
            paragraphs = listOf(
                "許多在台北讀書、住在新北市或桃園的留學生，每天通勤費用超過 80 元。計算下來，只要每月搭乘超過 16 天，申辦 1200 都會通定期票就非常划算。"
            ),
            summaryVi = "Bảng so sánh quyền lợi vé tháng TPASS 1200 tại khu vực Đài Bắc mở rộng, các tuyến không áp dụng và quy tắc kích hoạt/hoàn vé.",
            questions = listOf(
                ReadingPassageQuestion(
                    id = "iq_b2_1_1",
                    promptZh = "使用 TPASS 1200 定期票「不能」免費搭乘下列哪一種交通工具？",
                    hintVi = "Vé TPASS 1200 KHÔNG áp dụng cho phương tiện nào?",
                    options = listOf("機場捷運", "台鐵區間車", "台灣高鐵", "台北市公車"),
                    correctIndex = 2,
                    explanationZh = "「不適用項目」列明高鐵與台鐵對號座皆不可使用。",
                    explanationVi = "Không áp dụng cho tàu cao tốc HSR (高鐵)."
                ),
                ReadingPassageQuestion(
                    id = "iq_b2_1_2",
                    promptZh = "關於這張定期票的「30 天」計算方式，下列何者正確？",
                    hintVi = "Cách tính 30 ngày của vé tháng như thế nào?",
                    options = listOf("固定每月一號歸零", "從購買當天就立刻開始算", "從首次感應進站當日起算 30 天", "沒有限制啟用期限"),
                    correctIndex = 2,
                    explanationZh = "表中寫明「首次感應進站起算 30 日」，且須於購買後 30 日內啟用。",
                    explanationVi = "Tính từ ngày đầu tiên quẹt thẻ vào cổng ga."
                ),
                ReadingPassageQuestion(
                    id = "iq_b2_1_3",
                    promptZh = "如果臨時出國想辦理退票，要注意什麼規定？",
                    hintVi = "Khi hủy hoàn vé cần lưu ý điều gì?",
                    options = listOf("完全不能退票", "免費全額退回", "須扣除已使用金額並收 20 元手續費", "只能轉讓給朋友使用"),
                    correctIndex = 2,
                    explanationZh = "備註寫明退票須扣原價計算之已用金額，並收取手續費 20 元。",
                    explanationVi = "Phải trừ chi phí những ngày đã dùng và phí thủ tục 20 Đài tệ."
                )
            )
        ),
        ReadingPassageSet(
            id = "info_b2_2",
            level = TocflLevel.B2,
            titleZh = "大學外籍生獎學金申請簡章",
            titleVi = "Thông báo học bổng sinh viên quốc tế",
            passageTypeZh = "官方簡章",
            passageTypeVi = "Thông báo chính thức",
            infoKind = ReadingInfoKind.NOTICE,
            infoHeader = "國立台灣示範大學 • 114 學年度優秀外籍生獎學金",
            infoRows = listOf(
                ReadingInfoRow("獎助對象", "學士班與碩士班在學外籍生", "不含延畢生及領取其他公費獎學金者"),
                ReadingInfoRow("成績門檻", "前一學期平均 GPA 3.5 以上", "操行成績須達 82 分且無曠課紀錄"),
                ReadingInfoRow("華語能力證明", "TOCFL B1（進階級）以上", "就讀全英語學程者得檢附 A2 證明"),
                ReadingInfoRow("獎勵內容", "免全額學雜費 ＋ 每月生活費 NT$ 8,000", "每學期核發五個月"),
                ReadingInfoRow("截止日期", "2025/09/15 下午 17:00 截止", "逾期補件概不受理")
            ),
            infoFootnote = "申請資料請掃描成單一 PDF 檔上傳至國際事務處系統，無須繳交紙本。",
            paragraphs = listOf(
                "國際事務處強調，獲獎學生每學期必須參與至少十小時的校園文化交流志工活動，若未達成服務時數，次學期將自動喪失續領資格。"
            ),
            summaryVi = "Điều kiện GPA, chứng chỉ TOCFL, mức hỗ trợ và nghĩa vụ tình nguyện để giữ học bổng sinh viên quốc tế.",
            questions = listOf(
                ReadingPassageQuestion(
                    id = "iq_b2_2_1",
                    promptZh = "一位就讀「全英語授課碩士班」的外籍生，申請時至少要準備哪一級的 TOCFL 證明？",
                    hintVi = "Sinh viên hệ tiếng Anh cần tối thiểu chứng chỉ TOCFL cấp nào?",
                    options = listOf("不需任何證明", "A2（基礎級）", "B1（進階級）", "C1（流利級）"),
                    correctIndex = 1,
                    explanationZh = "「就讀全英語學程者得檢附 A2 證明」。",
                    explanationVi = "Chương trình hoàn toàn bằng tiếng Anh chỉ cần chứng chỉ A2."
                ),
                ReadingPassageQuestion(
                    id = "iq_b2_2_2",
                    promptZh = "獲得這筆獎學金的學生，每學期除了上課外還必須做什麼？",
                    hintVi = "Sinh viên nhận học bổng phải hoàn thành nghĩa vụ gì mỗi học kỳ?",
                    options = listOf("每月繳交紙本心得", "擔任十小時校園文化交流志工", "在校內打工二十小時", "參加英文演講比賽"),
                    correctIndex = 1,
                    explanationZh = "段落指出每學期必須參與至少十小時的校園文化交流志工活動。",
                    explanationVi = "Phải tham gia ít nhất 10 giờ tình nguyện giao lưu văn hóa."
                ),
                ReadingPassageQuestion(
                    id = "iq_b2_2_3",
                    promptZh = "這項獎學金一學期總共發放多少生活費（不含免學費）？",
                    hintVi = "Mỗi học kỳ tổng tiền sinh hoạt phí là bao nhiêu?",
                    options = listOf("8,000 元", "32,000 元", "40,000 元", "48,000 元"),
                    correctIndex = 2,
                    explanationZh = "每月 8,000 元 × 每學期核發五個月 = 40,000 元。",
                    explanationVi = "8.000 × 5 tháng = 40.000 Đài tệ."
                )
            )
        )
    )

    private val c1 = listOf(
        ReadingPassageSet(
            id = "info_c1_1",
            level = TocflLevel.C1,
            titleZh = "企業遠距辦公與資安規範公告",
            titleVi = "Thông báo quy định làm việc từ xa & bảo mật",
            passageTypeZh = "職場內部公告",
            passageTypeVi = "Thông báo nội bộ doanh nghiệp",
            infoKind = ReadingInfoKind.NOTICE,
            infoHeader = "資訊安全暨人資部聯合公告 • 混合辦公修訂版",
            infoRows = listOf(
                ReadingInfoRow("適用對象", "任職滿三個月之正職員工", "試用期人員與客服前線除外"),
                ReadingInfoRow("申請頻率", "每週最多兩天居家辦公", "須於前週四下班前在系統完成簽核"),
                ReadingInfoRow("資安連線規定", "全面強制使用公司 VPN 與雙重驗證", "嚴禁透過公共免費 Wi-Fi 存取內部機密報表"),
                ReadingInfoRow("考核與撤銷", "若發生資料外洩或連續兩次聯繫不上", "主管得即刻中止遠距資格六個月")
            ),
            infoFootnote = "凡攜帶公務筆電返家作業者，應簽署設備保管切結書；遺失須於 2 小時內通報資安中心。",
            paragraphs = listOf(
                "考量後疫情時代員工對彈性工時的需求與資安風險平衡，本公司自下季起實施修訂版混合辦公制度。人資部強調，遠距工作期間仍應維持核心在線時段（10:00–16:00），以確保跨部門協作不中斷。"
            ),
            summaryVi = "Quy định nội bộ về làm việc hybrid tối đa 2 ngày/tuần, bắt buộc VPN/2FA, khung giờ core-time và hình phạt vi phạm bảo mật.",
            questions = listOf(
                ReadingPassageQuestion(
                    id = "iq_c1_1_1",
                    promptZh = "根據公告，下列哪一位員工符合申請居家辦公的資格？",
                    hintVi = "Nhân viên nào đủ điều kiện đăng ký làm việc tại nhà?",
                    options = listOf("剛報到一個月的軟體工程師", "任職一年的客服前線人員", "任職半年並提前於週四完成簽核的行銷專員", "常在咖啡廳免費 Wi-Fi 上傳報表的業務主管"),
                    correctIndex = 2,
                    explanationZh = "需任職滿三個月之正職員工、非試用期及非客服前線，且於前週四前完成簽核。",
                    explanationVi = "Chỉ chuyên viên marketing làm chính thức trên 3 tháng và đã duyệt trước thứ Năm."
                ),
                ReadingPassageQuestion(
                    id = "iq_c1_1_2",
                    promptZh = "遠距工作期間若遺失公務筆電，應在多久內通報？",
                    hintVi = "Nếu mất laptop công ty phải báo cáo trong bao lâu?",
                    options = listOf("2 小時內", "下班前", "24 小時內", "次週一早上"),
                    correctIndex = 0,
                    explanationZh = "備註寫明「遺失須於 2 小時內通報資安中心」。",
                    explanationVi = "Phải thông báo cho trung tâm bảo mật trong vòng 2 giờ."
                ),
                ReadingPassageQuestion(
                    id = "iq_c1_1_3",
                    promptZh = "公告中提到維持「核心在線時段（10:00–16:00）」的主要目的是什麼？",
                    hintVi = "Mục đích chính của khung giờ core-time là gì?",
                    options = listOf("節省辦公室冷氣費", "取代主管考核", "確保跨部門協作不中斷", "統計加班費"),
                    correctIndex = 2,
                    explanationZh = "內文明確指出是為了「確保跨部門協作不中斷」。",
                    explanationVi = "Nhằm đảm bảo sự phối hợp liên phòng ban không bị gián đoạn."
                )
            )
        ),
        ReadingPassageSet(
            id = "info_c1_2",
            level = TocflLevel.C1,
            titleZh = "勞工特休假與離職預告期對照表",
            titleVi = "Bảng ngày phép năm & thời hạn báo trước nghỉ việc",
            passageTypeZh = "法規對照表",
            passageTypeVi = "Bảng quy định lao động",
            infoKind = ReadingInfoKind.TABLE,
            infoHeader = "台灣勞動基準法重點摘錄（供在台工作者參考）",
            infoRows = listOf(
                ReadingInfoRow("年資 6 個月～未滿 1 年", "特休假 3 日", "離職預告期：10 日前"),
                ReadingInfoRow("年資 1 年～未滿 2 年", "特休假 7 日", "離職預告期：20 日前"),
                ReadingInfoRow("年資 2 年～未滿 3 年", "特休假 10 日", "離職預告期：20 日前"),
                ReadingInfoRow("年資 3 年以上～未滿 5 年", "特休假 14 日", "離職預告期：30 日前")
            ),
            infoFootnote = "年度終結或契約終止而未休畢之特別休假，雇主應全數折發工資，不得片面強制歸零。",
            paragraphs = listOf(
                "在台工作的外籍專業人士依法同享勞動基準法保障。特別休假之排定原則上由勞工決定，若雇主因經營急迫需求欲協商調整，亦須經勞工同意，不得逕行駁回。"
            ),
            summaryVi = "Bảng đối chiếu số ngày nghỉ phép năm và thời hạn báo trước khi nghỉ việc theo Luật Lao động Đài Loan.",
            questions = listOf(
                ReadingPassageQuestion(
                    id = "iq_c1_2_1",
                    promptZh = "在公司服務滿兩年三個月的員工，依法享有幾天特休假？提出離職須幾天前預告？",
                    hintVi = "Làm 2 năm 3 tháng được bao nhiêu ngày phép và báo trước mấy ngày?",
                    options = listOf("7 日 / 20 日", "10 日 / 20 日", "10 日 / 30 日", "14 日 / 30 日"),
                    correctIndex = 1,
                    explanationZh = "表中「年資 2 年～未滿 3 年」對應特休 10 日、離職預告期 20 日前。",
                    explanationVi = "Từ đủ 2 đến dưới 3 năm: 10 ngày phép, báo trước 20 ngày."
                ),
                ReadingPassageQuestion(
                    id = "iq_c1_2_2",
                    promptZh = "關於年度結束時尚未休完的特休假，雇主應如何處理？",
                    hintVi = "Ngày phép chưa dùng hết cuối năm phải xử lý thế nào?",
                    options = listOf("強制歸零", "一律折發工資", "僅限保留兩天", "由主管決定是否作廢"),
                    correctIndex = 1,
                    explanationZh = "備註寫明未休畢之特休「雇主應全數折發工資，不得片面強制歸零」。",
                    explanationVi = "Chủ sử dụng lao động bắt buộc phải quy đổi thành tiền lương."
                ),
                ReadingPassageQuestion(
                    id = "iq_c1_2_3",
                    promptZh = "下列關於排定特休假的敘述何者正確？",
                    hintVi = "Câu nào đúng về việc sắp xếp ngày phép năm?",
                    options = listOf("僅能由公司統一安排", "外籍員工不適用此規定", "原則由勞工決定，調整須經雙方協商同意", "主管有權直接駁回所有請假"),
                    correctIndex = 2,
                    explanationZh = "段落指出「原則上由勞工決定，欲協商調整亦須經勞工同意」。",
                    explanationVi = "Nguyên tắc do người lao động quyết định, muốn đổi phải thỏa thuận."
                )
            )
        )
    )

    private val c2 = listOf(
        ReadingPassageSet(
            id = "info_c2_1",
            level = TocflLevel.C2,
            titleZh = "淨零碳排放企業評鑑指標摘要",
            titleVi = "Tóm tắt chỉ số đánh giá phát thải ròng bằng không",
            passageTypeZh = "政策研究摘要",
            passageTypeVi = "Tóm tắt báo cáo chính sách",
            infoKind = ReadingInfoKind.TABLE,
            infoHeader = "2025 產業減碳轉型評核權重表",
            infoRows = listOf(
                ReadingInfoRow("範疇一／二碳盤查透明度 (35%)", "須經第三方認證機構查驗", "未揭露者總分逕列丙等以下"),
                ReadingInfoRow("再生能源使用佔比 (30%)", "目標較基準年提升 12% 以上", "綠電憑證得折抵部分比例"),
                ReadingInfoRow("供應鏈協作與減碳輔導 (20%)", "協助至少十家下游廠商導入能源管理", "著重中小企業技術移轉"),
                ReadingInfoRow("循環經濟與廢棄物減量 (15%)", "包材回收率及製程廢熱再利用", "採五年滾動式修正標準")
            ),
            infoFootnote = "評核達甲等以上企業，得優先申請低利轉型融資及政府綠色採購資格。",
            paragraphs = listOf(
                "評論指出，過去多數企業傾向將減碳視為公關形象成本，然而隨著歐盟碳邊境調整機制上路，未能建立可追溯碳足跡的出口商將面臨實質關稅壁壘。此次新評核指標旨在導引資本流向具備實質技術革新能力之業者，而非流於表面口號的「漂綠」行為。"
            ),
            summaryVi = "Bảng trọng số đánh giá chuyển đổi giảm carbon và bình luận về áp lực CBAM cũng như chống 'tẩy xanh' (greenwashing).",
            questions = listOf(
                ReadingPassageQuestion(
                    id = "iq_c2_1_1",
                    promptZh = "文中所謂「漂綠」行為最接近下列何者？",
                    hintVi = "Hành vi 'tẩy xanh' (greenwashing) mang ý nghĩa gì?",
                    options = listOf("實際投資再生能源設備", "只喊環保口號卻無實質減碳作為", "協助下游廠商技術升級", "委託第三方機構查驗碳盤查"),
                    correctIndex = 1,
                    explanationZh = "內文對比「具備實質技術革新能力之業者」與「流於表面口號的『漂綠』行為」。",
                    explanationVi = "Chỉ là khẩu hiệu bề nổi về môi trường chứ không hành động thực chất."
                ),
                ReadingPassageQuestion(
                    id = "iq_c2_1_2",
                    promptZh = "哪一項評核指標佔總權重最高，且未揭露會影響整體等第？",
                    hintVi = "Chỉ số nào chiếm trọng số cao nhất?",
                    options = listOf("循環經濟與廢棄物減量", "供應鏈協作與減碳輔導", "再生能源使用佔比", "範疇一／二碳盤查透明度"),
                    correctIndex = 3,
                    explanationZh = "表首項目佔 35%，且註明未揭露者總分逕列丙等以下。",
                    explanationVi = "Minh bạch kiểm kê khí thải phạm vi 1 & 2 chiếm 35%."
                ),
                ReadingPassageQuestion(
                    id = "iq_c2_1_3",
                    promptZh = "為什麼作者認為企業現在無法再把減碳當成單純的公關成本？",
                    hintVi = "Vì sao doanh nghiệp không thể coi giảm carbon chỉ là chi phí PR?",
                    options = listOf("因為政府取消所有稅收", "因為缺乏員工同意", "因為國際碳關稅機制已造成實質出口門檻", "因為綠電已經完全免費"),
                    correctIndex = 2,
                    explanationZh = "文中指出隨著歐盟碳邊境調整機制上路，出口商將面臨實質關稅壁壘。",
                    explanationVi = "Cơ chế điều chỉnh biên giới carbon (CBAM) tạo ra rào cản thuế quan thực tế."
                )
            )
        ),
        ReadingPassageSet(
            id = "info_c2_2",
            level = TocflLevel.C2,
            titleZh = "博物館特展借展與智慧財產權聲明",
            titleVi = "Tuyên bố mượn hiện vật & sở hữu trí tuệ bảo tàng",
            passageTypeZh = "法務公告",
            passageTypeVi = "Thông báo pháp lý",
            infoKind = ReadingInfoKind.NOTICE,
            infoHeader = "故宮級文物特展 • 參觀暨圖像授權規範",
            infoRows = listOf(
                ReadingInfoRow("攝影規定", "全面開放無閃光燈個人非營利拍攝", "惟「海外借展標記區」絕對禁止攝影"),
                ReadingInfoRow("商業授權", "嚴禁將展件影像用於文創商品或 AI 訓練", "違反者須負民事損害賠償與下架責任"),
                ReadingInfoRow("典藏引用", "學術研究引用須註明館藏編號與出處", "不得任意裁切變形致損及原作意涵"),
                ReadingInfoRow("申訴窗口", "授權爭議請於事實發生 15 日內具函提出", "由法務及典藏委員會合議覆核")
            ),
            infoFootnote = "本規範同時適用實體展廳及線上虛擬導覽平台所公開之高解析度圖檔。",
            paragraphs = listOf(
                "近年生成式人工智慧迅速普及，博物館界在「開放近用」與「著作權及文化倫理保護」間面臨前所未見的張力。本館此次修訂聲明，旨在確保大眾仍能自由親近人類共同文化遺產之餘，亦防杜未經同意之商業挪用與脈絡曲解。"
            ),
            summaryVi = "Quy định pháp lý của bảo tàng về chụp ảnh không đèn flash, cấm dùng ảnh hiện vật huấn luyện AI thương mại và cân bằng giữa mở cửa công chúng với bảo hộ văn hóa.",
            questions = listOf(
                ReadingPassageQuestion(
                    id = "iq_c2_2_1",
                    promptZh = "根據本聲明，下列哪一項行為是被允許的？",
                    hintVi = "Hành vi nào dưới đây được phép thực hiện?",
                    options = listOf("用無閃光燈手機拍攝一般常設展件留念", "將線上高解析圖檔輸入 AI 模型做商業訓練", "未經同意拍攝海外借展區文物", "把館藏圖片印在馬克杯上販售"),
                    correctIndex = 0,
                    explanationZh = "「全面開放無閃光燈個人非營利拍攝」，但排除海外借展區及任何商業/AI 訓練用途。",
                    explanationVi = "Được chụp ảnh cá nhân phi thương mại không bật đèn flash ở khu thường trực."
                ),
                ReadingPassageQuestion(
                    id = "iq_c2_2_2",
                    promptZh = "本規範中提到修訂聲明的核心考量是什麼？",
                    hintVi = "Mục tiêu cốt lõi khi sửa đổi tuyên bố này là gì?",
                    options = listOf("提高門票價格", "在文化開放近用與防止商業挪用／曲解間取得平衡", "完全禁止任何學術研究引用", "關閉線上虛擬導覽平台"),
                    correctIndex = 1,
                    explanationZh = "內文明確表達需平衡「開放近用」與「著作權及文化倫理保護」。",
                    explanationVi = "Cân bằng giữa quyền tiếp cận tự do và bảo vệ bản quyền/đạo đức văn hóa."
                ),
                ReadingPassageQuestion(
                    id = "iq_c2_2_3",
                    promptZh = "學術論文引用博物館圖檔時，下列哪項要求必須遵守？",
                    hintVi = "Khi trích dẫn học thuật phải tuân thủ yêu cầu nào?",
                    options = listOf("不需標記出處", "須註明館藏編號與出處且不得任意裁切曲解", "必須先付高額商業授權金", "只能在實體展廳口頭說明"),
                    correctIndex = 1,
                    explanationZh = "典藏引用欄規定：「須註明館藏編號與出處，不得任意裁切變形致損及原作意涵」。",
                    explanationVi = "Phải ghi rõ mã lưu trữ, nguồn gốc và không cắt xén làm sai lệch ý nghĩa."
                )
            )
        )
    )
}
