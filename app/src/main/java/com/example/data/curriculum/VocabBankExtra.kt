package com.example.data.curriculum

import com.example.data.model.TocflLevel
import com.example.data.model.VocabItem

object VocabBankExtra {

    private data class Seed(
        val word: String,
        val pinyin: String,
        val zhuyin: String,
        val pos: String,
        val meaningVi: String,
        val noteZh: String,
        val exZh: String,
        val exVi: String
    )

    private fun buildItems(level: TocflLevel, prefix: String, seeds: List<Seed>): List<VocabItem> =
        seeds.mapIndexed { i, s ->
            VocabItem(
                id = "${prefix}_${i + 1}",
                level = level,
                lessonId = "bank_${level.code.lowercase()}",
                word = s.word,
                pinyin = s.pinyin,
                zhuyin = s.zhuyin,
                partOfSpeech = s.pos,
                meaningVi = s.meaningVi,
                noteZh = s.noteZh,
                exampleZh = s.exZh,
                examplePinyin = "",
                exampleVi = s.exVi
            )
        }

    val allExtraWords: List<VocabItem> =
        a2Extra + b1Extra + b2Extra + c1Extra + c2Extra

    private val a2Extra: List<VocabItem>
        get() = buildItems(
            TocflLevel.A2,
            "vbe_a2",
            listOf(
                Seed("掛號", "guàhào", "ㄍㄨㄚˋ ㄏㄠˋ", "動", "Đăng ký khám bệnh / Gửi bảo đảm", "診所掛號。", "我先打電話去診所掛號。", "Tôi gọi phòng khám đăng ký trước."),
                Seed("健保卡", "jiànbǎokǎ", "ㄐㄧㄢˋ ㄅㄠˇ ㄎㄚˇ", "名", "Thẻ bảo hiểm y tế Đài Loan", "就醫必備。", "看醫生記得要帶健保卡。", "Đi khám bác sĩ nhớ mang thẻ bảo hiểm."),
                Seed("藥局", "yàojú", "ㄧㄠˋ ㄐㄩˊ", "名", "Hiệu thuốc", "社區藥局。", "這附近哪裡有開到晚上的藥局？", "Gần đây có hiệu thuốc nào mở đến tối?"),
                Seed("退燒", "tuìshāo", "ㄊㄨㄟˋ ㄕㄠ", "動", "Hạ sốt", "退燒藥。", "吃完藥休息一下，已經退燒了。", "Uống thuốc nghỉ một chút thì đã hạ sốt."),
                Seed("發燒", "fāshāo", "ㄈㄚ ㄕㄠ", "動", "Bị sốt", "量體溫。", "小孩有點發燒，先別去上學。", "Bé hơi sốt, tạm thời đừng đi học."),
                Seed("感冒", "gǎnmào", "ㄍㄢˇ ㄇㄠˋ", "動・名", "Cảm cúm", "多喝溫水。", "變天了，小心別感冒。", "Trời trở lạnh, cẩn thận kẻo bị cảm."),
                Seed("過敏", "guòmǐn", "ㄍㄨㄛˋ ㄇㄧㄣˇ", "動", "Dị ứng", "對海鮮過敏。", "我對花生過敏，請不要加。", "Tôi dị ứng đậu phộng, xin đừng cho vào."),
                Seed("發票", "fāpiào", "ㄈㄚ ㄆㄧㄠˋ", "名", "Hóa đơn (có quay số ở Đài Loan)", "統一發票。", "台灣的發票每兩個月可以對獎。", "Hóa đơn Đài Loan hai tháng quay thưởng một lần."),
                Seed("載具", "zàijù", "ㄗㄞˋ ㄐㄩˋ", "名", "Mã vạch lưu hóa đơn điện tử", "存載具。", "發票幫我存載具，謝謝。", "Lưu hóa đơn vào mã điện tử giúp tôi nhé."),
                Seed("外送", "wàisòng", "ㄨㄞˋ ㄙㄨㄥˋ", "動・名", "Giao đồ ăn tận nơi", "叫外送。", "下雨天懶得出門，我們叫外送吧。", "Trời mưa lười ra ngoài, mình đặt ship đồ ăn đi."),
                Seed("內用", "nèiyòng", "ㄋㄟˋ ㄩㄥˋ", "動", "Ăn uống tại quán", "內用還是外帶？", "我們兩位內用，請問坐哪裡？", "Hai người ăn tại quán, xin hỏi ngồi đâu ạ?"),
                Seed("外帶", "wàidài", "ㄨㄞˋ ㄉㄞˋ", "動", "Mang về", "外帶一杯。", "不好意思，這份餐點幫我做外帶。", "Xin lỗi, suất này gói mang về giúp tôi."),
                Seed("打包", "dǎbāo", "ㄉㄚˇ ㄅㄠ", "動", "Gói phần ăn thừa mang về", "吃不完打包。", "這些菜沒吃完，幫我打包好嗎？", "Món này ăn chưa hết, gói mang về giúp tôi nhé?"),
                Seed("訂位", "dìngwèi", "ㄉㄧㄥˋ ㄨㄟˋ", "動", "Đặt bàn", "提前訂位。", "這家店假日很滿，最好先訂位。", "Quán này cuối tuần rất đông, nên đặt bàn trước."),
                Seed("結帳", "jiézhàng", "ㄐㄧㄝˊ ㄓㄤˋ", "動", "Thanh toán / Tính tiền", "去櫃台結帳。", "麻煩幫我結帳，我要刷卡。", "Làm ơn tính tiền giúp tôi, tôi quẹt thẻ."),
                Seed("刷卡", "shuākǎ", "ㄕㄨㄚ ㄎㄚˇ", "動", "Quẹt thẻ", "刷悠遊卡。", "請問這裡可以刷信用卡嗎？", "Ở đây có quẹt thẻ tín dụng được không?"),
                Seed("找零", "zhǎolíng", "ㄓㄠˇ ㄌㄧㄥˊ", "動", "Thối tiền lẻ", "確認找零。", "付一千元，店員找零兩百五十元。", "Đưa 1000 tệ, nhân viên thối lại 250 tệ."),
                Seed("轉乘", "zhuǎnchéng", "ㄓㄨㄢˇ ㄔㄥˊ", "動", "Chuyển tuyến (tàu/xe)", "捷運轉乘。", "在忠孝復興可以轉乘文湖線。", "Ở ga Zhongxiao Fuxing có thể đổi sang tuyến Wenhu."),
                Seed("月台", "yuètái", "ㄩㄝˋ ㄊㄞˊ", "名", "Sân ga", "第二月台。", "往北的列車在第二月台候車。", "Tàu đi về hướng Bắc đợi ở sân ga số 2."),
                Seed("誤點", "wùdiǎn", "ㄨˋ ㄉㄧㄢˇ", "動", "Trễ giờ (tàu/máy bay)", "火車誤點。", "因為大雨，這班火車誤點十分鐘。", "Do mưa lớn nên chuyến tàu này trễ 10 phút."),
                Seed("準時", "zhǔnshí", "ㄓㄨㄣˇ ㄕˊ", "形", "Đúng giờ", "準時到達。", "高鐵通常非常準時。", "Tàu cao tốc Đài Loan thường rất đúng giờ."),
                Seed("駕照", "jiàzhào", "ㄐㄧㄚˋ ㄓㄠˋ", "名", "Bằng lái xe", "考駕照。", "在台灣騎機車需要有駕照。", "Đi xe máy ở Đài Loan cần có bằng lái."),
                Seed("安全帽", "ānquánmào", "ㄢ ㄑㄩㄢˊ ㄇㄠˋ", "名", "Mũ bảo hiểm", "戴安全帽。", "騎車出門一定要戴好安全帽。", "Đi xe ra ngoài nhớ đội mũ bảo hiểm cẩn thận."),
                Seed("證件", "zhèngjiàn", "ㄓㄥˋ ㄐㄧㄢˋ", "名", "Giấy tờ tùy thân", "雙證件。", "開戶的時候記得帶雙證件。", "Mở tài khoản nhớ mang theo hai loại giấy tờ."),
                Seed("居留證", "jūliúzhèng", "ㄐㄩ ㄌㄧㄡˊ ㄓㄥˋ", "名", "Thẻ cư trú (ARC)", "外僑居留證。", "居留證到期前要記得去延期。", "Nhớ đi gia hạn thẻ cư trú trước khi hết hạn."),
                Seed("匯款", "huìkuǎn", "ㄏㄨㄟˋ ㄎㄨㄢˇ", "動", "Chuyển khoản", "銀行匯款。", "我剛剛已經完成房租匯款了。", "Tôi vừa hoàn tất chuyển khoản tiền phòng rồi."),
                Seed("密碼", "mìmǎ", "ㄇㄧˋ ㄇㄚˇ", "名", "Mật khẩu", "WIFI密碼。", "請問這間咖啡廳的無線網路密碼是多少？", "Xin hỏi mật khẩu wifi quán cà phê này là gì?"),
                Seed("充電", "chōngdiàn", "ㄔㄨㄥ ㄉㄧㄢˋ", "動", "Sạc pin", "行動電源。", "我的手機快沒電了，可以借我充電嗎？", "Điện thoại tôi sắp hết pin, cho mượn sạc được không?")
            )
        )

