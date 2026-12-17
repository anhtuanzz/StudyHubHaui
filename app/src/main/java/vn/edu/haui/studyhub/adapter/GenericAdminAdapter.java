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

public class GenericAdminAdapter extends RecyclerView.Adapter<GenericAdminAdapter.VH> {
    public static class Row {
        public int id;
        public String title;
        public String badge;
        public boolean positiveBadge;
        public String subtitle;
        public String leftBtn;
        public String rightBtn;
    }

    public interface Listener {
        void onLeftClick(Row r);
        void onRightClick(Row r);
    }

    private final Context ctx;
    private final List<Row> rows;
    private final Listener listener;

    public GenericAdminAdapter(Context ctx, List<Row> rows, Listener listener) {
        this.ctx = ctx; this.rows = rows; this.listener = listener;
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new VH(LayoutInflater.from(ctx).inflate(R.layout.item_admin_generic_card, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int pos) {
        Row r = rows.get(pos);
        h.tvPrimary.setText(r.title);
        h.tvBadge.setText(r.badge);
        h.tvBadge.setBackgroundResource(r.positiveBadge ? R.drawable.bg_pill_green : R.drawable.bg_pill_amber);
        h.tvBadge.setTextColor(ctx.getResources().getColor(r.positiveBadge ? R.color.status_success : R.color.status_warning));
        h.tvSecondary.setText(r.subtitle);

        if (r.leftBtn != null && !r.leftBtn.isEmpty()) {
            h.btnLeft.setVisibility(View.VISIBLE);
            h.btnLeft.setText(r.leftBtn);
            h.btnLeft.setOnClickListener(v -> listener.onLeftClick(r));
        } else {
            h.btnLeft.setVisibility(View.GONE);
        }

        if (r.rightBtn != null && !r.rightBtn.isEmpty()) {
            h.btnRight.setVisibility(View.VISIBLE);
            h.btnRight.setText(r.rightBtn);
            h.btnRight.setOnClickListener(v -> listener.onRightClick(r));
        } else {
            h.btnRight.setVisibility(View.GONE);
        }
    }

    @Override
    public int getItemCount() { return rows.size(); }

    static class VH extends RecyclerView.ViewHolder {
        TextView tvPrimary, tvBadge, tvSecondary, btnLeft, btnRight;
        VH(View v) {
            super(v);
            tvPrimary = v.findViewById(R.id.tvCardPrimary);
            tvBadge = v.findViewById(R.id.tvCardBadge);
            tvSecondary = v.findViewById(R.id.tvCardSecondary);
            btnLeft = v.findViewById(R.id.btnCardLeft);
            btnRight = v.findViewById(R.id.btnCardRight);
        }
    }
}
