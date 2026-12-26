package com.google.common.util.concurrent;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0083 extends O_0053 implements ScheduledExecutorService {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final ScheduledExecutorService f3786O_0002;

    public O_0083(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.f3786O_0002 = scheduledExecutorService;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        O_0057 o_0057 = new O_0057(callable);
        return new O_0050(o_0057, this.f3786O_0002.schedule(o_0057, j, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        O_0061 o_0061 = new O_0061(runnable);
        return new O_0050(o_0061, this.f3786O_0002.scheduleAtFixedRate(o_0061, j, j2, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        O_0061 o_0061 = new O_0061(runnable);
        return new O_0050(o_0061, this.f3786O_0002.scheduleWithFixedDelay(o_0061, j, j2, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        O_0057 o_0057 = new O_0057(Executors.callable(runnable, null));
        return new O_0050(o_0057, this.f3786O_0002.schedule(o_0057, j, timeUnit));
    }
}
