package vn.edu.haui.studyhub.ui.admin;

import android.content.Intent;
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
import vn.edu.haui.studyhub.model.UserItem;

public class AdminUsersActivity extends AppCompatActivity {
    private DatabaseHelper db;
    private RecyclerView rv;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_list_generic);
        db = new DatabaseHelper(this);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
        ((TextView) findViewById(R.id.tvGenericTitle)).setText("Quản lý người dùng");
        rv = findViewById(R.id.rvGenericList);
        rv.setLayoutManager(new LinearLayoutManager(this));
        loadUsers();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (db != null) loadUsers();
    }

    private void loadUsers() {
        List<UserItem> users = db.getStudents("Tất cả", "");
        List<GenericAdminAdapter.Row> rows = new ArrayList<>();
        for (UserItem u : users) {
            GenericAdminAdapter.Row r = new GenericAdminAdapter.Row();
            r.id = u.id;
            r.title = u.hoTen;
            r.badge = u.trangThai;
            r.positiveBadge = "Hoạt động".equals(u.trangThai);
            r.subtitle = u.maSinhVien + " • " + u.email;
            r.leftBtn = "Xem hồ sơ";
            r.rightBtn = r.positiveBadge ? "Khóa tài khoản" : "Mở khóa";
            rows.add(r);
        }
        rv.setAdapter(new GenericAdminAdapter(this, rows, new GenericAdminAdapter.Listener() {
            @Override public void onLeftClick(GenericAdminAdapter.Row r) {
                Intent i = new Intent(AdminUsersActivity.this, AdminUserDetailActivity.class);
                i.putExtra("ma_sv", r.subtitle.split(" • ")[0]);
                startActivity(i);
            }
            @Override public void onRightClick(GenericAdminAdapter.Row r) {
                db.toggleUserStatus(r.id, r.badge);
                Toast.makeText(AdminUsersActivity.this, "Đã đổi trạng thái tài khoản!", Toast.LENGTH_SHORT).show();
                loadUsers();
            }
        }));
    }
}
