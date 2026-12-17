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
import vn.edu.haui.studyhub.model.SupportTicket;

public class SupportAdapter extends RecyclerView.Adapter<SupportAdapter.VH> {
    private final Context ctx;
    private final List<SupportTicket> list;

    public SupportAdapter(Context ctx, List<SupportTicket> list) { this.ctx = ctx; this.list = list; }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new VH(LayoutInflater.from(ctx).inflate(R.layout.item_support, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int pos) {
        SupportTicket t = list.get(pos);
        h.tvHeader.setText(t.maYeuCau + " - " + t.tieuDe);
        h.tvStatus.setText(t.trangThai);
        boolean done = "Đã xử lý".equals(t.trangThai);
        h.tvStatus.setBackgroundResource(done ? R.drawable.bg_pill_green : R.drawable.bg_pill_amber);
        h.tvStatus.setTextColor(ctx.getResources().getColor(done ? R.color.status_success : R.color.status_warning));
        h.tvBody.setText(t.noiDung);
        h.tvReply.setText(t.phanHoiAdmin.isEmpty() ? "Phản hồi: Đang kiểm tra" : ("Phản hồi: " + t.phanHoiAdmin));
    }

    @Override
    public int getItemCount() { return list.size(); }

    static class VH extends RecyclerView.ViewHolder {
        TextView tvHeader, tvStatus, tvBody, tvReply;
        VH(View v) {
            super(v);
            tvHeader = v.findViewById(R.id.tvTicketHeader);
            tvStatus = v.findViewById(R.id.tvTicketStatus);
            tvBody = v.findViewById(R.id.tvTicketBody);
            tvReply = v.findViewById(R.id.tvTicketReply);
        }
    }
}
