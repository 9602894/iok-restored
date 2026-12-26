package p_0037;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.player.ku9pz.R;

/* JADX INFO: loaded from: classes.dex */
public final class O_0031 extends RecyclerView.ViewHolder implements View.OnClickListener, View.OnLongClickListener {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final TextView f1149O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final TextView f1150O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final TextView f1151O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final /* synthetic */ O_0026 f1152O_0006;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O_0031(O_0026 o_0026, View view) {
        super(view);
        this.f1152O_0006 = o_0026;
        this.f1149O_0001 = (TextView) view.findViewById(R.id.tv_epg_name);
        this.f1150O_0002 = (TextView) view.findViewById(R.id.tv_epg_time);
        this.f1151O_0003 = (TextView) view.findViewById(R.id.shiyi);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = p_0023.O_0022.f1437O_0006;
        view.setLayoutParams(layoutParams);
        view.setOnClickListener(this);
        view.setOnLongClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ((com.github.tvbox.osc.ui.dialog.O_0008) this.f1152O_0006.f1154O_0001).f3039O_0001.O_0009(com.github.tvbox.osc.ui.dialog.O_0015.f3059O_0056, getLayoutPosition(), com.github.tvbox.osc.ui.dialog.O_0015.f3056O_0037, com.github.tvbox.osc.ui.dialog.O_0015.f3057O_0044, com.github.tvbox.osc.ui.dialog.O_0015.f3058O_0023);
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        int layoutPosition = getLayoutPosition();
        O_0040 o_0040 = this.f1152O_0006.f1154O_0001;
        if (o_0040 == null) {
            return true;
        }
        com.github.tvbox.osc.ui.dialog.O_0015 o_0015 = ((com.github.tvbox.osc.ui.dialog.O_0008) o_0040).f3039O_0001;
        o_0015.O_0018(layoutPosition);
        o_0015.O_0008();
        return true;
    }
}
