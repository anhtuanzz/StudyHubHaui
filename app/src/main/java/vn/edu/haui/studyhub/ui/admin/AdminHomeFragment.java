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
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import vn.edu.haui.studyhub.R;
import vn.edu.haui.studyhub.adapter.OrderAdapter;
import vn.edu.haui.studyhub.database.DatabaseHelper;
import vn.edu.haui.studyhub.model.OrderItem;
import vn.edu.haui.studyhub.util.FormatUtils;

public class AdminHomeFragment extends Fragment {
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_admin_home, container, false);
        DatabaseHelper db = new DatabaseHelper(requireContext());

        ((TextView) v.findViewById(R.id.tvAdminRevenue)).setText(FormatUtils.formatCurrency(db.getTotalRevenue()));
        ((TextView) v.findViewById(R.id.tvKpiPackages)).setText(String.valueOf(db.countTable("GoiHoc")));
        ((TextView) v.findViewById(R.id.tvKpiOrders)).setText(String.valueOf(db.countTable("DonHang")));
        ((TextView) v.findViewById(R.id.tvKpiStudents)).setText(String.valueOf(db.countTable("SinhVien")));
        ((TextView) v.findViewById(R.id.tvKpiTickets)).setText(String.valueOf(db.countTable("YeuCauHoTro")));

        v.findViewById(R.id.cardHeroRevenue).setOnClickListener(x -> switchAdminTab(R.id.admin_nav_reports));
        v.findViewById(R.id.btnQuickPackages).setOnClickListener(x -> switchAdminTab(R.id.admin_nav_packages));
        v.findViewById(R.id.btnQuickOrders).setOnClickListener(x -> switchAdminTab(R.id.admin_nav_orders));
        v.findViewById(R.id.btnQuickUsers).setOnClickListener(x -> startActivity(new Intent(requireContext(), AdminUsersActivity.class)));
        v.findViewById(R.id.btnQuickMore).setOnClickListener(x -> switchAdminTab(R.id.admin_nav_more));

        RecyclerView rv = v.findViewById(R.id.rvAdminRecentOrders);
        rv.setLayoutManager(new LinearLayoutManager(requireContext()));
        List<OrderItem> orders = db.getOrders(null, "Tất cả");
        rv.setAdapter(new OrderAdapter(requireContext(), orders, true, o -> {
            Intent i = new Intent(requireContext(), AdminOrderDetailActivity.class);
            i.putExtra("order_id", o.id);
            startActivity(i);
        }));
        return v;
    }

    private void switchAdminTab(int id) {
        if (getActivity() instanceof AdminMainActivity) {
            ((AdminMainActivity) getActivity()).switchTab(id);
        }
    }
}
