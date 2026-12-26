package p_0037;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.github.tvbox.osc.ui.tv.CustomView.CustomRecyclerView;
import com.player.ku9pz.R;

/* JADX INFO: loaded from: classes.dex */
public final class O_0081 extends RecyclerView.ViewHolder implements View.OnFocusChangeListener {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final TextView f1311O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final ImageView f1312O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final ImageView f1313O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final /* synthetic */ O_0137 f1314O_0006;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O_0081(O_0137 o_0137, View view) {
        super(view);
        this.f1314O_0006 = o_0137;
        this.f1311O_0001 = (TextView) view.findViewById(R.id.urlName);
        ImageView imageView = (ImageView) view.findViewById(R.id.urlDeButton);
        this.f1313O_0003 = imageView;
        this.f1312O_0002 = (ImageView) view.findViewById(R.id.urlCopyButton);
        imageView.setImageResource(R.drawable.icon_subscribe);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        int i = (int) (o_0137.f1315O_0001.f3002O_0050.density * 6.0f);
        imageView.setPadding(i, i, i, i);
        ((ImageView) view.findViewById(R.id.toTop)).setVisibility(8);
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        if (z) {
            CustomRecyclerView customRecyclerView = this.f1314O_0006.f1317O_0003.f3313O_0003;
            if (customRecyclerView.getScrollState() == 0 && !customRecyclerView.isComputingLayout()) {
                customRecyclerView.O_0003(getLayoutPosition());
            }
            TextView textView = this.f1311O_0001;
            if (view == textView) {
                textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
            }
        }
    }
}
