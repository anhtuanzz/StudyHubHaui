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
import vn.edu.haui.studyhub.model.OrderItem;
import vn.edu.haui.studyhub.util.FormatUtils;

public class OrderAdapter extends RecyclerView.Adapter<OrderAdapter.VH> {
    public interface Listener {
        void onOrderAction(OrderItem order);
    }

    private final Context ctx;
    private final List<OrderItem> list;
    private final boolean isAdmin;
    private final Listener listener;

    public OrderAdapter(Context ctx, List<OrderItem> list, boolean isAdmin, Listener listener) {
        this.ctx = ctx;
        this.list = list;
        this.isAdmin = isAdmin;
        this.listener = listener;
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new VH(LayoutInflater.from(ctx).inflate(R.layout.item_order, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int pos) {
        OrderItem o = list.get(pos);
        h.tvCode.setText(o.maDon);
        h.tvDate.setText(o.maSinhVien + " • " + o.ngayDat);
        h.tvTotal.setText(FormatUtils.formatCurrency(o.tongTien));
        h.tvStatus.setText(o.trangThai);
        boolean paid = "Đã thanh toán".equals(o.trangThai);
        h.tvStatus.setBackgroundResource(paid ? R.drawable.bg_pill_green : R.drawable.bg_pill_amber);
        h.tvStatus.setTextColor(ctx.getResources().getColor(paid ? R.color.status_success : R.color.status_warning));
        if (isAdmin) {
            h.btnAction.setText("Chi tiết đơn hàng");
        } else {
            h.btnAction.setText(paid ? "Xem gói đã mua" : "Thanh toán QR");
        }
        h.btnAction.setOnClickListener(v -> listener.onOrderAction(o));
    }

    @Override
    public int getItemCount() { return list.size(); }

    static class VH extends RecyclerView.ViewHolder {
        TextView tvCode, tvStatus, tvDate, tvTotal, btnAction;
        VH(View v) {
            super(v);
            tvCode = v.findViewById(R.id.tvOrderCode);
            tvStatus = v.findViewById(R.id.tvOrderStatus);
            tvDate = v.findViewById(R.id.tvOrderDate);
            tvTotal = v.findViewById(R.id.tvOrderTotal);
            btnAction = v.findViewById(R.id.btnOrderAction);
        }
    }
}
