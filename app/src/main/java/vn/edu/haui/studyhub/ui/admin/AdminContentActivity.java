package vn.edu.haui.studyhub.ui.admin;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import vn.edu.haui.studyhub.R;
import vn.edu.haui.studyhub.adapter.MaterialAdapter;
import vn.edu.haui.studyhub.database.DatabaseHelper;

public class AdminContentActivity extends AppCompatActivity {
    private DatabaseHelper db;
    private int pkgId;
    private RecyclerView rv;
    private TextView tvQuizSum;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_content);

        db = new DatabaseHelper(this);
        pkgId = getIntent().getIntExtra("package_id", 1);
        String pkgName = getIntent().getStringExtra("package_name");

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
        ((TextView) findViewById(R.id.tvContentPkgName)).setText("Nội dung: " + (pkgName != null ? pkgName : "Gói học"));

        rv = findViewById(R.id.rvAdminMaterials);
        rv.setLayoutManager(new LinearLayoutManager(this));
        tvQuizSum = findViewById(R.id.tvCurrentQuizSummary);

        findViewById(R.id.btnAddMaterial).setOnClickListener(v -> {
            Intent i = new Intent(this, AdminMaterialFormActivity.class);
            i.putExtra("package_id", pkgId);
            startActivity(i);
        });

        findViewById(R.id.btnAddQuiz).setOnClickListener(v -> {
            Intent i = new Intent(this, AdminQuizFormActivity.class);
            i.putExtra("package_id", pkgId);
            startActivity(i);
        });

        loadData();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (db != null) loadData();
    }

    private void loadData() {
        rv.setAdapter(new MaterialAdapter(this, db.getMaterialsByPackage(pkgId), m -> {}));
        tvQuizSum.setText(db.getQuizTitleForPackage(pkgId) + " • 10 câu hỏi");
    }
}
