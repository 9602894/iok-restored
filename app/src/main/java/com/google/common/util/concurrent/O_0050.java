package com.google.common.util.concurrent;

import com.google.common.collect.O_0160;
import java.util.concurrent.Delayed;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0050 extends O_0160 implements ScheduledFuture, O_0032, Future {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final O_0016 f3783O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final ScheduledFuture f3784O_0002;

    public O_0050(O_0016 o_0016, ScheduledFuture scheduledFuture) {
        this.f3783O_0001 = o_0016;
        this.f3784O_0002 = scheduledFuture;
    }

    public final boolean O_0001(boolean z) {
        return this.f3783O_0001.cancel(z);
    }

    @Override // com.google.common.util.concurrent.O_0032
    public final void addListener(Runnable runnable, Executor executor) {
        this.f3783O_0001.addListener(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        boolean zO_0001 = O_0001(z);
        if (zO_0001) {
            this.f3784O_0002.cancel(z);
        }
        return zO_0001;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return compareTo((Delayed) obj);
    }

    public final int compareTo(Delayed delayed) {
        return this.f3784O_0002.compareTo(delayed);
    }

    @Override // com.google.common.collect.O_0160
    public final Object delegate() {
        return this.f3783O_0001;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        try { return this.f3783O_0001.get(); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.f3784O_0002.getDelay(timeUnit);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f3783O_0001.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f3783O_0001.isDone();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.f3783O_0001.get(j, timeUnit);
    }
}
