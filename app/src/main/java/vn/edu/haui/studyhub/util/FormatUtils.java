package vn.edu.haui.studyhub.util;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import vn.edu.haui.studyhub.R;

public class FormatUtils {
    public static String formatCurrency(int amount) {
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.GERMANY);
        symbols.setGroupingSeparator('.');
        DecimalFormat df = new DecimalFormat("#,###", symbols);
        return df.format(amount) + " đ";
    }

    public static void stylePastelCard(Context ctx, View cardBg, TextView tvCode, String danhMuc, String monogram) {
        if (tvCode != null) tvCode.setText(monogram);
        if (danhMuc == null) danhMuc = "";
        switch (danhMuc) {
            case "Tiếng Anh":
                cardBg.setBackgroundResource(R.drawable.bg_pastel_mint_card);
                if (tvCode != null) tvCode.setTextColor(ctx.getResources().getColor(R.color.mint_dark));
                break;
            case "Toán":
                cardBg.setBackgroundResource(R.drawable.bg_pastel_amber_card);
                if (tvCode != null) tvCode.setTextColor(ctx.getResources().getColor(R.color.amber_dark));
                break;
            case "CSDL":
                cardBg.setBackgroundResource(R.drawable.bg_pastel_lavender_card);
                if (tvCode != null) tvCode.setTextColor(ctx.getResources().getColor(R.color.lavender_dark));
                break;
            default:
                cardBg.setBackgroundResource(R.drawable.bg_pastel_orange_card);
                if (tvCode != null) tvCode.setTextColor(ctx.getResources().getColor(R.color.orange_primary));
                break;
        }
    }
}
