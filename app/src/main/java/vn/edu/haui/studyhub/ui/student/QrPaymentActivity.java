package vn.edu.haui.studyhub.ui.student;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import vn.edu.haui.studyhub.R;
import vn.edu.haui.studyhub.database.DatabaseHelper;
import vn.edu.haui.studyhub.model.OrderItem;
import vn.edu.haui.studyhub.util.FormatUtils;

public class QrPaymentActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_qr_payment);

        DatabaseHelper db = new DatabaseHelper(this);
        int orderId = getIntent().getIntExtra("order_id", 1);
        OrderItem o = db.getOrderById(orderId);
        if (o == null) { finish(); return; }

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
        findViewById(R.id.btnBackOrder).setOnClickListener(v -> finish());

        ((TextView) findViewById(R.id.tvQrAmount)).setText(FormatUtils.formatCurrency(o.tongTien));
        ((TextView) findViewById(R.id.tvQrOrderCode)).setText("Đơn hàng " + o.maDon);
        ((TextView) findViewById(R.id.tvQrTransferNote)).setText("Nội dung: " + o.maDon);

        ImageView imgQr = findViewById(R.id.imgQrCode);
        imgQr.setImageBitmap(generateQrBitmap(o.maDon + "_" + o.tongTien));

        findViewById(R.id.btnConfirmQrPaid).setOnClickListener(v -> {
            db.confirmOrderPayment(o.id);
            Toast.makeText(this, "Thanh toán thành công! Gói học đã được kích hoạt.", Toast.LENGTH_LONG).show();
            startActivity(new Intent(this, PurchasedPackagesActivity.class));
            finish();
        });
    }

    private Bitmap generateQrBitmap(String seed) {
        int size = 240;
        int cells = 24;
        int cellSize = size / cells;
        Bitmap bmp = Bitmap.createBitmap(size, size, Bitmap.Config.ARGB_8888);
        int hash = seed.hashCode();
        for (int y = 0; y < cells; y++) {
            for (int x = 0; x < cells; x++) {
                boolean finder = (x < 6 && y < 6) || (x >= cells - 6 && y < 6) || (x < 6 && y >= cells - 6);
                boolean dark = finder ? (x == 0 || x == 5 || y == 0 || y == 5 || x == cells - 1 || x == cells - 6 || y == cells - 1 || y == cells - 6 || (x >= 2 && x <= 3 && y >= 2 && y <= 3) || (x >= cells - 4 && x <= cells - 3 && y >= 2 && y <= 3) || (x >= 2 && x <= 3 && y >= cells - 4 && y <= cells - 3))
                        : (((x * 31 + y * 17 + hash) & 3) == 0);
                int color = dark ? Color.parseColor("#30231C") : Color.WHITE;
                for (int dy = 0; dy < cellSize; dy++) {
                    for (int dx = 0; dx < cellSize; dx++) {
                        bmp.setPixel(x * cellSize + dx, y * cellSize + dy, color);
                    }
                }
            }
        }
        return bmp;
    }
}
