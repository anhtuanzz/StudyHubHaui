package vn.edu.haui.studyhub.ui.student;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import vn.edu.haui.studyhub.R;
import vn.edu.haui.studyhub.adapter.SupportAdapter;
import vn.edu.haui.studyhub.database.DatabaseHelper;
import vn.edu.haui.studyhub.util.SessionManager;

public class SupportActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_support);

        DatabaseHelper db = new DatabaseHelper(this);
        SessionManager session = new SessionManager(this);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
        RecyclerView rv = findViewById(R.id.rvSupportTickets);
        rv.setLayoutManager(new LinearLayoutManager(this));
        rv.setAdapter(new SupportAdapter(this, db.getSupportTickets(session.getMaSv(), "Tất cả")));

        EditText edtTitle = findViewById(R.id.edtSupportTitle);
        EditText edtBody = findViewById(R.id.edtSupportContent);

        findViewById(R.id.btnSendSupport).setOnClickListener(v -> {
            String t = edtTitle.getText().toString().trim();
            String b = edtBody.getText().toString().trim();
            if (t.isEmpty() || b.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập tiêu đề và nội dung!", Toast.LENGTH_SHORT).show();
                return;
            }
            db.addSupportTicket(session.getMaSv(), t, b);
            edtTitle.setText("");
            edtBody.setText("");
            rv.setAdapter(new SupportAdapter(this, db.getSupportTickets(session.getMaSv(), "Tất cả")));
            Toast.makeText(this, "Đã gửi yêu cầu hỗ trợ!", Toast.LENGTH_SHORT).show();
        });
    }
}
