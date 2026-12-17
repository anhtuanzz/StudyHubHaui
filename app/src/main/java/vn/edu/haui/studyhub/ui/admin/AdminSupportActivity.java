package vn.edu.haui.studyhub.ui.admin;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import vn.edu.haui.studyhub.R;
import vn.edu.haui.studyhub.adapter.GenericAdminAdapter;
import vn.edu.haui.studyhub.database.DatabaseHelper;
import vn.edu.haui.studyhub.model.SupportTicket;

public class AdminSupportActivity extends AppCompatActivity {
    private DatabaseHelper db;
    private RecyclerView rv;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_list_generic);
        db = new DatabaseHelper(this);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
        ((TextView) findViewById(R.id.tvGenericTitle)).setText("Xử lý yêu cầu hỗ trợ");
        rv = findViewById(R.id.rvGenericList);
        rv.setLayoutManager(new LinearLayoutManager(this));
        loadTickets();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (db != null) loadTickets();
    }

    private void loadTickets() {
        List<SupportTicket> list = db.getSupportTickets(null, "Tất cả");
        List<GenericAdminAdapter.Row> rows = new ArrayList<>();
        for (SupportTicket t : list) {
            GenericAdminAdapter.Row r = new GenericAdminAdapter.Row();
            r.id = t.id;
            r.title = t.maYeuCau + " - " + t.tieuDe;
            r.badge = t.trangThai;
            r.positiveBadge = "Đã xử lý".equals(t.trangThai);
            r.subtitle = t.tenSinhVien + ": " + t.noiDung;
            r.rightBtn = "Phản hồi yêu cầu";
            rows.add(r);
        }
        rv.setAdapter(new GenericAdminAdapter(this, rows, new GenericAdminAdapter.Listener() {
            @Override public void onLeftClick(GenericAdminAdapter.Row r) {}
            @Override public void onRightClick(GenericAdminAdapter.Row r) {
                Intent i = new Intent(AdminSupportActivity.this, AdminSupportReplyActivity.class);
                i.putExtra("ticket_id", r.id);
                i.putExtra("ticket_title", r.title);
                i.putExtra("ticket_body", r.subtitle);
                startActivity(i);
            }
        }));
    }
}
