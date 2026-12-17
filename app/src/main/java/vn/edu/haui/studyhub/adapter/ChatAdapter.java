package vn.edu.haui.studyhub.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import vn.edu.haui.studyhub.R;
import vn.edu.haui.studyhub.model.ChatMessage;

public class ChatAdapter extends RecyclerView.Adapter<ChatAdapter.VH> {
    public interface Listener { void onOpenRecommendedPackage(int packageId); }
    private final Context ctx;
    private final List<ChatMessage> list;
    private final Listener listener;

    public ChatAdapter(Context ctx, List<ChatMessage> list, Listener listener) {
        this.ctx = ctx; this.list = list; this.listener = listener;
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new VH(LayoutInflater.from(ctx).inflate(R.layout.item_chat_message, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int pos) {
        ChatMessage m = list.get(pos);
        if ("user".equals(m.sender)) {
            h.tvUser.setVisibility(View.VISIBLE);
            h.boxBot.setVisibility(View.GONE);
            h.tvUser.setText(m.message);
        } else {
            h.tvUser.setVisibility(View.GONE);
            h.boxBot.setVisibility(View.VISIBLE);
            h.tvBot.setText(m.message);
            if (m.recommendedPackageId > 0) {
                h.cardRec.setVisibility(View.VISIBLE);
                h.tvRecTitle.setText("Gói ôn thi Java");
                h.tvRecPrice.setText("99.000 đ");
                h.btnDetail.setOnClickListener(v -> listener.onOpenRecommendedPackage(m.recommendedPackageId));
            } else {
                h.cardRec.setVisibility(View.GONE);
            }
        }
    }

    @Override
    public int getItemCount() { return list.size(); }

    static class VH extends RecyclerView.ViewHolder {
        TextView tvUser, tvBot, tvRecTitle, tvRecPrice, btnDetail;
        LinearLayout boxBot, cardRec;
        VH(View v) {
            super(v);
            tvUser = v.findViewById(R.id.tvChatUser);
            boxBot = v.findViewById(R.id.boxChatBot);
            tvBot = v.findViewById(R.id.tvChatBot);
            cardRec = v.findViewById(R.id.cardChatRecommended);
            tvRecTitle = v.findViewById(R.id.tvChatRecTitle);
            tvRecPrice = v.findViewById(R.id.tvChatRecPrice);
            btnDetail = v.findViewById(R.id.btnChatViewDetail);
        }
    }
}
