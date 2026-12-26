package com.google.common.util.concurrent;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0061 extends O_0007 implements Runnable {

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public final Runnable f3785O_0010;

    public O_0061(Runnable runnable) {
        runnable.getClass();
        this.f3785O_0010 = runnable;
    }

    @Override // com.google.common.util.concurrent.O_0016
    public final String O_0014() {
        return "task=[" + this.f3785O_0010 + "]";
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f3785O_0010.run();
        } catch (Throwable th) {
            O_0011(th);
            throw th;
        }
    }
}
