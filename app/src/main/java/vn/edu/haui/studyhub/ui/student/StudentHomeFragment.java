package vn.edu.haui.studyhub.ui.student;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import vn.edu.haui.studyhub.R;
import vn.edu.haui.studyhub.adapter.StudyPackageAdapter;
import vn.edu.haui.studyhub.database.DatabaseHelper;
import vn.edu.haui.studyhub.model.StudyPackage;
import vn.edu.haui.studyhub.util.SessionManager;

public class StudentHomeFragment extends Fragment {
    private DatabaseHelper db;
    private SessionManager session;
    private RecyclerView rv;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_student_home, container, false);
        db = new DatabaseHelper(requireContext());
        session = new SessionManager(requireContext());
        rv = v.findViewById(R.id.rvFeaturedPackages);
        rv.setLayoutManager(new GridLayoutManager(requireContext(), 2));

        v.findViewById(R.id.btnOpenChat).setOnClickListener(x ->
                startActivity(new Intent(requireContext(), ChatBotActivity.class)));
        v.findViewById(R.id.btnOpenFavorites).setOnClickListener(x ->
                startActivity(new Intent(requireContext(), FavoritesActivity.class)));

        v.findViewById(R.id.boxSearchTrigger).setOnClickListener(x -> navigateCategory("Tất cả"));
        v.findViewById(R.id.btnExploreBanner).setOnClickListener(x -> navigateCategory("Tất cả"));
        v.findViewById(R.id.tvSeeAllPackages).setOnClickListener(x -> navigateCategory("Tất cả"));

        v.findViewById(R.id.catEnglish).setOnClickListener(x -> navigateCategory("Tiếng Anh"));
        v.findViewById(R.id.catMath).setOnClickListener(x -> navigateCategory("Toán"));
        v.findViewById(R.id.catCode).setOnClickListener(x -> navigateCategory("Lập trình"));
        v.findViewById(R.id.catDb).setOnClickListener(x -> navigateCategory("CSDL"));

        loadData();
        return v;
    }

    @Override
    public void onResume() {
        super.onResume();
        if (db != null) loadData();
    }

    private void navigateCategory(String cat) {
        if (getActivity() instanceof StudentMainActivity) {
            ((StudentMainActivity) getActivity()).openCatalogWithCategory(cat);
        }
    }

    private void loadData() {
        String maSv = session.getMaSv();
        List<StudyPackage> list = db.getPackages(maSv, "Tất cả", "", false);
        rv.setAdapter(new StudyPackageAdapter(requireContext(), list, false, new StudyPackageAdapter.Listener() {
            @Override
            public void onOpenDetail(StudyPackage pkg) {
                Intent i = new Intent(requireContext(), PackageDetailActivity.class);
                i.putExtra("package_id", pkg.id);
                startActivity(i);
            }

            @Override
            public void onQuickAdd(StudyPackage pkg) {
                db.addToCart(maSv, pkg.id, pkg.getFinalPrice());
                Toast.makeText(requireContext(), "Đã thêm " + pkg.tenGoi + " vào giỏ!", Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onToggleFav(StudyPackage pkg) {
                db.toggleFavorite(maSv, pkg.id);
                loadData();
            }
        }));
    }
}
