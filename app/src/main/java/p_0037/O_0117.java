package p_0037;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.player.ku9pz.R;

/* JADX INFO: loaded from: classes.dex */
public final class O_0117 extends RecyclerView.ViewHolder implements View.OnClickListener {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final ImageView f1288O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ O_0113 f1289O_0002;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O_0117(O_0113 o_0113, View view) {
        super(view);
        this.f1289O_0002 = o_0113;
        this.f1288O_0001 = (ImageView) view.findViewById(R.id.menuIcon);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = p_0023.O_0022.f1437O_0006;
        view.setLayoutParams(layoutParams);
        view.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ((com.github.tvbox.osc.ui.dialog.O_0005) this.f1289O_0002.f1291O_0001).f3037O_0001.O_0019(getLayoutPosition());
    }
}
