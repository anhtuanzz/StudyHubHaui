package vn.edu.haui.studyhub.ui.admin;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import vn.edu.haui.studyhub.R;
import vn.edu.haui.studyhub.adapter.GenericAdminAdapter;
import vn.edu.haui.studyhub.database.DatabaseHelper;
import vn.edu.haui.studyhub.model.VoucherItem;
import vn.edu.haui.studyhub.util.FormatUtils;

public class AdminVouchersActivity extends AppCompatActivity {
    private DatabaseHelper db;
    private RecyclerView rv;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_list_generic);
        db = new DatabaseHelper(this);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
        ((TextView) findViewById(R.id.tvGenericTitle)).setText("Khuyến mãi & voucher");
        TextView btnAdd = findViewById(R.id.btnGenericAdd);
        btnAdd.setVisibility(View.VISIBLE);
        btnAdd.setText("+ Tạo voucher");
        btnAdd.setOnClickListener(v -> startActivity(new Intent(this, AdminVoucherFormActivity.class)));

        rv = findViewById(R.id.rvGenericList);
        rv.setLayoutManager(new LinearLayoutManager(this));
        loadVouchers();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (db != null) loadVouchers();
    }

    private void loadVouchers() {
        List<VoucherItem> list = db.getAllVouchers();
        List<GenericAdminAdapter.Row> rows = new ArrayList<>();
        for (VoucherItem v : list) {
            GenericAdminAdapter.Row r = new GenericAdminAdapter.Row();
            r.id = v.id;
            r.title = v.maCode;
            r.badge = v.trangThai;
            r.positiveBadge = "Đang áp dụng".equals(v.trangThai);
            r.subtitle = "Giảm " + FormatUtils.formatCurrency(v.giaTriGiam) + " • " + v.ngayBatDau + " - " + v.ngayKetThuc;
            r.rightBtn = "Chỉnh sửa";
            rows.add(r);
        }
        rv.setAdapter(new GenericAdminAdapter(this, rows, new GenericAdminAdapter.Listener() {
            @Override public void onLeftClick(GenericAdminAdapter.Row r) {}
            @Override public void onRightClick(GenericAdminAdapter.Row r) {
                Intent i = new Intent(AdminVouchersActivity.this, AdminVoucherFormActivity.class);
                i.putExtra("voucher_id", r.id);
                startActivity(i);
            }
        }));
    }
}
