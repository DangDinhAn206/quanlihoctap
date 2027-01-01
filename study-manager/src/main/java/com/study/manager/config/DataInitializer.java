package com.study.manager.config;

import com.study.manager.entity.MonHoc;
import com.study.manager.repository.MonHocRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private final MonHocRepository monHocRepo;

    public DataInitializer(MonHocRepository monHocRepo) {
        this.monHocRepo = monHocRepo;
    }

    @Override
    public void run(String... args) {
        // Chỉ nạp khi bảng mon_hoc đang trống (0 dòng)
        if (monHocRepo.count() > 0) {
            return;
        }

        List<MonHoc> ds = List.of(
                // Học kỳ 1
                tao(1, "4203002009", "Nhập môn Tin học", 2, "Bắt buộc", true),
                tao(1, "4203003307", "Giáo dục thể chất 1", 2, "Bắt buộc", true),
                tao(1, "4203003848", "Nhập môn Lập trình", 2, "Bắt buộc", true),
                tao(1, "4203014164", "Triết học Mác - Lênin", 3, "Bắt buộc", true),
                tao(1, "4203015216", "Chứng chỉ Tiếng Anh", 0, "Bắt buộc", false),
                tao(1, "4203016600", "Giáo dục Quốc phòng và An Ninh", 8, "Bắt buộc", true),
                // Học kỳ 2
                tao(2, "4203000941", "Kỹ thuật lập trình", 3, "Bắt buộc", true),
                tao(2, "4203002137", "Hệ thống Máy tính", 4, "Bắt buộc", true),
                tao(2, "4203003192", "Kỹ năng làm việc nhóm", 2, "Bắt buộc", true),
                tao(2, "4203003259", "Toán cao cấp 1", 2, "Bắt buộc", true),
                tao(2, "4203003306", "Giáo dục thể chất 2", 2, "Bắt buộc", true),
                tao(2, "4203014165", "Kinh tế chính trị Mác - Lênin", 2, "Bắt buộc", true),
                tao(2, "4203015253", "Tiếng Anh 1", 3, "Bắt buộc", false),
                tao(2, "4203003395", "Logic học", 3, "Tự chọn", true),
                // Học kỳ 3
                tao(3, "4203000901", "Cấu trúc rời rạc", 3, "Bắt buộc", true),
                tao(3, "4203000942", "Cấu trúc dữ liệu và giải thuật", 4, "Bắt buộc", true),
                tao(3, "4203001146", "Hệ cơ sở dữ liệu", 4, "Bắt buộc", true),
                tao(3, "4203003288", "Toán cao cấp 2", 2, "Bắt buộc", true),
                tao(3, "4203003591", "Lập trình hướng đối tượng", 3, "Bắt buộc", true),
                tao(3, "4203015254", "Tiếng Anh 2", 3, "Bắt buộc", false),
                tao(3, "4203015296", "Công nghệ thông tin trong chuyển đổi số", 3, "Tự chọn", true),
                // Học kỳ 4
                tao(4, "4203001058", "Mạng máy tính", 3, "Bắt buộc", true),
                tao(4, "4203002145", "Hệ thống và Công nghệ Web", 3, "Bắt buộc", true),
                tao(4, "4203003347", "Những vấn đề xã hội và đạo đức nghề nghiệp", 3, "Bắt buộc", true),
                tao(4, "4203003753", "Phân tích thiết kế hệ thống", 3, "Bắt buộc", true),
                tao(4, "4203014166", "Hệ quản trị cơ sở dữ liệu NoSQL MongoDB", 3, "Bắt buộc", true),
                tao(4, "4203002070", "Lập trình hướng sự kiện với công nghệ Java", 4, "Tự chọn", true),
                // Học kỳ 5
                tao(5, "4203000908", "Lý thuyết đồ thị", 3, "Bắt buộc", true),
                tao(5, "4203003198", "Phương pháp luận nghiên cứu khoa học", 2, "Bắt buộc", true),
                tao(5, "4203003501", "Phát triển ứng dụng", 3, "Bắt buộc", true),
                tao(5, "4203014168", "Mô hình hóa dữ liệu NoSQL MongoDB", 3, "Bắt buộc", false),
                tao(5, "4203015414", "Tư duy thiết kế và Trải nghiệm người dùng", 3, "Bắt buộc", true),
                tao(5, "4203001076", "Tương tác người máy", 3, "Tự chọn", false),
                // Học kỳ 6
                tao(6, "4203001004", "Nhập môn an toàn thông tin", 3, "Bắt buộc", false),
                tao(6, "4203001111", "Công nghệ phần mềm", 3, "Bắt buộc", false),
                tao(6, "4203003451", "Thống kê máy tính và ứng dụng", 3, "Bắt buộc", false),
                tao(6, "4203014167", "Chủ nghĩa xã hội khoa học", 2, "Bắt buộc", false),
                tao(6, "4203015413", "Phát triển giao diện ứng dụng", 3, "Bắt buộc", false),
                tao(6, "4203002146", "Lập trình phân tán với công nghệ Java", 3, "Tự chọn", false),
                tao(6, "4203002349", "Lập trình phân tán với công nghệ .NET", 3, "Tự chọn", false),
                // Học kỳ 7
                tao(7, "4203001432", "Lập trình cho thiết bị di động", 4, "Bắt buộc", false),
                tao(7, "4203003592", "Đảm bảo chất lượng và Kiểm thử phần mềm", 3, "Bắt buộc", false),
                tao(7, "4203014169", "Lịch sử Đảng Cộng sản Việt Nam", 2, "Bắt buộc", false),
                tao(7, "4203017678", "Pháp luật đại cương", 3, "Bắt buộc", true),
                // Học kỳ 8
                tao(8, "4203000664", "Tư tưởng Hồ Chí Minh", 2, "Bắt buộc", false),
                tao(8, "4203001549", "Kiến trúc và Thiết kế Phần mềm", 4, "Bắt buộc", false),
                tao(8, "4203003147", "Công nghệ mới trong phát triển ứng dụng CNTT", 3, "Bắt buộc", false),
                // Học kỳ 9
                tao(9, "4203003098", "Thực tập doanh nghiệp", 5, "Bắt buộc", false),
                tao(9, "4203014170", "Khóa luận tốt nghiệp", 8, "Bắt buộc", false));

        monHocRepo.saveAll(ds);
        System.out.println(">>> Đã nạp " + ds.size() + " môn học vào SQL Server!");
    }

    private MonHoc tao(int hk, String ma, String ten, int tc, String loai, boolean dat) {
        MonHoc m = new MonHoc();
        m.setHk(hk);
        m.setMa(ma);
        m.setTen(ten);
        m.setTc(tc);
        m.setLoai(loai);
        m.setDat(dat);
        m.setGv("");
        m.setEmail("");
        m.setSdt("");
        return m;
    }
}