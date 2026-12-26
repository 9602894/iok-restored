package p_0037;

import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.player.ku9pz.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class O_0030 extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final ArrayList f1163O_0001 = new ArrayList();

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public O_0029 f1164O_0002;

    public O_0030() {
        setHasStableIds(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ArrayList arrayList = this.f1163O_0001;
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
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new O_0028(this, p_0008.O_0001.O_0002(viewGroup, R.layout.item_epg_date_group, viewGroup, false));
    }

    public void setOnItemClickListener(O_0029 o_0029) {
        this.f1164O_0002 = o_0029;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        onBindViewHolder(viewHolder, i, java.util.Collections.emptyList());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List list) {
        O_0028 o_0028 = (O_0028) viewHolder;
        p_0033.O_0008 o_0008 = (p_0033.O_0008) this.f1163O_0001.get(o_0028.getLayoutPosition());
        String str = o_0008.f957O_0002;
        TextView textView = o_0028.f1160O_0001;
        textView.setText(str);
        String str2 = o_0008.f958O_0003;
        TextView textView2 = o_0028.f1161O_0002;
        textView2.setText(str2);
        if (com.github.tvbox.osc.ui.dialog.O_0015.f3051O_0063 != 2) {
            if (o_0008.f956O_0001 == com.github.tvbox.osc.ui.dialog.O_0015.f3059O_0056) {
                textView.setTextColor(LivePlayActivity.f2967O_0046);
                textView2.setTextColor(LivePlayActivity.f2967O_0046);
            } else {
                textView.setTextColor(LivePlayActivity.f2968O_0074);
                textView2.setTextColor(LivePlayActivity.f2966O_0113);
            }
            o_0028.itemView.setBackground(LivePlayActivity.f2965O_0126);
            return;
        }
        if (o_0008.f956O_0001 == com.github.tvbox.osc.ui.dialog.O_0015.f3059O_0056) {
            textView.setTextColor(LivePlayActivity.f2968O_0074);
            textView2.setTextColor(LivePlayActivity.f2968O_0074);
            o_0028.itemView.setBackground(LivePlayActivity.f2964O_0117);
        } else {
            textView.setTextColor(LivePlayActivity.f2968O_0074);
            textView2.setTextColor(LivePlayActivity.f2966O_0113);
            o_0028.itemView.setBackground(LivePlayActivity.f2965O_0126);
        }
    }
}
