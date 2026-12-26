package com.google.common.util.concurrent;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0009 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final O_0045 f3744O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final O_0032 f3745O_0002;

    public O_0009(O_0045 o_0045, O_0032 o_0032) {
        this.f3744O_0001 = o_0045;
        this.f3745O_0002 = o_0032;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f3744O_0001.f3759O_0001 != this) {
            return;
        }
        if (O_0016.f3757O_0009.O_0003(this.f3744O_0001, this, O_0016.O_0010(this.f3745O_0002))) {
            O_0016.O_0005(this.f3744O_0001, false);
        }
    }
}
