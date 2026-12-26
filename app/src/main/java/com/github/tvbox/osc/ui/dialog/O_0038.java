package com.github.tvbox.osc.ui.dialog;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class O_0038 implements View.OnClickListener {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f3155O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ O_0003 f3156O_0002;

    public /* synthetic */ O_0038(O_0003 o_0003, int i) {
        this.f3155O_0001 = i;
        this.f3156O_0002 = o_0003;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f3155O_0001) {
            case 0:
                ((O_0041) this.f3156O_0002).f3158O_0002.setText("{\"url\":\"http://xxx\",\"headers\":{\"User-Agent\":\"Player\"}}");
                break;
            default:
                ((O_0053) this.f3156O_0002).f3181O_0002.setText("{\"url\":\"http://xxx\",\"headers\":{\"User-Agent\":\"Player\"}}");
                break;
        }
    }
}
