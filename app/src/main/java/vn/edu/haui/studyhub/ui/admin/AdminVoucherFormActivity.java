package vn.edu.haui.studyhub.ui.admin;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import vn.edu.haui.studyhub.R;
import vn.edu.haui.studyhub.database.DatabaseHelper;

public class AdminVoucherFormActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_voucher_form);
        DatabaseHelper db = new DatabaseHelper(this);
        int id = getIntent().getIntExtra("voucher_id", -1);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
        EditText edtCode = findViewById(R.id.edtVoucherCodeForm);
        EditText edtVal = findViewById(R.id.edtVoucherValForm);
        EditText edtStart = findViewById(R.id.edtVoucherStartForm);
        EditText edtEnd = findViewById(R.id.edtVoucherEndForm);

        findViewById(R.id.btnSaveVoucherForm).setOnClickListener(v -> {
            String code = edtCode.getText().toString().trim();
            if (code.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập mã voucher!", Toast.LENGTH_SHORT).show();
                return;
            }
            int val = 10000;
            try { val = Integer.parseInt(edtVal.getText().toString().trim()); } catch (Exception ignored) {}
            db.saveVoucher(id, code, val, edtStart.getText().toString(), edtEnd.getText().toString(), "Đang áp dụng");
            Toast.makeText(this, "Đã lưu mã khuyến mãi!", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}
