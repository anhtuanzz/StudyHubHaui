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
import vn.edu.haui.studyhub.model.MaterialItem;

public class MaterialAdapter extends RecyclerView.Adapter<MaterialAdapter.VH> {
    public interface Listener { void onOpenMaterial(MaterialItem m); }
    private final Context ctx;
    private final List<MaterialItem> list;
    private final Listener listener;

    public MaterialAdapter(Context ctx, List<MaterialItem> list, Listener listener) {
        this.ctx = ctx; this.list = list; this.listener = listener;
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new VH(LayoutInflater.from(ctx).inflate(R.layout.item_material, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int pos) {
        MaterialItem m = list.get(pos);
        h.tvTitle.setText(m.tieuDe);
        h.tvType.setText(m.loaiHocLieu);
        h.itemView.setOnClickListener(v -> listener.onOpenMaterial(m));
    }

    @Override
    public int getItemCount() { return list.size(); }

    static class VH extends RecyclerView.ViewHolder {
        TextView tvTitle, tvType;
        VH(View v) { super(v); tvTitle = v.findViewById(R.id.tvMatTitle); tvType = v.findViewById(R.id.tvMatType); }
    }
}
