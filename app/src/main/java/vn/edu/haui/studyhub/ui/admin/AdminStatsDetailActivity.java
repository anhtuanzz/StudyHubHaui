package vn.edu.haui.studyhub.ui.admin;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import vn.edu.haui.studyhub.R;
import vn.edu.haui.studyhub.view.BarChartView;
import vn.edu.haui.studyhub.view.DonutChartView;
import vn.edu.haui.studyhub.view.LineChartView;

public class AdminStatsDetailActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_stats_detail);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
        findViewById(R.id.btnGoExportFromStats).setOnClickListener(v ->
                startActivity(new Intent(this, AdminReportExportActivity.class)));

        String type = getIntent().getStringExtra("stats_type");
        if (type == null) type = "revenue";

        TextView tvTitle = findViewById(R.id.tvStatsTitle);
        TextView tvHeroLabel = findViewById(R.id.tvStatsHeroLabel);
        TextView tvHeroVal = findViewById(R.id.tvStatsHeroValue);
        TextView tvChartHeader = findViewById(R.id.tvChartHeader);
        TextView tvBreakdown = findViewById(R.id.tvStatsBreakdown);

        BarChartView bar = findViewById(R.id.chartBar);
        DonutChartView donut = findViewById(R.id.chartDonut);
        LineChartView line = findViewById(R.id.chartLine);

        switch (type) {
            case "orders":
                tvTitle.setText("Thống kê đơn hàng");
                tvHeroLabel.setText("Tổng đơn hàng tháng 12");
                tvHeroVal.setText("38 đơn • Tỷ lệ thành công 89,5%");
                tvChartHeader.setText("Cơ cấu trạng thái đơn hàng");
                bar.setVisibility(View.GONE);
                donut.setVisibility(View.VISIBLE);
                line.setVisibility(View.GONE);
                donut.setData(new float[]{34f, 4f}, new int[]{Color.parseColor("#16A34A"), Color.parseColor("#F59E0B")}, "38", "đơn hàng");
                tvBreakdown.setText("• Đã thanh toán: 34 đơn (89,5%)\n• Chờ thanh toán: 4 đơn (10,5%)\n• Giá trị trung bình đơn: 125.882 đ");
                break;

            case "packages":
                tvTitle.setText("Thống kê gói học bán chạy");
                tvHeroLabel.setText("Tổng lượt bán trong tháng");
                tvHeroVal.setText("44 lượt kích hoạt");
                tvChartHeader.setText("Gói học bán chạy (Đơn vị: lượt bán)");
                bar.setVisibility(View.VISIBLE);
                donut.setVisibility(View.GONE);
                line.setVisibility(View.GONE);
                bar.setData(new float[]{14f, 11f, 9f, 6f, 4f},
                        new String[]{"Java", "TOEIC", "Toán", "CSDL", "Khác"},
                        new String[]{"14", "11", "9", "6", "4"},
                        new int[]{Color.parseColor("#ED5500"), Color.parseColor("#0D9488"), Color.parseColor("#D97706"), Color.parseColor("#7C3AED"), Color.parseColor("#9D8B80")});
                tvBreakdown.setText("1. Gói ôn thi Java: 14 lượt bán\n2. TOEIC 450+: 11 lượt bán\n3. Toán cao cấp: 9 lượt bán\n4. Cơ sở dữ liệu: 6 lượt bán");
                break;

            case "students":
                tvTitle.setText("Thống kê sinh viên");
                tvHeroLabel.setText("Tổng tài khoản sinh viên HaUI");
                tvHeroVal.setText("125 sinh viên (+18 mới tháng 12)");
                tvChartHeader.setText("Trạng thái tài khoản & Tăng trưởng");
                bar.setVisibility(View.GONE);
                donut.setVisibility(View.VISIBLE);
                line.setVisibility(View.VISIBLE);
                donut.setData(new float[]{110f, 15f}, new int[]{Color.parseColor("#16A34A"), Color.parseColor("#F59E0B")}, "125", "sinh viên");
                line.setData(new float[]{4f, 6f, 5f, 3f}, new String[]{"Tuần 1", "Tuần 2", "Tuần 3", "Tuần 4"});
                tvBreakdown.setText("• Tài khoản hoạt động: 110 (88%)\n• Tài khoản đã khóa: 15 (12%)");
                break;

            case "learning":
                tvTitle.setText("Thống kê tiến độ học tập");
                tvHeroLabel.setText("Tiến độ trung bình toàn hệ thống");
                tvHeroVal.setText("56% hoàn thành học liệu");
                tvChartHeader.setText("Tình trạng đăng ký gói");
                bar.setVisibility(View.GONE);
                donut.setVisibility(View.VISIBLE);
                line.setVisibility(View.VISIBLE);
                donut.setData(new float[]{32f, 8f, 4f}, new int[]{Color.parseColor("#ED5500"), Color.parseColor("#16A34A"), Color.parseColor("#F59E0B")}, "44", "lượt đăng ký");
                line.setData(new float[]{68f, 54f, 49f, 52f}, new String[]{"Java", "TOEIC", "Toán", "CSDL"});
                tvBreakdown.setText("• Đang học: 32 gói (72,7%)\n• Hoàn thành: 8 gói (18,2%)\n• Hết hạn: 4 gói (9,1%)");
                break;

            default:
                tvTitle.setText("Thống kê doanh thu");
                tvHeroLabel.setText("Tổng doanh thu thực thu");
                tvHeroVal.setText("4.280.000 đ");
                tvChartHeader.setText("Doanh thu theo tuần (Đơn vị: triệu đồng)");
                bar.setVisibility(View.VISIBLE);
                donut.setVisibility(View.GONE);
                line.setVisibility(View.GONE);
                bar.setData(new float[]{1.12f, 1.43f, 1.73f, 0.95f},
                        new String[]{"Tuần 1", "Tuần 2", "Tuần 3", "Tuần 4"},
                        new String[]{"1,12", "1,43", "1,73", "0,95"}, null);
                tvBreakdown.setText("• Đơn thành công: 34 đơn\n• Giá trị trung bình đơn: 125.882 đ\n• Phương thức thanh toán: 100% QR ngân hàng");
                break;
        }
    }
}
