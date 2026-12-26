package p_0037;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.player.ku9pz.R;

/* JADX INFO: loaded from: classes.dex */
public final class O_0022 extends RecyclerView.ViewHolder implements View.OnClickListener {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final TextView f1133O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ O_0021 f1134O_0002;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O_0022(O_0021 o_0021, View view) {
        super(view);
        this.f1134O_0002 = o_0021;
        this.f1133O_0001 = (TextView) view.findViewById(R.id.tvChannelGroupName);
        view.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int layoutPosition = getLayoutPosition();
        O_0018 o_0018 = this.f1134O_0002.f1136O_0002;
        if (o_0018 != null) {
            int i = com.github.tvbox.osc.ui.dialog.O_0015.f3056O_0037;
            com.github.tvbox.osc.ui.dialog.O_0015 o_0015 = (com.github.tvbox.osc.ui.dialog.O_0015) ((p_0050.O_0001) o_0018).f841O_0002;
            o_0015.O_0017(i, layoutPosition);
            O_0021 o_0021 = o_0015.f3093O_0030;
            o_0021.getClass();
            int i2 = com.github.tvbox.osc.ui.dialog.O_0015.f3057O_0044;
            com.github.tvbox.osc.ui.dialog.O_0015.f3057O_0044 = layoutPosition;
            if (i2 != -1) {
                o_0021.notifyItemChanged(i2, 0);
            }
            int i3 = com.github.tvbox.osc.ui.dialog.O_0015.f3057O_0044;
            if (i3 != -1) {
                o_0021.notifyItemChanged(i3, 0);
            }
            o_0015.O_0008();
        }
    }
}
