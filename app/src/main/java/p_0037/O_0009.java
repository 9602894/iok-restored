package p_0037;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.player.ku9pz.R;

/* JADX INFO: loaded from: classes.dex */
public final class O_0009 extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final TextView f1109O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final ImageView f1110O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final TextView f1111O_0003;

    public O_0009(View view) {
        super(view);
        this.f1109O_0001 = (TextView) view.findViewById(R.id.tvChannelName);
        this.f1110O_0002 = (ImageView) view.findViewById(R.id.tv_channel_logo);
        this.f1111O_0003 = (TextView) view.findViewById(R.id.tvChannelNowEpg);
    }
}
