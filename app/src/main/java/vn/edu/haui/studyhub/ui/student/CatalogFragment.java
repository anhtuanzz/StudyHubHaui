package vn.edu.haui.studyhub.ui.student;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import vn.edu.haui.studyhub.R;
import vn.edu.haui.studyhub.adapter.StudyPackageAdapter;
import vn.edu.haui.studyhub.database.DatabaseHelper;
import vn.edu.haui.studyhub.model.StudyPackage;
import vn.edu.haui.studyhub.util.SessionManager;

public class CatalogFragment extends Fragment {
    private DatabaseHelper db;
    private SessionManager session;
    private RecyclerView rv;
    private TextView tvCount, tvSort;
    private EditText edtSearch;
    private String selectedCategory = "Tất cả";
    private int sortMode = 0; // 0: default, 1: price asc, 2: price desc
    private TextView[] chips;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_catalog, container, false);
        db = new DatabaseHelper(requireContext());
        session = new SessionManager(requireContext());

        if (getArguments() != null && getArguments().containsKey("category")) {
            selectedCategory = getArguments().getString("category", "Tất cả");
        }

        rv = v.findViewById(R.id.rvCatalogPackages);
        rv.setLayoutManager(new GridLayoutManager(requireContext(), 2));
        tvCount = v.findViewById(R.id.tvCatalogCount);
        tvSort = v.findViewById(R.id.tvSortLabel);
        edtSearch = v.findViewById(R.id.edtSearchCatalog);

        TextView cAll = v.findViewById(R.id.chipAll);
        TextView cCode = v.findViewById(R.id.chipCode);
        TextView cEng = v.findViewById(R.id.chipEnglish);
        TextView cMath = v.findViewById(R.id.chipMath);
        TextView cDb = v.findViewById(R.id.chipDb);
        chips = new TextView[]{cAll, cCode, cEng, cMath, cDb};

        for (TextView chip : chips) {
            chip.setOnClickListener(x -> {
                selectedCategory = chip.getText().toString();
                updateChipStyles();
                loadPackages();
            });
        }

        edtSearch.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) { loadPackages(); }
            @Override public void afterTextChanged(Editable s) {}
        });

        View.OnClickListener sortClick = x -> {
            String[] opts = {"Mặc định (Nổi bật)", "Giá: Thấp đến Cao", "Giá: Cao đến Thấp"};
            new AlertDialog.Builder(requireContext())
                    .setTitle("Sắp xếp gói học")
                    .setItems(opts, (d, which) -> {
                        sortMode = which;
                        tvSort.setText(which == 0 ? "Lọc / Sắp xếp" : (which == 1 ? "Giá thấp → cao" : "Giá cao → thấp"));
                        loadPackages();
                    }).show();
        };
        v.findViewById(R.id.btnFilterSort).setOnClickListener(sortClick);
        tvSort.setOnClickListener(sortClick);

        updateChipStyles();
        loadPackages();
        return v;
    }

    private void updateChipStyles() {
        for (TextView c : chips) {
            boolean active = c.getText().toString().equals(selectedCategory);
            c.setBackgroundResource(active ? R.drawable.bg_button_orange : R.drawable.bg_button_outline_orange);
            c.setTextColor(requireContext().getResources().getColor(active ? R.color.bg_white : R.color.text_primary));
        }
    }

    private void loadPackages() {
        String maSv = session.getMaSv();
        List<StudyPackage> list = db.getPackages(maSv, selectedCategory, edtSearch.getText().toString(), false);
        if (sortMode == 1) {
            Collections.sort(list, Comparator.comparingInt(StudyPackage::getFinalPrice));
        } else if (sortMode == 2) {
            Collections.sort(list, (a, b) -> Integer.compare(b.getFinalPrice(), a.getFinalPrice()));
        }
        tvCount.setText(list.size() + " gói học");
        rv.setAdapter(new StudyPackageAdapter(requireContext(), list, false, new StudyPackageAdapter.Listener() {
            @Override public void onOpenDetail(StudyPackage pkg) {
                Intent i = new Intent(requireContext(), PackageDetailActivity.class);
                i.putExtra("package_id", pkg.id);
                startActivity(i);
            }
            @Override public void onQuickAdd(StudyPackage pkg) {
                db.addToCart(maSv, pkg.id, pkg.getFinalPrice());
                Toast.makeText(requireContext(), "Đã thêm " + pkg.tenGoi + " vào giỏ!", Toast.LENGTH_SHORT).show();
            }
            @Override public void onToggleFav(StudyPackage pkg) {
                db.toggleFavorite(maSv, pkg.id);
                loadPackages();
            }
        }));
    }
}
