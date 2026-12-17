package vn.edu.haui.studyhub.ui.student;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import vn.edu.haui.studyhub.R;

public class StudentMainActivity extends AppCompatActivity {
    public BottomNavigationView bottomNav;
    public String pendingCategoryFilter = "Tất cả";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_main);

        bottomNav = findViewById(R.id.studentBottomNav);
        bottomNav.setOnItemSelectedListener(item -> {
            Fragment f;
            int id = item.getItemId();
            if (id == R.id.nav_catalog) {
                CatalogFragment cf = new CatalogFragment();
                Bundle b = new Bundle();
                b.putString("category", pendingCategoryFilter);
                cf.setArguments(b);
                pendingCategoryFilter = "Tất cả";
                f = cf;
            } else if (id == R.id.nav_cart) {
                f = new CartFragment();
            } else if (id == R.id.nav_profile) {
                f = new ProfileFragment();
            } else {
                f = new StudentHomeFragment();
            }
            getSupportFragmentManager().beginTransaction().replace(R.id.studentFragmentContainer, f).commit();
            return true;
        });

        int openTab = getIntent().getIntExtra("open_tab", R.id.nav_home);
        bottomNav.setSelectedItemId(openTab);
    }

    public void openCatalogWithCategory(String category) {
        pendingCategoryFilter = category;
        bottomNav.setSelectedItemId(R.id.nav_catalog);
    }
}
