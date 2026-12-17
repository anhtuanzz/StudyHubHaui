package vn.edu.haui.studyhub.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import vn.edu.haui.studyhub.R;
import vn.edu.haui.studyhub.model.CartItem;
import vn.edu.haui.studyhub.util.FormatUtils;

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.VH> {
    public interface Listener {
        void onQtyDelta(CartItem item, int delta);
        void onRemove(CartItem item);
    }

    private final Context ctx;
    private final List<CartItem> list;
    private final Listener listener;

    public CartAdapter(Context ctx, List<CartItem> list, Listener listener) {
        this.ctx = ctx;
        this.list = list;
        this.listener = listener;
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new VH(LayoutInflater.from(ctx).inflate(R.layout.item_cart, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int pos) {
        CartItem it = list.get(pos);
        String mono = it.tenGoi.toLowerCase().contains("toán") ? "Σ" : (it.tenGoi.toLowerCase().contains("toeic") ? "Aa" : "J");
        FormatUtils.stylePastelCard(ctx, h.tvMono, h.tvMono, it.danhMuc, mono);
        h.tvTitle.setText(it.tenGoi);
        h.tvPrice.setText(FormatUtils.formatCurrency(it.donGia));
        h.tvQty.setText(String.valueOf(it.soLuong));
        h.btnMinus.setOnClickListener(v -> listener.onQtyDelta(it, -1));
        h.btnPlus.setOnClickListener(v -> listener.onQtyDelta(it, 1));
        h.btnRemove.setOnClickListener(v -> listener.onRemove(it));
    }

    @Override
    public int getItemCount() { return list.size(); }

    static class VH extends RecyclerView.ViewHolder {
        TextView tvMono, tvTitle, tvPrice, tvQty, btnMinus, btnPlus, btnRemove;
        VH(View v) {
            super(v);
            tvMono = v.findViewById(R.id.tvCartMonogram);
            tvTitle = v.findViewById(R.id.tvCartTitle);
            tvPrice = v.findViewById(R.id.tvCartPrice);
            tvQty = v.findViewById(R.id.tvQty);
            btnMinus = v.findViewById(R.id.btnMinusQty);
            btnPlus = v.findViewById(R.id.btnPlusQty);
            btnRemove = v.findViewById(R.id.btnRemoveCart);
        }
    }
}
