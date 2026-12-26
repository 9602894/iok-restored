package p_0037;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.github.tvbox.osc.base.App;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.github.tvbox.osc.ui.tv.CustomView.CustomRecyclerView;
import com.player.ku9pz.R;

/* JADX INFO: loaded from: classes.dex */
public final class O_0077 extends RecyclerView.ViewHolder implements View.OnFocusChangeListener, View.OnClickListener {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final TextView f1281O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final ImageView f1282O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ O_0101 f1283O_0003;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O_0077(O_0101 o_0101, View view) {
        super(view);
        this.f1283O_0003 = o_0101;
        this.f1281O_0001 = (TextView) view.findViewById(R.id.tvChannelName);
        this.f1282O_0002 = (ImageView) view.findViewById(R.id.tv_channel_logo);
        if (o_0101.f1287O_0006 == null) {
            o_0101.f1287O_0006 = new TextView(App.f2953O_0001);
        }
        o_0101.f1287O_0006.setTextSize(0, p_0023.O_0022.f1435O_0002);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = p_0023.O_0022.f1437O_0006;
        view.setLayoutParams(layoutParams);
        view.setOnFocusChangeListener(this);
        view.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int layoutPosition = getLayoutPosition();
        O_0101 o_0101 = this.f1283O_0003;
        O_0100 o_0100 = o_0101.f1285O_0002;
        if (o_0100 != null) {
            ((com.github.tvbox.osc.ui.dialog.O_0071) ((p_0023.O_0019) o_0100).f1518O_0002).f3239O_0006.dismiss();
        }
        p_0033.O_0009 o_0009 = (p_0033.O_0009) o_0101.f1286O_0003.get(layoutPosition);
        int i = o_0009.f940O_0002;
        int i2 = o_0009.f954O_0016.f911O_0001;
        int i3 = o_0009.f939O_0001;
        if (!p_0023.O_0018.O_0004().O_0020()) {
            i3++;
        }
        int i4 = i3;
        com.github.tvbox.osc.ui.dialog.O_0015.f3056O_0037 = i4;
        com.github.tvbox.osc.ui.dialog.O_0015.f3057O_0044 = i2;
        com.github.tvbox.osc.ui.dialog.O_0015.f3058O_0023 = i;
        o_0101.f1284O_0001.O_0018(i4, i2, i, false, false);
        LivePlayActivity.f2958O_0069.f3096O_0055.O_0009();
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        int layoutPosition = getLayoutPosition();
        CustomRecyclerView customRecyclerView = LivePlayActivity.f2959O_0064.f3269O_0025.f3237O_0002;
        TextView textView = this.f1281O_0001;
        if (!z) {
            textView.setTextColor(layoutPosition == com.github.tvbox.osc.ui.dialog.O_0015.f3054O_0047 ? this.f1283O_0003.f1284O_0001.O_0007() : LivePlayActivity.f2968O_0074);
            this.itemView.setBackground(LivePlayActivity.f2965O_0126);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            return;
        }
        textView.setTextColor(LivePlayActivity.f2968O_0074);
        this.itemView.setBackground(LivePlayActivity.f2964O_0117);
        textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        if (customRecyclerView.getScrollState() == 0 && !customRecyclerView.isComputingLayout()) {
            customRecyclerView.O_0003(layoutPosition);
        }
    }
}
