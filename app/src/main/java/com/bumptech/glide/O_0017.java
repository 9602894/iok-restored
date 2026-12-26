package com.bumptech.glide;

import com.bumptech.glide.manager.O_0021;

/* JADX INFO: loaded from: classes.dex */
public final class O_0017 implements com.bumptech.glide.manager.O_0002 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final O_0021 f2877O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ O_0022 f2878O_0002;

    public O_0017(O_0022 o_0022, O_0021 o_0021) {
        this.f2878O_0002 = o_0022;
        this.f2877O_0001 = o_0021;
    }

    @Override // com.bumptech.glide.manager.O_0002
    public final void O_0001(boolean z) {
        if (z) {
            synchronized (this.f2878O_0002) {
                this.f2877O_0001.O_0003();
            }
        }
    }
}
