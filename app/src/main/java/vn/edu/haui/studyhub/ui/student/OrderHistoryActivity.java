package vn.edu.haui.studyhub.ui.student;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import vn.edu.haui.studyhub.R;
import vn.edu.haui.studyhub.adapter.OrderAdapter;
import vn.edu.haui.studyhub.database.DatabaseHelper;
import vn.edu.haui.studyhub.model.OrderItem;
import vn.edu.haui.studyhub.util.SessionManager;

public class OrderHistoryActivity extends AppCompatActivity {
    private DatabaseHelper db;
    private SessionManager session;
    private RecyclerView rv;
    private String statusFilter = "Tất cả";
    private TextView[] tabs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_history);
        db = new DatabaseHelper(this);
        session = new SessionManager(this);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
        rv = findViewById(R.id.rvOrders);
        rv.setLayoutManager(new LinearLayoutManager(this));

        tabs = new TextView[]{findViewById(R.id.tabOrderAll), findViewById(R.id.tabOrderPaid), findViewById(R.id.tabOrderPending)};
        for (TextView t : tabs) {
            t.setOnClickListener(v -> {
                statusFilter = t.getText().toString();
                for (TextView tab : tabs) {
                    boolean active = tab == t;
                    tab.setBackgroundResource(active ? R.drawable.bg_button_orange : R.drawable.bg_button_outline_orange);
                    tab.setTextColor(getResources().getColor(active ? R.color.bg_white : R.color.text_primary));
                }
                loadOrders();
            });
        }
        loadOrders();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (db != null) loadOrders();
    }

    private void loadOrders() {
        List<OrderItem> list = db.getOrders(session.getMaSv(), statusFilter);
        rv.setAdapter(new OrderAdapter(this, list, false, o -> {
            if ("Đã thanh toán".equals(o.trangThai)) {
                startActivity(new Intent(this, PurchasedPackagesActivity.class));
            } else {
                Intent i = new Intent(this, QrPaymentActivity.class);
                i.putExtra("order_id", o.id);
                startActivity(i);
            }
        }));
    }
}
