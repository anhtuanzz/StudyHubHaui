package vn.edu.haui.studyhub.ui.student;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import vn.edu.haui.studyhub.R;
import vn.edu.haui.studyhub.adapter.CartAdapter;
import vn.edu.haui.studyhub.database.DatabaseHelper;
import vn.edu.haui.studyhub.model.CartItem;
import vn.edu.haui.studyhub.util.FormatUtils;
import vn.edu.haui.studyhub.util.SessionManager;

public class CartFragment extends Fragment {
    private DatabaseHelper db;
    private SessionManager session;
    private RecyclerView rv;
    private TextView tvSub, tvSubTotal, tvTotal;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_cart, container, false);
        db = new DatabaseHelper(requireContext());
        session = new SessionManager(requireContext());

        rv = v.findViewById(R.id.rvCartItems);
        rv.setLayoutManager(new LinearLayoutManager(requireContext()));
        tvSub = v.findViewById(R.id.tvCartSubtitle);
        tvSubTotal = v.findViewById(R.id.tvCartSubTotal);
        tvTotal = v.findViewById(R.id.tvCartTotal);

        v.findViewById(R.id.btnProceedCheckout).setOnClickListener(x -> {
            if (db.getCartItems(session.getMaSv()).isEmpty()) {
                Toast.makeText(requireContext(), "Giỏ hàng đang trống!", Toast.LENGTH_SHORT).show();
                return;
            }
            startActivity(new Intent(requireContext(), CheckoutActivity.class));
        });

        loadCart();
        return v;
    }

    @Override
    public void onResume() {
        super.onResume();
        if (db != null) loadCart();
    }

    private void loadCart() {
        List<CartItem> list = db.getCartItems(session.getMaSv());
        int total = 0;
        for (CartItem it : list) total += it.getThanhTien();
        tvSub.setText(list.size() + " gói học đã chọn");
        tvSubTotal.setText(FormatUtils.formatCurrency(total));
        tvTotal.setText(FormatUtils.formatCurrency(total));

        rv.setAdapter(new CartAdapter(requireContext(), list, new CartAdapter.Listener() {
            @Override public void onQtyDelta(CartItem item, int delta) {
                db.updateCartQuantity(item.cartItemId, delta);
                loadCart();
            }
            @Override public void onRemove(CartItem item) {
                db.removeCartItem(item.cartItemId);
                loadCart();
            }
        }));
    }
}
