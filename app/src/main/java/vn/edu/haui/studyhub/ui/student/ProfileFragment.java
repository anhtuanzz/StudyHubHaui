package vn.edu.haui.studyhub.ui.student;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import vn.edu.haui.studyhub.R;
import vn.edu.haui.studyhub.database.DatabaseHelper;
import vn.edu.haui.studyhub.model.UserItem;
import vn.edu.haui.studyhub.ui.auth.LoginActivity;
import vn.edu.haui.studyhub.util.SessionManager;

public class ProfileFragment extends Fragment {
    private DatabaseHelper db;
    private SessionManager session;
    private TextView tvInitials, tvName, tvCode, tvDetails;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_profile, container, false);
        db = new DatabaseHelper(requireContext());
        session = new SessionManager(requireContext());

        tvInitials = v.findViewById(R.id.tvAvatarInitials);
        tvName = v.findViewById(R.id.tvProfileFullName);
        tvCode = v.findViewById(R.id.tvProfileCode);
        tvDetails = v.findViewById(R.id.tvProfileDetails);

        v.findViewById(R.id.btnEditProfile).setOnClickListener(x -> startActivity(new Intent(requireContext(), ProfileEditActivity.class)));
        v.findViewById(R.id.btnMenuPurchased).setOnClickListener(x -> startActivity(new Intent(requireContext(), PurchasedPackagesActivity.class)));
        v.findViewById(R.id.btnMenuOrders).setOnClickListener(x -> startActivity(new Intent(requireContext(), OrderHistoryActivity.class)));
        v.findViewById(R.id.btnMenuFavorites).setOnClickListener(x -> startActivity(new Intent(requireContext(), FavoritesActivity.class)));
        v.findViewById(R.id.btnMenuSupport).setOnClickListener(x -> startActivity(new Intent(requireContext(), SupportActivity.class)));
        v.findViewById(R.id.btnMenuChatbot).setOnClickListener(x -> startActivity(new Intent(requireContext(), ChatBotActivity.class)));

        v.findViewById(R.id.btnLogout).setOnClickListener(x -> {
            session.logout();
            Intent i = new Intent(requireContext(), LoginActivity.class);
            i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(i);
        });

        loadProfile();
        return v;
    }

    @Override
    public void onResume() {
        super.onResume();
        if (db != null) loadProfile();
    }

    private void loadProfile() {
        UserItem u = db.getStudentProfile(session.getMaSv());
        if (u != null) {
            tvName.setText(u.hoTen);
            tvCode.setText("Mã SV: " + u.maSinhVien + " • HaUI");
            String[] parts = u.hoTen.trim().split(" ");
            String ini = parts.length >= 2 ? ("" + parts[parts.length - 2].charAt(0) + parts[parts.length - 1].charAt(0)) : "SV";
            tvInitials.setText(ini.toUpperCase());
            tvDetails.setText("Họ tên: " + u.hoTen + "\nNgày sinh: " + u.ngaySinh + "\nGiới tính: " + u.gioiTinh +
                    "\nĐiện thoại: " + u.dienThoai + "\nEmail: " + u.email + "\nTrường: " + u.truong);
        }
    }
}
