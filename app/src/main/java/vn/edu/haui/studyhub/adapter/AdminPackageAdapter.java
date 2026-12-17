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
import vn.edu.haui.studyhub.model.StudyPackage;
import vn.edu.haui.studyhub.util.FormatUtils;

public class AdminPackageAdapter extends RecyclerView.Adapter<AdminPackageAdapter.VH> {
    public interface Listener {
        void onEdit(StudyPackage p);
        void onManageContent(StudyPackage p);
    }

    private final Context ctx;
    private final List<StudyPackage> list;
    private final Listener listener;

    public AdminPackageAdapter(Context ctx, List<StudyPackage> list, Listener listener) {
        this.ctx = ctx; this.list = list; this.listener = listener;
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new VH(LayoutInflater.from(ctx).inflate(R.layout.item_admin_package, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int pos) {
        StudyPackage p = list.get(pos);
        FormatUtils.stylePastelCard(ctx, h.tvMono, h.tvMono, p.danhMuc, p.getMonogram());
        h.tvTitle.setText(p.tenGoi);
        h.tvMeta.setText(p.thoiHanNgay + " ngày • " + p.soBaiHoc + " bài • " + FormatUtils.formatCurrency(p.getFinalPrice()));
        h.tvStatus.setText(p.trangThai);
        boolean active = "Đang bán".equals(p.trangThai);
        h.tvStatus.setBackgroundResource(active ? R.drawable.bg_pill_green : R.drawable.bg_pill_amber);
        h.tvStatus.setTextColor(ctx.getResources().getColor(active ? R.color.status_success : R.color.status_warning));
        h.btnEdit.setOnClickListener(v -> listener.onEdit(p));
        h.btnContent.setOnClickListener(v -> listener.onManageContent(p));
    }

    @Override
    public int getItemCount() { return list.size(); }

    static class VH extends RecyclerView.ViewHolder {
        TextView tvMono, tvTitle, tvMeta, tvStatus, btnEdit, btnContent;
        VH(View v) {
            super(v);
            tvMono = v.findViewById(R.id.tvAdminPkgMono);
            tvTitle = v.findViewById(R.id.tvAdminPkgTitle);
            tvMeta = v.findViewById(R.id.tvAdminPkgMeta);
            tvStatus = v.findViewById(R.id.tvAdminPkgStatus);
            btnEdit = v.findViewById(R.id.btnEditPackage);
            btnContent = v.findViewById(R.id.btnManageContent);
        }
    }
}
