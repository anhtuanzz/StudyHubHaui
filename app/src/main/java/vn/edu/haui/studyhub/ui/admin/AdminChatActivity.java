package vn.edu.haui.studyhub.ui.admin;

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

public class AdminChatActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_list_generic);
        DatabaseHelper db = new DatabaseHelper(this);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
        ((TextView) findViewById(R.id.tvGenericTitle)).setText("Quản lý chatbot");

        RecyclerView rv = findViewById(R.id.rvGenericList);
        rv.setLayoutManager(new LinearLayoutManager(this));

        List<String[]> logs = db.getAllChatLogs("");
        List<GenericAdminAdapter.Row> rows = new ArrayList<>();
        for (String[] l : logs) {
            GenericAdminAdapter.Row r = new GenericAdminAdapter.Row();
            r.title = l[0] + " • " + l[1];
            r.badge = "Đã trả lời";
            r.positiveBadge = true;
            r.subtitle = "Hỏi: " + l[2] + "\nBot: " + l[3];
            rows.add(r);
        }
        rv.setAdapter(new GenericAdminAdapter(this, rows, new GenericAdminAdapter.Listener() {
            @Override public void onLeftClick(GenericAdminAdapter.Row r) {}
            @Override public void onRightClick(GenericAdminAdapter.Row r) {}
        }));
    }
}
