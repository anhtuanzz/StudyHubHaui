package vn.edu.haui.studyhub.ui.student;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import vn.edu.haui.studyhub.R;
import vn.edu.haui.studyhub.adapter.ReviewAdapter;
import vn.edu.haui.studyhub.database.DatabaseHelper;
import vn.edu.haui.studyhub.util.SessionManager;

public class ReviewActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_review);

        DatabaseHelper db = new DatabaseHelper(this);
        SessionManager session = new SessionManager(this);
        int pkgId = getIntent().getIntExtra("package_id", 1);
        String pkgName = getIntent().getStringExtra("package_name");

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
        ((TextView) findViewById(R.id.tvReviewPkgName)).setText(pkgName != null ? pkgName : "Gói ôn thi Java");

        RecyclerView rv = findViewById(R.id.rvReviews);
        rv.setLayoutManager(new LinearLayoutManager(this));
        rv.setAdapter(new ReviewAdapter(this, db.getReviews(pkgId, "Tất cả")));

        RatingBar rb = findViewById(R.id.ratingBar);
        EditText edtComment = findViewById(R.id.edtReviewComment);

        findViewById(R.id.btnSubmitReview).setOnClickListener(v -> {
            String comment = edtComment.getText().toString().trim();
            if (comment.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập nhận xét của bạn!", Toast.LENGTH_SHORT).show();
                return;
            }
            db.addReview(session.getMaSv(), pkgId, (int) rb.getRating(), comment);
            edtComment.setText("");
            rv.setAdapter(new ReviewAdapter(this, db.getReviews(pkgId, "Tất cả")));
            Toast.makeText(this, "Cảm ơn bạn đã gửi đánh giá!", Toast.LENGTH_SHORT).show();
        });
    }
}
