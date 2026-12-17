package vn.edu.haui.studyhub.ui.admin;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import vn.edu.haui.studyhub.R;
import vn.edu.haui.studyhub.adapter.GenericAdminAdapter;
import vn.edu.haui.studyhub.database.DatabaseHelper;
import vn.edu.haui.studyhub.model.ReviewItem;

public class AdminReviewsActivity extends AppCompatActivity {
    private DatabaseHelper db;
    private RecyclerView rv;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_list_generic);
        db = new DatabaseHelper(this);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
        ((TextView) findViewById(R.id.tvGenericTitle)).setText("Đánh giá & bình luận");
        rv = findViewById(R.id.rvGenericList);
        rv.setLayoutManager(new LinearLayoutManager(this));
        loadReviews();
    }

    private void loadReviews() {
        List<ReviewItem> list = db.getReviews(-1, "Tất cả");
        List<GenericAdminAdapter.Row> rows = new ArrayList<>();
        for (ReviewItem item : list) {
            GenericAdminAdapter.Row r = new GenericAdminAdapter.Row();
            r.id = item.id;
            r.title = item.maDanhGia + " • " + item.tenSinhVien + " (" + item.soSao + "★)";
            r.badge = item.trangThai;
            r.positiveBadge = "Hiển thị".equals(item.trangThai);
            r.subtitle = item.tenGoi + ": " + item.binhLuan;
            r.rightBtn = "Ẩn / Hiện";
            rows.add(r);
        }
        rv.setAdapter(new GenericAdminAdapter(this, rows, new GenericAdminAdapter.Listener() {
            @Override public void onLeftClick(GenericAdminAdapter.Row r) {}
            @Override public void onRightClick(GenericAdminAdapter.Row r) {
                db.toggleReviewVisibility(r.id, r.badge);
                Toast.makeText(AdminReviewsActivity.this, "Đã cập nhật trạng thái hiển thị!", Toast.LENGTH_SHORT).show();
                loadReviews();
            }
        }));
    }
}
