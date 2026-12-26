package p_0037;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.player.ku9pz.R;

/* JADX INFO: loaded from: classes.dex */
public final class O_0015 extends RecyclerView.ViewHolder implements View.OnClickListener {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final TextView f1129O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ O_0017 f1130O_0002;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O_0015(O_0017 o_0017, View view) {
        super(view);
        this.f1130O_0002 = o_0017;
        this.f1129O_0001 = (TextView) view.findViewById(R.id.tvChannelGroupName);
        view.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int layoutPosition = getLayoutPosition();
        O_0016 o_0016 = this.f1130O_0002.f1132O_0001;
        if (o_0016 != null) {
            com.github.tvbox.osc.ui.dialog.O_0015 o_0015 = (com.github.tvbox.osc.ui.dialog.O_0015) ((p_0080.O_0010) o_0016).f2103O_0002;
            com.github.tvbox.osc.ui.dialog.O_0015.O_0002(o_0015, layoutPosition);
            O_0017 o_0017 = o_0015.O_0029;
            o_0017.getClass();
            int i = com.github.tvbox.osc.ui.dialog.O_0015.f3056O_0037;
            com.github.tvbox.osc.ui.dialog.O_0015.f3056O_0037 = layoutPosition;
            if (i != -1) {
                o_0017.notifyItemChanged(i, 0);
            }
            int i2 = com.github.tvbox.osc.ui.dialog.O_0015.f3056O_0037;
            if (i2 != -1) {
                o_0017.notifyItemChanged(i2, 0);
            }
            o_0015.O_0008();
        }
    }
}
