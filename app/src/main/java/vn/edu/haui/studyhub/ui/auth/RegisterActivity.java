package vn.edu.haui.studyhub.ui.auth;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import vn.edu.haui.studyhub.R;
import vn.edu.haui.studyhub.database.DatabaseHelper;

public class RegisterActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);
        DatabaseHelper db = new DatabaseHelper(this);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        EditText edtMaSv = findViewById(R.id.edtMaSv);
        EditText edtHoTen = findViewById(R.id.edtHoTen);
        EditText edtEmail = findViewById(R.id.edtEmail);
        EditText edtPhone = findViewById(R.id.edtPhone);
        EditText edtSchool = findViewById(R.id.edtSchool);
        EditText edtUser = findViewById(R.id.edtUsername);
        EditText edtPass = findViewById(R.id.edtPassword);
        EditText edtConfirm = findViewById(R.id.edtConfirm);

        findViewById(R.id.btnRegister).setOnClickListener(v -> {
            String u = edtUser.getText().toString().trim();
            String p = edtPass.getText().toString().trim();
            String c = edtConfirm.getText().toString().trim();
            String name = edtHoTen.getText().toString().trim();
            if (u.isEmpty() || p.isEmpty() || name.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đầy đủ họ tên, tài khoản và mật khẩu!", Toast.LENGTH_SHORT).show();
                return;
            }
            if (!p.equals(c)) {
                Toast.makeText(this, "Mật khẩu xác nhận không khớp!", Toast.LENGTH_SHORT).show();
                return;
            }
            boolean ok = db.registerStudent(edtMaSv.getText().toString().trim(), name,
                    edtEmail.getText().toString().trim(), edtPhone.getText().toString().trim(),
                    edtSchool.getText().toString().trim(), u, p);
            if (ok) {
                Toast.makeText(this, "Đăng ký thành công! Vui lòng đăng nhập.", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Tên đăng nhập đã tồn tại!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
