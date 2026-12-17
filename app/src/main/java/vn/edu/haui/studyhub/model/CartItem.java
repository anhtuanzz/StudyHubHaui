package vn.edu.haui.studyhub.model;

public class CartItem {
    public int cartItemId;
    public int packageId;
    public String tenGoi;
    public String danhMuc;
    public int donGia;
    public int soLuong;

    public int getThanhTien() {
        return donGia * soLuong;
    }
}
