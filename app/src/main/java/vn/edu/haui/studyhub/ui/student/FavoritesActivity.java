package vn.edu.haui.studyhub.ui.student;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import vn.edu.haui.studyhub.R;
import vn.edu.haui.studyhub.adapter.StudyPackageAdapter;
import vn.edu.haui.studyhub.database.DatabaseHelper;
import vn.edu.haui.studyhub.model.StudyPackage;
import vn.edu.haui.studyhub.util.SessionManager;

public class FavoritesActivity extends AppCompatActivity {
    private DatabaseHelper db;
    private SessionManager session;
    private RecyclerView rv;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favorites);
        db = new DatabaseHelper(this);
        session = new SessionManager(this);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
        findViewById(R.id.btnExploreMoreFav).setOnClickListener(v -> {
            Intent i = new Intent(this, StudentMainActivity.class);
            i.putExtra("open_tab", R.id.nav_catalog);
            startActivity(i);
            finish();
        });

        rv = findViewById(R.id.rvFavorites);
        rv.setLayoutManager(new GridLayoutManager(this, 2));
        loadFavs();
    }

    private void loadFavs() {
        String maSv = session.getMaSv();
        List<StudyPackage> list = db.getFavoritePackages(maSv);
        rv.setAdapter(new StudyPackageAdapter(this, list, true, new StudyPackageAdapter.Listener() {
            @Override public void onOpenDetail(StudyPackage pkg) {
                Intent i = new Intent(FavoritesActivity.this, PackageDetailActivity.class);
                i.putExtra("package_id", pkg.id);
                startActivity(i);
            }
            @Override public void onQuickAdd(StudyPackage pkg) {
                db.addToCart(maSv, pkg.id, pkg.getFinalPrice());
                Toast.makeText(FavoritesActivity.this, "Đã thêm vào giỏ!", Toast.LENGTH_SHORT).show();
            }
            @Override public void onToggleFav(StudyPackage pkg) {
                db.toggleFavorite(maSv, pkg.id);
                loadFavs();
            }
        }));
    }
}
