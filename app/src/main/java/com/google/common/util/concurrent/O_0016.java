package com.google.common.util.concurrent;

import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0016 extends p_0069.O_0001 implements O_0032 {

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public static final boolean f3755O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public static final O_0043 f3756O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public static final p_0050.O_0003 f3757O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public static final Object f3758O_0008;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public volatile Object f3759O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public volatile O_0006 f3760O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public volatile O_0015 f3761O_0003;

    static {
        boolean z;
        p_0050.O_0003 o_0008;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        f3755O_0006 = z;
        f3756O_0005 = new O_0043(O_0016.class);
        Throwable th = null;
        try {
            o_0008 = new O_0011();
            e = null;
        } catch (Error | Exception e) {
            e = e;
            try {
                o_0008 = new O_0005(AtomicReferenceFieldUpdater.newUpdater(O_0015.class, Thread.class, "O_0001"), AtomicReferenceFieldUpdater.newUpdater(O_0015.class, O_0015.class, "O_0002"), AtomicReferenceFieldUpdater.newUpdater(O_0016.class, O_0015.class, "O_0003"), AtomicReferenceFieldUpdater.newUpdater(O_0016.class, O_0006.class, "O_0002"), AtomicReferenceFieldUpdater.newUpdater(O_0016.class, Object.class, "O_0001"));
            } catch (Error | Exception e2) {
                th = e2;
                o_0008 = new O_0008();
            }
        }
        f3757O_0009 = o_0008;
        if (th != null) {
            O_0043 o_0043 = f3756O_0005;
            Logger loggerO_0001 = o_0043.O_0001();
            Level level = Level.SEVERE;
            loggerO_0001.log(level, "UnsafeAtomicHelper is broken!", e);
            o_0043.O_0001().log(level, "SafeAtomicHelper is broken!", th);
        }
        f3758O_0008 = new Object();
    }

    public static void O_0005(O_0016 o_0016, boolean z) {
        O_0006 o_0006 = null;
        while (true) {
            o_0016.getClass();
            for (O_0015 o_0015O_0014 = f3757O_0009.O_0014(o_0016); o_0015O_0014 != null; o_0015O_0014 = o_0015O_0014.f3754O_0002) {
                Thread thread = o_0015O_0014.f3753O_0001;
                if (thread != null) {
                    o_0015O_0014.f3753O_0001 = null;
                    LockSupport.unpark(thread);
                }
            }
            if (z) {
                o_0016.O_0012();
                z = false;
            }
            o_0016.O_0003();
            O_0006 o_00062 = o_0006;
            O_0006 o_0006O_0012 = f3757O_0009.O_0012(o_0016);
            O_0006 o_00063 = o_00062;
            while (o_0006O_0012 != null) {
                O_0006 o_00064 = o_0006O_0012.f3738O_0003;
                o_0006O_0012.f3738O_0003 = o_00063;
                o_00063 = o_0006O_0012;
                o_0006O_0012 = o_00064;
            }
            while (o_00063 != null) {
                o_0006 = o_00063.f3738O_0003;
                Runnable runnable = o_00063.f3736O_0001;
                Objects.requireNonNull(runnable);
                if (runnable instanceof O_0009) {
                    O_0009 o_0009 = (O_0009) runnable;
                    o_0016 = o_0009.f3744O_0001;
                    if (o_0016.f3759O_0001 == o_0009) {
                        if (f3757O_0009.O_0003(o_0016, o_0009, O_0010(o_0009.f3745O_0002))) {
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = o_00063.f3737O_0002;
                    Objects.requireNonNull(executor);
                    O_0009(runnable, executor);
                }
                o_00063 = o_0006;
            }
            return;
        }
    }

    public static void O_0009(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            f3756O_0005.O_0001().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    public static Object O_0008(Object obj) throws ExecutionException {
        if (obj instanceof O_0001) {
            RuntimeException runtimeException = ((O_0001) obj).f3732O_0002;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(runtimeException);
            throw cancellationException;
        }
        if (obj instanceof O_0003) {
            throw new ExecutionException(((O_0003) obj).f3734O_0001);
        }
        if (obj == f3758O_0008) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object O_0010(O_0032 o_0032) {
        Throwable thO_0001;
        if (o_0032 instanceof O_0010) {
            Object o_0001 = ((O_0016) o_0032).f3759O_0001;
            if (o_0001 instanceof O_0001) {
                O_0001 o_00012 = (O_0001) o_0001;
                if (o_00012.f3731O_0001) {
                    o_0001 = o_00012.f3732O_0002 != null ? new O_0001(false, o_00012.f3732O_0002) : O_0001.f3730O_0006;
                }
            }
            Objects.requireNonNull(o_0001);
            return o_0001;
        }
        if ((o_0032 instanceof p_0069.O_0001) && (thO_0001 = ((p_0069.O_0001) o_0032).O_0001()) != null) {
            return new O_0003(thO_0001);
        }
        boolean zIsCancelled = o_0032.isCancelled();
        if ((!f3755O_0006) && zIsCancelled) {
            O_0001 o_00013 = O_0001.f3730O_0006;
            Objects.requireNonNull(o_00013);
            return o_00013;
        }
        try {
            Object objO_0007 = O_0007(o_0032);
            if (!zIsCancelled) {
                return objO_0007 == null ? f3758O_0008 : objO_0007;
            }
            return new O_0001(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + o_0032));
        } catch (Error e) {
            e = e;
            return new O_0003(e);
        } catch (CancellationException e2) {
            if (zIsCancelled) {
                return new O_0001(false, e2);
            }
            return new O_0003(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + o_0032, e2));
        } catch (ExecutionException e3) {
            if (!zIsCancelled) {
                return new O_0003(e3.getCause());
            }
            return new O_0001(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + o_0032, e3));
        } catch (Exception e4) {
            e = e4;
            return new O_0003(e);
        }
    }

    public static Object O_0007(O_0032 o_0032) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = o_0032.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    @Override // p_0069.O_0001
    public final Throwable O_0001() {
        if (!(this instanceof O_0010)) {
            return null;
        }
        Object obj = this.f3759O_0001;
        if (obj instanceof O_0003) {
            return ((O_0003) obj).f3734O_0001;
        }
        return null;
    }

    public final void O_0002(StringBuilder sb) {
        try {
            Object objO_0007 = O_0007(this);
            sb.append("SUCCESS, result=[");
            O_0006(objO_0007, sb);
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (ExecutionException e) {
            sb.append("FAILURE, cause=[");
            sb.append(e.getCause());
            sb.append("]");
        } catch (Exception e2) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e2.getClass());
            sb.append(" thrown from get()]");
        }
    }

    public void O_0003() {
    }

    public final void O_0006(Object obj, StringBuilder sb) {
        if (obj == null) {
            sb.append("null");
        } else {
            if (obj == this) {
                sb.append("this future");
                return;
            }
            sb.append(obj.getClass().getName());
            sb.append("@");
            sb.append(Integer.toHexString(System.identityHashCode(obj)));
        }
    }

    public void O_0012() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String O_0014() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    public final void O_0013(O_0015 o_0015) {
        o_0015.f3753O_0001 = null;
        while (true) {
            O_0015 o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01 = this.f3761O_0003;
            if (o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01 == O_0015.f3752O_0003) {
                return;
            }
            O_0015 o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo02 = null;
            while (o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01 != null) {
                O_0015 o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo03 = o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01.f3754O_0002;
                if (o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01.f3753O_0001 != null) {
                    o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo02 = o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01;
                } else if (o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo02 != null) {
                    o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo02.f3754O_0002 = o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo03;
                    if (o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo02.f3753O_0001 == null) {
                    }
                } else if (!f3757O_0009.O_0006(this, o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01, o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo03)) {
                }
                o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01 = o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo03;
            }
            return;
        }
    }

    public boolean O_0004(Object obj) {
        if (obj == null) {
            obj = f3758O_0008;
        }
        if (!f3757O_0009.O_0003(this, null, obj)) {
            return false;
        }
        O_0005(this, false);
        return true;
    }

    public boolean O_0011(Throwable th) {
        th.getClass();
        if (!f3757O_0009.O_0003(this, null, new O_0003(th))) {
            return false;
        }
        O_0005(this, false);
        return true;
    }

    @Override // com.google.common.util.concurrent.O_0032
    public void addListener(Runnable runnable, Executor executor) {
        O_0006 o_0006;
        O_0006 o_00062;
        org.eclipse.jetty.util.O_0007.O_0010(executor, "Executor was null.");
        if (!isDone() && (o_0006 = this.f3760O_0002) != (o_00062 = O_0006.f3735O_0006)) {
            O_0006 o_00063 = new O_0006(runnable, executor);
            do {
                o_00063.f3738O_0003 = o_0006;
                if (f3757O_0009.O_0002(this, o_0006, o_00063)) {
                    return;
                } else {
                    o_0006 = this.f3760O_0002;
                }
            } while (o_0006 != o_00062);
        }
        O_0009(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        O_0001 o_0001;
        Object obj = this.f3759O_0001;
        if (!(obj == null) && !(obj instanceof O_0009)) {
            return false;
        }
        if (f3755O_0006) {
            o_0001 = new O_0001(z, new CancellationException("Future.cancel() was called."));
        } else {
            o_0001 = z ? O_0001.f3729O_0003 : O_0001.f3730O_0006;
            Objects.requireNonNull(o_0001);
        }
        boolean z2 = false;
        O_0016 o_0016 = this;
        while (true) {
            if (f3757O_0009.O_0003(o_0016, obj, o_0001)) {
                O_0005(o_0016, z);
                if (!(obj instanceof O_0009)) {
                    return true;
                }
                O_0032 o_0032 = ((O_0009) obj).f3745O_0002;
                if (!(o_0032 instanceof O_0010)) {
                    o_0032.cancel(z);
                    return true;
                }
                o_0016 = (O_0016) o_0032;
                obj = o_0016.f3759O_0001;
                if (!(obj == null) && !(obj instanceof O_0009)) {
                    return true;
                }
                z2 = true;
            } else {
                obj = o_0016.f3759O_0001;
                if (!(obj instanceof O_0009)) {
                    return z2;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x009c  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b4 A[EDGE_INSN: B:56:0x00b4->B:36:0x007d BREAK  A[LOOP:0: B:21:0x0041->B:86:?]] */
    /* JADX WARN: Code duplicated, block: B:59:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:63:0x0104  */
    /* JADX WARN: Code duplicated, block: B:67:0x010c  */
    /* JADX WARN: Code duplicated, block: B:69:0x0110  */
    /* JADX WARN: Code duplicated, block: B:71:0x0127  */
    /* JADX WARN: Code duplicated, block: B:74:0x0133  */
    /* JADX WARN: Code duplicated, block: B:78:0x0153  */
    /* JADX WARN: Code duplicated, block: B:80:0x015f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x00b4 -> B:36:0x007d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // java.util.concurrent.Future
    public java.lang.Object get(long r20, java.util.concurrent.TimeUnit r22) {
        /*
            Method dump skipped, instruction units count: 369
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.util.concurrent.O_0016.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
    }

    public boolean isCancelled() {
        return this.f3759O_0001 instanceof O_0001;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        Object obj = this.f3759O_0001;
        return (!(obj instanceof O_0009)) & (obj != null);
    }

    public final String toString() {
        String strO_0014;
        StringBuilder sb = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb.append(getClass().getSimpleName());
        } else {
            sb.append(getClass().getName());
        }
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            O_0002(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            Object obj = this.f3759O_0001;
            if (obj instanceof O_0009) {
                sb.append(", setFuture=[");
                O_0032 o_0032 = ((O_0009) obj).f3745O_0002;
                try {
                    if (o_0032 == this) {
                        sb.append("this future");
                    } else {
                        sb.append(o_0032);
                    }
                } catch (Exception e) {
                    e = e;
                    sb.append("Exception thrown from implementation: ");
                    sb.append(e.getClass());
                } catch (StackOverflowError e2) {
                    e = e2;
                    sb.append("Exception thrown from implementation: ");
                    sb.append(e.getClass());
                }
                sb.append("]");
            } else {
                try {
                    strO_0014 = O_0014();
                    if (strO_0014 == null || strO_0014.isEmpty()) {
                        strO_0014 = null;
                    }
                } catch (Exception | StackOverflowError e3) {
                    strO_0014 = "Exception thrown from implementation: " + e3.getClass();
                }
                if (strO_0014 != null) {
                    sb.append(", info=[");
                    sb.append(strO_0014);
                    sb.append("]");
                }
            }
            if (isDone()) {
                sb.delete(length, sb.length());
                O_0002(sb);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public Object get() throws InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f3759O_0001;
            if ((obj2 != null) & (!(obj2 instanceof O_0009))) {
                return O_0008(obj2);
            }
            O_0015 o_0015 = this.f3761O_0003;
            O_0015 o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01 = O_0015.f3752O_0003;
            if (o_0015 != o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01) {
                O_0015 o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo02 = new O_0015();
                do {
                    p_0050.O_0003 o_0003 = f3757O_0009;
                    o_0003.O_0017(o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo02, o_0015);
                    if (o_0003.O_0006(this, o_0015, o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo02)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f3759O_0001;
                            } else {
                                O_0013(o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo02);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof O_0009))));
                        return O_0008(obj);
                    }
                    o_0015 = this.f3761O_0003;
                } while (o_0015 != o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01);
            }
            Object obj3 = this.f3759O_0001;
            Objects.requireNonNull(obj3);
            return O_0008(obj3);
        }
        throw new InterruptedException();
    }
}
