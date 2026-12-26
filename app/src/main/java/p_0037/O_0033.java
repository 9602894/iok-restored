package p_0037;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.player.ku9pz.R;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class O_0033 extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public static final ArrayList f1214O_0003 = new ArrayList();

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public LivePlayActivity f1215O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public O_0071 f1216O_0002;

    public final void O_0001(int i, boolean z, boolean z2) {
        int i2;
        ArrayList arrayList = f1214O_0003;
        if (z2) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    i2 = -1;
                    break;
                }
                p_0033.O_0012 o_0012 = (p_0033.O_0012) it.next();
                if (o_0012.f966O_0003) {
                    i2 = o_0012.f964O_0001;
                    break;
                }
            }
            if (i2 != -1) {
                ((p_0033.O_0012) arrayList.get(i2)).f966O_0003 = false;
                notifyItemChanged(i2);
            }
        }
        if (i == -1 || getItemCount() <= i) {
            return;
        }
        ((p_0033.O_0012) arrayList.get(i)).f966O_0003 = z;
        notifyItemChanged(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ArrayList arrayList = f1214O_0003;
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
        O_0051 o_0051 = (O_0051) viewHolder;
        int layoutPosition = o_0051.getLayoutPosition();
        p_0033.O_0012 o_0012 = (p_0033.O_0012) f1214O_0003.get(layoutPosition);
        String str = o_0012.f965O_0002;
        TextView textView = o_0051.f1213O_0001;
        textView.setText(str);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        boolean z = o_0012.f966O_0003;
        LivePlayActivity livePlayActivity = this.f1215O_0001;
        if (z) {
            textView.setTextColor(livePlayActivity.O_0007());
            textView.setText("› " + o_0012.f965O_0002 + " ‹");
        } else {
            textView.setTextColor(-1);
            textView.setText(o_0012.f965O_0002);
        }
        textView.getPaint().setFlags(0);
        textView.getPaint().setAntiAlias(true);
        if (com.github.tvbox.osc.ui.dialog.O_0042.f3278O_0041 != 2) {
            if (o_0012.f966O_0003) {
                textView.setTextColor(livePlayActivity.O_0007());
                textView.setText("› " + o_0012.f965O_0002 + " ‹");
            } else {
                textView.setTextColor(-1);
                textView.setText(o_0012.f965O_0002);
            }
            o_0051.itemView.setBackgroundResource(R.color.transparent);
        } else if (layoutPosition == com.github.tvbox.osc.ui.dialog.O_0042.f3277O_0038) {
            textView.setTextColor(-1);
            textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
            o_0051.itemView.setBackgroundResource(R.drawable.shape_channel_group_recycleview_item_selected);
        } else {
            o_0051.itemView.setBackgroundResource(R.color.transparent);
        }
        o_0051.itemView.setOnClickListener(new O_0012(this, layoutPosition, 2));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View viewO_0002 = p_0008.O_0001.O_0002(viewGroup, R.layout.item_live_setting, viewGroup, false);
        O_0051 o_0051 = new O_0051(viewO_0002);
        o_0051.f1213O_0001 = (TextView) viewO_0002.findViewById(R.id.tvSettingItemName);
        ViewGroup.LayoutParams layoutParams = viewO_0002.getLayoutParams();
        layoutParams.height = p_0023.O_0022.f1437O_0006;
        viewO_0002.setLayoutParams(layoutParams);
        return o_0051;
    }

    public void setOnItemClickListener(O_0071 o_0071) {
        this.f1216O_0002 = o_0071;
    }
}
