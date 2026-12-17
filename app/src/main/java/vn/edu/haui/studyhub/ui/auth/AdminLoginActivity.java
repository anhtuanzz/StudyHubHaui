package vn.edu.haui.studyhub.ui.auth;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import vn.edu.haui.studyhub.R;
import vn.edu.haui.studyhub.database.DatabaseHelper;
import vn.edu.haui.studyhub.model.UserItem;
import vn.edu.haui.studyhub.ui.admin.AdminMainActivity;
import vn.edu.haui.studyhub.util.SessionManager;

public class AdminLoginActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_login);
        DatabaseHelper db = new DatabaseHelper(this);
        SessionManager session = new SessionManager(this);

        EditText edtUser = findViewById(R.id.edtAdminUser);
        EditText edtPass = findViewById(R.id.edtAdminPass);

        findViewById(R.id.btnAdminLogin).setOnClickListener(v -> {
            String u = edtUser.getText().toString().trim();
            String p = edtPass.getText().toString().trim();
            if (u.isEmpty() || p.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đầy đủ tài khoản và mật khẩu!", Toast.LENGTH_SHORT).show();
                return;
            }
            UserItem admin = db.login(u, p, true);
            if (admin == null) {
                Toast.makeText(this, "Tài khoản quản trị không hợp lệ!", Toast.LENGTH_SHORT).show();
                return;
            }
            if ("Đã khóa".equals(admin.trangThai)) {
                Toast.makeText(this, "Tài khoản quản trị đang bị khóa!", Toast.LENGTH_SHORT).show();
                return;
            }
            session.saveLogin(admin.id, admin.tenDangNhap, admin.vaiTro, admin.maSinhVien, admin.hoTen);
            Intent i = new Intent(this, AdminMainActivity.class);
            i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(i);
        });

        findViewById(R.id.btnBackStudent).setOnClickListener(v -> finish());
    }
}
