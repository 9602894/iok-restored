package com.google.common.util.concurrent;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0057 extends O_0016 implements RunnableFuture, O_0010 {

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public volatile O_0086 f3787O_0010;

    public O_0057(Callable callable) {
        this.f3787O_0010 = new O_0086(this, callable);
    }

    @Override // com.google.common.util.concurrent.O_0016
    public final void O_0003() {
        O_0086 o_0086;
        Object obj = this.f3759O_0001;
        if ((obj instanceof O_0001) && ((O_0001) obj).f3731O_0001 && (o_0086 = this.f3787O_0010) != null) {
            o_0086.interruptTask();
        }
        this.f3787O_0010 = null;
    }

    @Override // com.google.common.util.concurrent.O_0016
    public final String O_0014() {
        O_0086 o_0086 = this.f3787O_0010;
        if (o_0086 == null) {
            return super.O_0014();
        }
        return "task=[" + o_0086 + "]";
    }

    @Override // com.google.common.util.concurrent.O_0016, java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f3759O_0001 instanceof O_0001;
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        O_0086 o_0086 = this.f3787O_0010;
        if (o_0086 != null) {
            o_0086.run();
        }
        this.f3787O_0010 = null;
    }
}
