package com.google.common.util.concurrent;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0020 extends O_0025 {
    private final Callable<Object> callable;
    final /* synthetic */ O_0031 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O_0020(O_0031 o_0031, Callable<Object> callable, Executor executor) {
        super(o_0031, executor);
        this.this$0 = o_0031;
        callable.getClass();
        this.callable = callable;
    }

    @Override // com.google.common.util.concurrent.O_0055
    public Object runInterruptibly() {
        try { return this.callable.call(); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
    }

    @Override // com.google.common.util.concurrent.O_0025
    public void setValue(Object obj) {
        this.this$0.O_0004(obj);
    }

    @Override // com.google.common.util.concurrent.O_0055
    public String toPendingString() {
        return this.callable.toString();
    }
}
