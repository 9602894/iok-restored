package com.google.common.util.concurrent;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0030 implements O_0032 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final O_0030 f3775O_0001 = new O_0030();

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final O_0043 f3776O_0002 = new O_0043(O_0030.class);

    @Override // com.google.common.util.concurrent.O_0032
    public final void addListener(Runnable runnable, Executor executor) {
        org.eclipse.jetty.util.O_0007.O_0010(executor, "Executor was null.");
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            f3776O_0002.O_0001().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return null;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return true;
    }

    public final String toString() {
        return p_0008.O_0001.O_0015(new StringBuilder(), super.toString(), "[status=SUCCESS, result=[null]]");
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        return null;
    }
}
