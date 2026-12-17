package vn.edu.haui.studyhub.ui.admin;

import android.app.AlertDialog;
import android.os.Bundle;
import vn.edu.haui.studyhub.database.DatabaseHelper;
import vn.edu.haui.studyhub.model.UserItem;
import androidx.appcompat.app.AppCompatActivity;

public class AdminUserDetailActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        DatabaseHelper db = new DatabaseHelper(this);
        String maSv = getIntent().getStringExtra("ma_sv");
        UserItem u = db.getStudentProfile(maSv != null ? maSv : "SV001");
        String msg = u == null ? "Không tìm thấy sinh viên" :
                "Mã SV: " + u.maSinhVien + "\nHọ tên: " + u.hoTen + "\nNgày sinh: " + u.ngaySinh +
                "\nGiới tính: " + u.gioiTinh + "\nEmail: " + u.email + "\nĐiện thoại: " + u.dienThoai + "\nTrạng thái: " + u.trangThai;
        new AlertDialog.Builder(this)
                .setTitle("Hồ sơ sinh viên")
                .setMessage(msg)
                .setPositiveButton("Đóng", (d, w) -> finish())
                .setCancelable(false)
                .show();
    }
}