    private val b1Extra: List<VocabItem>
        get() = buildItems(
            TocflLevel.B1,
            "vbe_b1",
            listOf(
                Seed("簽約", "qiānyuē", "ㄑㄧㄢ ㄩㄝ", "動", "Ký hợp đồng", "正式簽約。", "看完條款沒問題後，我們就可以簽約。", "Xem điều khoản ổn rồi thì mình ký hợp đồng."),
                Seed("押金", "yājīn", "ㄧㄚ ㄐㄧㄣ", "名", "Tiền đặt cọc", "兩個月押金。", "退租時房東會把押金退還給房客。", "Khi trả phòng chủ nhà sẽ hoàn lại tiền cọc."),
                Seed("管理費", "guǎnlǐfèi", "ㄍㄨㄢˇ ㄌㄧˇ ㄈㄟˋ", "名", "Phí quản lý", "含管理費。", "這間社區大樓每月要繳一千元管理費。", "Tòa chung cư này đóng phí quản lý 1000 tệ/tháng."),
                Seed("水電", "shuǐdiàn", "ㄕㄨㄟˇ ㄉㄧㄢˋ", "名", "Điện nước", "水電另計。", "租屋前要先問清楚水電怎麼算。", "Trước khi thuê cần hỏi rõ tiền điện nước tính thế nào."),
                Seed("履歷", "lǚlì", "ㄌㄩˇ ㄌㄧˋ", "名", "Hồ sơ xin việc (CV)", "投履歷。", "面試前我請學長幫我修改中文履歷。", "Trước khi phỏng vấn tôi nhờ đàn anh sửa CV tiếng Trung."),
                Seed("面試", "miànshì", "ㄇㄧㄢˋ ㄕˋ", "動・名", "Phỏng vấn", "線上面試。", "明天早上有兩場面試要參加。", "Sáng mai có hai buổi phỏng vấn cần tham gia."),
                Seed("待遇", "dàiyù", "ㄉㄞˋ ㄩˋ", "名", "Chế độ đãi ngộ / Lương thưởng", "薪資待遇。", "這間公司的福利與待遇都很不錯。", "Phúc lợi và đãi ngộ của công ty này đều tốt."),
                Seed("調薪", "tiáoxīn", "ㄊㄧㄠˊ ㄒㄧㄣ", "動", "Tăng/điều chỉnh lương", "年度調薪。", "表現優秀的員工年底有機會調薪。", "Nhân viên xuất sắc cuối năm có cơ hội tăng lương."),
                Seed("加班", "jiābān", "ㄐㄧㄚ ㄅㄢ", "動", "Tăng ca / Làm thêm giờ", "加班費。", "旺季時團隊偶爾需要加班趕專案。", "Mùa cao điểm nhóm thỉnh thoảng phải tăng ca."),
                Seed("請假", "qǐngjià", "ㄑㄧㄥˇ ㄐㄧㄚˋ", "動", "Xin nghỉ phép", "病假、事假。", "下週二我需要跟主管請半天假。", "Thứ Ba tuần sau tôi cần xin quản lý nghỉ nửa ngày."),
                Seed("補休", "bǔxiū", "ㄅㄨˇ ㄒㄧㄨ", "名・動", "Nghỉ bù", "申請補休。", "週末出差可以選擇領加班費或補休。", "Công tác cuối tuần có thể chọn tiền làm thêm hoặc nghỉ bù."),
                Seed("簡報", "jiǎnbào", "ㄐㄧㄢˇ ㄅㄠˋ", "名・動", "Bản trình bày / Thuyết trình", "做簡報。", "她準備了非常清晰的數據簡報。", "Cô ấy chuẩn bị bản trình bày số liệu rất rõ ràng."),
                Seed("提案", "tí'àn", "ㄊㄧˊ ㄢˋ", "名・動", "Đề xuất / Dự án đề nghị", "提案會議。", "這個行銷提案獲得了經理的認同。", "Đề xuất tiếp thị này được quản lý tán thành."),
                Seed("進度", "jìndù", "ㄐㄧㄣˋ ㄉㄨˋ", "名", "Tiến độ", "追蹤進度。", "我們每週開會確認專案進度。", "Hằng tuần chúng tôi họp kiểm tra tiến độ dự án."),
                Seed("延誤", "yánwù", "ㄧㄢˊ ㄨˋ", "動", "Làm chậm trễ", "延誤時間。", "零件缺貨可能會延誤出貨日期。", "Thiếu linh kiện có thể làm trễ ngày giao hàng."),
                Seed("預算", "yùsuàn", "ㄩˋ ㄙㄨㄢˋ", "名", "Ngân sách", "超出預算。", "這次旅遊要好好控制住宿預算。", "Chuyến du lịch này cần kiểm soát ngân sách khách sạn."),
                Seed("報帳", "bàozhàng", "ㄅㄠˋ ㄓㄤˋ", "動", "Thanh toán hóa đơn công ty", "保留收據報帳。", "搭高鐵出差記得留車票回來報帳。", "Đi tàu cao tốc công tác nhớ giữ vé để quyết toán."),
                Seed("折扣", "zhékòu", "ㄓㄜˊ ㄎㄡˋ", "名", "Giảm giá / Chiết khấu", "享受折扣。", "學生憑證件購票有八折折扣。", "Sinh viên xuất trình thẻ được giảm 20%."),
                Seed("售完", "shòuwán", "ㄕㄡˋ ㄨㄢˊ", "動", "Bán hết sạch", "已售完。", "不好意思，今天的招牌便當已經售完。", "Xin lỗi, cơm hộp đặc biệt hôm nay đã bán hết."),
                Seed("缺貨", "quēhuò", "ㄑㄩㄝ ㄏㄨㄛˋ", "動", "Hết hàng / Thiếu hàng", "暫時缺貨。", "這個尺寸目前暫時缺貨，下週補貨。", "Kích cỡ này hiện tạm hết hàng, tuần sau về thêm."),
                Seed("推薦", "tuījiàn", "ㄊㄨㄟ ㄐㄧㄢˋ", "動", "Giới thiệu / Tiến cử", "推薦信。", "可以推薦一間適合聚餐的餐廳嗎？", "Có thể giới thiệu quán nào hợp tụ tập ăn uống không?"),
                Seed("申辦", "shēnbàn", "ㄕㄣ ㄅㄢˋ", "動", "Đăng ký làm thủ tục", "申辦門號。", "來台灣第一週就去申辦手機門號。", "Tuần đầu đến Đài Loan đã đi đăng ký số điện thoại."),
                Seed("延期", "yánqī", "ㄧㄢˊ ㄑㄧ", "動", "Gia hạn / Dời lịch", "活動延期。", "因為颱風來襲，運動會宣布延期。", "Vì bão đến nên hội thao thông báo dời lịch."),
                Seed("取消", "qǔxiāo", "ㄑㄩˇ ㄒㄧㄠ", "動", "Hủy bỏ", "取消訂單。", "行程有變，我需要先取消飯店訂房。", "Lịch trình thay đổi, tôi cần hủy phòng khách sạn trước."),
                Seed("通知", "tōngzhī", "ㄊㄨㄥ ㄓ", "動・名", "Thông báo", "發出通知。", "有任何改動我會第一時間通知您。", "Có thay đổi gì tôi sẽ thông báo ngay cho bạn."),
                Seed("確認", "quèrèn", "ㄑㄩㄝˋ ㄖㄣˋ", "動", "Xác nhận", "再次確認。", "出發前請再確認一次護照和機票。", "Trước khi đi nhớ kiểm tra lại hộ chiếu và vé máy bay."),
                Seed("處理", "chǔlǐ", "ㄔㄨˇ ㄌㄧˇ", "動", "Xử lý", "妥善處理。", "客服已經幫我處理好退貨問題。", "CSKH đã giúp tôi xử lý xong việc trả hàng."),
                Seed("聯繫", "liánxì", "ㄌㄧㄢˊ ㄒㄧˋ", "動", "Liên hệ", "保持聯繫。", "有問題歡迎隨時用電子郵件聯繫我。", "Có vấn đề cứ liên hệ tôi qua email bất cứ lúc nào.")
            )
        )

