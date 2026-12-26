package com.bumptech.glide.manager;

import androidx.lifecycle.Lifecycle;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class O_0012 implements O_0007 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ Lifecycle f2923O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ p_0007.O_0009 f2924O_0002;

    public O_0012(p_0007.O_0009 o_0009, Lifecycle lifecycle) {
        this.f2924O_0002 = o_0009;
        this.f2923O_0001 = lifecycle;
    }

    @Override // com.bumptech.glide.manager.O_0007
    public final void onDestroy() {
        ((HashMap) this.f2924O_0002.f82O_0002).remove(this.f2923O_0001);
    }

    @Override // com.bumptech.glide.manager.O_0007
    public final void onStart() {
    }

    @Override // com.bumptech.glide.manager.O_0007
    public final void onStop() {
    }
}
