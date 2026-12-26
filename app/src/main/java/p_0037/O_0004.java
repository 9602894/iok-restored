package p_0037;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.player.ku9pz.R;

/* JADX INFO: loaded from: classes.dex */
public final class O_0004 extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final TextView f1121O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final ImageView f1122O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final ImageView f1123O_0003;

    public O_0004(View view) {
        super(view);
        this.f1121O_0001 = (TextView) view.findViewById(R.id.urlName);
        this.f1122O_0002 = (ImageView) view.findViewById(R.id.urlDeButton);
        this.f1123O_0003 = (ImageView) view.findViewById(R.id.urlCopyButton);
        ((ImageView) view.findViewById(R.id.toTop)).setVisibility(8);
    }
}
