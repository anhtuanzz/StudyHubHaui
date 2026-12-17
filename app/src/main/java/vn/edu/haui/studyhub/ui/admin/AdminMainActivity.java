package vn.edu.haui.studyhub.ui.admin;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import vn.edu.haui.studyhub.R;

public class AdminMainActivity extends AppCompatActivity {
    public BottomNavigationView bottomNav;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_main);

        bottomNav = findViewById(R.id.adminBottomNav);
        bottomNav.setOnItemSelectedListener(item -> {
            Fragment f;
            int id = item.getItemId();
            if (id == R.id.admin_nav_packages) f = new AdminPackagesFragment();
            else if (id == R.id.admin_nav_orders) f = new AdminOrdersFragment();
            else if (id == R.id.admin_nav_reports) f = new AdminReportsFragment();
            else if (id == R.id.admin_nav_more) f = new AdminMoreFragment();
            else f = new AdminHomeFragment();
            getSupportFragmentManager().beginTransaction().replace(R.id.adminFragmentContainer, f).commit();
            return true;
        });
        bottomNav.setSelectedItemId(R.id.admin_nav_home);
    }

    public void switchTab(int menuId) {
        bottomNav.setSelectedItemId(menuId);
    }
}
