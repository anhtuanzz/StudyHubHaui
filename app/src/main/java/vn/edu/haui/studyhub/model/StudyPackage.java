package vn.edu.haui.studyhub.model;

public class StudyPackage {
    public int id;
    public String maGoi;
    public String tenGoi;
    public String danhMuc;
    public String moTa;
    public int giaGoc;
    public int giaKhuyenMai;
    public int thoiHanNgay;
    public int soBaiHoc;
    public String trangThai;
    public boolean isFavorite;
    public double avgRating;
    public int reviewCount;

    public int getFinalPrice() {
        return giaKhuyenMai > 0 ? giaKhuyenMai : giaGoc;
    }

    public int getSavings() {
        return (giaKhuyenMai > 0 && giaGoc > giaKhuyenMai) ? (giaGoc - giaKhuyenMai) : 0;
    }

    public String getMonogram() {
        if (tenGoi == null || tenGoi.isEmpty()) return "SH";
        String lower = tenGoi.toLowerCase();
        if (lower.contains("java")) return "J";
        if (lower.contains("toeic") || danhMuc.equalsIgnoreCase("Tiếng Anh")) return "Aa";
        if (lower.contains("toán") || danhMuc.equalsIgnoreCase("Toán")) return "Σ";
        if (lower.contains("cơ sở dữ liệu") || danhMuc.equalsIgnoreCase("CSDL")) return "DB";
        if (lower.contains("android")) return "</>";
        return tenGoi.substring(0, 1).toUpperCase();
    }
}
