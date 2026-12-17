package vn.edu.haui.studyhub.ui.admin;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import vn.edu.haui.studyhub.R;

public class AdminReportExportActivity extends AppCompatActivity {
    private boolean excelSelected = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_report_export);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
        TextView btnExcel = findViewById(R.id.btnFormatExcel);
        TextView btnPdf = findViewById(R.id.btnFormatPdf);

        btnExcel.setOnClickListener(v -> {
            excelSelected = true;
            btnExcel.setBackgroundResource(R.drawable.bg_button_orange);
            btnExcel.setTextColor(getResources().getColor(R.color.bg_white));
            btnPdf.setBackgroundResource(R.drawable.bg_button_outline_orange);
            btnPdf.setTextColor(getResources().getColor(R.color.text_primary));
        });

        btnPdf.setOnClickListener(v -> {
            excelSelected = false;
            btnPdf.setBackgroundResource(R.drawable.bg_button_orange);
            btnPdf.setTextColor(getResources().getColor(R.color.bg_white));
            btnExcel.setBackgroundResource(R.drawable.bg_button_outline_orange);
            btnExcel.setTextColor(getResources().getColor(R.color.text_primary));
        });

        findViewById(R.id.btnExportNow).setOnClickListener(v -> {
            String ext = excelSelected ? "BaoCao_StudyHub_HaUI_12_2026.xlsx" : "BaoCao_StudyHub_HaUI_12_2026.pdf";
            Toast.makeText(this, "Đã xuất báo cáo mẫu: " + ext, Toast.LENGTH_LONG).show();
            finish();
        });
    }
}
