package vn.edu.haui.studyhub.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import vn.edu.haui.studyhub.R;
import vn.edu.haui.studyhub.model.StudyPackage;
import vn.edu.haui.studyhub.util.FormatUtils;

public class StudyPackageAdapter extends RecyclerView.Adapter<StudyPackageAdapter.VH> {
    public interface Listener {
        void onOpenDetail(StudyPackage pkg);
        void onQuickAdd(StudyPackage pkg);
        void onToggleFav(StudyPackage pkg);
    }

    private final Context ctx;
    private final List<StudyPackage> list;
    private final boolean showRemoveFavButton;
    private final Listener listener;

    public StudyPackageAdapter(Context ctx, List<StudyPackage> list, boolean showRemoveFavButton, Listener listener) {
        this.ctx = ctx;
        this.list = list;
        this.showRemoveFavButton = showRemoveFavButton;
        this.listener = listener;
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(ctx).inflate(R.layout.item_study_package, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int pos) {
        StudyPackage p = list.get(pos);
        FormatUtils.stylePastelCard(ctx, h.boxThumbBg, h.tvThumbMonogram, p.danhMuc, p.getMonogram());
        h.tvPkgTitle.setText(p.tenGoi);
        h.tvPkgMeta.setText(p.thoiHanNgay + " ngày • " + p.soBaiHoc + " bài");
        h.tvPkgPrice.setText(FormatUtils.formatCurrency(p.getFinalPrice()));
        h.btnFavoriteCard.setImageResource(p.isFavorite ? R.drawable.ic_heart_filled : R.drawable.ic_heart);
        h.btnRemoveFavCard.setVisibility(showRemoveFavButton ? View.VISIBLE : View.GONE);

        h.itemView.setOnClickListener(v -> listener.onOpenDetail(p));
        h.btnAddQuick.setOnClickListener(v -> listener.onQuickAdd(p));
        h.btnFavoriteCard.setOnClickListener(v -> listener.onToggleFav(p));
        h.btnRemoveFavCard.setOnClickListener(v -> listener.onToggleFav(p));
    }

    @Override
    public int getItemCount() { return list.size(); }

    static class VH extends RecyclerView.ViewHolder {
        View boxThumbBg;
        TextView tvThumbMonogram, tvPkgTitle, tvPkgMeta, tvPkgPrice, btnAddQuick, btnRemoveFavCard;
        ImageView btnFavoriteCard;

        VH(View v) {
            super(v);
            boxThumbBg = v.findViewById(R.id.boxThumbBg);
            tvThumbMonogram = v.findViewById(R.id.tvThumbMonogram);
            tvPkgTitle = v.findViewById(R.id.tvPkgTitle);
            tvPkgMeta = v.findViewById(R.id.tvPkgMeta);
            tvPkgPrice = v.findViewById(R.id.tvPkgPrice);
            btnAddQuick = v.findViewById(R.id.btnAddQuick);
            btnFavoriteCard = v.findViewById(R.id.btnFavoriteCard);
            btnRemoveFavCard = v.findViewById(R.id.btnRemoveFavCard);
        }
    }
}
