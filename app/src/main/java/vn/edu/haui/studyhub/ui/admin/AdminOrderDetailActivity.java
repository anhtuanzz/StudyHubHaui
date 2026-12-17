package vn.edu.haui.studyhub.ui.admin;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import vn.edu.haui.studyhub.R;
import vn.edu.haui.studyhub.database.DatabaseHelper;
import vn.edu.haui.studyhub.model.OrderItem;
import vn.edu.haui.studyhub.util.FormatUtils;

public class AdminOrderDetailActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_order_detail);

        DatabaseHelper db = new DatabaseHelper(this);
        int orderId = getIntent().getIntExtra("order_id", 1);
        OrderItem o = db.getOrderById(orderId);
        if (o == null) { finish(); return; }

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
        ((TextView) findViewById(R.id.tvAdmOrderTitle)).setText("Chi tiết đơn " + o.maDon);
        ((TextView) findViewById(R.id.tvAdmOrderInfo)).setText("Đơn hàng: " + o.maDon + "\nSinh viên: " + o.tenSinhVien + " (" + o.maSinhVien + ")\nNgày đặt: " + o.ngayDat + "\nTrạng thái: " + o.trangThai);
        ((TextView) findViewById(R.id.tvAdmOrderItems)).setText(o.tomTatGoi + "\n\nTạm tính: " + FormatUtils.formatCurrency(o.tamTinh) + "\nGiảm giá: -" + FormatUtils.formatCurrency(o.giamGia) + "\nTổng tiền: " + FormatUtils.formatCurrency(o.tongTien));
        ((TextView) findViewById(R.id.tvAdmPaymentInfo)).setText("Mã thanh toán: " + o.maThanhToan + "\nPhương thức: " + o.phuongThuc + "\nSố tiền: " + FormatUtils.formatCurrency(o.tongTien) + "\nNgày thanh toán: " + o.ngayThanhToan);

        findViewById(R.id.btnMarkPaidAdmin).setOnClickListener(v -> {
            db.confirmOrderPayment(o.id);
            Toast.makeText(this, "Đã cập nhật trạng thái đơn hàng & kích hoạt gói học!", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}
