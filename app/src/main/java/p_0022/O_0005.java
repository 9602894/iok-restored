package p_0022;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class O_0005 implements ExecutorService {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final long f472O_0002 = TimeUnit.SECONDS.toMillis(10);

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public static volatile int f473O_0003;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final ThreadPoolExecutor f474O_0001;

    public O_0005(ThreadPoolExecutor threadPoolExecutor) {
        this.f474O_0001 = threadPoolExecutor;
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean awaitTermination(long j, TimeUnit timeUnit) {
        try { return this.f474O_0001.awaitTermination(j, timeUnit); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f474O_0001.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public final List invokeAll(Collection collection) {
        try { return this.f474O_0001.invokeAll(collection); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
    }

    @Override // java.util.concurrent.ExecutorService
    public final Object invokeAny(Collection collection) {
        try { return this.f474O_0001.invokeAny(collection); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isShutdown() {
        return this.f474O_0001.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isTerminated() {
        return this.f474O_0001.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public final void shutdown() {
        this.f474O_0001.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public final List shutdownNow() {
        return this.f474O_0001.shutdownNow();
    }

    @Override // java.util.concurrent.ExecutorService
    public final Future submit(Runnable runnable) {
        return this.f474O_0001.submit(runnable);
    }

    public final String toString() {
        return this.f474O_0001.toString();
    }

    @Override // java.util.concurrent.ExecutorService
    public final List invokeAll(Collection collection, long j, TimeUnit timeUnit) {
        try { return this.f474O_0001.invokeAll(collection, j, timeUnit); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
    }

    @Override // java.util.concurrent.ExecutorService
    public final Object invokeAny(Collection collection, long j, TimeUnit timeUnit) {
        try { return this.f474O_0001.invokeAny(collection, j, timeUnit); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
    }

    @Override // java.util.concurrent.ExecutorService
    public final Future submit(Runnable runnable, Object obj) {
        return this.f474O_0001.submit(runnable, obj);
    }

    @Override // java.util.concurrent.ExecutorService
    public final Future submit(Callable callable) {
        return this.f474O_0001.submit(callable);
    }
}
