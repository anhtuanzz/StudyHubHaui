package vn.edu.haui.studyhub.ui.admin;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import vn.edu.haui.studyhub.R;
import vn.edu.haui.studyhub.database.DatabaseHelper;
import vn.edu.haui.studyhub.util.FormatUtils;

public class AdminReportsFragment extends Fragment {
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_admin_reports, container, false);
        DatabaseHelper db = new DatabaseHelper(requireContext());
        ((TextView) v.findViewById(R.id.tvReportBigRevenue)).setText(FormatUtils.formatCurrency(db.getTotalRevenue()));

        v.findViewById(R.id.btnRepRevenue).setOnClickListener(x -> openStats("revenue"));
        v.findViewById(R.id.btnRepOrders).setOnClickListener(x -> openStats("orders"));
        v.findViewById(R.id.btnRepPackages).setOnClickListener(x -> openStats("packages"));
        v.findViewById(R.id.btnRepStudents).setOnClickListener(x -> openStats("students"));
        v.findViewById(R.id.btnRepLearning).setOnClickListener(x -> openStats("learning"));
        v.findViewById(R.id.btnRepExport).setOnClickListener(x ->
                startActivity(new Intent(requireContext(), AdminReportExportActivity.class)));
        return v;
    }

    private void openStats(String type) {
        Intent i = new Intent(requireContext(), AdminStatsDetailActivity.class);
        i.putExtra("stats_type", type);
        startActivity(i);
    }
}
