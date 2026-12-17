package vn.edu.haui.studyhub.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import vn.edu.haui.studyhub.R;
import vn.edu.haui.studyhub.model.EnrolledPackage;
import vn.edu.haui.studyhub.util.FormatUtils;

public class EnrolledPackageAdapter extends RecyclerView.Adapter<EnrolledPackageAdapter.VH> {
    public interface Listener {
        void onAccessLearning(EnrolledPackage item);
        void onRatePackage(EnrolledPackage item);
    }

    private final Context ctx;
    private final List<EnrolledPackage> list;
    private final Listener listener;

    public EnrolledPackageAdapter(Context ctx, List<EnrolledPackage> list, Listener listener) {
        this.ctx = ctx;
        this.list = list;
        this.listener = listener;
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new VH(LayoutInflater.from(ctx).inflate(R.layout.item_enrolled_package, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int pos) {
        EnrolledPackage e = list.get(pos);
        String mono = e.tenGoi.toLowerCase().contains("toán") ? "Σ" : "J";
        FormatUtils.stylePastelCard(ctx, h.tvMono, h.tvMono, e.danhMuc, mono);
        h.tvTitle.setText(e.tenGoi);
        h.tvDates.setText(e.ngayBatDau + " - " + e.ngayHetHan);
        h.tvPercent.setText(e.phanTramTienDo + "%");
        h.pb.setProgress(e.phanTramTienDo);
        h.btnAccess.setOnClickListener(v -> listener.onAccessLearning(e));
        h.btnRate.setOnClickListener(v -> listener.onRatePackage(e));
    }

    @Override
    public int getItemCount() { return list.size(); }

    static class VH extends RecyclerView.ViewHolder {
        TextView tvMono, tvTitle, tvDates, tvPercent, btnAccess, btnRate;
        ProgressBar pb;
        VH(View v) {
            super(v);
            tvMono = v.findViewById(R.id.tvEnrolledMono);
            tvTitle = v.findViewById(R.id.tvEnrolledTitle);
            tvDates = v.findViewById(R.id.tvEnrolledDates);
            tvPercent = v.findViewById(R.id.tvEnrolledPercent);
            pb = v.findViewById(R.id.pbEnrolled);
            btnAccess = v.findViewById(R.id.btnAccessLearning);
            btnRate = v.findViewById(R.id.btnRatePackage);
        }
    }
}
