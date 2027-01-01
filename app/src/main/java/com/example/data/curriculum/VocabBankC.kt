package com.example.data.curriculum

import com.example.data.model.TocflLevel
import com.example.data.model.VocabItem

/**
 * High-frequency SC-TOP TOCFL Band C (C1 & C2) vocabulary bank.
 */
object VocabBankC {

    private data class Seed(
        val word: String,
        val pinyin: String,
        val zhuyin: String,
        val pos: String,
        val meaningVi: String,
        val noteZh: String,
        val exampleZh: String,
        val exampleVi: String
    )

    private fun buildItems(level: TocflLevel, prefix: String, rows: List<Seed>): List<VocabItem> =
        rows.mapIndexed { idx, r ->
            VocabItem(
                id = "${prefix}_${idx + 1}",
                level = level,
                lessonId = "${level.code.lowercase()}_bank",
                word = r.word,
                pinyin = r.pinyin,
                zhuyin = r.zhuyin,
                partOfSpeech = r.pos,
                meaningVi = r.meaningVi,
                noteZh = r.noteZh,
                exampleZh = r.exampleZh,
                examplePinyin = r.pinyin,
                exampleVi = r.exampleVi
            )
        }

    val c1Words: List<VocabItem> = buildItems(
        TocflLevel.C1, "vb_c1", listOf(
            Seed("審慎", "shěnshèn", "ㄕㄣˇ ㄕㄣˋ", "形", "Thận trọng, chín chắn", "審慎評估。", "投資前應審慎評估市場風險。", "Trước khi đầu tư cần đánh giá rủi ro thận trọng."),
            Seed("釐清", "líqīng", "ㄌㄧˊ ㄑㄧㄥ", "動", "Làm sáng tỏ / Phân định rõ", "釐清爭議。", "會議首要目標是釐清雙方權責。", "Mục tiêu đầu tiên là làm rõ trách nhiệm hai bên."),
            Seed("綜觀", "zōngguān", "ㄗㄨㄥ ㄍㄨㄢ", "動", "Nhìn tổng quan", "綜觀全局。", "綜觀全局，此案仍具高度可行性。", "Nhìn tổng thể, dự án vẫn rất khả thi."),
            Seed("涵蓋", "hángài", "ㄏㄢˊ ㄍㄞˋ", "動", "Bao quát / Bao gồm", "涵蓋各領域。", "這份報告涵蓋經濟與社會層面。", "Báo cáo này bao quát cả kinh tế lẫn xã hội."),
            Seed("衍生", "yǎnshēng", "ㄧㄢˇ ㄕㄥ", "動", "Phát sinh / Sinh ra hệ lụy", "衍生問題。", "遠距工作也衍生出新的管理挑戰。", "Làm từ xa cũng phát sinh thách thức quản lý mới."),
            Seed("延宕", "yándàng", "ㄧㄢˊ ㄉㄤˋ", "動", "Trì hoãn / Kéo dài chậm trễ", "工程延宕。", "缺工問題導致捷運工程多次延宕。", "Thiếu nhân lực khiến công trình MRT chậm tiến độ."),
            Seed("迥異", "jiǒngyì", "ㄐㄩㄥˇ ㄧˋ", "形", "Khác biệt rõ rệt", "風格迥異。", "兩地建築風格迥異，各具特色。", "Phong cách kiến trúc hai nơi khác biệt rõ."),
            Seed("蓬勃", "péngbó", "ㄆㄥˊ ㄅㄛˊ", "形", "Phát triển mạnh mẽ", "蓬勃發展。", "當地電商產業正蓬勃發展。", "Ngành thương mại điện tử phát triển sôi nổi."),
            Seed("剖析", "pōuxī", "ㄆㄡ ㄒㄧ", "動", "Phân tích sâu sắc", "深度剖析。", "作者逐層剖析通膨背後的結構因素。", "Tác giả phân tích sâu nguyên nhân lạm phát."),
            Seed("闡述", "chǎnshù", "ㄔㄢˇ ㄕㄨˋ", "動", "Trình bày rõ ràng (lý thuyết)", "闡述觀點。", "他在書中詳細闡述跨文化溝通理論。", "Ông ấy trình bày chi tiết lý thuyết giao tiếp."),
            Seed("摒棄", "bìngqì", "ㄅㄧㄥˋ ㄑㄧˋ", "動", "Loại bỏ / Từ bỏ (tư duy cũ)", "摒棄偏見。", "我們應摒棄刻板印象以促進對話。", "Nên từ bỏ định kiến để thúc đẩy đối thoại."),
            Seed("捍衛", "hànwèi", "ㄏㄢˋ ㄨㄟˋ", "動", "Bảo vệ kiên quyết", "捍衛權益。", "工會致力於捍衛勞工合法權益。", "Công đoàn nỗ lực bảo vệ quyền lợi người lao động."),
            Seed("賦能", "fùnéng", "ㄈㄨˋ ㄋㄥˊ", "動", "Trao quyền / Tăng năng lực", "數位賦能。", "科技工具能為中小企業賦能。", "Công nghệ giúp nâng cao năng lực doanh nghiệp nhỏ."),
            Seed("彌補", "míbǔ", "ㄇㄧˊ ㄅㄨˇ", "動", "Bù đắp", "彌補缺口。", "自動化設備可部分彌補人力缺口。", "Tự động hóa bù đắp phần nào thiếu nhân lực."),
            Seed("凸顯", "tūxiǎn", "ㄊㄨ ㄒㄧㄢˇ", "動", "Làm nổi bật / Phơi bày", "凸顯問題。", "這次疫情凸顯遠距醫療的重要性。", "Đợt dịch làm nổi bật vai trò y tế từ xa."),
            Seed("牽動", "qiāndòng", "ㄑㄧㄢ ㄉㄨㄥˋ", "動", "Tác động dây chuyền tới", "牽動全局。", "匯率變動將牽動整體出口獲利。", "Biến động tỷ giá tác động lợi nhuận xuất khẩu."),
            Seed("緩解", "huǎnjiě", "ㄏㄨㄢˇ ㄐㄧㄝˇ", "動", "Làm dịu / Giảm bớt", "緩解壓力。", "擴增班次可有效緩解通勤壅塞。", "Tăng chuyến giúp giảm ùn tắc đi lại."),
            Seed("遏止", "èzhǐ", "ㄜˋ ㄓˇ", "動", "Ngăn chặn / Chấm dứt", "遏止歪風。", "加強法規罰則以遏止網路詐騙。", "Tăng chế tài nhằm ngăn chặn lừa đảo mạng."),
            Seed("維繫", "wéixì", "ㄨㄟˊ ㄒㄧˋ", "動", "Gìn giữ / Duy trì (quan hệ)", "維繫信任。", "誠信是維繫長期合作的基石。", "Uy tín là nền tảng duy trì hợp tác dài hạn."),
            Seed("凝聚", "níngjù", "ㄋㄧㄥˊ ㄐㄩˋ", "動", "Gắn kết", "凝聚力量。", "團隊活動有助於凝聚向心力。", "Hoạt động nhóm giúp gắn kết tinh thần."),
            Seed("衡量", "héngliáng", "ㄏㄥˊ ㄌㄧㄤˊ", "動", "Cân đong đo đếm / Đánh giá", "衡量標準。", "薪資並非衡量工作的唯一標準。", "Lương không phải thước đo duy nhất."),
            Seed("籌劃", "chóuhuà", "ㄔㄡˊ ㄏㄨㄚˋ", "動", "Lập kế hoạch chuẩn bị", "籌劃活動。", "我們已開始籌劃明年的台越論壇。", "Chúng tôi đã chuẩn bị diễn đàn Đài–Việt năm sau."),
            Seed("斡旋", "wòxuán", "ㄨㄛˋ ㄒㄩㄢˊ", "動", "Trung gian hòa giải", "積極斡旋。", "經多方斡旋，雙方終於同意重啟協商。", "Qua trung gian, hai bên đồng ý đàm phán lại."),
            Seed("契機", "qìjī", "ㄑㄧˋ ㄐㄧ", "名", "Cơ hội bước ngoặt", "轉型契機。", "危機往往同時蘊含轉型契機。", "Khủng hoảng cũng ẩn chứa cơ hội chuyển mình."),
            Seed("門檻", "ménkǎn", "ㄇㄣˊ ㄎㄢˇ", "名", "Ngưỡng cửa / Điều kiện đầu vào", "進入門檻。", "這個產業的技術門檻相當高。", "Ngưỡng kỹ thuật của ngành này khá cao."),
            Seed("瓶頸", "píngjǐng", "ㄆㄧㄥˊ ㄐㄧㄥˇ", "名", "Nút thắt / Điểm nghẽn", "突破瓶頸。", "學習到中高級容易遇到表達瓶頸。", "Lên trung cao cấp dễ gặp nút thắt diễn đạt."),
            Seed("藍圖", "lántú", "ㄌㄢˊ ㄊㄨˊ", "名", "Bản thiết kế tương lai / Lộ trình", "願景藍圖。", "市府公布未來十年的交通藍圖。", "Chính quyền công bố quy hoạch giao thông 10 năm."),
            Seed("架構", "jiàgòu", "ㄐㄧㄚˋ ㄍㄡˋ", "名", "Cấu trúc / Khung hệ thống", "文章架構。", "這篇論文的架構非常嚴謹。", "Cấu trúc bài luận này rất chặt chẽ."),
            Seed("準則", "zhǔnzé", "ㄓㄨㄣˇ ㄗㄜˊ", "名", "Chuẩn mực / Quy tắc đạo đức", "行為準則。", "尊重隱私是數位時代的倫理準則。", "Tôn trọng riêng tư là chuẩn mực thời số."),
            Seed("趨勢", "qūshì", "ㄑㄩ ㄕˋ", "名", "Xu thế", "逆勢上揚。", "綠色金融已成全球投資新趨勢。", "Tài chính xanh thành xu thế đầu tư mới."),
            Seed("指標", "zhǐbiāo", "ㄓˇ ㄅㄧㄠ", "名", "Chỉ số / Tiêu chí đo", "經濟指標。", "失業率是觀察經濟的重要指標。", "Tỷ lệ thất nghiệp là chỉ số kinh tế quan trọng."),
            Seed("配套", "pèitào", "ㄆㄟˋ ㄊㄠˋ", "名・形", "Giải pháp đi kèm đồng bộ", "配套措施。", "新制上路前必須完善相關配套措施。", "Trước khi áp dụng luật mới cần giải pháp đồng bộ."),
            Seed("誘因", "yòuyīn", "ㄧㄡˋ ㄧㄣ", "名", "Động lực / Khuyến khích (chuẩn Đài Loan)", "經濟誘因。", "減稅政策為企業提供轉型誘因。", "Chính sách giảm thuế tạo động lực chuyển đổi."),
            Seed("癥結", "zhēngjié", "ㄓㄥ ㄐㄧㄝˊ", "名", "Nút thắt cốt lõi (đọc zhēng!)", "問題癥結。", "唯有找出癥結才能對症下藥。", "Tìm đúng gốc rễ mới chữa đúng bệnh."),
            Seed("隱憂", "yǐnyōu", "ㄧㄣˇ ㄧㄡ", "名", "Mối lo tiềm ẩn", "長期隱憂。", "少子化是教育體系的長期隱憂。", "Tỷ lệ sinh thấp là nỗi lo tiềm ẩn dài hạn."),
            Seed("共識", "gòngshí", "ㄍㄨㄥˋ ㄕˊ", "名", "Đồng thuận", "取得共識。", "雙方就合作期限已取得初步共識。", "Hai bên đạt đồng thuận sơ bộ về thời hạn."),
            Seed("分歧", "fēnqí", "ㄈㄣ ㄑㄧˊ", "名・形", "Bất đồng / Chia rẽ ý kiến", "意見分歧。", "專家對於政策時程仍有明顯分歧。", "Các chuyên gia vẫn bất đồng về tiến độ."),
            Seed("折衷", "zhézhōng", "ㄓㄜˊ ㄓㄨㄥ", "動・形", "Dung hòa / Trung dung", "折衷方案。", "雙方最後接受了一個折衷方案。", "Hai bên cuối cùng chấp nhận phương án dung hòa."),
            Seed("果斷", "guǒduàn", "ㄍㄨㄛˇ ㄉㄨㄢˋ", "形", "Quả quyết / Dứt khoát", "決策果斷。", "主管果斷停損，避免更大損失。", "Quản lý dứt khoát cắt lỗ tránh thiệt hại lớn."),
            Seed("審美", "shěnměi", "ㄕㄣˇ ㄇㄟˇ", "名・動", "Thẩm mỹ", "審美素養。", "藝術教育能提升大眾的審美素養。", "Giáo dục nghệ thuật nâng cao khiếu thẩm mỹ."),
            Seed("精闢", "jīngpì", "ㄐㄧㄥ ㄆㄧˋ", "形", "Sắc sảo, tinh tế (phân tích)", "見解精闢。", "教授的分析精闢入裡，令人信服。", "Phân tích của giáo sư vô cùng sắc sảo."),
            Seed("籠統", "lǒngtǒng", "ㄌㄨㄥˇ ㄊㄨㄥˇ", "形", "Mơ hồ, chung chung", "說法籠統。", "這份提案過於籠統，缺乏具體數據。", "Đề xuất này quá chung chung, thiếu số liệu."),
            Seed("苛刻", "kēkè", "ㄎㄜ ㄎㄜˋ", "形", "Khắt khe / Cay nghiệt", "條件苛刻。", "合約條款過於苛刻，不利長期合作。", "Điều khoản quá khắt khe, không lợi hợp tác."),
            Seed("棘手", "jíshǒu", "ㄐㄧˊ ㄕㄡˇ", "形", "Hóc búa / Khó giải quyết", "棘手難題。", "人才流失已成目前最棘手的課題。", "Chảy máu chất xám là bài toán hóc búa nhất.")
        )
    )

