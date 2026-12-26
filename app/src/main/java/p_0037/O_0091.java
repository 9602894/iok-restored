package p_0037;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.github.tvbox.osc.base.App;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.github.tvbox.osc.ui.tv.CustomView.CustomRecyclerView;
import com.player.ku9pz.R;

/* JADX INFO: loaded from: classes.dex */
public final class O_0091 extends RecyclerView.ViewHolder implements View.OnFocusChangeListener, View.OnClickListener {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final TextView f1266O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final TextView f1267O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final TextView f1268O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final ImageView f1269O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final LinearLayout f1270O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final /* synthetic */ O_0069 f1271O_0009;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O_0091(O_0069 o_0069, View view) {
        super(view);
        this.f1271O_0009 = o_0069;
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.LoadingViewGroup);
        this.f1270O_0005 = linearLayout;
        this.f1266O_0001 = (TextView) view.findViewById(R.id.tvChannelNum);
        this.f1267O_0002 = (TextView) view.findViewById(R.id.tvChannelName);
        this.f1268O_0003 = (TextView) view.findViewById(R.id.tvChannelNowEpg);
        this.f1269O_0006 = (ImageView) view.findViewById(R.id.tv_channel_logo);
        if (o_0069.f1275O_0006 == null) {
            o_0069.f1275O_0006 = new TextView(App.f2953O_0001);
        }
        o_0069.f1275O_0006.setTextSize(0, p_0023.O_0022.f1435O_0002);
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        layoutParams.width = (int) o_0069.f1275O_0006.getPaint().measureText("1234");
        linearLayout.setLayoutParams(layoutParams);
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        layoutParams2.height = p_0023.O_0022.f1437O_0006;
        view.setLayoutParams(layoutParams2);
        view.setOnFocusChangeListener(this);
        view.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int layoutPosition = getLayoutPosition();
        O_0069 o_0069 = this.f1271O_0009;
        O_0094 o_0094 = o_0069.f1273O_0002;
        if (o_0094 != null) {
            com.github.tvbox.osc.ui.dialog.O_0051 o_0051 = (com.github.tvbox.osc.ui.dialog.O_0051) ((p_0023.O_0019) o_0094).f1518O_0002;
            o_0051.f3232O_0013.post(o_0051.f3233O_0004);
        }
        p_0033.O_0009 o_0009 = (p_0033.O_0009) o_0069.f1274O_0003.get(layoutPosition);
        int i = o_0009.f940O_0002;
        int i2 = o_0009.f954O_0016.f911O_0001;
        int i3 = o_0009.f939O_0001;
        if (!p_0023.O_0018.O_0004().O_0020()) {
            i3++;
        }
        int i4 = i3;
        LivePlayActivity.f2958O_0069.getClass();
        if (com.github.tvbox.osc.ui.dialog.O_0015.O_0004(i4, i2)) {
            p_0023.O_0011.O_0016(2, "频道组已加密，请解密后播放！");
            return;
        }
        com.github.tvbox.osc.ui.dialog.O_0015.f3056O_0037 = i4;
        com.github.tvbox.osc.ui.dialog.O_0015.f3057O_0044 = i2;
        com.github.tvbox.osc.ui.dialog.O_0015.f3058O_0023 = i;
        o_0069.f1272O_0001.O_0018(i4, i2, i, false, false);
        LivePlayActivity.f2958O_0069.f3096O_0055.O_0009();
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        int layoutPosition = getLayoutPosition();
        CustomRecyclerView customRecyclerView = LivePlayActivity.O_0082.f3294O_0016.f3223O_0003;
        TextView textView = this.f1268O_0003;
        TextView textView2 = this.f1267O_0002;
        if (!z) {
            textView2.setTextColor(LivePlayActivity.f2968O_0074);
            textView.setTextColor(LivePlayActivity.f2966O_0113);
            this.itemView.setBackground(LivePlayActivity.f2965O_0126);
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            textView2.setEllipsize(truncateAt);
            textView.setEllipsize(truncateAt);
            return;
        }
        textView2.setTextColor(LivePlayActivity.f2968O_0074);
        textView.setTextColor(LivePlayActivity.f2968O_0074);
        this.itemView.setBackground(LivePlayActivity.f2964O_0117);
        TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.MARQUEE;
        textView2.setEllipsize(truncateAt2);
        textView.setEllipsize(truncateAt2);
        if (customRecyclerView.getScrollState() == 0 && !customRecyclerView.isComputingLayout()) {
            customRecyclerView.O_0003(layoutPosition);
        }
    }
}
