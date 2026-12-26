package com.bumptech.glide.manager;

import android.view.View;
import android.view.ViewTreeObserver;
import com.google.common.util.concurrent.O_0028;

/* JADX INFO: loaded from: classes.dex */
public final class O_0005 implements ViewTreeObserver.OnDrawListener {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ View f2919O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ O_0009 f2920O_0002;

    public O_0005(O_0009 o_0009, View view) {
        this.f2920O_0002 = o_0009;
        this.f2919O_0001 = view;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        p_0032.O_0016.O_0009().post(new O_0028(this, 3, this, false));
    }
}
