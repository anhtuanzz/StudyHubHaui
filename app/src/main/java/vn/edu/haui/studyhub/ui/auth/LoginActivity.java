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
import vn.edu.haui.studyhub.ui.student.StudentMainActivity;
import vn.edu.haui.studyhub.util.SessionManager;

public class LoginActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        SessionManager session = new SessionManager(this);
        if (session.isLoggedIn()) {
            if ("ADMIN".equals(session.getRole())) {
                startActivity(new Intent(this, AdminMainActivity.class));
            } else {
                startActivity(new Intent(this, StudentMainActivity.class));
            }
            finish();
            return;
        }
        setContentView(R.layout.activity_login);

        DatabaseHelper db = new DatabaseHelper(this);
        EditText edtUser = findViewById(R.id.edtUsername);
        EditText edtPass = findViewById(R.id.edtPassword);

        findViewById(R.id.btnLogin).setOnClickListener(v -> {
            String u = edtUser.getText().toString().trim();
            String p = edtPass.getText().toString().trim();
            if (u.isEmpty() || p.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đầy đủ tài khoản và mật khẩu!", Toast.LENGTH_SHORT).show();
                return;
            }
            UserItem user = db.login(u, p, false);
            if (user == null) {
                Toast.makeText(this, "Sai tài khoản hoặc mật khẩu!", Toast.LENGTH_SHORT).show();
                return;
            }
            if ("Đã khóa".equals(user.trangThai)) {
                Toast.makeText(this, "Tài khoản này đang bị khóa!", Toast.LENGTH_SHORT).show();
                return;
            }
            session.saveLogin(user.id, user.tenDangNhap, user.vaiTro, user.maSinhVien, user.hoTen);
            if ("ADMIN".equals(user.vaiTro)) {
                startActivity(new Intent(this, AdminMainActivity.class));
            } else {
                startActivity(new Intent(this, StudentMainActivity.class));
            }
            finish();
        });

        findViewById(R.id.btnGoRegister).setOnClickListener(v ->
                startActivity(new Intent(this, RegisterActivity.class)));

        findViewById(R.id.btnGoAdminLogin).setOnClickListener(v ->
                startActivity(new Intent(this, AdminLoginActivity.class)));

        findViewById(R.id.tvForgotPass).setOnClickListener(v ->
                Toast.makeText(this, "Vui lòng liên hệ quản trị viên để cấp lại mật khẩu.", Toast.LENGTH_LONG).show());
    }
}
