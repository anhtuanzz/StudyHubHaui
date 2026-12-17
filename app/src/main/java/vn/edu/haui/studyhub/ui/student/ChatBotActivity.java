package vn.edu.haui.studyhub.ui.student;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import vn.edu.haui.studyhub.R;
import vn.edu.haui.studyhub.adapter.ChatAdapter;
import vn.edu.haui.studyhub.database.DatabaseHelper;
import vn.edu.haui.studyhub.model.ChatMessage;
import vn.edu.haui.studyhub.util.SessionManager;

public class ChatBotActivity extends AppCompatActivity {
    private final List<ChatMessage> messages = new ArrayList<>();
    private ChatAdapter adapter;
    private RecyclerView rv;
    private DatabaseHelper db;
    private SessionManager session;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chatbot);

        db = new DatabaseHelper(this);
        session = new SessionManager(this);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
        rv = findViewById(R.id.rvChatMessages);
        rv.setLayoutManager(new LinearLayoutManager(this));

        ChatMessage welcome = new ChatMessage();
        welcome.sender = "bot";
        welcome.message = "Chào " + session.getHoTen() + "! Bạn muốn tìm gói học hay cần hỗ trợ về học tập?";
        welcome.recommendedPackageId = 0;
        messages.add(welcome);

        adapter = new ChatAdapter(this, messages, packageId -> {
            Intent i = new Intent(this, PackageDetailActivity.class);
            i.putExtra("package_id", packageId);
            startActivity(i);
        });
        rv.setAdapter(adapter);

        EditText edtInput = findViewById(R.id.edtChatInput);
        findViewById(R.id.btnSendChat).setOnClickListener(v -> {
            String q = edtInput.getText().toString().trim();
            if (!q.isEmpty()) {
                edtInput.setText("");
                sendQuestion(q);
            }
        });

        findViewById(R.id.chipAskJava).setOnClickListener(v -> sendQuestion("Gợi ý gói ôn thi Java"));
        findViewById(R.id.chipAskBuy).setOnClickListener(v -> sendQuestion("Cách mua gói học tập?"));
    }

    private void sendQuestion(String q) {
        ChatMessage userMsg = new ChatMessage();
        userMsg.sender = "user";
        userMsg.message = q;
        messages.add(userMsg);

        ChatMessage botMsg = new ChatMessage();
        botMsg.sender = "bot";
        String lower = q.toLowerCase();
        if (lower.contains("java") || lower.contains("lập trình")) {
            botMsg.message = "Mình đề xuất Gói ôn thi Java, gồm 12 bài học trong 30 ngày, phù hợp ôn thi học phần tại HaUI.";
            botMsg.recommendedPackageId = 1;
        } else if (lower.contains("mua") || lower.contains("voucher") || lower.contains("thanh toán")) {
            botMsg.message = "Bạn chọn gói học → Thêm giỏ → Nhập mã STUDY10 để giảm 10.000 đ → Quét mã QR ngân hàng để kích hoạt ngay!";
            botMsg.recommendedPackageId = 0;
        } else {
            botMsg.message = "StudyHub HaUI hiện có các gói Lập trình Java, TOEIC 450+, Toán cao cấp và Cơ sở dữ liệu. Bạn muốn xem gói nào?";
            botMsg.recommendedPackageId = 1;
        }
        messages.add(botMsg);
        db.saveChatLog(session.getMaSv(), q, botMsg.message, botMsg.recommendedPackageId);

        adapter.notifyDataSetChanged();
        rv.scrollToPosition(messages.size() - 1);
    }
}
