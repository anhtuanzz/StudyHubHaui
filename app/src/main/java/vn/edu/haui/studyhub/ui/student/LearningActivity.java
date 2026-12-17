package vn.edu.haui.studyhub.ui.student;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import vn.edu.haui.studyhub.R;
import vn.edu.haui.studyhub.adapter.MaterialAdapter;
import vn.edu.haui.studyhub.database.DatabaseHelper;
import vn.edu.haui.studyhub.model.MaterialItem;
import vn.edu.haui.studyhub.util.SessionManager;

public class LearningActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_learning);

        DatabaseHelper db = new DatabaseHelper(this);
        SessionManager session = new SessionManager(this);

        int pkgId = getIntent().getIntExtra("package_id", 1);
        String pkgName = getIntent().getStringExtra("package_name");
        int progress = getIntent().getIntExtra("progress", 40);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
        ((TextView) findViewById(R.id.tvLearnPkgTitle)).setText(pkgName != null ? pkgName : "Gói ôn thi Java");
        TextView tvSub = findViewById(R.id.tvLearnPkgSub);
        tvSub.setText("Tiến độ hiện tại: " + progress + "% • Còn 26 ngày");

        RecyclerView rv = findViewById(R.id.rvMaterials);
        rv.setLayoutManager(new LinearLayoutManager(this));
        List<MaterialItem> mats = db.getMaterialsByPackage(pkgId);
        rv.setAdapter(new MaterialAdapter(this, mats, m -> {
            int next = db.updateLearningProgress(session.getMaSv(), pkgId, 15);
            tvSub.setText("Tiến độ hiện tại: " + next + "% • Đã hoàn thành học liệu");
            new AlertDialog.Builder(this)
                    .setTitle(m.tieuDe)
                    .setMessage("Loại: " + m.loaiHocLieu + "\nLink: " + m.duongDan + "\n\nTóm tắt nội dung:\n" + m.noiDungTomTat)
                    .setPositiveButton("Đã đọc xong", null)
                    .show();
        }));

        int quizId = db.getQuizIdForPackage(pkgId);
        String quizTitle = db.getQuizTitleForPackage(pkgId);
        ((TextView) findViewById(R.id.tvQuizName)).setText(quizTitle);

        findViewById(R.id.btnStartQuiz).setOnClickListener(v -> {
            Intent i = new Intent(this, QuizActivity.class);
            i.putExtra("quiz_id", quizId);
            i.putExtra("quiz_title", quizTitle);
            i.putExtra("package_id", pkgId);
            startActivity(i);
        });
    }
}
