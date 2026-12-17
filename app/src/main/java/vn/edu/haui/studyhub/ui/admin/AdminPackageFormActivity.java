package vn.edu.haui.studyhub.ui.admin;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import vn.edu.haui.studyhub.R;
import vn.edu.haui.studyhub.database.DatabaseHelper;
import vn.edu.haui.studyhub.model.StudyPackage;

public class AdminPackageFormActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_package_form);

        DatabaseHelper db = new DatabaseHelper(this);
        int pkgId = getIntent().getIntExtra("package_id", -1);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        EditText edtName = findViewById(R.id.edtPkgName);
        EditText edtCat = findViewById(R.id.edtPkgCat);
        EditText edtDesc = findViewById(R.id.edtPkgDesc);
        EditText edtOld = findViewById(R.id.edtPkgOldPrice);
        EditText edtPrice = findViewById(R.id.edtPkgPrice);
        EditText edtDays = findViewById(R.id.edtPkgDays);
        EditText edtLessons = findViewById(R.id.edtPkgLessons);

        if (pkgId > 0) {
            StudyPackage p = db.getPackageById(pkgId, null);
            if (p != null) {
                edtName.setText(p.tenGoi);
                edtCat.setText(p.danhMuc);
                edtDesc.setText(p.moTa);
                edtOld.setText(String.valueOf(p.giaGoc));
                edtPrice.setText(String.valueOf(p.giaKhuyenMai));
                edtDays.setText(String.valueOf(p.thoiHanNgay));
                edtLessons.setText(String.valueOf(p.soBaiHoc));
            }
        }

        findViewById(R.id.btnSavePackage).setOnClickListener(v -> {
            String name = edtName.getText().toString().trim();
            if (name.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập tên gói học!", Toast.LENGTH_SHORT).show();
                return;
            }
            int oldP = parseSafe(edtOld.getText().toString(), 120000);
            int price = parseSafe(edtPrice.getText().toString(), 99000);
            int days = parseSafe(edtDays.getText().toString(), 30);
            int lessons = parseSafe(edtLessons.getText().toString(), 12);
            db.savePackage(pkgId, name, edtCat.getText().toString().trim(), edtDesc.getText().toString().trim(), oldP, price, days, lessons, "Đang bán");
            Toast.makeText(this, "Đã lưu gói học!", Toast.LENGTH_SHORT).show();
            finish();
        });
    }

    private int parseSafe(String s, int def) {
        try { return Integer.parseInt(s.trim()); } catch (Exception e) { return def; }
    }
}
