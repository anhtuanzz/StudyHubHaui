package vn.edu.haui.studyhub.ui.student;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import vn.edu.haui.studyhub.R;
import vn.edu.haui.studyhub.database.DatabaseHelper;
import vn.edu.haui.studyhub.model.UserItem;
import vn.edu.haui.studyhub.util.SessionManager;

public class ProfileEditActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile_edit);

        DatabaseHelper db = new DatabaseHelper(this);
        SessionManager session = new SessionManager(this);
        UserItem u = db.getStudentProfile(session.getMaSv());

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        EditText edtMaSv = findViewById(R.id.edtEditMaSv);
        EditText edtName = findViewById(R.id.edtEditName);
        EditText edtDob = findViewById(R.id.edtEditDob);
        EditText edtGender = findViewById(R.id.edtEditGender);
        EditText edtPhone = findViewById(R.id.edtEditPhone);
        EditText edtEmail = findViewById(R.id.edtEditEmail);
        EditText edtSchool = findViewById(R.id.edtEditSchool);

        if (u != null) {
            edtMaSv.setText(u.maSinhVien);
            edtName.setText(u.hoTen);
            edtDob.setText(u.ngaySinh);
            edtGender.setText(u.gioiTinh);
            edtPhone.setText(u.dienThoai);
            edtEmail.setText(u.email);
            edtSchool.setText(u.truong);
        }

        findViewById(R.id.btnSaveProfile).setOnClickListener(v -> {
            String newName = edtName.getText().toString().trim();
            db.updateStudentProfile(session.getMaSv(), newName, edtDob.getText().toString(),
                    edtGender.getText().toString(), edtPhone.getText().toString(),
                    edtEmail.getText().toString(), edtSchool.getText().toString());
            session.updateHoTen(newName);
            Toast.makeText(this, "Đã lưu thông tin hồ sơ!", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}
