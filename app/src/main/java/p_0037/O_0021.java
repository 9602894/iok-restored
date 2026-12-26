package p_0037;

import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.player.ku9pz.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class O_0021 extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public ArrayList f1135O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public O_0018 f1136O_0002;

    public final void O_0001(ArrayList arrayList) {
        ArrayList arrayList2 = this.f1135O_0001;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        notifyDataSetChanged();
        if (arrayList.size() == 1 && p_0023.O_0018.O_0004().O_0005() != 2) {
            LivePlayActivity.f2958O_0069.f3080O_0011.setVisibility(8);
        } else {
            if (com.github.tvbox.osc.ui.dialog.O_0015.f3048O_0033) {
                return;
            }
            LivePlayActivity.f2958O_0069.f3080O_0011.setVisibility(0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ArrayList arrayList = this.f1135O_0001;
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
        O_0022 o_0022 = (O_0022) viewHolder;
        int layoutPosition = o_0022.getLayoutPosition();
        String str = ((p_0033.O_0005) this.f1135O_0001.get(layoutPosition)).f912O_0002;
        TextView textView = o_0022.f1133O_0001;
        textView.setText(str);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        O_0018 o_0018 = this.f1136O_0002;
        if (o_0018 != null) {
            p_0050.O_0001 o_0001 = (p_0050.O_0001) o_0018;
            boolean z = com.github.tvbox.osc.ui.dialog.O_0015.f3051O_0063 == 0;
            boolean z2 = layoutPosition == com.github.tvbox.osc.ui.dialog.O_0015.f3057O_0044;
            com.github.tvbox.osc.ui.dialog.O_0015 o_0015 = (com.github.tvbox.osc.ui.dialog.O_0015) o_0001.f841O_0002;
            if (!z) {
                if (z2) {
                    com.github.tvbox.osc.ui.dialog.O_0015.O_0005(o_0015, textView, LivePlayActivity.f2967O_0046);
                    com.github.tvbox.osc.ui.dialog.O_0015.O_0003(o_0015, textView);
                } else {
                    com.github.tvbox.osc.ui.dialog.O_0015.O_0005(o_0015, textView, LivePlayActivity.f2968O_0074);
                }
                com.github.tvbox.osc.ui.dialog.O_0015.O_0006(o_0015, o_0022.itemView, false);
                return;
            }
            textView.setTextColor(LivePlayActivity.f2968O_0074);
            if (!z2) {
                com.github.tvbox.osc.ui.dialog.O_0015.O_0006(o_0015, o_0022.itemView, false);
            } else {
                com.github.tvbox.osc.ui.dialog.O_0015.O_0003(o_0015, textView);
                com.github.tvbox.osc.ui.dialog.O_0015.O_0006(o_0015, o_0022.itemView, true);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        O_0022 o_0022 = new O_0022(this, p_0008.O_0001.O_0002(viewGroup, R.layout.item_live_channel_group, viewGroup, false));
        ViewGroup.LayoutParams layoutParams = o_0022.itemView.getLayoutParams();
        layoutParams.height = p_0023.O_0022.f1437O_0006;
        o_0022.itemView.setLayoutParams(layoutParams);
        return o_0022;
    }

    public void setOnItemClickListener(O_0018 o_0018) {
        this.f1136O_0002 = o_0018;
    }
}
