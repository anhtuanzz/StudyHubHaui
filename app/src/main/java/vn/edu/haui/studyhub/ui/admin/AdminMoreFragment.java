package vn.edu.haui.studyhub.ui.admin;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import vn.edu.haui.studyhub.R;
import vn.edu.haui.studyhub.ui.auth.LoginActivity;
import vn.edu.haui.studyhub.util.SessionManager;

public class AdminMoreFragment extends Fragment {
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_admin_more, container, false);
        SessionManager session = new SessionManager(requireContext());

        v.findViewById(R.id.btnMoreReports).setOnClickListener(x -> {
            if (getActivity() instanceof AdminMainActivity) ((AdminMainActivity) getActivity()).switchTab(R.id.admin_nav_reports);
        });
        v.findViewById(R.id.btnMoreUsers).setOnClickListener(x -> startActivity(new Intent(requireContext(), AdminUsersActivity.class)));
        v.findViewById(R.id.btnMoreVouchers).setOnClickListener(x -> startActivity(new Intent(requireContext(), AdminVouchersActivity.class)));
        v.findViewById(R.id.btnMoreReviews).setOnClickListener(x -> startActivity(new Intent(requireContext(), AdminReviewsActivity.class)));
        v.findViewById(R.id.btnMoreSupport).setOnClickListener(x -> startActivity(new Intent(requireContext(), AdminSupportActivity.class)));
        v.findViewById(R.id.btnMoreChatbot).setOnClickListener(x -> startActivity(new Intent(requireContext(), AdminChatActivity.class)));

        v.findViewById(R.id.btnAdminLogout).setOnClickListener(x -> {
            session.logout();
            Intent i = new Intent(requireContext(), LoginActivity.class);
            i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(i);
        });
        return v;
    }
}