    private val b2Extra: List<VocabItem>
        get() = buildItems(
            TocflLevel.B2,
            "vbe_b2",
            listOf(
                Seed("轉換率", "zhuǎnhuànlǜ", "ㄓㄨㄢˇ ㄏㄨㄢˋ ㄌㄩˋ", "名", "Tỷ lệ chuyển đổi", "電商指標。", "改善結帳介面有助於提升網站轉換率。", "Cải thiện giao diện thanh toán giúp tăng tỷ lệ chuyển đổi."),
                Seed("客訴", "kèsù", "ㄎㄜˋ ㄙㄨˋ", "名・動", "Khiếu nại khách hàng", "處理客訴。", "這批產品瑕疵導致本週客訴明顯增加。", "Lô hàng lỗi khiến khiếu nại tuần này tăng rõ rệt."),
                Seed("評價", "píngjià", "ㄆㄧㄥˊ ㄐㄧㄚˋ", "名・動", "Đánh giá", "五星評價。", "消費者訂房前常會參考網路評價。", "Người tiêu dùng hay xem đánh giá mạng trước khi đặt phòng."),
                Seed("口碑", "kǒubēi", "ㄎㄡˇ ㄅㄟ", "名", "Uy tín truyền miệng", "建立口碑。", "這家小店靠著好口碑開了三家分店。", "Quán nhỏ này nhờ uy tín truyền miệng mở được 3 chi nhánh."),
                Seed("策略", "cèlüè", "ㄘㄜˋ ㄌㄩㄝˋ", "名", "Chiến lược", "行銷策略。", "我們必須針對越南市場調整行銷策略。", "Cần điều chỉnh chiến lược tiếp thị cho thị trường Việt Nam."),
                Seed("競爭力", "jìngzhēnglì", "ㄐㄧㄥˋ ㄓㄥ ㄌㄧˋ", "名", "Năng lực cạnh tranh", "提升競爭力。", "具備雙語優勢能大幅提高求職競爭力。", "Có lợi thế song ngữ tăng mạnh năng lực cạnh tranh khi xin việc."),
                Seed("轉型", "zhuǎnxíng", "ㄓㄨㄢˇ ㄒㄧㄥˊ", "動", "Chuyển đổi mô hình", "數位轉型。", "越來越多傳統工廠開始推動數位轉型。", "Ngày càng nhiều nhà máy truyền thống thúc đẩy chuyển đổi số."),
                Seed("趨勢", "qūshì", "ㄑㄩ ㄕˋ", "名", "Xu hướng", "未來趨勢。", "無紙化辦公已經是全球企業的趨勢。", "Văn phòng không giấy tờ đã là xu hướng toàn cầu."),
                Seed("普及", "pǔjí", "ㄆㄨˇ ㄐㄧˊ", "動・形", "Phổ cập / Phổ biến", "高度普及。", "行動支付在台灣各大夜市已經相當普及。", "Thanh toán di động đã rất phổ biến ở các chợ đêm Đài Loan."),
                Seed("效率", "xiàolǜ", "ㄒㄧㄠˋ ㄌㄩˋ", "名", "Hiệu suất / Hiệu quả", "工作效率。", "建立標準流程能有效提升團隊效率。", "Xây dựng quy trình chuẩn giúp nâng cao hiệu suất nhóm."),
                Seed("負荷", "fùhè", "ㄈㄨˋ ㄏㄜˋ", "名・動", "Tải trọng / Gánh nặng", "身體負荷。", "長期加班會對身心造成過重負荷。", "Tăng ca dài ngày gây gánh nặng quá lớn cho sức khỏe."),
                Seed("妥協", "tuǒxié", "ㄊㄨㄛˇ ㄒㄧㄝˊ", "動", "Thỏa hiệp", "互相妥協。", "談判的藝術在於雙方找到都能妥協的底線。", "Nghệ thuật đàm phán là hai bên tìm được điểm thỏa hiệp."),
                Seed("衝突", "chōngtū", "ㄔㄨㄥ ㄊㄨˋ", "名・動", "Xung đột / Mâu thuẫn", "利益衝突。", "提前溝通能減少跨文化團隊的誤解與衝突。", "Trao đổi sớm giảm hiểu lầm và xung đột trong nhóm đa văn hóa."),
                Seed("門檻", "ménkǎn", "ㄇㄣˊ ㄎㄢˇ", "名", "Ngưỡng / Rào cản", "入門門檻。", "申請這份工作的語言門檻是華語B2。", "Ngưỡng ngôn ngữ ứng tuyển công việc này là TOCFL B2."),
                Seed("彈性", "tánxìng", "ㄊㄢˊ ㄒㄧㄥˋ", "名・形", "Linh hoạt", "彈性工時。", "許多新創公司提供彈性上下班制度。", "Nhiều startup áp dụng chế độ giờ làm linh hoạt."),
                Seed("穩健", "wěnjiàn", "ㄨㄣˇ ㄐㄧㄢˋ", "形", "Vững vàng / Ổn định", "穩健成長。", "公司在充滿變數的環境中仍維持穩健成長。", "Công ty vẫn giữ tăng trưởng ổn định giữa nhiều biến động."),
                Seed("指標", "zhǐbiāo", "ㄓˇ ㄅㄧㄠ", "名", "Chỉ số / Chỉ tiêu", "關鍵指標。", "客戶留存率是衡量服務品質的重要指標。", "Tỷ lệ giữ chân khách là chỉ số đo chất lượng dịch vụ."),
                Seed("配套", "pèitào", "ㄆㄟˋ ㄊㄠˋ", "名", "Biện pháp đồng bộ đi kèm", "配套措施。", "推出新制度前必須先規劃完整的配套措施。", "Trước khi áp dụng chế độ mới cần lập biện pháp đi kèm."),
                Seed("普及率", "pǔjílǜ", "ㄆㄨˇ ㄐㄧˊ ㄌㄩˋ", "名", "Tỷ lệ phổ cập", "網路普及率。", "東南亞的智慧型手機普及率成長迅速。", "Tỷ lệ phổ cập smartphone ở Đông Nam Á tăng nhanh."),
                Seed("永續", "yǒngxù", "ㄩㄥˇ ㄒㄩˋ", "形", "Bền vững", "永續發展。", "企業越來越重視環保與永續經營。", "Doanh nghiệp ngày càng chú trọng môi trường và kinh doanh bền vững."),
                Seed("減碳", "jiǎntàn", "ㄐㄧㄢˇ ㄊㄢˋ", "動", "Giảm phát thải carbon", "淨零減碳。", "搭乘大眾運輸是最容易實踐的減碳行動。", "Đi giao thông công cộng là hành động giảm carbon dễ nhất."),
                Seed("資源", "zīyuán", "ㄗ ㄩㄢˊ", "名", "Tài nguyên / Nguồn lực", "分配資源。", "如何合理分配有限資源是一項管理難題。", "Phân bổ hợp lý nguồn lực hữu hạn là bài toán quản trị."),
                Seed("風險", "fēngxiǎn", "ㄈㄥ ㄒㄧㄢˇ", "名", "Rủi ro", "降低風險。", "投資前一定要評估自己能承受的風險。", "Trước khi đầu tư cần đánh giá mức rủi ro chịu được."),
                Seed("保障", "bǎozhàng", "ㄅㄠˇ ㄓㄤˋ", "動・名", "Bảo đảm / Che chở", "權益保障。", "簽訂書面合約對雙方都有保障。", "Ký hợp đồng bằng văn bản bảo đảm quyền lợi hai bên."),
                Seed("透明", "tòumíng", "ㄊㄡˋ ㄇㄧㄥˊ", "形", "Minh bạch / Trong suốt", "資訊透明。", "公開價格與服務條款能贏得顧客信任。", "Công khai giá và điều khoản giúp lấy lòng tin khách hàng."),
                Seed("評估", "pínggū", "ㄆㄧㄥˊ ㄍㄨ", "動・名", "Đánh giá / Thẩm định", "可行性評估。", "專案啟動前需要完成成本效益評估。", "Trước khi triển khai cần đánh giá chi phí hiệu quả."),
                Seed("關鍵", "guānjiàn", "ㄍㄨㄢ ㄐㄧㄢˋ", "名・形", "Then chốt / Chìa khóa", "關鍵因素。", "持續練習聽力是通過檢定的關鍵。", "Luyện nghe đều đặn là chìa khóa vượt qua kỳ thi."),
                Seed("呼籲", "hūyù", "ㄏㄨ ㄩˋ", "動", "Kêu gọi", "公開呼籲。", "專家呼籲民眾提高警覺防範網路詐騙。", "Chuyên gia kêu gọi người dân cảnh giác lừa đảo trực tuyến.")
            )
        )

