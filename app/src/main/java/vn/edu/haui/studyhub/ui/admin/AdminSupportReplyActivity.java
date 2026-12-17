package vn.edu.haui.studyhub.ui.admin;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import vn.edu.haui.studyhub.R;
import vn.edu.haui.studyhub.database.DatabaseHelper;

public class AdminSupportReplyActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_support_reply);
        DatabaseHelper db = new DatabaseHelper(this);

        int id = getIntent().getIntExtra("ticket_id", 1);
        String title = getIntent().getStringExtra("ticket_title");
        String body = getIntent().getStringExtra("ticket_body");

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
        ((TextView) findViewById(R.id.tvReplyTicketTitle)).setText(title != null ? title : "Yêu cầu hỗ trợ");
        ((TextView) findViewById(R.id.tvReplyTicketBody)).setText(body != null ? body : "");

        EditText edtReply = findViewById(R.id.edtAdminReplyMsg);
        findViewById(R.id.btnSendAdminReply).setOnClickListener(v -> {
            String msg = edtReply.getText().toString().trim();
            if (msg.isEmpty()) msg = "Đã kiểm tra và mở quyền truy cập học liệu cho bạn.";
            db.replySupportTicket(id, msg, "Đã xử lý");
            Toast.makeText(this, "Đã gửi phản hồi cho sinh viên!", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}
