package com.google.common.util.concurrent;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0086 extends O_0055 {
    private final Callable<Object> callable;
    final /* synthetic */ O_0057 this$0;

    public O_0086(O_0057 o_0057, Callable<Object> callable) {
        this.this$0 = o_0057;
        callable.getClass();
        this.callable = callable;
    }

    @Override // com.google.common.util.concurrent.O_0055
    public void afterRanInterruptiblyFailure(Throwable th) {
        this.this$0.O_0011(th);
    }

    @Override // com.google.common.util.concurrent.O_0055
    public void afterRanInterruptiblySuccess(Object obj) {
        this.this$0.O_0004(obj);
    }

    @Override // com.google.common.util.concurrent.O_0055
    public final boolean isDone() {
        return this.this$0.isDone();
    }

    @Override // com.google.common.util.concurrent.O_0055
    public Object runInterruptibly() {
        try { return this.callable.call(); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
    }

    @Override // com.google.common.util.concurrent.O_0055
    public String toPendingString() {
        return this.callable.toString();
    }
}
