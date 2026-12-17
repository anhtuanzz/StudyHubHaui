package vn.edu.haui.studyhub.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import vn.edu.haui.studyhub.model.*;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "StudyHubHaUI_v3.db";
    private static final int DATABASE_VERSION = 1;

    // Tên các bảng
    private static final String TABLE_NGUOI_DUNG = "NguoiDung";
    private static final String TABLE_SINH_VIEN = "SinhVien";
    private static final String TABLE_GOI_HOC = "GoiHoc";
    private static final String TABLE_HOC_LIEU = "HocLieu";
    private static final String TABLE_BAI_KIEM_TRA = "BaiKiemTra";
    private static final String TABLE_CAU_HOI_QUIZ = "CauHoiQuiz";
    private static final String TABLE_KET_QUA_QUIZ = "KetQuaQuiz";
    private static final String TABLE_GIO_HANG = "GioHang";
    private static final String TABLE_CHI_TIET_GIO_HANG = "ChiTietGioHang";
    private static final String TABLE_DON_HANG = "DonHang";
    private static final String TABLE_CHI_TIET_DON_HANG = "ChiTietDonHang";
    private static final String TABLE_THANH_TOAN = "ThanhToan";
    private static final String TABLE_GOI_DA_MUA = "GoiDaMua";
    private static final String TABLE_YEU_THICH = "YeuThich";
    private static final String TABLE_KHUYEN_MAI = "KhuyenMai";
    private static final String TABLE_DANH_GIA = "DanhGia";
    private static final String TABLE_YEU_CAU_HO_TRO = "YeuCauHoTro";
    private static final String TABLE_LICH_SU_CHAT = "LichSuChat";

    // Các cột dùng lặp lại nhiều
    private static final String KEY_ID = "id";
    private static final String KEY_MA_SV = "maSinhVien";
    private static final String KEY_GOI_HOC_ID = "goiHocId";
    private static final String KEY_TRANG_THAI = "trangThai";
    private static final String KEY_TEN_DANG_NHAP = "tenDangNhap";
    private static final String KEY_THU_TU = "thuTu";
    private static final String KEY_SO_LUONG = "soLuong";
    private static final String KEY_DON_GIA = "donGia";
    private static final String KEY_TIEN_DO = "phanTramTienDo";

    // Danh sách bảng theo thứ tự xóa khi nâng phiên bản DB
    private static final String[] ALL_TABLES = {
            TABLE_LICH_SU_CHAT, TABLE_YEU_CAU_HO_TRO, TABLE_DANH_GIA,
            TABLE_KHUYEN_MAI, TABLE_YEU_THICH, TABLE_GOI_DA_MUA,
            TABLE_THANH_TOAN, TABLE_CHI_TIET_DON_HANG, TABLE_DON_HANG,
            TABLE_CHI_TIET_GIO_HANG, TABLE_GIO_HANG, TABLE_KET_QUA_QUIZ,
            TABLE_CAU_HOI_QUIZ, TABLE_BAI_KIEM_TRA, TABLE_HOC_LIEU,
            TABLE_GOI_HOC, TABLE_SINH_VIEN, TABLE_NGUOI_DUNG
    };

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(String.format(
                "CREATE TABLE %s (%s INTEGER PRIMARY KEY AUTOINCREMENT, %s TEXT UNIQUE, matKhau TEXT, vaiTro TEXT, %s TEXT)",
                TABLE_NGUOI_DUNG, KEY_ID, KEY_TEN_DANG_NHAP, KEY_TRANG_THAI));

        db.execSQL(String.format(
                "CREATE TABLE %s (%s TEXT PRIMARY KEY, nguoiDungId INTEGER, hoTen TEXT, ngaySinh TEXT, gioiTinh TEXT, email TEXT, dienThoai TEXT, truong TEXT)",
                TABLE_SINH_VIEN, KEY_MA_SV));

        db.execSQL(String.format(
                "CREATE TABLE %s (%s INTEGER PRIMARY KEY AUTOINCREMENT, maGoi TEXT, tenGoi TEXT, danhMuc TEXT, moTa TEXT, giaGoc INTEGER, giaKhuyenMai INTEGER, thoiHanNgay INTEGER, soBaiHoc INTEGER, %s TEXT)",
                TABLE_GOI_HOC, KEY_ID, KEY_TRANG_THAI));

        db.execSQL(String.format(
                "CREATE TABLE %s (%s INTEGER PRIMARY KEY AUTOINCREMENT, maHocLieu TEXT, %s INTEGER, tieuDe TEXT, loaiHocLieu TEXT, duongDan TEXT, noiDungTomTat TEXT, %s INTEGER)",
                TABLE_HOC_LIEU, KEY_ID, KEY_GOI_HOC_ID, KEY_THU_TU));

        db.execSQL(String.format(
                "CREATE TABLE %s (%s INTEGER PRIMARY KEY AUTOINCREMENT, maBaiKiemTra TEXT, %s INTEGER, tieuDe TEXT, tongSoCauHoi INTEGER, thoiGianPhut INTEGER)",
                TABLE_BAI_KIEM_TRA, KEY_ID, KEY_GOI_HOC_ID));

        db.execSQL(String.format(
                "CREATE TABLE %s (%s INTEGER PRIMARY KEY AUTOINCREMENT, baiKiemTraId INTEGER, noiDungCauHoi TEXT, dapAnA TEXT, dapAnB TEXT, dapAnC TEXT, dapAnD TEXT, dapAnDung TEXT)",
                TABLE_CAU_HOI_QUIZ, KEY_ID));

        db.execSQL(String.format(
                "CREATE TABLE %s (%s INTEGER PRIMARY KEY AUTOINCREMENT, %s TEXT, baiKiemTraId INTEGER, diemSo INTEGER, tongCau INTEGER, ngayLam TEXT)",
                TABLE_KET_QUA_QUIZ, KEY_ID, KEY_MA_SV));

        db.execSQL(String.format(
                "CREATE TABLE %s (%s INTEGER PRIMARY KEY AUTOINCREMENT, %s TEXT)",
                TABLE_GIO_HANG, KEY_ID, KEY_MA_SV));

        db.execSQL(String.format(
                "CREATE TABLE %s (%s INTEGER PRIMARY KEY AUTOINCREMENT, gioHangId INTEGER, %s INTEGER, %s INTEGER, %s INTEGER)",
                TABLE_CHI_TIET_GIO_HANG, KEY_ID, KEY_GOI_HOC_ID, KEY_SO_LUONG, KEY_DON_GIA));

        db.execSQL(String.format(
                "CREATE TABLE %s (%s INTEGER PRIMARY KEY AUTOINCREMENT, maDon TEXT, %s TEXT, ngayDat TEXT, tamTinh INTEGER, giamGia INTEGER, tongTien INTEGER, %s TEXT)",
                TABLE_DON_HANG, KEY_ID, KEY_MA_SV, KEY_TRANG_THAI));

        db.execSQL(String.format(
                "CREATE TABLE %s (%s INTEGER PRIMARY KEY AUTOINCREMENT, donHangId INTEGER, %s INTEGER, %s INTEGER, %s INTEGER)",
                TABLE_CHI_TIET_DON_HANG, KEY_ID, KEY_GOI_HOC_ID, KEY_SO_LUONG, KEY_DON_GIA));

        db.execSQL(String.format(
                "CREATE TABLE %s (%s INTEGER PRIMARY KEY AUTOINCREMENT, maThanhToan TEXT, donHangId INTEGER, phuongThuc TEXT, soTien INTEGER, ngayThanhToan TEXT, %s TEXT)",
                TABLE_THANH_TOAN, KEY_ID, KEY_TRANG_THAI));

        db.execSQL(String.format(
                "CREATE TABLE %s (%s INTEGER PRIMARY KEY AUTOINCREMENT, %s TEXT, %s INTEGER, ngayBatDau TEXT, ngayHetHan TEXT, %s INTEGER, %s TEXT)",
                TABLE_GOI_DA_MUA, KEY_ID, KEY_MA_SV, KEY_GOI_HOC_ID, KEY_TIEN_DO, KEY_TRANG_THAI));

        db.execSQL(String.format(
                "CREATE TABLE %s (%s INTEGER PRIMARY KEY AUTOINCREMENT, %s TEXT, %s INTEGER)",
                TABLE_YEU_THICH, KEY_ID, KEY_MA_SV, KEY_GOI_HOC_ID));

        db.execSQL(String.format(
                "CREATE TABLE %s (%s INTEGER PRIMARY KEY AUTOINCREMENT, maCode TEXT, giaTriGiam INTEGER, ngayBatDau TEXT, ngayKetThuc TEXT, %s TEXT)",
                TABLE_KHUYEN_MAI, KEY_ID, KEY_TRANG_THAI));

        db.execSQL(String.format(
                "CREATE TABLE %s (%s INTEGER PRIMARY KEY AUTOINCREMENT, maDanhGia TEXT, %s TEXT, %s INTEGER, soSao INTEGER, binhLuan TEXT, ngayDanhGia TEXT, %s TEXT)",
                TABLE_DANH_GIA, KEY_ID, KEY_MA_SV, KEY_GOI_HOC_ID, KEY_TRANG_THAI));

        db.execSQL(String.format(
                "CREATE TABLE %s (%s INTEGER PRIMARY KEY AUTOINCREMENT, maYeuCau TEXT, %s TEXT, tieuDe TEXT, noiDung TEXT, %s TEXT, phanHoiAdmin TEXT, ngayGui TEXT)",
                TABLE_YEU_CAU_HO_TRO, KEY_ID, KEY_MA_SV, KEY_TRANG_THAI));

        db.execSQL(String.format(
                "CREATE TABLE %s (%s INTEGER PRIMARY KEY AUTOINCREMENT, maChat TEXT, %s TEXT, cauHoi TEXT, cauTraLoi TEXT, goiDeXuatId INTEGER, thoiGian TEXT)",
                TABLE_LICH_SU_CHAT, KEY_ID, KEY_MA_SV));

        seedData(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        for (int i = 0; i < ALL_TABLES.length; i++) {
            String dropSql = String.format("DROP TABLE IF EXISTS %s", ALL_TABLES[i]);
            db.execSQL(dropSql);
        }
        onCreate(db);
    }

    private void seedData(SQLiteDatabase db) {
        // Tài khoản và sinh viên mẫu
        db.execSQL("INSERT INTO NguoiDung VALUES (1, 'sv001', '123456', 'SINHVIEN', 'Hoạt động')");
        db.execSQL("INSERT INTO NguoiDung VALUES (2, 'sv002', '123456', 'SINHVIEN', 'Hoạt động')");
        db.execSQL("INSERT INTO NguoiDung VALUES (3, 'sv003', '123456', 'SINHVIEN', 'Đã khóa')");
        db.execSQL("INSERT INTO NguoiDung VALUES (4, 'admin', 'admin123', 'ADMIN', 'Hoạt động')");

        db.execSQL("INSERT INTO SinhVien VALUES ('SV001', 1, 'Kiều Anh Tuấn', '01/01/2005', 'Nam', 'sinhvien@example.com', '0900 000 000', 'Trường Đại học Công nghiệp Hà Nội')");
        db.execSQL("INSERT INTO SinhVien VALUES ('SV002', 2, 'Nguyễn Minh Anh', '14/05/2005', 'Nữ', 'minhanh.haui@example.com', '0912 345 678', 'Trường Đại học Công nghiệp Hà Nội')");
        db.execSQL("INSERT INTO SinhVien VALUES ('SV003', 3, 'Trần Gia Hân', '22/08/2005', 'Nữ', 'giahan.haui@example.com', '0988 776 655', 'Trường Đại học Công nghiệp Hà Nội')");

        // Gói học mẫu
        db.execSQL("INSERT INTO GoiHoc VALUES (1, 'GH01', 'Gói ôn thi Java', 'Lập trình', 'Ôn tập kiến thức Java từ cơ bản đến nâng cao, có bài thực hành và đề luyện thi kèm đáp án.', 120000, 99000, 30, 12, 'Đang bán')");
        db.execSQL("INSERT INTO GoiHoc VALUES (2, 'GH02', 'TOEIC 450+', 'Tiếng Anh', 'Lộ trình luyện nghe đọc TOEIC mục tiêu 450+ dành cho sinh viên chuẩn đầu ra HaUI.', 180000, 149000, 45, 16, 'Đang bán')");
        db.execSQL("INSERT INTO GoiHoc VALUES (3, 'GH03', 'Toán cao cấp', 'Toán', 'Tổng hợp lý thuyết Giải tích, Đại số tuyến tính và bộ đề thi thử cuối kỳ HaUI.', 110000, 89000, 30, 10, 'Đang bán')");
        db.execSQL("INSERT INTO GoiHoc VALUES (4, 'GH04', 'Cơ sở dữ liệu', 'CSDL', 'Thiết kế ERD, chuẩn hóa 3NF, truy vấn SQL Server và tối ưu hóa câu lệnh.', 140000, 119000, 45, 14, 'Đang bán')");
        db.execSQL("INSERT INTO GoiHoc VALUES (5, 'GH05', 'Lập trình Android', 'Lập trình', 'Xây dựng ứng dụng Android Java với RecyclerView, SQLite, Fragment và Material UI.', 160000, 129000, 60, 18, 'Đang bán')");
        db.execSQL("INSERT INTO GoiHoc VALUES (6, 'GH06', 'Tiếng Anh giao tiếp', 'Tiếng Anh', 'Phản xạ giao tiếp tiếng Anh chuyên ngành CNTT và phỏng vấn thực tập.', 130000, 99000, 30, 12, 'Tạm ẩn')");

        // Học liệu mẫu
        db.execSQL("INSERT INTO HocLieu VALUES (1, 'HL01', 1, 'Java cơ bản', 'PDF • Tài liệu 01', 'https://studyhub.haui.edu.vn/java-co-ban.pdf', 'Tổng quan cú pháp Java, kiểu dữ liệu, vòng lặp, mảng và xử lý ngoại lệ.', 1)");
        db.execSQL("INSERT INTO HocLieu VALUES (2, 'HL02', 1, 'Lập trình hướng đối tượng', 'Kèm bài giảng 02', 'https://studyhub.haui.edu.vn/java-oop.pdf', '4 tính chất OOP: Đóng gói, Kế thừa, Đa hình, Trừu tượng và Interface.', 2)");
        db.execSQL("INSERT INTO HocLieu VALUES (3, 'HL03', 1, 'Bài tập thực hành', 'PDF • Có đáp án', 'https://studyhub.haui.edu.vn/java-lab.pdf', 'Bộ 30 bài tập thực hành Java và đề mẫu thi kết thúc học phần HaUI.', 3)");
        db.execSQL("INSERT INTO HocLieu VALUES (4, 'HL04', 2, 'Ngữ pháp TOEIC trọng tâm', 'PDF • Tài liệu 01', 'https://studyhub.haui.edu.vn/toeic-grammar.pdf', '12 thì cơ bản, câu điều kiện, mệnh đề quan hệ và từ loại Part 5.', 1)");
        db.execSQL("INSERT INTO HocLieu VALUES (5, 'HL05', 3, 'Ma trận và Định thức', 'PDF • Tài liệu 01', 'https://studyhub.haui.edu.vn/toan-ma-tran.pdf', 'Các phép toán ma trận, hạng ma trận và giải hệ phương trình tuyến tính.', 1)");
        db.execSQL("INSERT INTO HocLieu VALUES (6, 'HL06', 4, 'Chuẩn hóa cơ sở dữ liệu', 'PDF • Tài liệu 01', 'https://studyhub.haui.edu.vn/csdl-3nf.pdf', 'Phụ thuộc hàm, bao đóng tập thuộc tính và phân rã về dạng chuẩn 3NF.', 1)");

        // Bài kiểm tra và câu hỏi quiz
        db.execSQL("INSERT INTO BaiKiemTra VALUES (1, 'QZ01', 1, 'Quiz Java số 1', 5, 15)");
        db.execSQL("INSERT INTO BaiKiemTra VALUES (2, 'QZ02', 2, 'Mini Test TOEIC Part 5', 3, 10)");
        db.execSQL("INSERT INTO BaiKiemTra VALUES (3, 'QZ03', 3, 'Quiz Đại số tuyến tính', 3, 15)");

        db.execSQL("INSERT INTO CauHoiQuiz VALUES (1, 1, 'Từ khóa nào dùng để tạo đối tượng trong Java?', 'A. class', 'B. public', 'C. new', 'D. void', 'C')");
        db.execSQL("INSERT INTO CauHoiQuiz VALUES (2, 1, 'Từ khóa nào dùng để kế thừa một lớp (Class) trong Java?', 'A. implements', 'B. extends', 'C. inherits', 'D. super', 'B')");
        db.execSQL("INSERT INTO CauHoiQuiz VALUES (3, 1, 'Phương thức khởi tạo (Constructor) của lớp SinhVien có tên là gì?', 'A. init()', 'B. main()', 'C. SinhVien()', 'D. create()', 'C')");
        db.execSQL("INSERT INTO CauHoiQuiz VALUES (4, 1, 'Kiểu dữ liệu nào lưu trữ giá trị đúng/sai trong Java?', 'A. int', 'B. boolean', 'C. char', 'D. double', 'B')");
        db.execSQL("INSERT INTO CauHoiQuiz VALUES (5, 1, 'Lớp nào dùng để kết nối cơ sở dữ liệu SQLite trong Android?', 'A. SQLiteOpenHelper', 'B. SharedPreferences', 'C. RecyclerView', 'D. Intent', 'A')");

        db.execSQL("INSERT INTO CauHoiQuiz VALUES (6, 2, 'She ___ to HaUI every morning.', 'A. go', 'B. goes', 'C. going', 'D. gone', 'B')");
        db.execSQL("INSERT INTO CauHoiQuiz VALUES (7, 2, 'The report must be submitted ___ Friday.', 'A. on', 'B. at', 'C. in', 'D. of', 'A')");
        db.execSQL("INSERT INTO CauHoiQuiz VALUES (8, 2, 'Our team worked very ___ to finish the project.', 'A. hard', 'B. hardness', 'C. harden', 'D. harderly', 'A')");

        db.execSQL("INSERT INTO CauHoiQuiz VALUES (9, 3, 'Định thức của ma trận đơn vị cấp n bằng bao nhiêu?', 'A. 0', 'B. 1', 'C. n', 'D. -1', 'B')");
        db.execSQL("INSERT INTO CauHoiQuiz VALUES (10, 3, 'Ma trận vuông A khả nghịch khi và chỉ khi điều kiện nào đúng?', 'A. det(A) = 0', 'B. det(A) ≠ 0', 'C. A là ma trận đối xứng', 'D. A có ít nhất một dòng bằng 0', 'B')");
        db.execSQL("INSERT INTO CauHoiQuiz VALUES (11, 3, 'Đạo hàm của hàm số f(x) = x^3 là gì?', 'A. x^2', 'B. 3x', 'C. 3x^2', 'D. 2x^3', 'C')");

        // Gói đã mua khớp với đơn đã thanh toán
        db.execSQL("INSERT INTO GoiDaMua VALUES (1, 'SV001', 1, '16/12/2026', '15/01/2027', 40, 'Còn hạn')");
        db.execSQL("INSERT INTO GoiDaMua VALUES (2, 'SV001', 3, '16/12/2026', '15/01/2027', 15, 'Còn hạn')");
        db.execSQL("INSERT INTO GoiDaMua VALUES (3, 'SV002', 4, '15/12/2026', '29/01/2027', 20, 'Còn hạn')");

        // Giỏ hàng SV001 chứa 2 gói chưa mua
        db.execSQL("INSERT INTO GioHang VALUES (1, 'SV001')");
        db.execSQL("INSERT INTO ChiTietGioHang VALUES (1, 1, 2, 1, 149000)");
        db.execSQL("INSERT INTO ChiTietGioHang VALUES (2, 1, 5, 1, 129000)");

        // Gói yêu thích
        db.execSQL("INSERT INTO YeuThich VALUES (1, 'SV001', 1)");
        db.execSQL("INSERT INTO YeuThich VALUES (2, 'SV001', 2)");

        // Mã khuyến mãi
        db.execSQL("INSERT INTO KhuyenMai VALUES (1, 'STUDY10', 10000, '01/12/2026', '31/12/2026', 'Đang áp dụng')");
        db.execSQL("INSERT INTO KhuyenMai VALUES (2, 'HAPPY20', 20000, '01/12/2026', '31/12/2026', 'Đang áp dụng')");
        db.execSQL("INSERT INTO KhuyenMai VALUES (3, 'HAUI30', 30000, '01/12/2026', '31/12/2026', 'Đang áp dụng')");

        // Đơn hàng và thanh toán
        db.execSQL("INSERT INTO DonHang VALUES (1, 'DH001', 'SV001', '16/12/2026', 188000, 10000, 178000, 'Đã thanh toán')");
        db.execSQL("INSERT INTO ChiTietDonHang VALUES (1, 1, 1, 1, 99000)");
        db.execSQL("INSERT INTO ChiTietDonHang VALUES (2, 1, 3, 1, 89000)");
        db.execSQL("INSERT INTO ThanhToan VALUES (1, 'TT001', 1, 'QR ngân hàng', 178000, '16/12/2026', 'Thành công')");

        db.execSQL("INSERT INTO DonHang VALUES (2, 'DH002', 'SV002', '16/12/2026', 149000, 0, 149000, 'Chờ thanh toán')");
        db.execSQL("INSERT INTO ChiTietDonHang VALUES (3, 2, 2, 1, 149000)");
        db.execSQL("INSERT INTO ThanhToan VALUES (2, 'TT002', 2, 'QR ngân hàng', 149000, '16/12/2026', 'Chờ thanh toán')");

        db.execSQL("INSERT INTO DonHang VALUES (3, 'DH003', 'SV002', '15/12/2026', 119000, 0, 119000, 'Đã thanh toán')");
        db.execSQL("INSERT INTO ChiTietDonHang VALUES (4, 3, 4, 1, 119000)");
        db.execSQL("INSERT INTO ThanhToan VALUES (3, 'TT003', 3, 'QR ngân hàng', 119000, '15/12/2026', 'Thành công')");

        // Đánh giá mẫu
        db.execSQL("INSERT INTO DanhGia VALUES (1, 'DG001', 'SV002', 1, 5, 'Tài liệu dễ hiểu, luyện tập khá hiệu quả.', '16/12/2026', 'Hiển thị')");
        db.execSQL("INSERT INTO DanhGia VALUES (2, 'DG002', 'SV001', 2, 5, 'Lộ trình TOEIC bám sát đề thi chuẩn đầu ra HaUI.', '15/12/2026', 'Hiển thị')");

        // Yêu cầu hỗ trợ mẫu
        db.execSQL("INSERT INTO YeuCauHoTro VALUES (1, 'HT001', 'SV001', 'Không mở được học liệu', 'Mình chưa mở được tài liệu Java.', 'Đang xử lý', '', '16/12/2026')");
        db.execSQL("INSERT INTO YeuCauHoTro VALUES (2, 'HT002', 'SV002', 'Thanh toán thành công', 'Đơn hàng đã được xác nhận.', 'Đã xử lý', 'Hệ thống đã kích hoạt gói học TOEIC 450+ cho bạn.', '15/12/2026')");

        // Lịch sử chat mẫu
        db.execSQL("INSERT INTO LichSuChat VALUES (1, 'CH001', 'SV001', 'Gợi ý gói ôn thi Java?', 'Mình đề xuất Gói ôn thi Java, gồm 12 bài học trong 30 ngày, phù hợp ôn thi học phần tại HaUI.', 1, '16/12/2026 • 10:30')");
        db.execSQL("INSERT INTO LichSuChat VALUES (2, 'CH002', 'SV002', 'Cách mua gói học tập?', 'Bạn chỉ cần chọn gói học, thêm vào giỏ hàng, áp dụng mã STUDY10 và thanh toán QR nhé!', 0, '16/12/2026 • 11:05')");
    }

    public String today() {
        return new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(new Date());
    }

    private String nowDateTime() {
        return new SimpleDateFormat("dd/MM/yyyy • HH:mm", Locale.getDefault()).format(new Date());
    }

    private String addDays(int days) {
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_MONTH, days);
        return new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(cal.getTime());
    }

    // Sinh mã tự động dựa theo MAX(id) để tránh trùng khi xóa bản ghi
    private String generateCode(SQLiteDatabase db, String table, String prefix, int digits) {
        int nextId = 1;
        String sql = "SELECT IFNULL(MAX(" + KEY_ID + "), 0) + 1 FROM " + table;
        Cursor cursor = db.rawQuery(sql, null);
        if (cursor.moveToFirst()) {
            nextId = cursor.getInt(0);
        }
        cursor.close();
        return String.format(Locale.US, "%s%0" + digits + "d", prefix, nextId);
    }

    private boolean isValidTable(String table) {
        if (table == null) {
            return false;
        }
        for (int i = 0; i < ALL_TABLES.length; i++) {
            if (ALL_TABLES[i].equals(table)) {
                return true;
            }
        }
        return false;
    }

    private boolean isMaSinhVienExists(SQLiteDatabase db, String maSv) {
        Cursor cursor = db.rawQuery(
                "SELECT " + KEY_MA_SV + " FROM " + TABLE_SINH_VIEN + " WHERE " + KEY_MA_SV + " = ?",
                new String[]{maSv});
        boolean exists = cursor.moveToFirst();
        cursor.close();
        return exists;
    }

    // Đăng nhập và tài khoản (trả cả trạng thái để Activity báo riêng khi bị khóa)
    public UserItem login(String username, String password, boolean adminOnly) {
        if (username == null || password == null) {
            return null;
        }
        SQLiteDatabase db = this.getReadableDatabase();
        String sql = "SELECT u.id, u.tenDangNhap, u.vaiTro, u.trangThai, s.maSinhVien, s.hoTen, "
                + "s.ngaySinh, s.gioiTinh, s.email, s.dienThoai, s.truong "
                + "FROM " + TABLE_NGUOI_DUNG + " u "
                + "LEFT JOIN " + TABLE_SINH_VIEN + " s ON u.id = s.nguoiDungId "
                + "WHERE u.tenDangNhap = ? AND u.matKhau = ?";
        if (adminOnly) {
            sql += " AND u.vaiTro = 'ADMIN'";
        }

        Cursor cursor = db.rawQuery(sql, new String[]{username.trim(), password});
        UserItem user = null;
        if (cursor.moveToFirst()) {
            user = new UserItem();
            user.id = cursor.getInt(0);
            user.tenDangNhap = cursor.getString(1);
            user.vaiTro = cursor.getString(2);
            user.trangThai = cursor.getString(3);
            user.maSinhVien = cursor.isNull(4) ? "ADMIN" : cursor.getString(4);
            user.hoTen = cursor.isNull(5) ? "Quản trị viên HaUI" : cursor.getString(5);
            user.ngaySinh = cursor.isNull(6) ? "" : cursor.getString(6);
            user.gioiTinh = cursor.isNull(7) ? "" : cursor.getString(7);
            user.email = cursor.isNull(8) ? "" : cursor.getString(8);
            user.dienThoai = cursor.isNull(9) ? "" : cursor.getString(9);
            user.truong = cursor.isNull(10) ? "Trường Đại học Công nghiệp Hà Nội" : cursor.getString(10);
        }
        cursor.close();
        return user;
    }

    public boolean registerStudent(String maSv, String hoTen, String email, String sdt, String truong, String username, String password) {
        if (username == null || password == null || username.trim().isEmpty() || password.isEmpty()) {
            return false;
        }
        String cleanUsername = username.trim();
        String cleanMaSv = (maSv == null) ? "" : maSv.trim();
        String cleanTruong = (truong == null || truong.trim().isEmpty())
                ? "Trường Đại học Công nghiệp Hà Nội"
                : truong.trim();

        SQLiteDatabase db = this.getWritableDatabase();

        // Kiểm tra trùng tên đăng nhập
        Cursor checkUser = db.rawQuery(
                "SELECT " + KEY_ID + " FROM " + TABLE_NGUOI_DUNG + " WHERE " + KEY_TEN_DANG_NHAP + " = ?",
                new String[]{cleanUsername});
        boolean userExists = checkUser.moveToFirst();
        checkUser.close();
        if (userExists) {
            return false;
        }

        // Kiểm tra trùng mã sinh viên nếu người dùng tự nhập
        if (!cleanMaSv.isEmpty() && isMaSinhVienExists(db, cleanMaSv)) {
            return false;
        }

        db.beginTransaction();
        try {
            ContentValues cvUser = new ContentValues();
            cvUser.put(KEY_TEN_DANG_NHAP, cleanUsername);
            cvUser.put("matKhau", password);
            cvUser.put("vaiTro", "SINHVIEN");
            cvUser.put(KEY_TRANG_THAI, "Hoạt động");
            long uid = db.insert(TABLE_NGUOI_DUNG, null, cvUser);
            if (uid == -1) {
                return false;
            }

            String finalMaSv = cleanMaSv;
            if (finalMaSv.isEmpty()) {
                long suffix = uid;
                while (isMaSinhVienExists(db, String.format(Locale.US, "SV%03d", suffix))) {
                    suffix++;
                }
                finalMaSv = String.format(Locale.US, "SV%03d", suffix);
            }

            ContentValues cvSv = new ContentValues();
            cvSv.put(KEY_MA_SV, finalMaSv);
            cvSv.put("nguoiDungId", uid);
            cvSv.put("hoTen", hoTen == null ? "" : hoTen.trim());
            cvSv.put("ngaySinh", "01/01/2005");
            cvSv.put("gioiTinh", "Nam");
            cvSv.put("email", email == null ? "" : email.trim());
            cvSv.put("dienThoai", sdt == null ? "" : sdt.trim());
            cvSv.put("truong", cleanTruong);
            long svRow = db.insert(TABLE_SINH_VIEN, null, cvSv);
            if (svRow == -1) {
                return false;
            }

            db.setTransactionSuccessful();
            return true;
        } finally {
            db.endTransaction();
        }
    }

    public UserItem getStudentProfile(String maSv) {
        if (maSv == null) {
            return null;
        }
        SQLiteDatabase db = this.getReadableDatabase();
        String sql = "SELECT s.maSinhVien, s.hoTen, s.ngaySinh, s.gioiTinh, s.email, s.dienThoai, "
                + "s.truong, u.tenDangNhap, u.trangThai, u.id "
                + "FROM " + TABLE_SINH_VIEN + " s "
                + "JOIN " + TABLE_NGUOI_DUNG + " u ON s.nguoiDungId = u.id "
                + "WHERE s.maSinhVien = ?";
        Cursor cursor = db.rawQuery(sql, new String[]{maSv});
        UserItem user = null;
        if (cursor.moveToFirst()) {
            user = new UserItem();
            user.maSinhVien = cursor.getString(0);
            user.hoTen = cursor.getString(1);
            user.ngaySinh = cursor.getString(2);
            user.gioiTinh = cursor.getString(3);
            user.email = cursor.getString(4);
            user.dienThoai = cursor.getString(5);
            user.truong = cursor.getString(6);
            user.tenDangNhap = cursor.getString(7);
            user.trangThai = cursor.getString(8);
            user.id = cursor.getInt(9);
        }
        cursor.close();
        return user;
    }

    public void updateStudentProfile(String maSv, String hoTen, String ngaySinh, String gioiTinh, String dienThoai, String email, String truong) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("hoTen", hoTen);
        values.put("ngaySinh", ngaySinh);
        values.put("gioiTinh", gioiTinh);
        values.put("dienThoai", dienThoai);
        values.put("email", email);
        values.put("truong", truong);
        db.update(TABLE_SINH_VIEN, values, KEY_MA_SV + " = ?", new String[]{maSv});
    }

    // Gói học
    public List<StudyPackage> getPackages(String maSv, String category, String keyword, boolean includeHidden) {
        List<StudyPackage> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        StringBuilder sql = new StringBuilder();
        sql.append("SELECT id, maGoi, tenGoi, danhMuc, moTa, giaGoc, giaKhuyenMai, thoiHanNgay, soBaiHoc, trangThai ");
        sql.append("FROM ").append(TABLE_GOI_HOC).append(" WHERE 1=1");

        List<String> args = new ArrayList<>();
        if (!includeHidden) {
            sql.append(" AND ").append(KEY_TRANG_THAI).append(" = 'Đang bán'");
        }
        if (category != null && !category.equals("Tất cả") && !category.isEmpty()) {
            sql.append(" AND danhMuc = ?");
            args.add(category);
        }
        if (keyword != null && !keyword.trim().isEmpty()) {
            sql.append(" AND (tenGoi LIKE ? OR danhMuc LIKE ?)");
            String like = "%" + keyword.trim() + "%";
            args.add(like);
            args.add(like);
        }

        Cursor cursor = db.rawQuery(sql.toString(), args.toArray(new String[0]));
        if (cursor.moveToFirst()) {
            while (!cursor.isAfterLast()) {
                StudyPackage pkg = readPackageCursor(db, cursor, maSv);
                list.add(pkg);
                cursor.moveToNext();
            }
        }
        cursor.close();
        return list;
    }

    public StudyPackage getPackageById(int id, String maSv) {
        SQLiteDatabase db = this.getReadableDatabase();
        String sql = "SELECT id, maGoi, tenGoi, danhMuc, moTa, giaGoc, giaKhuyenMai, thoiHanNgay, soBaiHoc, trangThai "
                + "FROM " + TABLE_GOI_HOC + " WHERE " + KEY_ID + " = ?";
        Cursor cursor = db.rawQuery(sql, new String[]{String.valueOf(id)});
        StudyPackage pkg = null;
        if (cursor.moveToFirst()) {
            pkg = readPackageCursor(db, cursor, maSv);
        }
        cursor.close();
        return pkg;
    }

    private StudyPackage readPackageCursor(SQLiteDatabase db, Cursor cursor, String maSv) {
        StudyPackage pkg = new StudyPackage();
        pkg.id = cursor.getInt(0);
        pkg.maGoi = cursor.getString(1);
        pkg.tenGoi = cursor.getString(2);
        pkg.danhMuc = cursor.getString(3);
        pkg.moTa = cursor.getString(4);
        pkg.giaGoc = cursor.getInt(5);
        pkg.giaKhuyenMai = cursor.getInt(6);
        pkg.thoiHanNgay = cursor.getInt(7);
        pkg.soBaiHoc = cursor.getInt(8);
        pkg.trangThai = cursor.getString(9);

        if (maSv != null && !maSv.isEmpty()) {
            Cursor favCursor = db.rawQuery(
                    "SELECT " + KEY_ID + " FROM " + TABLE_YEU_THICH + " WHERE " + KEY_MA_SV + " = ? AND " + KEY_GOI_HOC_ID + " = ?",
                    new String[]{maSv, String.valueOf(pkg.id)});
            pkg.isFavorite = favCursor.moveToFirst();
            favCursor.close();
        }

        Cursor reviewCursor = db.rawQuery(
                "SELECT AVG(soSao), COUNT(*) FROM " + TABLE_DANH_GIA + " WHERE " + KEY_GOI_HOC_ID + " = ? AND " + KEY_TRANG_THAI + " = 'Hiển thị'",
                new String[]{String.valueOf(pkg.id)});
        if (reviewCursor.moveToFirst()) {
            pkg.avgRating = reviewCursor.isNull(0) ? 0.0 : reviewCursor.getDouble(0);
            pkg.reviewCount = reviewCursor.getInt(1);
        }
        reviewCursor.close();
        return pkg;
    }

    public void savePackage(int id, String tenGoi, String danhMuc, String moTa, int giaGoc, int giaKm, int thoiHan, int soBai, String trangThai) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("tenGoi", tenGoi);
        values.put("danhMuc", danhMuc);
        values.put("moTa", moTa);
        values.put("giaGoc", giaGoc);
        values.put("giaKhuyenMai", giaKm);
        values.put("thoiHanNgay", thoiHan);
        values.put("soBaiHoc", soBai);
        values.put(KEY_TRANG_THAI, trangThai);

        if (id > 0) {
            db.update(TABLE_GOI_HOC, values, KEY_ID + " = ?", new String[]{String.valueOf(id)});
        } else {
            values.put("maGoi", generateCode(db, TABLE_GOI_HOC, "GH", 2));
            db.insert(TABLE_GOI_HOC, null, values);
        }
    }

    // Yêu thích
    public boolean toggleFavorite(String maSv, int packageId) {
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT " + KEY_ID + " FROM " + TABLE_YEU_THICH + " WHERE " + KEY_MA_SV + " = ? AND " + KEY_GOI_HOC_ID + " = ?",
                new String[]{maSv, String.valueOf(packageId)});
        if (cursor.moveToFirst()) {
            int favId = cursor.getInt(0);
            cursor.close();
            db.delete(TABLE_YEU_THICH, KEY_ID + " = ?", new String[]{String.valueOf(favId)});
            return false;
        }
        cursor.close();

        ContentValues values = new ContentValues();
        values.put(KEY_MA_SV, maSv);
        values.put(KEY_GOI_HOC_ID, packageId);
        db.insert(TABLE_YEU_THICH, null, values);
        return true;
    }

    public List<StudyPackage> getFavoritePackages(String maSv) {
        List<StudyPackage> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        String sql = "SELECT g.id, g.maGoi, g.tenGoi, g.danhMuc, g.moTa, g.giaGoc, g.giaKhuyenMai, "
                + "g.thoiHanNgay, g.soBaiHoc, g.trangThai "
                + "FROM " + TABLE_GOI_HOC + " g "
                + "JOIN " + TABLE_YEU_THICH + " y ON g.id = y.goiHocId "
                + "WHERE y.maSinhVien = ?";
        Cursor cursor = db.rawQuery(sql, new String[]{maSv});
        if (cursor.moveToFirst()) {
            while (!cursor.isAfterLast()) {
                list.add(readPackageCursor(db, cursor, maSv));
                cursor.moveToNext();
            }
        }
        cursor.close();
        return list;
    }

    // Giỏ hàng
    private int ensureCartId(String maSv) {
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT " + KEY_ID + " FROM " + TABLE_GIO_HANG + " WHERE " + KEY_MA_SV + " = ?",
                new String[]{maSv});
        if (cursor.moveToFirst()) {
            int cartId = cursor.getInt(0);
            cursor.close();
            return cartId;
        }
        cursor.close();

        ContentValues values = new ContentValues();
        values.put(KEY_MA_SV, maSv);
        return (int) db.insert(TABLE_GIO_HANG, null, values);
    }

    public void addToCart(String maSv, int packageId, int price) {
        int cartId = ensureCartId(maSv);
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT " + KEY_ID + ", " + KEY_SO_LUONG + " FROM " + TABLE_CHI_TIET_GIO_HANG
                        + " WHERE gioHangId = ? AND " + KEY_GOI_HOC_ID + " = ?",
                new String[]{String.valueOf(cartId), String.valueOf(packageId)});
        if (cursor.moveToFirst()) {
            int itemId = cursor.getInt(0);
            int nextQty = cursor.getInt(1) + 1;
            ContentValues values = new ContentValues();
            values.put(KEY_SO_LUONG, nextQty);
            db.update(TABLE_CHI_TIET_GIO_HANG, values, KEY_ID + " = ?", new String[]{String.valueOf(itemId)});
        } else {
            ContentValues values = new ContentValues();
            values.put("gioHangId", cartId);
            values.put(KEY_GOI_HOC_ID, packageId);
            values.put(KEY_SO_LUONG, 1);
            values.put(KEY_DON_GIA, price);
            db.insert(TABLE_CHI_TIET_GIO_HANG, null, values);
        }
        cursor.close();
    }

    public List<CartItem> getCartItems(String maSv) {
        List<CartItem> list = new ArrayList<>();
        int cartId = ensureCartId(maSv);
        SQLiteDatabase db = this.getReadableDatabase();
        String sql = "SELECT ct.id, ct.goiHocId, g.tenGoi, g.danhMuc, ct.donGia, ct.soLuong "
                + "FROM " + TABLE_CHI_TIET_GIO_HANG + " ct "
                + "JOIN " + TABLE_GOI_HOC + " g ON ct.goiHocId = g.id "
                + "WHERE ct.gioHangId = ?";
        Cursor cursor = db.rawQuery(sql, new String[]{String.valueOf(cartId)});
        if (cursor.moveToFirst()) {
            while (!cursor.isAfterLast()) {
                CartItem item = new CartItem();
                item.cartItemId = cursor.getInt(0);
                item.packageId = cursor.getInt(1);
                item.tenGoi = cursor.getString(2);
                item.danhMuc = cursor.getString(3);
                item.donGia = cursor.getInt(4);
                item.soLuong = cursor.getInt(5);
                list.add(item);
                cursor.moveToNext();
            }
        }
        cursor.close();
        return list;
    }

    public void updateCartQuantity(int cartItemId, int delta) {
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT " + KEY_SO_LUONG + " FROM " + TABLE_CHI_TIET_GIO_HANG + " WHERE " + KEY_ID + " = ?",
                new String[]{String.valueOf(cartItemId)});
        if (cursor.moveToFirst()) {
            int nextQty = cursor.getInt(0) + delta;
            if (nextQty <= 0) {
                db.delete(TABLE_CHI_TIET_GIO_HANG, KEY_ID + " = ?", new String[]{String.valueOf(cartItemId)});
            } else {
                ContentValues values = new ContentValues();
                values.put(KEY_SO_LUONG, nextQty);
                db.update(TABLE_CHI_TIET_GIO_HANG, values, KEY_ID + " = ?", new String[]{String.valueOf(cartItemId)});
            }
        }
        cursor.close();
    }

    public void removeCartItem(int cartItemId) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_CHI_TIET_GIO_HANG, KEY_ID + " = ?", new String[]{String.valueOf(cartItemId)});
    }

    // Mã khuyến mãi
    public VoucherItem findVoucher(String code) {
        if (code == null || code.trim().isEmpty()) {
            return null;
        }
        SQLiteDatabase db = this.getReadableDatabase();
        String sql = "SELECT id, maCode, giaTriGiam, ngayBatDau, ngayKetThuc, trangThai "
                + "FROM " + TABLE_KHUYEN_MAI
                + " WHERE UPPER(maCode) = UPPER(?) AND " + KEY_TRANG_THAI + " = 'Đang áp dụng'";
        Cursor cursor = db.rawQuery(sql, new String[]{code.trim()});
        VoucherItem voucher = null;
        if (cursor.moveToFirst()) {
            voucher = new VoucherItem();
            voucher.id = cursor.getInt(0);
            voucher.maCode = cursor.getString(1);
            voucher.giaTriGiam = cursor.getInt(2);
            voucher.ngayBatDau = cursor.getString(3);
            voucher.ngayKetThuc = cursor.getString(4);
            voucher.trangThai = cursor.getString(5);
        }
        cursor.close();
        return voucher;
    }

    // Đơn hàng và thanh toán
    public OrderItem createOrderFromCart(String maSv, int discount) {
        List<CartItem> items = getCartItems(maSv);
        if (items.isEmpty()) {
            return null;
        }

        int subTotal = 0;
        for (int i = 0; i < items.size(); i++) {
            subTotal += items.get(i).getThanhTien();
        }
        int safeDiscount = Math.max(0, discount);
        int finalTotal = Math.max(0, subTotal - safeDiscount);
        int cartId = ensureCartId(maSv);

        SQLiteDatabase db = this.getWritableDatabase();
        long orderId = -1;

        db.beginTransaction();
        try {
            String maDon = generateCode(db, TABLE_DON_HANG, "DH", 3);
            ContentValues orderValues = new ContentValues();
            orderValues.put("maDon", maDon);
            orderValues.put(KEY_MA_SV, maSv);
            orderValues.put("ngayDat", today());
            orderValues.put("tamTinh", subTotal);
            orderValues.put("giamGia", safeDiscount);
            orderValues.put("tongTien", finalTotal);
            orderValues.put(KEY_TRANG_THAI, "Chờ thanh toán");
            orderId = db.insert(TABLE_DON_HANG, null, orderValues);
            if (orderId == -1) {
                return null;
            }

            for (int i = 0; i < items.size(); i++) {
                CartItem item = items.get(i);
                ContentValues detailValues = new ContentValues();
                detailValues.put("donHangId", orderId);
                detailValues.put(KEY_GOI_HOC_ID, item.packageId);
                detailValues.put(KEY_SO_LUONG, item.soLuong);
                detailValues.put(KEY_DON_GIA, item.donGia);
                db.insert(TABLE_CHI_TIET_DON_HANG, null, detailValues);
            }

            String maThanhToan = generateCode(db, TABLE_THANH_TOAN, "TT", 3);
            ContentValues payValues = new ContentValues();
            payValues.put("maThanhToan", maThanhToan);
            payValues.put("donHangId", orderId);
            payValues.put("phuongThuc", "QR ngân hàng");
            payValues.put("soTien", finalTotal);
            payValues.put("ngayThanhToan", today());
            payValues.put(KEY_TRANG_THAI, "Chờ thanh toán");
            db.insert(TABLE_THANH_TOAN, null, payValues);

            db.delete(TABLE_CHI_TIET_GIO_HANG, "gioHangId = ?", new String[]{String.valueOf(cartId)});
            db.setTransactionSuccessful();
        } finally {
            db.endTransaction();
        }

        return getOrderById((int) orderId);
    }

    public void confirmOrderPayment(int orderId) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.beginTransaction();
        try {
            Cursor orderCursor = db.rawQuery(
                    "SELECT " + KEY_MA_SV + " FROM " + TABLE_DON_HANG + " WHERE " + KEY_ID + " = ?",
                    new String[]{String.valueOf(orderId)});
            if (!orderCursor.moveToFirst()) {
                orderCursor.close();
                return;
            }
            String maSv = orderCursor.getString(0);
            orderCursor.close();

            ContentValues orderValues = new ContentValues();
            orderValues.put(KEY_TRANG_THAI, "Đã thanh toán");
            db.update(TABLE_DON_HANG, orderValues, KEY_ID + " = ?", new String[]{String.valueOf(orderId)});

            ContentValues payValues = new ContentValues();
            payValues.put(KEY_TRANG_THAI, "Thành công");
            payValues.put("ngayThanhToan", today());
            db.update(TABLE_THANH_TOAN, payValues, "donHangId = ?", new String[]{String.valueOf(orderId)});

            String detailSql = "SELECT ct.goiHocId, g.thoiHanNgay "
                    + "FROM " + TABLE_CHI_TIET_DON_HANG + " ct "
                    + "JOIN " + TABLE_GOI_HOC + " g ON ct.goiHocId = g.id "
                    + "WHERE ct.donHangId = ?";
            Cursor detailCursor = db.rawQuery(detailSql, new String[]{String.valueOf(orderId)});
            if (detailCursor.moveToFirst()) {
                while (!detailCursor.isAfterLast()) {
                    int pkgId = detailCursor.getInt(0);
                    int thoiHan = detailCursor.getInt(1);

                    Cursor checkCursor = db.rawQuery(
                            "SELECT " + KEY_ID + " FROM " + TABLE_GOI_DA_MUA + " WHERE " + KEY_MA_SV + " = ? AND " + KEY_GOI_HOC_ID + " = ?",
                            new String[]{maSv, String.valueOf(pkgId)});
                    if (!checkCursor.moveToFirst()) {
                        int days = thoiHan > 0 ? thoiHan : 30;
                        ContentValues enrollValues = new ContentValues();
                        enrollValues.put(KEY_MA_SV, maSv);
                        enrollValues.put(KEY_GOI_HOC_ID, pkgId);
                        enrollValues.put("ngayBatDau", today());
                        enrollValues.put("ngayHetHan", addDays(days));
                        enrollValues.put(KEY_TIEN_DO, 0);
                        enrollValues.put(KEY_TRANG_THAI, "Còn hạn");
                        db.insert(TABLE_GOI_DA_MUA, null, enrollValues);
                    }
                    checkCursor.close();
                    detailCursor.moveToNext();
                }
            }
            detailCursor.close();

            db.setTransactionSuccessful();
        } finally {
            db.endTransaction();
        }
    }

    public List<OrderItem> getOrders(String maSvFilter, String statusFilter) {
        List<OrderItem> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        StringBuilder sql = new StringBuilder();
        sql.append("SELECT d.id, d.maDon, d.maSinhVien, s.hoTen, d.ngayDat, d.tamTinh, d.giamGia, d.tongTien, d.trangThai ");
        sql.append("FROM ").append(TABLE_DON_HANG).append(" d ");
        sql.append("LEFT JOIN ").append(TABLE_SINH_VIEN).append(" s ON d.maSinhVien = s.maSinhVien WHERE 1=1");

        List<String> args = new ArrayList<>();
        if (maSvFilter != null && !maSvFilter.isEmpty()) {
            sql.append(" AND d.").append(KEY_MA_SV).append(" = ?");
            args.add(maSvFilter);
        }
        if (statusFilter != null && !statusFilter.equals("Tất cả") && !statusFilter.isEmpty()) {
            sql.append(" AND d.").append(KEY_TRANG_THAI).append(" = ?");
            args.add(statusFilter);
        }
        sql.append(" ORDER BY d.id DESC");

        Cursor cursor = db.rawQuery(sql.toString(), args.toArray(new String[0]));
        if (cursor.moveToFirst()) {
            while (!cursor.isAfterLast()) {
                list.add(readOrderCursor(db, cursor));
                cursor.moveToNext();
            }
        }
        cursor.close();
        return list;
    }

    public OrderItem getOrderById(int orderId) {
        SQLiteDatabase db = this.getReadableDatabase();
        String sql = "SELECT d.id, d.maDon, d.maSinhVien, s.hoTen, d.ngayDat, d.tamTinh, d.giamGia, d.tongTien, d.trangThai "
                + "FROM " + TABLE_DON_HANG + " d "
                + "LEFT JOIN " + TABLE_SINH_VIEN + " s ON d.maSinhVien = s.maSinhVien "
                + "WHERE d.id = ?";
        Cursor cursor = db.rawQuery(sql, new String[]{String.valueOf(orderId)});
        OrderItem order = null;
        if (cursor.moveToFirst()) {
            order = readOrderCursor(db, cursor);
        }
        cursor.close();
        return order;
    }

    private OrderItem readOrderCursor(SQLiteDatabase db, Cursor cursor) {
        OrderItem order = new OrderItem();
        order.id = cursor.getInt(0);
        order.maDon = cursor.getString(1);
        order.maSinhVien = cursor.getString(2);
        order.tenSinhVien = cursor.isNull(3) ? order.maSinhVien : cursor.getString(3);
        order.ngayDat = cursor.getString(4);
        order.tamTinh = cursor.getInt(5);
        order.giamGia = cursor.getInt(6);
        order.tongTien = cursor.getInt(7);
        order.trangThai = cursor.getString(8);

        String detailSql = "SELECT g.tenGoi, ct.soLuong, ct.donGia "
                + "FROM " + TABLE_CHI_TIET_DON_HANG + " ct "
                + "JOIN " + TABLE_GOI_HOC + " g ON ct.goiHocId = g.id "
                + "WHERE ct.donHangId = ?";
        Cursor detailCursor = db.rawQuery(detailSql, new String[]{String.valueOf(order.id)});
        StringBuilder sb = new StringBuilder();
        if (detailCursor.moveToFirst()) {
            while (!detailCursor.isAfterLast()) {
                if (sb.length() > 0) {
                    sb.append("\n");
                }
                sb.append(detailCursor.getString(0))
                        .append(" x").append(detailCursor.getInt(1))
                        .append(" (").append(detailCursor.getInt(2)).append(" đ)");
                detailCursor.moveToNext();
            }
        }
        detailCursor.close();
        order.tomTatGoi = sb.length() > 0 ? sb.toString() : "Gói học StudyHub";

        Cursor payCursor = db.rawQuery(
                "SELECT maThanhToan, phuongThuc, ngayThanhToan FROM " + TABLE_THANH_TOAN + " WHERE donHangId = ?",
                new String[]{String.valueOf(order.id)});
        if (payCursor.moveToFirst()) {
            order.maThanhToan = payCursor.getString(0);
            order.phuongThuc = payCursor.getString(1);
            order.ngayThanhToan = payCursor.getString(2);
        } else {
            order.maThanhToan = String.format(Locale.US, "TT%03d", order.id);
            order.phuongThuc = "QR ngân hàng";
            order.ngayThanhToan = order.ngayDat;
        }
        payCursor.close();
        return order;
    }

    // Gói đã mua, học liệu và bài kiểm tra
    public List<EnrolledPackage> getEnrolledPackages(String maSv) {
        List<EnrolledPackage> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        String sql = "SELECT gm.id, gm.goiHocId, g.tenGoi, g.danhMuc, gm.ngayBatDau, gm.ngayHetHan, gm.phanTramTienDo, gm.trangThai "
                + "FROM " + TABLE_GOI_DA_MUA + " gm "
                + "JOIN " + TABLE_GOI_HOC + " g ON gm.goiHocId = g.id "
                + "WHERE gm.maSinhVien = ?";
        Cursor cursor = db.rawQuery(sql, new String[]{maSv});
        if (cursor.moveToFirst()) {
            while (!cursor.isAfterLast()) {
                EnrolledPackage item = new EnrolledPackage();
                item.id = cursor.getInt(0);
                item.packageId = cursor.getInt(1);
                item.tenGoi = cursor.getString(2);
                item.danhMuc = cursor.getString(3);
                item.ngayBatDau = cursor.getString(4);
                item.ngayHetHan = cursor.getString(5);
                item.phanTramTienDo = cursor.getInt(6);
                item.trangThai = cursor.getString(7);
                list.add(item);
                cursor.moveToNext();
            }
        }
        cursor.close();
        return list;
    }

    public int updateLearningProgress(String maSv, int packageId, int increment) {
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT " + KEY_ID + ", " + KEY_TIEN_DO + " FROM " + TABLE_GOI_DA_MUA
                        + " WHERE " + KEY_MA_SV + " = ? AND " + KEY_GOI_HOC_ID + " = ?",
                new String[]{maSv, String.valueOf(packageId)});
        int next = 0;
        if (cursor.moveToFirst()) {
            int id = cursor.getInt(0);
            next = Math.max(0, Math.min(100, cursor.getInt(1) + increment));
            ContentValues values = new ContentValues();
            values.put(KEY_TIEN_DO, next);
            db.update(TABLE_GOI_DA_MUA, values, KEY_ID + " = ?", new String[]{String.valueOf(id)});
        }
        cursor.close();
        return next;
    }

    public List<MaterialItem> getMaterialsByPackage(int packageId) {
        List<MaterialItem> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        String sql = "SELECT id, goiHocId, tieuDe, loaiHocLieu, duongDan, noiDungTomTat, thuTu "
                + "FROM " + TABLE_HOC_LIEU + " WHERE " + KEY_GOI_HOC_ID + " = ? ORDER BY " + KEY_THU_TU + " ASC";
        Cursor cursor = db.rawQuery(sql, new String[]{String.valueOf(packageId)});
        if (cursor.moveToFirst()) {
            while (!cursor.isAfterLast()) {
                MaterialItem item = new MaterialItem();
                item.id = cursor.getInt(0);
                item.packageId = cursor.getInt(1);
                item.tieuDe = cursor.getString(2);
                item.loaiHocLieu = cursor.getString(3);
                item.duongDan = cursor.getString(4);
                item.noiDungTomTat = cursor.getString(5);
                item.thuTu = cursor.getInt(6);
                list.add(item);
                cursor.moveToNext();
            }
        }
        cursor.close();
        return list;
    }

    public void addMaterial(int packageId, String tieuDe, String loai, String link) {
        SQLiteDatabase db = this.getWritableDatabase();
        int nextOrder = 1;
        Cursor orderCursor = db.rawQuery(
                "SELECT IFNULL(MAX(" + KEY_THU_TU + "), 0) + 1 FROM " + TABLE_HOC_LIEU + " WHERE " + KEY_GOI_HOC_ID + " = ?",
                new String[]{String.valueOf(packageId)});
        if (orderCursor.moveToFirst()) {
            nextOrder = orderCursor.getInt(0);
        }
        orderCursor.close();

        ContentValues values = new ContentValues();
        values.put("maHocLieu", generateCode(db, TABLE_HOC_LIEU, "HL", 2));
        values.put(KEY_GOI_HOC_ID, packageId);
        values.put("tieuDe", tieuDe);
        values.put("loaiHocLieu", loai);
        values.put("duongDan", link);
        values.put("noiDungTomTat", "Nội dung học liệu thuộc chương trình đào tạo StudyHub HaUI.");
        values.put(KEY_THU_TU, nextOrder);
        db.insert(TABLE_HOC_LIEU, null, values);
    }

    public int getQuizIdForPackage(int packageId) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT " + KEY_ID + " FROM " + TABLE_BAI_KIEM_TRA + " WHERE " + KEY_GOI_HOC_ID + " = ?",
                new String[]{String.valueOf(packageId)});
        int quizId = -1;
        if (cursor.moveToFirst()) {
            quizId = cursor.getInt(0);
        }
        cursor.close();
        return quizId;
    }

    public String getQuizTitleForPackage(int packageId) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT tieuDe FROM " + TABLE_BAI_KIEM_TRA + " WHERE " + KEY_GOI_HOC_ID + " = ?",
                new String[]{String.valueOf(packageId)});
        String title = "Chưa có bài kiểm tra";
        if (cursor.moveToFirst()) {
            title = cursor.getString(0);
        }
        cursor.close();
        return title;
    }

    public List<QuizQuestion> getQuizQuestions(int quizId) {
        List<QuizQuestion> list = new ArrayList<>();
        if (quizId <= 0) {
            return list;
        }
        SQLiteDatabase db = this.getReadableDatabase();
        String sql = "SELECT id, baiKiemTraId, noiDungCauHoi, dapAnA, dapAnB, dapAnC, dapAnD, dapAnDung "
                + "FROM " + TABLE_CAU_HOI_QUIZ + " WHERE baiKiemTraId = ?";
        Cursor cursor = db.rawQuery(sql, new String[]{String.valueOf(quizId)});
        if (cursor.moveToFirst()) {
            while (!cursor.isAfterLast()) {
                QuizQuestion question = new QuizQuestion();
                question.id = cursor.getInt(0);
                question.quizId = cursor.getInt(1);
                question.noiDungCauHoi = cursor.getString(2);
                question.dapAnA = cursor.getString(3);
                question.dapAnB = cursor.getString(4);
                question.dapAnC = cursor.getString(5);
                question.dapAnD = cursor.getString(6);
                question.dapAnDung = cursor.getString(7);
                list.add(question);
                cursor.moveToNext();
            }
        }
        cursor.close();
        return list;
    }

    public void addQuiz(int packageId, String tieuDe, int soCau) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("maBaiKiemTra", generateCode(db, TABLE_BAI_KIEM_TRA, "QZ", 2));
        values.put(KEY_GOI_HOC_ID, packageId);
        values.put("tieuDe", tieuDe);
        values.put("tongSoCauHoi", soCau);
        values.put("thoiGianPhut", 15);
        db.insert(TABLE_BAI_KIEM_TRA, null, values);
    }

    // Đánh giá
    public List<ReviewItem> getReviews(int packageIdFilter, String starFilter) {
        List<ReviewItem> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        StringBuilder sql = new StringBuilder();
        sql.append("SELECT d.id, d.maDanhGia, d.maSinhVien, s.hoTen, g.tenGoi, d.soSao, d.binhLuan, d.ngayDanhGia, d.trangThai ");
        sql.append("FROM ").append(TABLE_DANH_GIA).append(" d ");
        sql.append("LEFT JOIN ").append(TABLE_SINH_VIEN).append(" s ON d.maSinhVien = s.maSinhVien ");
        sql.append("LEFT JOIN ").append(TABLE_GOI_HOC).append(" g ON d.goiHocId = g.id WHERE 1=1");

        List<String> args = new ArrayList<>();
        if (packageIdFilter > 0) {
            sql.append(" AND d.").append(KEY_GOI_HOC_ID).append(" = ?");
            args.add(String.valueOf(packageIdFilter));
        }
        if (starFilter != null && starFilter.contains("5")) {
            sql.append(" AND d.soSao = 5");
        } else if (starFilter != null && starFilter.contains("Cần")) {
            sql.append(" AND d.soSao <= 3");
        }
        sql.append(" ORDER BY d.id DESC");

        Cursor cursor = db.rawQuery(sql.toString(), args.toArray(new String[0]));
        if (cursor.moveToFirst()) {
            while (!cursor.isAfterLast()) {
                ReviewItem item = new ReviewItem();
                item.id = cursor.getInt(0);
                item.maDanhGia = cursor.getString(1);
                item.maSinhVien = cursor.getString(2);
                item.tenSinhVien = cursor.isNull(3) ? item.maSinhVien : cursor.getString(3);
                item.tenGoi = cursor.isNull(4) ? "Gói học" : cursor.getString(4);
                item.soSao = cursor.getInt(5);
                item.binhLuan = cursor.getString(6);
                item.ngayDanhGia = cursor.getString(7);
                item.trangThai = cursor.getString(8);
                list.add(item);
                cursor.moveToNext();
            }
        }
        cursor.close();
        return list;
    }

    public void addReview(String maSv, int packageId, int stars, String comment) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("maDanhGia", generateCode(db, TABLE_DANH_GIA, "DG", 3));
        values.put(KEY_MA_SV, maSv);
        values.put(KEY_GOI_HOC_ID, packageId);
        values.put("soSao", stars);
        values.put("binhLuan", comment);
        values.put("ngayDanhGia", today());
        values.put(KEY_TRANG_THAI, "Hiển thị");
        db.insert(TABLE_DANH_GIA, null, values);
    }

    public void toggleReviewVisibility(int id, String current) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KEY_TRANG_THAI, "Hiển thị".equals(current) ? "Đã ẩn" : "Hiển thị");
        db.update(TABLE_DANH_GIA, values, KEY_ID + " = ?", new String[]{String.valueOf(id)});
    }

    // Hỗ trợ sinh viên
    public List<SupportTicket> getSupportTickets(String maSvFilter, String statusFilter) {
        List<SupportTicket> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        StringBuilder sql = new StringBuilder();
        sql.append("SELECT y.id, y.maYeuCau, y.maSinhVien, s.hoTen, y.tieuDe, y.noiDung, y.trangThai, y.phanHoiAdmin, y.ngayGui ");
        sql.append("FROM ").append(TABLE_YEU_CAU_HO_TRO).append(" y ");
        sql.append("LEFT JOIN ").append(TABLE_SINH_VIEN).append(" s ON y.maSinhVien = s.maSinhVien WHERE 1=1");

        List<String> args = new ArrayList<>();
        if (maSvFilter != null && !maSvFilter.isEmpty()) {
            sql.append(" AND y.").append(KEY_MA_SV).append(" = ?");
            args.add(maSvFilter);
        }
        if (statusFilter != null && !statusFilter.equals("Tất cả") && !statusFilter.isEmpty()) {
            sql.append(" AND y.").append(KEY_TRANG_THAI).append(" = ?");
            args.add(statusFilter);
        }
        sql.append(" ORDER BY y.id DESC");

        Cursor cursor = db.rawQuery(sql.toString(), args.toArray(new String[0]));
        if (cursor.moveToFirst()) {
            while (!cursor.isAfterLast()) {
                SupportTicket ticket = new SupportTicket();
                ticket.id = cursor.getInt(0);
                ticket.maYeuCau = cursor.getString(1);
                ticket.maSinhVien = cursor.getString(2);
                ticket.tenSinhVien = cursor.isNull(3) ? ticket.maSinhVien : cursor.getString(3);
                ticket.tieuDe = cursor.getString(4);
                ticket.noiDung = cursor.getString(5);
                ticket.trangThai = cursor.getString(6);
                ticket.phanHoiAdmin = cursor.isNull(7) ? "" : cursor.getString(7);
                ticket.ngayGui = cursor.getString(8);
                list.add(ticket);
                cursor.moveToNext();
            }
        }
        cursor.close();
        return list;
    }

    public void addSupportTicket(String maSv, String tieuDe, String noiDung) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("maYeuCau", generateCode(db, TABLE_YEU_CAU_HO_TRO, "HT", 3));
        values.put(KEY_MA_SV, maSv);
        values.put("tieuDe", tieuDe);
        values.put("noiDung", noiDung);
        values.put(KEY_TRANG_THAI, "Đang xử lý");
        values.put("phanHoiAdmin", "");
        values.put("ngayGui", today());
        db.insert(TABLE_YEU_CAU_HO_TRO, null, values);
    }

    public void replySupportTicket(int id, String reply, String status) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("phanHoiAdmin", reply);
        values.put(KEY_TRANG_THAI, status);
        db.update(TABLE_YEU_CAU_HO_TRO, values, KEY_ID + " = ?", new String[]{String.valueOf(id)});
    }

    // Quản trị người dùng, khuyến mãi và lịch sử chat
    public List<UserItem> getStudents(String statusFilter, String keyword) {
        List<UserItem> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        StringBuilder sql = new StringBuilder();
        sql.append("SELECT s.maSinhVien, s.hoTen, s.ngaySinh, s.gioiTinh, s.email, s.dienThoai, s.truong, u.tenDangNhap, u.trangThai, u.id ");
        sql.append("FROM ").append(TABLE_SINH_VIEN).append(" s ");
        sql.append("JOIN ").append(TABLE_NGUOI_DUNG).append(" u ON s.nguoiDungId = u.id WHERE 1=1");

        List<String> args = new ArrayList<>();
        if (statusFilter != null && !statusFilter.equals("Tất cả") && !statusFilter.isEmpty()) {
            sql.append(" AND u.").append(KEY_TRANG_THAI).append(" = ?");
            args.add(statusFilter);
        }
        if (keyword != null && !keyword.trim().isEmpty()) {
            sql.append(" AND (s.hoTen LIKE ? OR s.maSinhVien LIKE ?)");
            String like = "%" + keyword.trim() + "%";
            args.add(like);
            args.add(like);
        }

        Cursor cursor = db.rawQuery(sql.toString(), args.toArray(new String[0]));
        if (cursor.moveToFirst()) {
            while (!cursor.isAfterLast()) {
                UserItem user = new UserItem();
                user.maSinhVien = cursor.getString(0);
                user.hoTen = cursor.getString(1);
                user.ngaySinh = cursor.getString(2);
                user.gioiTinh = cursor.getString(3);
                user.email = cursor.getString(4);
                user.dienThoai = cursor.getString(5);
                user.truong = cursor.getString(6);
                user.tenDangNhap = cursor.getString(7);
                user.trangThai = cursor.getString(8);
                user.id = cursor.getInt(9);
                list.add(user);
                cursor.moveToNext();
            }
        }
        cursor.close();
        return list;
    }

    public void toggleUserStatus(int userId, String currentStatus) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KEY_TRANG_THAI, "Hoạt động".equals(currentStatus) ? "Đã khóa" : "Hoạt động");
        db.update(TABLE_NGUOI_DUNG, values, KEY_ID + " = ?", new String[]{String.valueOf(userId)});
    }

    public List<VoucherItem> getAllVouchers() {
        List<VoucherItem> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        String sql = "SELECT id, maCode, giaTriGiam, ngayBatDau, ngayKetThuc, trangThai "
                + "FROM " + TABLE_KHUYEN_MAI + " ORDER BY id DESC";
        Cursor cursor = db.rawQuery(sql, null);
        if (cursor.moveToFirst()) {
            while (!cursor.isAfterLast()) {
                VoucherItem voucher = new VoucherItem();
                voucher.id = cursor.getInt(0);
                voucher.maCode = cursor.getString(1);
                voucher.giaTriGiam = cursor.getInt(2);
                voucher.ngayBatDau = cursor.getString(3);
                voucher.ngayKetThuc = cursor.getString(4);
                voucher.trangThai = cursor.getString(5);
                list.add(voucher);
                cursor.moveToNext();
            }
        }
        cursor.close();
        return list;
    }

    public void saveVoucher(int id, String code, int amount, String start, String end, String status) {
        if (code == null || code.trim().isEmpty()) {
            return;
        }
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("maCode", code.trim().toUpperCase(Locale.ROOT));
        values.put("giaTriGiam", amount);
        values.put("ngayBatDau", start);
        values.put("ngayKetThuc", end);
        values.put(KEY_TRANG_THAI, status);
        if (id > 0) {
            db.update(TABLE_KHUYEN_MAI, values, KEY_ID + " = ?", new String[]{String.valueOf(id)});
        } else {
            db.insert(TABLE_KHUYEN_MAI, null, values);
        }
    }

    public void saveChatLog(String maSv, String question, String answer, int pkgId) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("maChat", generateCode(db, TABLE_LICH_SU_CHAT, "CH", 3));
        values.put(KEY_MA_SV, maSv);
        values.put("cauHoi", question);
        values.put("cauTraLoi", answer);
        values.put("goiDeXuatId", pkgId);
        values.put("thoiGian", nowDateTime());
        db.insert(TABLE_LICH_SU_CHAT, null, values);
    }

    public List<String[]> getAllChatLogs(String keyword) {
        List<String[]> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        String sql = "SELECT maChat, maSinhVien, cauHoi, cauTraLoi, thoiGian FROM " + TABLE_LICH_SU_CHAT;
        String[] args = null;
        if (keyword != null && !keyword.trim().isEmpty()) {
            sql += " WHERE cauHoi LIKE ? OR " + KEY_MA_SV + " LIKE ?";
            String like = "%" + keyword.trim() + "%";
            args = new String[]{like, like};
        }
        sql += " ORDER BY id DESC";

        Cursor cursor = db.rawQuery(sql, args);
        if (cursor.moveToFirst()) {
            while (!cursor.isAfterLast()) {
                list.add(new String[]{
                        cursor.getString(0),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getString(3),
                        cursor.getString(4)
                });
                cursor.moveToNext();
            }
        }
        cursor.close();
        return list;
    }

    // Thống kê
    public int getTotalRevenue() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT SUM(tongTien) FROM " + TABLE_DON_HANG + " WHERE " + KEY_TRANG_THAI + " = 'Đã thanh toán'",
                null);
        int sum = 0;
        if (cursor.moveToFirst() && !cursor.isNull(0)) {
            sum = cursor.getInt(0);
        }
        cursor.close();
        return sum;
    }

    public int countTable(String table) {
        if (!isValidTable(table)) {
            return 0;
        }
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM " + table, null);
        int count = 0;
        if (cursor.moveToFirst()) {
            count = cursor.getInt(0);
        }
        cursor.close();
        return count;
    }
}
