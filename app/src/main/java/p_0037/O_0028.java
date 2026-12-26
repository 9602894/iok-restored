package p_0037;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.player.ku9pz.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class O_0028 extends RecyclerView.ViewHolder implements View.OnClickListener {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final TextView f1160O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final TextView f1161O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ O_0030 f1162O_0003;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O_0028(O_0030 o_0030, View view) {
        super(view);
        this.f1162O_0003 = o_0030;
        this.f1160O_0001 = (TextView) view.findViewById(R.id.tvEpgWeek);
        this.f1161O_0002 = (TextView) view.findViewById(R.id.tvEpgMonthDay);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = p_0023.O_0022.f1437O_0006;
        view.setLayoutParams(layoutParams);
        view.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int layoutPosition = getLayoutPosition();
        com.github.tvbox.osc.ui.dialog.O_0015 o_0015 = ((com.github.tvbox.osc.ui.dialog.O_0005) this.f1162O_0003.f1164O_0002).f3037O_0001;
        O_0030 o_0030 = o_0015.f3095O_0041;
        o_0030.getClass();
        int i = com.github.tvbox.osc.ui.dialog.O_0015.f3059O_0056;
        com.github.tvbox.osc.ui.dialog.O_0015.f3059O_0056 = layoutPosition;
        if (i != -1) {
            o_0030.notifyItemChanged(i, 0);
        }
        int i2 = com.github.tvbox.osc.ui.dialog.O_0015.f3059O_0056;
        if (i2 != -1) {
            o_0030.notifyItemChanged(i2, 0);
        }
        ArrayList arrayListO_0013 = com.github.tvbox.osc.ui.dialog.O_0015.O_0013(com.github.tvbox.osc.ui.dialog.O_0015.f3056O_0037, com.github.tvbox.osc.ui.dialog.O_0015.f3057O_0044);
        if (!arrayListO_0013.isEmpty() && com.github.tvbox.osc.ui.dialog.O_0015.f3058O_0023 != -1) {
            int size = arrayListO_0013.size();
            int i3 = com.github.tvbox.osc.ui.dialog.O_0015.f3058O_0023;
            if (size > i3) {
                p_0033.O_0009 o_0009 = (p_0033.O_0009) arrayListO_0013.get(i3);
                LivePlayActivity livePlayActivity = o_0015.f3067O_0001;
                livePlayActivity.getClass();
                if (o_0009 != null) {
                    p_0047.O_0001.O_0012(new p_0060.O_0005(livePlayActivity, o_0009, 1, 0));
                }
            }
        }
        o_0015.O_0008();
    }
}