    private val c1Extra: List<VocabItem>
        get() = buildItems(
            TocflLevel.C1,
            "vbe_c1",
            listOf(
                Seed("同溫層", "tóngwēncéng", "ㄊㄨㄥˊ ㄨㄣ ㄘㄥˊ", "名", "Buồng vang thông tin (cùng quan điểm)", "社群媒體詞彙。", "長期待在同溫層會讓人忽略社會的多元聲音。", "Ở lâu trong buồng vang khiến ta bỏ qua tiếng nói đa chiều."),
                Seed("繭房", "jiǎnfáng", "ㄐㄧㄢˇ ㄈㄤˊ", "名", "Cái kén (thông tin)", "資訊繭房。", "主動閱讀不同立場的媒體有助於突破資訊繭房。", "Đọc báo đa góc nhìn giúp phá vỡ cái kén thông tin."),
                Seed("護城河", "hùchénghé", "ㄏㄨˋ ㄔㄥˊ ㄏㄜˊ", "名", "Con hào bảo vệ (lợi thế cạnh tranh bền)", "商業比喻。", "技術專利與品牌信任共同築起企業的護城河。", "Bằng sáng chế và uy tín tạo nên lợi thế bền vững."),
                Seed("銀髮", "yínfà", "ㄧㄣˊ ㄈㄚˋ", "名・形", "Người cao tuổi (tóc bạc)", "銀髮經濟。", "隨著人口老化，銀髮照護產業需求日增。", "Dân số già khiến nhu cầu chăm sóc người cao tuổi tăng."),
                Seed("萎縮", "wēisuō", "ㄨㄟ ㄙㄨㄛ", "動", "Suy giảm / Co hẹp", "市場萎縮。", "面對傳統市場萎縮，業者必須尋找新藍海。", "Trước thị trường cũ thu hẹp, doanh nghiệp cần tìm hướng mới."),
                Seed("棘手", "jíshǒu", "ㄐㄧˊ ㄕㄡˇ", "形", "Hóc búa / Khó xử lý", "棘手問題。", "產權分散是老屋都更最棘手的障礙。", "Sở hữu phân tán là trở ngại hóc búa nhất khi cải tạo nhà cổ."),
                Seed("匱乏", "kuìfá", "ㄎㄨㄟˋ ㄈㄚˊ", "形・動", "Thiếu thốn trầm trọng", "資金匱乏。", "偏鄉學校常面臨師資與設備匱乏的困境。", "Trường vùng sâu hay thiếu hụt giáo viên và thiết bị."),
                Seed("脈絡", "màiluò", "ㄇㄞˋ ㄌㄨㄛˋ", "名", "Mạch lạc / Bối cảnh lịch sử", "歷史脈絡。", "理解政策爭論必須放回當時的歷史脈絡中檢視。", "Hiểu tranh luận chính sách cần đặt trong bối cảnh lịch sử."),
                Seed("合規", "héguī", "ㄏㄜˊ ㄍㄨㄟ", "形・動", "Tuân thủ quy định pháp lý", "法規合規。", "跨國企業必須投入足夠資源以確保資安合規。", "Doanh nghiệp đa quốc gia cần đảm bảo tuân thủ an ninh mạng."),
                Seed("重組", "chóngzǔ", "ㄔㄨㄥˊ ㄗㄨˇ", "動", "Tái cơ cấu / Sắp xếp lại", "供應鏈重組。", "全球供應鏈重組帶動東南亞製造業快速成長。", "Tái cơ cấu chuỗi cung ứng thúc đẩy sản xuất Đông Nam Á."),
                Seed("契機", "qìjī", "ㄑㄧˋ ㄐㄧ", "名", "Thời cơ / Bước ngoặt", "轉型契機。", "危機往往同時蘊含產業升級的契機。", "Khủng hoảng thường ẩn chứa cơ hội nâng cấp ngành."),
                Seed("蘊含", "yùnhán", "ㄩㄣˋ ㄏㄢˊ", "動", "Ẩn chứa / Hàm chứa", "蘊含價值。", "這段古老歌謠蘊含著豐富的族群記憶。", "Bài dân ca cổ này ẩn chứa ký ức tộc người phong phú."),
                Seed("門可羅雀", "mén kě luó què", "ㄇㄣˊ ㄎㄜˇ ㄌㄨㄛˊ ㄑㄩㄝˋ", "成語", "Vắng tanh như chùa bà Đanh", "書面形容。", "若缺乏內容特色，場館熱潮過後難免門可羅雀。", "Thiếu bản sắc riêng, địa điểm sau cơn sốt dễ vắng tanh."),
                Seed("立竿見影", "lì gān jiàn yǐng", "ㄌㄧˋ ㄍㄢ ㄐㄧㄢˋ ㄧㄥˇ", "成語", "Có hiệu quả tức thì", "評論常用。", "制度改革往往無法立竿見影，需要長期投入。", "Cải cách thể chế khó có hiệu quả tức thì, cần đầu tư dài hạn."),
                Seed("未雨綢繆", "wèi yǔ chóu móu", "ㄨㄟˋ ㄩˇ ㄔㄡˊ ㄇㄡˊ", "成語", "Phòng xa khi trời chưa mưa", "管理與風險。", "面對氣候極端化，基礎建設更須未雨綢繆。", "Trước khí hậu cực đoan, hạ tầng càng phải chuẩn bị sớm."),
                Seed("循序漸進", "xúnxù jiànjìn", "ㄒㄩㄣˊ ㄒㄩˋ ㄐㄧㄢˋ ㄐㄧㄣˋ", "成語", "Từng bước một có trình tự", "學習策略。", "語言學習講究循序漸進，切忌急於求成。", "Học ngôn ngữ cần từng bước một, chớ nóng vội."),
                Seed("折衷", "zhézhōng", "ㄓㄜˊ ㄓㄨㄥ", "動・形", "Trung hòa / Dung hòa", "折衷方案。", "雙方經過多輪磋商，終於達成折衷方案。", "Sau nhiều vòng đàm phán, hai bên đạt phương án dung hòa."),
                Seed("問責", "wènzé", "ㄨㄣˋ ㄗㄜˊ", "動", "Truy cứu trách nhiệm giải trình", "公共治理。", "透明的問責機制能防止公共資源遭到濫用。", "Cơ chế giải trình minh bạch giúp ngăn lạm dụng nguồn lực công."),
                Seed("緩衝", "huǎnchōng", "ㄏㄨㄢˇ ㄔㄨㄥ", "名・動", "Vùng đệm / Giảm xóc", "緩衝期。", "新法上路前建議先給予業界三個月緩衝期。", "Trước khi luật mới có hiệu lực nên cho doanh nghiệp 3 tháng đệm."),
                Seed("催化", "cuīhuà", "ㄘㄨㄟ ㄏㄨㄚˋ", "動", "Xúc tác / Thúc đẩy nhanh", "催化效果。", "政策補助對電動車市場起到了催化作用。", "Trợ cấp chính sách đóng vai trò xúc tác cho xe điện."),
                Seed("檢驗", "jiǎnyàn", "ㄐㄧㄢˇ ㄧㄢˋ", "動・名", "Kiểm chứng / Kiểm tra", "市場檢驗。", "任何口號都必須接受時間與實務的檢驗。", "Mọi khẩu hiệu đều cần vượt qua phép thử của thời gian."),
                Seed("界定", "jièdìng", "ㄐㄧㄝˋ ㄉㄧㄥˋ", "動", "Xác định ranh giới / Định nghĩa", "界定範圍。", "合作前應明確界定各部門的權責範圍。", "Trước khi hợp tác cần xác định rõ phạm vi quyền hạn."),
                Seed("對立", "duìlì", "ㄉㄨㄟˋ ㄌㄧˋ", "動・形", "Đối lập", "社會對立。", "理性對話是化解群體對立的必要途徑。", "Đối thoại lý tính là cách cần thiết hóa giải đối lập."),
                Seed("萎靡", "wěimǐ", "ㄨㄟˇ ㄇㄧˇ", "形", "Ủ rũ / Trì trệ", "景氣萎靡。", "全球景氣萎靡時，現金流管理尤為重要。", "Khi kinh tế trì trệ, quản trị dòng tiền càng quan trọng.")
            )
        )

