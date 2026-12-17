package vn.edu.haui.studyhub.ui.admin;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import vn.edu.haui.studyhub.R;
import vn.edu.haui.studyhub.adapter.AdminPackageAdapter;
import vn.edu.haui.studyhub.database.DatabaseHelper;
import vn.edu.haui.studyhub.model.StudyPackage;

public class AdminPackagesFragment extends Fragment {
    private DatabaseHelper db;
    private RecyclerView rv;
    private EditText edtSearch;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_admin_packages, container, false);
        db = new DatabaseHelper(requireContext());
        rv = v.findViewById(R.id.rvAdminPackages);
        rv.setLayoutManager(new LinearLayoutManager(requireContext()));
        edtSearch = v.findViewById(R.id.edtAdminSearchPkg);

        v.findViewById(R.id.btnAddNewPackage).setOnClickListener(x ->
                startActivity(new Intent(requireContext(), AdminPackageFormActivity.class)));

        edtSearch.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) { loadList(); }
            @Override public void afterTextChanged(Editable s) {}
        });

        loadList();
        return v;
    }

    @Override
    public void onResume() {
        super.onResume();
        if (db != null) loadList();
    }

    private void loadList() {
        List<StudyPackage> list = db.getPackages(null, "Tất cả", edtSearch.getText().toString(), true);
        rv.setAdapter(new AdminPackageAdapter(requireContext(), list, new AdminPackageAdapter.Listener() {
            @Override public void onEdit(StudyPackage p) {
                Intent i = new Intent(requireContext(), AdminPackageFormActivity.class);
                i.putExtra("package_id", p.id);
                startActivity(i);
            }
            @Override public void onManageContent(StudyPackage p) {
                Intent i = new Intent(requireContext(), AdminContentActivity.class);
                i.putExtra("package_id", p.id);
                i.putExtra("package_name", p.tenGoi);
                startActivity(i);
            }
        }));
    }
}
