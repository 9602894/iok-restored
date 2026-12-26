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
public final class O_0075 extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public static final ArrayList f1210O_0003 = new ArrayList();

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public LivePlayActivity f1211O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public O_0084 f1212O_0002;

    public final void O_0001(int i, boolean z, boolean z2) {
        int i2;
        ArrayList arrayList = f1210O_0003;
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

    public final void O_0002(int i) {
        int i2 = com.github.tvbox.osc.ui.dialog.O_0042.f3276O_0030;
        com.github.tvbox.osc.ui.dialog.O_0042.f3276O_0030 = i;
        if (i2 != -1) {
            notifyItemChanged(i2);
        }
        int i3 = com.github.tvbox.osc.ui.dialog.O_0042.f3276O_0030;
        if (i3 != -1) {
            notifyItemChanged(i3);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ArrayList arrayList = f1210O_0003;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0096  */
    /* JADX WARN: Code duplicated, block: B:18:0x009a  */
    /* JADX WARN: Code duplicated, block: B:19:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:20:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:22:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:24:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:25:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:26:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:30:0x00f4  */
    /* JADX WARN: Instruction removed from duplicated block: B:25:0x00c5, please report this as an issue */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 0;
        O_0070 o_0070 = (O_0070) viewHolder;
        int layoutPosition = o_0070.getLayoutPosition();
        ArrayList arrayList = f1210O_0003;
        p_0033.O_0012 o_0012 = (p_0033.O_0012) arrayList.get(layoutPosition);
        boolean zIsEmpty = ((p_0033.O_0012) arrayList.get(layoutPosition)).f967O_0006.isEmpty();
        String str = o_0012.f965O_0002;
        TextView textView = o_0070.f1209O_0001;
        textView.setText(str);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        boolean z = o_0012.f966O_0003;
        LivePlayActivity livePlayActivity = this.f1211O_0001;
        if (z) {
            if (com.github.tvbox.osc.ui.dialog.O_0042.O_0029 == 2) {
                textView.setTextColor(livePlayActivity.getResources().getColor(R.color.color_FFFFFF_50));
                i2 = 16;
            } else {
                textView.setTextColor(livePlayActivity.O_0007());
                textView.setText("› " + o_0012.f965O_0002 + " ‹");
            }
            textView.getPaint().setFlags(i2);
            textView.getPaint().setAntiAlias(true);
            if (com.github.tvbox.osc.ui.dialog.O_0042.f3278O_0041 == 0) {
                if (o_0012.f966O_0003) {
                    if (com.github.tvbox.osc.ui.dialog.O_0042.O_0029 == 2) {
                        textView.setTextColor(livePlayActivity.getResources().getColor(R.color.color_FFFFFF_50));
                    } else {
                        textView.setTextColor(livePlayActivity.O_0007());
                        textView.setText("› " + o_0012.f965O_0002 + " ‹");
                    }
                } else if (zIsEmpty && layoutPosition == com.github.tvbox.osc.ui.dialog.O_0042.f3276O_0030) {
                    textView.setTextColor(livePlayActivity.O_0007());
                    textView.setText(o_0012.f965O_0002);
                } else {
                    textView.setTextColor(-1);
                    textView.setText(o_0012.f965O_0002);
                }
                o_0070.itemView.setBackgroundResource(R.color.transparent);
            } else if (layoutPosition == com.github.tvbox.osc.ui.dialog.O_0042.f3276O_0030) {
                textView.setTextColor(-1);
                textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
                o_0070.itemView.setBackgroundResource(R.drawable.shape_channel_group_recycleview_item_selected);
            } else {
                o_0070.itemView.setBackgroundResource(R.color.transparent);
            }
            o_0070.itemView.setOnClickListener(new O_0012(this, layoutPosition, 1));
        }
        if (zIsEmpty || layoutPosition != com.github.tvbox.osc.ui.dialog.O_0042.f3276O_0030) {
            textView.setTextColor(-1);
            textView.setText(o_0012.f965O_0002);
        } else {
            textView.setTextColor(livePlayActivity.O_0007());
            textView.setText(o_0012.f965O_0002);
        }
        i2 = 0;
        textView.getPaint().setFlags(i2);
        textView.getPaint().setAntiAlias(true);
        if (com.github.tvbox.osc.ui.dialog.O_0042.f3278O_0041 == 0) {
            if (o_0012.f966O_0003) {
                if (com.github.tvbox.osc.ui.dialog.O_0042.O_0029 == 2) {
                    textView.setTextColor(livePlayActivity.getResources().getColor(R.color.color_FFFFFF_50));
                } else {
                    textView.setTextColor(livePlayActivity.O_0007());
                    textView.setText("› " + o_0012.f965O_0002 + " ‹");
                }
            } else if (zIsEmpty) {
                textView.setTextColor(-1);
                textView.setText(o_0012.f965O_0002);
            } else {
                textView.setTextColor(-1);
                textView.setText(o_0012.f965O_0002);
            }
            o_0070.itemView.setBackgroundResource(R.color.transparent);
        } else if (layoutPosition == com.github.tvbox.osc.ui.dialog.O_0042.f3276O_0030) {
            textView.setTextColor(-1);
            textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
            o_0070.itemView.setBackgroundResource(R.drawable.shape_channel_group_recycleview_item_selected);
        } else {
            o_0070.itemView.setBackgroundResource(R.color.transparent);
        }
        o_0070.itemView.setOnClickListener(new O_0012(this, layoutPosition, 1));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View viewO_0002 = p_0008.O_0001.O_0002(viewGroup, R.layout.item_live_setting, viewGroup, false);
        O_0070 o_0070 = new O_0070(viewO_0002);
        o_0070.f1209O_0001 = (TextView) viewO_0002.findViewById(R.id.tvSettingItemName);
        ViewGroup.LayoutParams layoutParams = viewO_0002.getLayoutParams();
        layoutParams.height = p_0023.O_0022.f1437O_0006;
        viewO_0002.setLayoutParams(layoutParams);
        return o_0070;
    }

    public void setOnItemClickListener(O_0084 o_0084) {
        this.f1212O_0002 = o_0084;
    }
}