    private val c2Extra: List<VocabItem>
        get() = buildItems(
            TocflLevel.C2,
            "vbe_c2",
            listOf(
                Seed("異質", "yìzhì", "ㄧˋ ㄓˋ", "形", "Dị biệt / Khác chất", "文化異質性。", "保留原作的異質性是異化翻譯的核心精神。", "Giữ tính dị biệt của nguyên tác là tinh thần dịch ngoại hóa."),
                Seed("肌理", "jīlǐ", "ㄐㄧ ㄌㄧˇ", "名", "Kết cấu / Chất liệu tinh tế", "語言肌理。", "散文的美感在於文字細膩的節奏與肌理。", "Vẻ đẹp tản văn nằm ở nhịp điệu và chất liệu ngôn từ tinh tế."),
                Seed("晦澀", "huìsè", "ㄏㄨㄟˋ ㄙㄜˋ", "形", "Tối nghĩa / Khó hiểu", "文風晦澀。", "學術寫作應力求清晰，避免過度晦澀。", "Văn học thuật nên rõ ràng, tránh tối nghĩa khó hiểu."),
                Seed("靈動", "língdòng", "ㄌㄧㄥˊ ㄉㄨㄥˋ", "形", "Linh hoạt sống động", "氣韻靈動。", "好的譯文兼顧了精確度與語言的靈動感。", "Bản dịch tốt dung hòa giữa độ chính xác và nét sống động."),
                Seed("釜底抽薪", "fǔ dǐ chōu xīn", "ㄈㄨˇ ㄉㄧˇ ㄔㄡ ㄒㄧㄣ", "成語", "Rút củi dưới đáy nồi (giải quyết tận gốc)", "政策辯論。", "要根治網路詐騙，必須從金流與通訊源頭釜底抽薪。", "Muốn dẹp tận gốc lừa đảo mạng cần chặt từ nguồn dòng tiền."),
                Seed("粉飾太平", "fěnshì tàipíng", "ㄈㄣˇ ㄕˋ ㄊㄞˋ ㄆㄧㄥˊ", "成語", "Tô hồng thực trạng để che giấu vấn đề", "批判用語。", "只報喜不報憂的報告不過是粉飾太平罷了。", "Báo cáo chỉ nêu tin vui mà giấu khuyết điểm chỉ là tô hồng."),
                Seed("蕩然無存", "dàngrán wúcún", "ㄉㄤˋ ㄖㄢˊ ㄨˊ ㄘㄨㄣˊ", "成語", "Biến mất hoàn toàn không còn dấu vết", "書面評論。", "數十年的城市改建讓原有的水圳景觀蕩然無存。", "Quá trình cải tạo đô thị khiến cảnh quan kênh rạch xưa biến mất."),
                Seed("燃眉之急", "ránméi zhī jí", "ㄖㄢˊ ㄇㄟˊ ㄓ ㄐㄧˊ", "成語", "Tình thế cấp bách như lửa cháy lông mày", "時事常見。", "紓困貸款暫時解了小微企業的燃眉之急。", "Gói vay hỗ trợ tạm giải cơn cấp bách của doanh nghiệp nhỏ."),
                Seed("謬誤", "miùwù", "ㄇㄧㄡˋ ㄨˋ", "名", "Sai lầm / Ngụy biện", "邏輯謬誤。", "論證時須避開將相關當因果的邏輯謬誤。", "Lập luận cần tránh sai lầm coi tương quan là nhân quả."),
                Seed("非黑即白", "fēi hēi jí bái", "ㄈㄟ ㄏㄟ ㄐㄧˊ ㄅㄞˊ", "成語", "Tư duy nhị nguyên trắng đen tuyệt đối", "思辨詞彙。", "複雜的公共議題不宜以非黑即白的方式簡化。", "Vấn đề công phức tạp không nên đơn giản hóa trắng đen."),
                Seed("層累", "cénglěi", "ㄘㄥˊ ㄌㄟˇ", "名・動", "Tích tụ theo từng lớp lịch sử", "城市層累。", "老街展現出跨時代文化交融的層累痕跡。", "Phố cổ thể hiện dấu tích tích tụ giao thoa nhiều thời đại."),
                Seed("皮相", "píxiàng", "ㄆㄧˊ ㄒㄧㄤˋ", "名", "Vẻ bề ngoài hời hợt", "僅存皮相。", "古蹟修復不應流於皮相，而須顧及人文內涵。", "Trùng tu di tích không nên chỉ dừng ở lớp vỏ bên ngoài."),
                Seed("汰弱留強", "tài ruò liú qiáng", "ㄊㄞˋ ㄖㄨㄛˋ ㄌㄧㄡˊ ㄑㄧㄤˊ", "成語", "Đào thải yếu giữ lại mạnh", "經濟論述。", "過度保護可能阻礙市場自然的汰弱留強機制。", "Bảo hộ quá mức dễ cản trở cơ chế đào thải tự nhiên."),
                Seed("門戶洞開", "ménhù dòngkāi", "ㄇㄣˊ ㄏㄨˋ ㄉㄨㄥˋ ㄎㄞ", "成語", "Cửa ngõ mở toang không phòng bị", "資安比喻。", "欠缺權限控管的系統宛如門戶洞開，極易遭駭。", "Hệ thống thiếu phân quyền dễ bị tấn công như nhà mở toang."),
                Seed("坐立難安", "zuò lì nán ān", "ㄗㄨㄛˋ ㄌㄧˋ ㄋㄢˊ ㄢ", "成語", "Đứng ngồi không yên", "心理描寫。", "習慣時刻滑手機的人，一旦斷網便會坐立難安。", "Người quen lướt điện thoại sẽ bồn chồn khi mất mạng."),
                Seed("流於", "liúyú", "ㄌㄧㄡˊ ㄩˊ", "動", "Sa vào / Trở nên (theo hướng tiêu cực)", "流於形式。", "會議若無具體結論，最後往往流於形式。", "Cuộc họp thiếu kết luận cụ thể dễ sa vào hình thức."),
                Seed("嗤之以鼻", "chī zhī yǐ bí", "ㄔ ㄓ ㄧˇ ㄅㄧˊ", "成語", "Khinh bỉ / Coi thường", "態度描寫。", "他對這類毫無根據的謠言一向嗤之以鼻。", "Ông ấy luôn coi thường những tin đồn vô căn cứ."),
                Seed("相濡以沫", "xiāng rú yǐ mò", "ㄒㄧㄤ ㄖㄨˊ ㄧˇ ㄇㄛˋ", "成語", "Nương tựa giúp nhau lúc hoạn nạn", "典故成語。", "災後社區居民相濡以沫，共同重建家園。", "Cư dân tương trợ lẫn nhau sau thiên tai để xây lại nhà cửa."),
                Seed("毋庸置疑", "wúyōng zhìyí", "ㄨˊ ㄩㄥ ㄓˋ ㄧˊ", "成語", "Không thể nghi ngờ / Hiển nhiên", "議論文起承。", "多元文化共存對台灣社會的貢獻毋庸置疑。", "Đóng góp của sự đa văn hóa cho Đài Loan là điều hiển nhiên."),
                Seed("相輔相成", "xiāngfǔ xiāngchéng", "ㄒㄧㄤ ㄈㄨˇ ㄒㄧㄤ ㄔㄥˊ", "成語", "Bổ trợ và nâng đỡ lẫn nhau", "平衡論述。", "經濟成長與環境保護理應相輔相成。", "Tăng trưởng kinh tế và bảo vệ môi trường cần bổ trợ lẫn nhau."),
                Seed("見仁見智", "jiàn rén jiàn zhì", "ㄐㄧㄢˋ ㄖㄣˊ ㄐㄧㄢˋ ㄓˋ", "成語", "Mỗi người một góc nhìn khác nhau", "客觀討論。", "這部電影的結局好壞，觀眾之間見仁見智。", "Kết thúc bộ phim hay hay dở tùy góc nhìn từng khán giả."),
                Seed("剖析", "pōuxī", "ㄆㄡ ㄒㄧ", "動", "Mổ xẻ phân tích sâu sắc", "深度評論。", "社論逐層剖析了少子化背後的結構性成因。", "Bài xã luận phân tích từng lớp nguyên nhân giảm sinh."),
                Seed("磋商", "cuōshāng", "ㄘㄨㄛ ㄕㄤ", "動", "Thương lượng / Hiệp thương", "外交談判。", "兩國代表就關稅細節進行了長達兩日的磋商。", "Đại diện hai nước hiệp thương hai ngày về chi tiết thuế quan."),
                Seed("紓緩", "shūhuǎn", "ㄕㄨ ㄏㄨㄢˇ", "動", "Giảm bớt / Xoa dịu áp lực", "紓緩壓力。", "增設公共托育據點有助於紓緩雙薪家庭負擔。", "Tăng điểm giữ trẻ công giúp giảm gánh nặng gia đình hai nguồn thu.")
            )
        )
}
