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
import vn.edu.haui.studyhub.model.ReviewItem;

public class ReviewAdapter extends RecyclerView.Adapter<ReviewAdapter.VH> {
    private final Context ctx;
    private final List<ReviewItem> list;

    public ReviewAdapter(Context ctx, List<ReviewItem> list) { this.ctx = ctx; this.list = list; }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new VH(LayoutInflater.from(ctx).inflate(R.layout.item_review, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int pos) {
        ReviewItem r = list.get(pos);
        h.tvName.setText(r.tenSinhVien + " • " + r.soSao + "/5 ★");
        h.tvDate.setText(r.ngayDanhGia);
        h.tvBody.setText(r.binhLuan);
    }

    @Override
    public int getItemCount() { return list.size(); }

    static class VH extends RecyclerView.ViewHolder {
        TextView tvName, tvDate, tvBody;
        VH(View v) {
            super(v);
            tvName = v.findViewById(R.id.tvReviewerName);
            tvDate = v.findViewById(R.id.tvReviewDate);
            tvBody = v.findViewById(R.id.tvReviewBody);
        }
    }
}
