package vn.edu.haui.studyhub.ui.student;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import vn.edu.haui.studyhub.R;
import vn.edu.haui.studyhub.adapter.EnrolledPackageAdapter;
import vn.edu.haui.studyhub.database.DatabaseHelper;
import vn.edu.haui.studyhub.model.EnrolledPackage;
import vn.edu.haui.studyhub.util.SessionManager;

public class PurchasedPackagesActivity extends AppCompatActivity {
    private DatabaseHelper db;
    private SessionManager session;
    private RecyclerView rv;
    private TextView tvBannerCount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_purchased_packages);
        db = new DatabaseHelper(this);
        session = new SessionManager(this);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
        tvBannerCount = findViewById(R.id.tvActiveCountBanner);
        rv = findViewById(R.id.rvEnrolledPackages);
        rv.setLayoutManager(new LinearLayoutManager(this));
        loadEnrolled();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (db != null) loadEnrolled();
    }

    private void loadEnrolled() {
        List<EnrolledPackage> list = db.getEnrolledPackages(session.getMaSv());
        tvBannerCount.setText(list.size() + " gói đang hoạt động");
        rv.setAdapter(new EnrolledPackageAdapter(this, list, new EnrolledPackageAdapter.Listener() {
            @Override public void onAccessLearning(EnrolledPackage item) {
                Intent i = new Intent(PurchasedPackagesActivity.this, LearningActivity.class);
                i.putExtra("package_id", item.packageId);
                i.putExtra("package_name", item.tenGoi);
                i.putExtra("progress", item.phanTramTienDo);
                startActivity(i);
            }
            @Override public void onRatePackage(EnrolledPackage item) {
                Intent i = new Intent(PurchasedPackagesActivity.this, ReviewActivity.class);
                i.putExtra("package_id", item.packageId);
                i.putExtra("package_name", item.tenGoi);
                startActivity(i);
            }
        }));
    }
}
