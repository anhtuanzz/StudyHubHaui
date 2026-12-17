package vn.edu.haui.studyhub.ui.admin;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import vn.edu.haui.studyhub.R;
import vn.edu.haui.studyhub.database.DatabaseHelper;

public class AdminQuizFormActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_quiz_form);

        DatabaseHelper db = new DatabaseHelper(this);
        int pkgId = getIntent().getIntExtra("package_id", 1);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
        EditText edtTitle = findViewById(R.id.edtQuizTitle);
        EditText edtCount = findViewById(R.id.edtQuizCount);

        findViewById(R.id.btnSaveQuiz).setOnClickListener(v -> {
            String t = edtTitle.getText().toString().trim();
            if (t.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập tên bài kiểm tra!", Toast.LENGTH_SHORT).show();
                return;
            }
            int cnt = 10;
            try { cnt = Integer.parseInt(edtCount.getText().toString().trim()); } catch (Exception ignored) {}
            db.addQuiz(pkgId, t, cnt);
            Toast.makeText(this, "Đã lưu bài kiểm tra!", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}
