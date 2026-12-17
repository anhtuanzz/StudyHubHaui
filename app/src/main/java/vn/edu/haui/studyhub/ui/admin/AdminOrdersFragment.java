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
import vn.edu.haui.studyhub.R;
import vn.edu.haui.studyhub.adapter.OrderAdapter;
import vn.edu.haui.studyhub.database.DatabaseHelper;

public class AdminOrdersFragment extends Fragment {
    private DatabaseHelper db;
    private RecyclerView rv;
    private String filter = "Tất cả";
    private TextView[] chips;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_admin_orders, container, false);
        db = new DatabaseHelper(requireContext());
        rv = v.findViewById(R.id.rvAdminOrders);
        rv.setLayoutManager(new LinearLayoutManager(requireContext()));

        chips = new TextView[]{v.findViewById(R.id.chipAdmOrderAll), v.findViewById(R.id.chipAdmOrderPaid), v.findViewById(R.id.chipAdmOrderPending)};
        for (TextView c : chips) {
            c.setOnClickListener(x -> {
                filter = c.getText().toString();
                for (TextView chip : chips) {
                    boolean active = chip == c;
                    chip.setBackgroundResource(active ? R.drawable.bg_button_orange : R.drawable.bg_button_outline_orange);
                    chip.setTextColor(requireContext().getResources().getColor(active ? R.color.bg_white : R.color.text_primary));
                }
                loadOrders();
            });
        }
        loadOrders();
        return v;
    }

    @Override
    public void onResume() {
        super.onResume();
        if (db != null) loadOrders();
    }

    private void loadOrders() {
        rv.setAdapter(new OrderAdapter(requireContext(), db.getOrders(null, filter), true, o -> {
            Intent i = new Intent(requireContext(), AdminOrderDetailActivity.class);
            i.putExtra("order_id", o.id);
            startActivity(i);
        }));
    }
}
