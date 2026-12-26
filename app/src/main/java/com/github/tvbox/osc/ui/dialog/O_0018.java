package com.github.tvbox.osc.ui.dialog;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0018 implements p_0044.O_0002, p_0044.O_0009 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f3120O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ O_0021 f3121O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ p_0037.O_0007 f3122O_0003;

    public /* synthetic */ O_0018(O_0021 o_0021, p_0037.O_0007 o_0007, int i) {
        this.f3120O_0001 = i;
        this.f3121O_0002 = o_0021;
        this.f3122O_0003 = o_0007;
    }

    @Override // p_0044.O_0002
    public final void O_0001(int i) {
        switch (this.f3120O_0001) {
            case 0:
                O_0021 o_0021 = this.f3121O_0002;
                p_0037.O_0007 o_0007 = this.f3122O_0003;
                int iO_0001 = o_0007.O_0001();
                if (iO_0001 != -1) {
                    o_0007.notifyItemChanged(iO_0001);
                }
                if (i != -1) {
                    o_0007.notifyItemChanged(i);
                }
                o_0021.dismiss();
                break;
            default:
                O_0021 o00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o1 = this.f3121O_0002;
                o00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o1.f3123O_0001.post(new p_0037.O_0013(this.f3122O_0003, i, 11));
                break;
        }
    }
}
