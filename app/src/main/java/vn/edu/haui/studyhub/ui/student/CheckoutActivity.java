package vn.edu.haui.studyhub.ui.student;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;
import vn.edu.haui.studyhub.R;
import vn.edu.haui.studyhub.database.DatabaseHelper;
import vn.edu.haui.studyhub.model.CartItem;
import vn.edu.haui.studyhub.model.OrderItem;
import vn.edu.haui.studyhub.model.VoucherItem;
import vn.edu.haui.studyhub.util.FormatUtils;
import vn.edu.haui.studyhub.util.SessionManager;

public class CheckoutActivity extends AppCompatActivity {
    private int subTotal = 0;
    private int discount = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_checkout);

        DatabaseHelper db = new DatabaseHelper(this);
        SessionManager session = new SessionManager(this);
        String maSv = session.getMaSv();

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        List<CartItem> items = db.getCartItems(maSv);
        StringBuilder sb = new StringBuilder();
        for (CartItem it : items) {
            subTotal += it.getThanhTien();
            if (sb.length() > 0) sb.append("\n");
            sb.append("• ").append(it.tenGoi).append(" (x").append(it.soLuong).append(") — ").append(FormatUtils.formatCurrency(it.getThanhTien()));
        }
        ((TextView) findViewById(R.id.tvCheckoutItemsList)).setText(sb.toString());

        TextView tvSub = findViewById(R.id.tvCheckoutSub);
        TextView tvDisc = findViewById(R.id.tvCheckoutDiscount);
        TextView tvFinal = findViewById(R.id.tvCheckoutFinal);
        TextView tvApplied = findViewById(R.id.tvVoucherApplied);
        EditText edtCode = findViewById(R.id.edtVoucherCode);

        Runnable refreshTotals = () -> {
            tvSub.setText(FormatUtils.formatCurrency(subTotal));
            tvDisc.setText(discount > 0 ? ("-" + FormatUtils.formatCurrency(discount)) : "0 đ");
            tvFinal.setText(FormatUtils.formatCurrency(Math.max(0, subTotal - discount)));
        };
        refreshTotals.run();

        findViewById(R.id.btnApplyVoucher).setOnClickListener(v -> {
            VoucherItem voucher = db.findVoucher(edtCode.getText().toString());
            if (voucher == null) {
                discount = 0;
                tvApplied.setVisibility(View.GONE);
                Toast.makeText(this, "Mã voucher không hợp lệ hoặc hết hạn!", Toast.LENGTH_SHORT).show();
            } else {
                discount = voucher.giaTriGiam;
                tvApplied.setVisibility(View.VISIBLE);
                tvApplied.setText("✓ " + voucher.maCode + " - Giảm " + FormatUtils.formatCurrency(discount));
            }
            refreshTotals.run();
        });

        findViewById(R.id.btnConfirmCheckout).setOnClickListener(v -> {
            OrderItem order = db.createOrderFromCart(maSv, discount);
            if (order == null) {
                Toast.makeText(this, "Không có sản phẩm để tạo đơn!", Toast.LENGTH_SHORT).show();
                return;
            }
            Intent i = new Intent(this, QrPaymentActivity.class);
            i.putExtra("order_id", order.id);
            startActivity(i);
            finish();
        });
    }
}
