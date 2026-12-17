package vn.edu.haui.studyhub.util;

import android.content.Context;
import android.content.SharedPreferences;

public class SessionManager {
    private static final String PREF_NAME = "StudyHubSession";
    private final SharedPreferences prefs;

    public SessionManager(Context context) {
        prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public void saveLogin(int userId, String username, String role, String maSv, String hoTen) {
        prefs.edit()
                .putInt("user_id", userId)
                .putString("username", username)
                .putString("role", role)
                .putString("ma_sv", maSv)
                .putString("ho_ten", hoTen)
                .apply();
    }

    public int getUserId() { return prefs.getInt("user_id", -1); }
    public String getUsername() { return prefs.getString("username", ""); }
    public String getRole() { return prefs.getString("role", ""); }
    public String getMaSv() { return prefs.getString("ma_sv", "SV001"); }
    public String getHoTen() { return prefs.getString("ho_ten", "Kiều Anh Tuấn"); }
    public void updateHoTen(String name) { prefs.edit().putString("ho_ten", name).apply(); }
    public boolean isLoggedIn() { return getUserId() != -1; }
    public void logout() { prefs.edit().clear().apply(); }
}
