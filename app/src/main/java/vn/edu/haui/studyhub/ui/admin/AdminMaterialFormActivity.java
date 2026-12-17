package vn.edu.haui.studyhub.ui.admin;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import vn.edu.haui.studyhub.R;
import vn.edu.haui.studyhub.database.DatabaseHelper;

public class AdminMaterialFormActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_material_form);

        DatabaseHelper db = new DatabaseHelper(this);
        int pkgId = getIntent().getIntExtra("package_id", 1);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
        EditText edtTitle = findViewById(R.id.edtMatTitle);
        EditText edtType = findViewById(R.id.edtMatType);
        EditText edtUrl = findViewById(R.id.edtMatUrl);

        findViewById(R.id.btnSaveMaterial).setOnClickListener(v -> {
            String t = edtTitle.getText().toString().trim();
            if (t.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập tiêu đề!", Toast.LENGTH_SHORT).show();
                return;
            }
            db.addMaterial(pkgId, t, edtType.getText().toString().trim(), edtUrl.getText().toString().trim());
            Toast.makeText(this, "Đã lưu học liệu!", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}
