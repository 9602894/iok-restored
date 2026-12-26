package p_0037;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class O_0083 implements View.OnClickListener {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f1203O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ O_0057 f1204O_0002;

    public O_0083(O_0057 o_0057, int i) {
        this.f1204O_0002 = o_0057;
        this.f1203O_0001 = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        com.github.tvbox.osc.ui.dialog.O_0042 o_0042 = ((com.github.tvbox.osc.ui.dialog.O_0073) this.f1204O_0002.f1208O_0002).f3272O_0001;
        o_0042.getClass();
        com.bumptech.glide.O_0006.O_0002(view);
        o_0042.O_0016(this.f1203O_0001);
        o_0042.O_0022();
    }
}
