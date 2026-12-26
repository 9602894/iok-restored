package p_0037;

import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.player.ku9pz.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class O_0017 extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final ArrayList f1131O_0002 = new ArrayList();

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public O_0016 f1132O_0001;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ArrayList arrayList = f1131O_0002;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        O_0015 o_0015 = (O_0015) viewHolder;
        int layoutPosition = o_0015.getLayoutPosition();
        String str = ((p_0033.O_0006) f1131O_0002.get(layoutPosition)).f909O_0001;
        TextView textView = o_0015.f1129O_0001;
        textView.setText(str);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        O_0016 o_0016 = this.f1132O_0001;
        if (o_0016 != null) {
            p_0080.O_0010 o_0010 = (p_0080.O_0010) o_0016;
            boolean z = com.github.tvbox.osc.ui.dialog.O_0015.f3051O_0063 == 5;
            boolean z2 = layoutPosition == com.github.tvbox.osc.ui.dialog.O_0015.f3056O_0037;
            com.github.tvbox.osc.ui.dialog.O_0015 o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01 = (com.github.tvbox.osc.ui.dialog.O_0015) o_0010.f2103O_0002;
            if (!z) {
                if (z2) {
                    com.github.tvbox.osc.ui.dialog.O_0015.O_0005(o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01, textView, LivePlayActivity.f2967O_0046);
                    com.github.tvbox.osc.ui.dialog.O_0015.O_0003(o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01, textView);
                } else {
                    com.github.tvbox.osc.ui.dialog.O_0015.O_0005(o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01, textView, LivePlayActivity.f2968O_0074);
                }
                com.github.tvbox.osc.ui.dialog.O_0015.O_0006(o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01, o_0015.itemView, false);
                return;
            }
            textView.setTextColor(LivePlayActivity.f2968O_0074);
            if (!z2) {
                com.github.tvbox.osc.ui.dialog.O_0015.O_0006(o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01, o_0015.itemView, false);
            } else {
                com.github.tvbox.osc.ui.dialog.O_0015.O_0003(o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01, textView);
                com.github.tvbox.osc.ui.dialog.O_0015.O_0006(o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01, o_0015.itemView, true);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        O_0015 o_0015 = new O_0015(this, p_0008.O_0001.O_0002(viewGroup, R.layout.item_live_channel_group, viewGroup, false));
        ViewGroup.LayoutParams layoutParams = o_0015.itemView.getLayoutParams();
        layoutParams.height = p_0023.O_0022.f1437O_0006;
        o_0015.itemView.setLayoutParams(layoutParams);
        return o_0015;
    }

    public void setOnItemClickListener(O_0016 o_0016) {
        this.f1132O_0001 = o_0016;
    }
}
