package p_0037;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.github.tvbox.osc.ui.tv.CustomView.MusicLoadingView;
import com.player.ku9pz.R;

/* JADX INFO: loaded from: classes.dex */
public final class O_0019 extends RecyclerView.ViewHolder implements View.OnClickListener, View.OnLongClickListener {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final TextView f1137O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final TextView f1138O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final TextView f1139O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final ImageView f1140O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final MusicLoadingView f1141O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final ImageView f1142O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public boolean f1143O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public final /* synthetic */ O_0025 f1144O_0010;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O_0019(O_0025 o_0025, View view) {
        super(view);
        this.f1144O_0010 = o_0025;
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.LoadingViewGroup);
        this.f1137O_0001 = (TextView) view.findViewById(R.id.tvChannelNum);
        this.f1138O_0002 = (TextView) view.findViewById(R.id.tvChannelName);
        this.f1139O_0003 = (TextView) view.findViewById(R.id.tvChannelNowEpg);
        this.f1140O_0006 = (ImageView) view.findViewById(R.id.tv_channel_logo);
        this.f1141O_0005 = (MusicLoadingView) view.findViewById(R.id.music_LoadingView);
        this.f1142O_0009 = (ImageView) view.findViewById(R.id.favor_logo);
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        layoutParams.width = (int) o_0025.f1147O_0003.getPaint().measureText("1234");
        linearLayout.setLayoutParams(layoutParams);
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        layoutParams2.height = p_0023.O_0022.f1437O_0006;
        view.setLayoutParams(layoutParams2);
        view.setOnClickListener(this);
        view.setOnLongClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int layoutPosition = getLayoutPosition();
        O_0020 o_0020 = this.f1144O_0010.f1146O_0002;
        if (o_0020 != null) {
            com.github.tvbox.osc.ui.dialog.O_0015.O_0001(((com.github.tvbox.osc.ui.dialog.O_0008) o_0020).f3039O_0001, layoutPosition);
        }
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        int layoutPosition = getLayoutPosition();
        O_0020 o_0020 = this.f1144O_0010.f1146O_0002;
        if (o_0020 == null) {
            return true;
        }
        ((com.github.tvbox.osc.ui.dialog.O_0008) o_0020).f3039O_0001.O_0015(layoutPosition);
        return true;
    }
}
