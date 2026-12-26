package p_0037;

import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.github.tvbox.osc.ui.tv.CustomView.MarqueeTextView;
import com.player.ku9pz.R;

/* JADX INFO: loaded from: classes.dex */
public final class O_0001 extends RecyclerView.ViewHolder implements View.OnClickListener {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final MarqueeTextView f1098O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final ImageView f1099O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final MarqueeTextView f1100O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final /* synthetic */ O_0003 f1101O_0006;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O_0001(O_0003 o_0003, View view) {
        super(view);
        this.f1101O_0006 = o_0003;
        this.f1098O_0001 = (MarqueeTextView) view.findViewById(R.id.viewColor);
        this.f1100O_0003 = (MarqueeTextView) view.findViewById(R.id.backgroundLayer);
        ImageView imageView = (ImageView) view.findViewById(R.id.badgeContainer);
        this.f1099O_0002 = imageView;
        imageView.setImageResource(R.drawable.shape_subscript_drawable);
        view.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ((com.github.tvbox.osc.ui.dialog.O_0040) this.f1101O_0006.f1103O_0002).f3133O_0001.O_0009(getLayoutPosition(), false);
    }
}
