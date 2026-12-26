package p_0037;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.player.ku9pz.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class O_0057 extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public static final ArrayList f1206O_0003 = new ArrayList();

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public LivePlayActivity f1207O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public O_0086 f1208O_0002;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ArrayList arrayList = f1206O_0003;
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
        O_0045 o_0045 = (O_0045) viewHolder;
        int layoutPosition = o_0045.getLayoutPosition();
        String str = ((p_0033.O_0007) f1206O_0003.get(layoutPosition)).f962O_0001;
        TextView textView = o_0045.f1205O_0001;
        textView.setText(str);
        if (com.github.tvbox.osc.ui.dialog.O_0042.f3278O_0041 != 1) {
            if (layoutPosition == com.github.tvbox.osc.ui.dialog.O_0042.O_0029) {
                textView.setTextColor(this.f1207O_0001.O_0007());
                textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
            } else {
                textView.setTextColor(-1);
            }
            o_0045.itemView.setBackgroundResource(R.color.transparent);
        } else if (layoutPosition == com.github.tvbox.osc.ui.dialog.O_0042.O_0029) {
            textView.setTextColor(-1);
            textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
            o_0045.itemView.setBackgroundResource(R.drawable.shape_channel_group_recycleview_item_selected);
        } else {
            textView.setTextColor(-1);
            o_0045.itemView.setBackgroundResource(R.color.transparent);
        }
        o_0045.itemView.setOnClickListener(new O_0083(this, layoutPosition));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View viewO_0002 = p_0008.O_0001.O_0002(viewGroup, R.layout.item_live_setting_group, viewGroup, false);
        O_0045 o_0045 = new O_0045(viewO_0002);
        o_0045.f1205O_0001 = (TextView) viewO_0002.findViewById(R.id.tvSettingGroupName);
        ViewGroup.LayoutParams layoutParams = viewO_0002.getLayoutParams();
        layoutParams.height = p_0023.O_0022.f1437O_0006;
        viewO_0002.setLayoutParams(layoutParams);
        return o_0045;
    }

    public void setOnItemClickListener(O_0086 o_0086) {
        this.f1208O_0002 = o_0086;
    }
}
