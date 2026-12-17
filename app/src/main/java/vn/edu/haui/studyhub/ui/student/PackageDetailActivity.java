package vn.edu.haui.studyhub.ui.student;

import android.content.Intent;
import android.graphics.Paint;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Locale;
import vn.edu.haui.studyhub.R;
import vn.edu.haui.studyhub.database.DatabaseHelper;
import vn.edu.haui.studyhub.model.StudyPackage;
import vn.edu.haui.studyhub.util.FormatUtils;
import vn.edu.haui.studyhub.util.SessionManager;

public class PackageDetailActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_package_detail);

        DatabaseHelper db = new DatabaseHelper(this);
        SessionManager session = new SessionManager(this);
        int pkgId = getIntent().getIntExtra("package_id", 1);
        StudyPackage p = db.getPackageById(pkgId, session.getMaSv());
        if (p == null) { finish(); return; }

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        ((TextView) findViewById(R.id.tvDetailCategory)).setText(p.danhMuc.toUpperCase(Locale.ROOT));
        ((TextView) findViewById(R.id.tvDetailTitle)).setText(p.tenGoi);
        ((TextView) findViewById(R.id.tvDetailSub)).setText(p.thoiHanNgay + " ngày • " + p.soBaiHoc + " bài học • Giảng viên HaUI");
        ((TextView) findViewById(R.id.tvDetailPrice)).setText(FormatUtils.formatCurrency(p.getFinalPrice()));

        TextView tvOld = findViewById(R.id.tvDetailOldPrice);
        tvOld.setText(FormatUtils.formatCurrency(p.giaGoc));
        tvOld.setPaintFlags(tvOld.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);

        ((TextView) findViewById(R.id.tvDetailSavings)).setText("Tiết kiệm " + FormatUtils.formatCurrency(p.getSavings()));
        ((TextView) findViewById(R.id.tvDetailRating)).setText(String.format(Locale.US, "%.1f ★ • %d đánh giá", p.avgRating, Math.max(12, p.reviewCount)));
        ((TextView) findViewById(R.id.tvMetricDays)).setText(p.thoiHanNgay + " ngày");
        ((TextView) findViewById(R.id.tvMetricLessons)).setText(p.soBaiHoc + " bài học");
        ((TextView) findViewById(R.id.tvDetailDesc)).setText(p.moTa);

        ImageView btnFav = findViewById(R.id.btnFavDetail);
        btnFav.setImageResource(p.isFavorite ? R.drawable.ic_heart_filled : R.drawable.ic_heart);
        btnFav.setOnClickListener(v -> {
            boolean fav = db.toggleFavorite(session.getMaSv(), p.id);
            btnFav.setImageResource(fav ? R.drawable.ic_heart_filled : R.drawable.ic_heart);
            Toast.makeText(this, fav ? "Đã lưu vào yêu thích" : "Đã bỏ yêu thích", Toast.LENGTH_SHORT).show();
        });

        findViewById(R.id.btnOpenReviews).setOnClickListener(v -> {
            Intent i = new Intent(this, ReviewActivity.class);
            i.putExtra("package_id", p.id);
            i.putExtra("package_name", p.tenGoi);
            startActivity(i);
        });

        findViewById(R.id.btnAddToCart).setOnClickListener(v -> {
            db.addToCart(session.getMaSv(), p.id, p.getFinalPrice());
            Toast.makeText(this, "Đã thêm vào giỏ hàng!", Toast.LENGTH_SHORT).show();
        });

        findViewById(R.id.btnBuyNow).setOnClickListener(v -> {
            db.addToCart(session.getMaSv(), p.id, p.getFinalPrice());
            startActivity(new Intent(this, CheckoutActivity.class));
        });
    }
}
