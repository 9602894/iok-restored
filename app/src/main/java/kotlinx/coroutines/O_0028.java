package kotlinx.coroutines;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0028 extends O_0050 implements Runnable {

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public static final O_0028 f4091O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public static final long f4092O_0009;
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    static {
        Long l;
        O_0028 o_0028 = new O_0028();
        f4091O_0005 = o_0028;
        o_0028.O_0006(false);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l = 1000L;
        }
        f4092O_0009 = timeUnit.toNanos(l.longValue());
    }

    @Override // kotlinx.coroutines.O_0061
    public final Thread O_0003() {
        Thread thread = _thread;
        if (thread == null) {
            synchronized (this) {
                thread = _thread;
                if (thread == null) {
                    thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                    _thread = thread;
                    thread.setDaemon(true);
                    thread.start();
                }
            }
        }
        return thread;
    }

    @Override // kotlinx.coroutines.O_0050
    public final void O_0009(Runnable runnable) {
        if (debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.O_0009(runnable);
    }

    public final synchronized void O_0014() {
        int i = debugStatus;
        if (i == 2 || i == 3) {
            debugStatus = 3;
            O_0012();
            notifyAll();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        O_0094.f4122O_0001.set(this);
        try {
            synchronized (this) {
                int i = debugStatus;
                if (i == 2 || i == 3) {
                    _thread = null;
                    O_0014();
                    if (O_0010()) {
                        return;
                    }
                    O_0003();
                    return;
                }
                debugStatus = 1;
                notifyAll();
                long j = Long.MAX_VALUE;
                while (true) {
                    Thread.interrupted();
                    long jO_0007 = O_0007();
                    if (jO_0007 == Long.MAX_VALUE) {
                        long jNanoTime = System.nanoTime();
                        if (j == Long.MAX_VALUE) {
                            j = f4092O_0009 + jNanoTime;
                        }
                        long j2 = j - jNanoTime;
                        if (j2 <= 0) {
                            _thread = null;
                            O_0014();
                            if (O_0010()) {
                                return;
                            }
                            O_0003();
                            return;
                        }
                        if (jO_0007 > j2) {
                            jO_0007 = j2;
                        }
                    } else {
                        j = Long.MAX_VALUE;
                    }
                    if (jO_0007 > 0) {
                        int i2 = debugStatus;
                        if (i2 == 2 || i2 == 3) {
                            _thread = null;
                            O_0014();
                            if (O_0010()) {
                                return;
                            }
                            O_0003();
                            return;
                        }
                        LockSupport.parkNanos(this, jO_0007);
                    }
                }
            }
        } catch (Throwable th) {
            _thread = null;
            O_0014();
            if (!O_0010()) {
                O_0003();
            }
            throw th;
        }
    }

    @Override // kotlinx.coroutines.O_0050, kotlinx.coroutines.O_0061
    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }
}
