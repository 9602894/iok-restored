package com.google.common.util.concurrent;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0055 extends AtomicReference implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final p_0102.O_0002 f3777O_0001 = new p_0102.O_0002(1);

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final p_0102.O_0002 f3778O_0002 = new p_0102.O_0002(1);

    public final void O_0001(Thread thread) {
        Runnable runnable = (Runnable) get();
        O_0041 o_0041 = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof O_0041;
            p_0102.O_0002 o_0002 = f3778O_0002;
            if (!z2 && runnable != o_0002) {
                break;
            }
            if (z2) {
                o_0041 = (O_0041) runnable;
            }
            i++;
            if (i <= 1000) {
                Thread.yield();
            } else if (runnable == o_0002 || compareAndSet(runnable, o_0002)) {
                z = Thread.interrupted() || z;
                LockSupport.park(o_0041);
            }
            runnable = (Runnable) get();
        }
        if (z) {
            thread.interrupt();
        }
    }

    public abstract void afterRanInterruptiblyFailure(Throwable th);

    public abstract void afterRanInterruptiblySuccess(Object obj);

    public final void interruptTask() {
        p_0102.O_0002 o_0002 = f3778O_0002;
        p_0102.O_0002 o_00022 = f3777O_0001;
        Runnable runnable = (Runnable) get();
        if (runnable instanceof Thread) {
            O_0041 o_0041 = new O_0041(this, null);
            o_0041.setExclusiveOwnerThread(Thread.currentThread());
            if (compareAndSet(runnable, o_0041)) {
                try {
                    ((Thread) runnable).interrupt();
                } finally {
                    if (((Runnable) getAndSet(o_00022)) == o_0002) {
                        LockSupport.unpark((Thread) runnable);
                    }
                }
            }
        }
    }

    public abstract boolean isDone();

    @Override // java.lang.Runnable
    public final void run() {
        Thread threadCurrentThread = Thread.currentThread();
        Object objRunInterruptibly = null;
        if (compareAndSet(null, threadCurrentThread)) {
            boolean zIsDone = isDone();
            p_0102.O_0002 o_0002 = f3777O_0001;
            if (!zIsDone) {
                try {
                    objRunInterruptibly = runInterruptibly();
                } catch (Throwable th) {
                    try {
                        if (th instanceof InterruptedException) {
                            Thread.currentThread().interrupt();
                        }
                        if (!compareAndSet(threadCurrentThread, o_0002)) {
                            O_0001(threadCurrentThread);
                        }
                        if (zIsDone) {
                            return;
                        }
                        afterRanInterruptiblyFailure(th);
                        return;
                    } catch (Throwable th2) {
                        if (!compareAndSet(threadCurrentThread, o_0002)) {
                            O_0001(threadCurrentThread);
                        }
                        if (!zIsDone) {
                            afterRanInterruptiblySuccess(null);
                        }
                        throw th2;
                    }
                }
            }
            if (!compareAndSet(threadCurrentThread, o_0002)) {
                O_0001(threadCurrentThread);
            }
            if (zIsDone) {
                return;
            }
            afterRanInterruptiblySuccess(objRunInterruptibly);
        }
    }

    public abstract Object runInterruptibly();

    public abstract String toPendingString();

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        String str;
        Runnable runnable = (Runnable) get();
        if (runnable == f3777O_0001) {
            str = "running=[DONE]";
        } else if (runnable instanceof O_0041) {
            str = "running=[INTERRUPTED]";
        } else if (runnable instanceof Thread) {
            str = "running=[RUNNING ON " + ((Thread) runnable).getName() + "]";
        } else {
            str = "running=[NOT STARTED YET]";
        }
        StringBuilder sbO_0025 = p_0008.O_0001.O_0025(str, ", ");
        sbO_0025.append(toPendingString());
        return sbO_0025.toString();
    }
}