    val c2Words: List<VocabItem> = buildItems(
        TocflLevel.C2, "vb_c2", listOf(
            Seed("舉一反三", "jǔyī fǎnsān", "ㄐㄩˇ ㄧ ㄈㄢˇ ㄙㄢ", "成語", "Suy luận từ một biết ba", "形容理解透徹。", "善於舉一反三的學習者進步飛快。", "Người biết suy luận rộng tiến bộ rất nhanh."),
            Seed("深入淺出", "shēnrù qiǎnchū", "ㄕㄣ ㄖㄨˋ ㄑㄧㄢˇ ㄔㄨ", "成語", "Nội dung sâu nhưng giải thích dễ hiểu", "讚美教學或寫作。", "這本書深入淺出地介紹台灣歷史。", "Sách này giới thiệu lịch sử Đài Loan dễ hiểu."),
            Seed("一針見血", "yìzhēn jiànxiě", "ㄧˋ ㄓㄣ ㄐㄧㄢˋ ㄒㄧㄝˇ", "成語", "Nói trúng tim đen / Chỉ thẳng cốt lõi", "評論犀利。", "她的評論一針見血，直指問題核心。", "Bình luận của cô ấy trúng phóc cốt lõi."),
            Seed("曲徑通幽", "qūjìng tōngyōu", "ㄑㄩ ㄐㄧㄥˋ ㄊㄨㄥ ㄧㄡ", "成語", "Lối quanh dẫn tới cảnh thanh tịnh", "景觀與寫作皆可用。", "老宅庭院布局宛如曲徑通幽。", "Sân nhà cổ bố trí sâu lắng nên thơ."),
            Seed("鑑往知來", "jiànwǎng zhīlái", "ㄐㄧㄢˋ ㄨㄤˇ ㄓ ㄌㄞˊ", "成語", "Nhìn lại quá khứ để hiểu tương lai", "歷史思辨。", "研究歷史旨在鑑往知來，避免重蹈覆轍。", "Nghiên cứu lịch sử để rút kinh nghiệm cho tương lai."),
            Seed("重蹈覆轍", "chóngdǎo fùzhé", "ㄔㄨㄥˊ ㄉㄠˇ ㄈㄨˋ ㄓㄜˊ", "成語", "Đi lại vào vết xe đổ", "貶義。", "檢討失誤是為了不再重蹈覆轍。", "Kiểm điểm sai sót để không lặp lại vết xe đổ."),
            Seed("因地制宜", "yīndì zhìyí", "ㄧㄣ ㄉㄧˋ ㄓˋ ㄧˊ", "成語", "Tùy hoàn cảnh địa phương mà xử lý phù hợp", "政策與設計。", "防災計畫須因地制宜，切忌一體適用。", "Kế hoạch phòng thiên tai phải tùy từng vùng."),
            Seed("循名責實", "xúnmíng zéshí", "ㄒㄩㄣˊ ㄇㄧㄥˊ ㄗㄜˊ ㄕˊ", "成語", "Đối chiếu tên gọi/cam kết với thực tế", "考核標準。", "監督機構必須循名責實，確認預算效益。", "Cần kiểm chứng hiệu quả thực tế so với cam kết."),
            Seed("兼收並蓄", "jiānshōu bìngxù", "ㄐㄧㄢ ㄕㄡ ㄅㄧㄥˋ ㄒㄩˋ", "成語", "Tiếp thu dung hợp đa dạng", "多元文化。", "台灣社會向來對外來文化兼收並蓄。", "Xã hội Đài Loan dung nạp đa dạng văn hóa."),
            Seed("兼容並包", "jiānróng bìngbāo", "ㄐㄧㄢ ㄖㄨㄥˊ ㄅㄧㄥˋ ㄅㄠ", "成語", "Bao dung dung hợp nhiều trường phái", "學術自由。", "大學應成為兼容並包的思想殿堂。", "Đại học nên bao dung mọi tư tưởng."),
            Seed("急功近利", "jígōng jìnlì", "ㄐㄧˊ ㄍㄨㄥ ㄐㄧㄣˋ ㄌㄧˋ", "成語", "Nóng vội cầu lợi trước mắt", "貶義。", "基礎研究切忌急功近利的心態。", "Nghiên cứu cơ bản tuyệt đối tránh nóng vội."),
            Seed("捨本逐末", "shěběn zhúmò", "ㄕㄜˇ ㄅㄣˇ ㄓㄨˊ ㄇㄛˋ", "成語", "Bỏ gốc theo ngọn", "近義：本末倒置。", "追求虛名而忽略專業實屬捨本逐末。", "Ham danh hão bỏ quên chuyên môn là bỏ gốc theo ngọn."),
            Seed("力挽狂瀾", "lìwǎn kuánglán", "ㄌㄧˋ ㄨㄢˇ ㄎㄨㄤˊ ㄌㄢˊ", "成語", "Dốc sức cứu vãn tình thế nguy cấp", "危機處理。", "新團隊上任後成功力挽狂瀾，轉虧為盈。", "Đội ngũ mới đã xoay chuyển tình thế thành công."),
            Seed("舉世矚目", "jǔshì zhǔmù", "ㄐㄩˇ ㄕˋ ㄓㄨˇ ㄇㄨˋ", "成語", "Cả thế giới dõi theo chú ý", "重大事件。", "這項科技突破贏得舉世矚目的成就。", "Đột phá công nghệ này thu hút toàn cầu."),
            Seed("不容小覷", "bùróng xiǎoqù", "ㄅㄨˋ ㄖㄨㄥˊ ㄒㄧㄠˇ ㄑㄩˋ", "成語", "Không thể xem thường", "注意讀音 qù。", "東南亞年輕市場的消費力不容小覷。", "Sức mua thị trường trẻ Đông Nam Á rất đáng gờm."),
            Seed("刻不容緩", "kè bùróng huǎn", "ㄎㄜˋ ㄅㄨˋ ㄖㄨㄥˊ ㄏㄨㄢˇ", "成語", "Cấp bách không thể chậm trễ một giây", "強調緊迫。", "氣候變遷因應行動已到了刻不容緩之地步。", "Hành động ứng phó khí hậu đã vô cùng cấp bách."),
            Seed("方興未艾", "fāngxīng wèi'ài", "ㄈㄤ ㄒㄧㄥ ㄨㄟˋ ㄞˋ", "成語", "Đang lên mạnh mẽ chưa có dấu hiệu dừng", "形容趨勢。", "生成式技術的應用浪潮方興未艾。", "Làn sóng ứng dụng công nghệ mới đang bùng nổ."),
            Seed("相得益彰", "xiāngdé yìzhāng", "ㄒㄧㄤ ㄉㄜˊ ㄧˋ ㄓㄤ", "成語", "Kết hợp làm nổi bật nhau hơn nữa", "褒義。", "傳統茶道與現代空間設計相得益彰。", "Trà đạo truyền thống kết hợp kiến trúc hiện đại tôn nhau lên."),
            Seed("油然而生", "yóurán érshēng", "ㄧㄡˊ ㄖㄢˊ ㄦˊ ㄕㄥ", "成語", "Tự nhiên dâng trào (cảm xúc)", "感觸自然湧現。", "重返故鄉母校，懷念之情油然而生。", "Trở lại trường xưa, nỗi nhớ tự nhiên dâng lên."),
            Seed("歷歷在目", "lìlì zàimù", "ㄌㄧˋ ㄌㄧˋ ㄗㄞˋ ㄇㄨˋ", "成語", "Hiện rõ mồn một trước mắt (ký ức)", "往事難忘。", "初來台北雨中問路的畫面依然歷歷在目。", "Cảnh hỏi đường dưới mưa khi mới đến vẫn rõ mồn một."),
            Seed("微乎其微", "wēihū qíwēi", "ㄨㄟ ㄏㄨ ㄑㄧˊ ㄨㄟ", "成語", "Vô cùng nhỏ bé, gần như không đáng kể", "強調極低機率。", "缺乏練習想通過高階測驗的機率微乎其微。", "Thiếu luyện tập mà mong đỗ cao cấp rất mong manh."),
            Seed("眾說紛紜", "zhòngshuō fēnyún", "ㄓㄨㄥˋ ㄕㄨㄛ ㄈㄣ ㄩㄣˊ", "成語", "Ý kiến bàn tán đa chiều, mỗi người một kiểu", "無定論。", "關於這起事件的前因後果，外界眾說紛紜。", "Dư luận bàn tán nhiều chiều về nguyên nhân."),
            Seed("莫衷一是", "mòzhōng yíshì", "ㄇㄛˋ ㄓㄨㄥ ㄧ ㄕˋ", "成語", "Không thể thống nhất ý kiến đúng sai", "近義：眾說紛紜。", "專家對此法案利弊仍莫衷一是。", "Chuyên gia vẫn chưa thống nhất về lợi hại dự luật."),
            Seed("拭目以待", "shìmù yǐdài", "ㄕˋ ㄇㄨˋ ㄧˇ ㄉㄞˋ", "成語", "Lau mắt chờ xem kết quả sắp tới", "期待語氣。", "這項改革未來成效如何，社會各界拭目以待。", "Mọi người đều chờ xem hiệu quả cải cách."),
            Seed("殊途同歸", "shūtú tóngguī", "ㄕㄨ ㄊㄨˊ ㄊㄨㄥˊ ㄍㄨㄟ", "成語", "Khác đường nhưng cùng về một đích", "方法不同目標同。", "兩種教學法雖迥異，但成效殊途同歸。", "Hai phương pháp khác nhau nhưng cùng đạt kết quả."),
            Seed("與日俱增", "yǔrì jùzēng", "ㄩˇ ㄖˋ ㄐㄩˋ ㄗㄥ", "成語", "Tăng dần theo từng ngày", "數量或需求。", "越南學子赴台深造人數與日俱增。", "Số sinh viên Việt sang Đài Loan tăng từng ngày."),
            Seed("一蹴可幾", "yícù kějī", "ㄧˊ ㄘㄨˋ ㄎㄜˇ ㄐㄧ", "成語", "Đạt được ngay một bước (thường phủ định)", "非一蹴可幾。", "跨文化理解絕非一蹴可幾的任務。", "Thấu hiểu đa văn hóa không thể đạt ngay trong một bước."),
            Seed("瞻前顧後", "zhānqián gùhòu", "ㄓㄢ ㄑㄧㄢˊ ㄍㄨˋ ㄏㄡˋ", "成語", "Do dự nhìn trước ngó sau quá cẩn thận", "貶義。", "決策若瞻前顧後，恐錯失市場良機。", "Quyết định quá do dự dễ lỡ cơ hội."),
            Seed("見微知著", "jiànwēi zhīzhù", "ㄐㄧㄢˋ ㄨㄟ ㄓ ㄓㄨˋ", "成語", "Từ dấu hiệu nhỏ nhìn thấu xu hướng lớn", "敏銳洞察。", "優良記者能見微知著，提早揭露結構問題。", "Nhà báo giỏi nhìn dấu hiệu nhỏ thấy vấn đề lớn."),
            Seed("防微杜漸", "fángwēi dùjiàn", "ㄈㄤˊ ㄨㄟ ㄉㄨˋ ㄐㄧㄢˋ", "成語", "Ngăn chặn sai sót ngay từ mầm mống nhỏ", "制度管理。", "資安防護講究防微杜漸，不可輕忽漏洞。", "An ninh mạng cần phòng ngừa ngay từ lỗ hổng nhỏ."),
            Seed("瑕不掩瑜", "xiá bù yǎn yú", "ㄒㄧㄚˊ ㄅㄨˋ ㄧㄢˇ ㄩˊ", "成語", "Khuyết điểm nhỏ không che lấp giá trị lớn", "客觀肯定。", "這部譯作偶有小錯，整體仍瑕不掩瑜。", "Bản dịch có vài lỗi nhỏ nhưng tổng thể vẫn rất giá trị."),
            Seed("鞭辟入裡", "biānpì rùlǐ", "ㄅㄧㄢ ㄆㄧˋ ㄖㄨˋ ㄌㄧˇ", "成語", "Phân tích sâu sắc chạm tận bản chất", "讚美評論。", "評論員對此議題的觀察極為鞭辟入裡。", "Nhận định của bình luận viên cực kỳ sâu sắc."),
            Seed("剖析", "pōuxī", "ㄆㄡ ㄒㄧ", "動", "Mổ xẻ, phân tích tường tận", "學術論述。", "該研究針對兩地薪資結構進行深入剖析。", "Nghiên cứu phân tích sâu cơ cấu lương hai nơi."),
            Seed("演繹", "yǎnyì", "ㄧㄢˇ ㄧˋ", "動", "Diễn dịch / Thể hiện (nghệ thuật)", "演繹與歸納。", "她細膩地演繹了劇中主角的內心掙扎。", "Cô ấy thể hiện tinh tế nội tâm nhân vật."),
            Seed("歸納", "guīnà", "ㄍㄨㄟ ㄋㄚˋ", "動", "Quy nạp / Tổng hợp lại", "歸納重點。", "閱讀後試著歸納各段落的核心論點。", "Sau khi đọc hãy tập tổng hợp ý chính mỗi đoạn."),
            Seed("斟酌", "zhēnzhuó", "ㄓㄣ ㄓㄨㄛˊ", "動", "Cân nhắc kỹ từng chữ", "反覆斟酌。", "每一句政策聲明皆應審慎斟酌。", "Mỗi câu tuyên bố chính sách cần cân nhắc kỹ."),
            Seed("嬗變", "shànbiàn", "ㄕㄢˋ ㄅㄧㄢˋ", "名・動", "Sự chuyển biến sâu rộng qua thời đại", "文化嬗變。", "百年來台北街景歷經劇烈的歷史嬗變。", "Cảnh quan Đài Bắc trải qua biến đổi lịch sử lớn."),
            Seed("桎梏", "zhìgù", "ㄓˋ ㄍㄨˋ", "名", "Xiềng xích / Rào cản trói buộc", "擺脫桎梏。", "打破傳統思維桎梏方能激發創新。", "Phá vỡ rào cản tư duy cũ mới khơi nguồn sáng tạo."),
            Seed("蘊藉", "yùnjiè", "ㄩㄣˋ ㄐㄧㄝˋ", "形", "Hàm súc, sâu lắng", "文學風格。", "此詩意象簡約卻餘韻無窮，極具蘊藉之美。", "Bài thơ hình ảnh giản dị nhưng giàu dư âm hàm súc."),
            Seed("迥然不同", "jiǒngrán bùtóng", "ㄐㄩㄥˇ ㄖㄢˊ ㄅㄨˋ ㄊㄨㄥˊ", "成語", "Khác biệt hẳn một trời một vực", "強烈對比。", "兩代人對工作的價值觀往往迥然不同。", "Quan niệm công việc của hai thế hệ khác nhau rõ rệt.")
        )
    )
}
