package com.google.common.util.concurrent;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0025 extends O_0055 {
    private final Executor listenerExecutor;
    final /* synthetic */ O_0031 this$0;

    public O_0025(O_0031 o_0031, Executor executor) {
        this.this$0 = o_0031;
        executor.getClass();
        this.listenerExecutor = executor;
    }

    @Override // com.google.common.util.concurrent.O_0055
    public final void afterRanInterruptiblyFailure(Throwable th) {
        O_0031 o_0031 = this.this$0;
        o_0031.f3770O_0004 = null;
        if (th instanceof ExecutionException) {
            o_0031.O_0011(((ExecutionException) th).getCause());
        } else if (th instanceof CancellationException) {
            o_0031.cancel(false);
        } else {
            o_0031.O_0011(th);
        }
    }

    @Override // com.google.common.util.concurrent.O_0055
    public final void afterRanInterruptiblySuccess(Object obj) {
        this.this$0.f3770O_0004 = null;
        setValue(obj);
    }

    public final void execute() {
        try {
            this.listenerExecutor.execute(this);
        } catch (RejectedExecutionException e) {
            this.this$0.O_0011(e);
        }
    }

    @Override // com.google.common.util.concurrent.O_0055
    public final boolean isDone() {
        return this.this$0.isDone();
    }

    public abstract void setValue(Object obj);
}
