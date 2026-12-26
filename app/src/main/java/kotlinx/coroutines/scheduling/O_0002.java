package kotlinx.coroutines.scheduling;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0002 extends Thread {

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f4163O_0010 = AtomicIntegerFieldUpdater.newUpdater(O_0002.class, "workerCtl");

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final O_0015 f4164O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public O_0003 f4165O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public long f4166O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public long f4167O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public int f4168O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public boolean f4169O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public final /* synthetic */ O_0006 f4170O_0008;
    private volatile int indexInArray;
    private volatile Object nextParkedWorker;
    volatile /* synthetic */ int workerCtl;

    public O_0002(O_0006 o_0006, int i) {
        this.f4170O_0008 = o_0006;
        setDaemon(true);
        this.f4164O_0001 = new O_0015();
        this.f4165O_0002 = O_0003.DORMANT;
        this.workerCtl = 0;
        this.nextParkedWorker = O_0006.f4175O_0012;
        this.f4168O_0005 = p_0110.O_0009.Default.nextInt();
        O_0009(i);
    }

    public final O_0012 O_0001(boolean z) {
        O_0012 o_0012O_0005;
        O_0012 o_0012O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1;
        long j;
        O_0012 o_0012O_0003;
        if (this.f4165O_0002 != O_0003.CPU_ACQUIRED) {
            O_0006 o_0006 = this.f4170O_0008;
            do {
                j = o_0006.controlState;
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    if (z) {
                        O_0015 o_0015 = this.f4164O_0001;
                        o_0015.getClass();
                        o_0012O_0003 = (O_0012) O_0015.f4199O_0002.getAndSet(o_0015, null);
                        if (o_0012O_0003 == null) {
                            o_0012O_0003 = o_0015.O_0003();
                        }
                        if (o_0012O_0003 == null) {
                            o_0012O_0003 = (O_0012) this.f4170O_0008.f4180O_0005.O_0006();
                        }
                    } else {
                        o_0012O_0003 = (O_0012) this.f4170O_0008.f4180O_0005.O_0006();
                    }
                    return o_0012O_0003 == null ? O_0007(true) : o_0012O_0003;
                }
            } while (!O_0006.f4173O_0010.compareAndSet(o_0006, j, j - 4398046511104L));
            this.f4165O_0002 = O_0003.CPU_ACQUIRED;
        }
        if (z) {
            boolean z2 = O_0006(this.f4170O_0008.f4176O_0001 * 2) == 0;
            if (z2 && (o_0012O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = O_0005()) != null) {
                return o_0012O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1;
            }
            O_0015 o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01 = this.f4164O_0001;
            o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01.getClass();
            O_0012 o_0012 = (O_0012) O_0015.f4199O_0002.getAndSet(o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01, null);
            O_0012 o_0012O_00032 = o_0012 == null ? o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01.O_0003() : o_0012;
            if (o_0012O_00032 != null) {
                return o_0012O_00032;
            }
            if (!z2 && (o_0012O_0005 = O_0005()) != null) {
                return o_0012O_0005;
            }
        } else {
            O_0012 o_0012O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo2 = O_0005();
            if (o_0012O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo2 != null) {
                return o_0012O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo2;
            }
        }
        return O_0007(false);
    }

    public final int O_0002() {
        return this.indexInArray;
    }

    public final Object O_0003() {
        return this.nextParkedWorker;
    }

    public final int O_0006(int i) {
        int i2 = this.f4168O_0005;
        int i3 = i2 ^ (i2 << 13);
        int i4 = i3 ^ (i3 >> 17);
        int i5 = i4 ^ (i4 << 5);
        this.f4168O_0005 = i5;
        int i6 = i - 1;
        return (i6 & i) == 0 ? i5 & i6 : (i5 & Integer.MAX_VALUE) % i;
    }

    public final O_0012 O_0005() {
        int iO_0006 = O_0006(2);
        O_0006 o_0006 = this.f4170O_0008;
        if (iO_0006 == 0) {
            O_0012 o_0012 = (O_0012) o_0006.f4179O_0006.O_0006();
            return o_0012 != null ? o_0012 : (O_0012) o_0006.f4180O_0005.O_0006();
        }
        O_0012 o_00122 = (O_0012) o_0006.f4180O_0005.O_0006();
        return o_00122 != null ? o_00122 : (O_0012) o_0006.f4179O_0006.O_0006();
    }

    public final void O_0009(int i) {
        StringBuilder sb = new StringBuilder("DefaultDispatcher-worker-");
        this.f4170O_0008.getClass();
        sb.append(i == 0 ? "TERMINATED" : String.valueOf(i));
        setName(sb.toString());
        this.indexInArray = i;
    }

    public final void O_0008(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final boolean O_0010(O_0003 o_0003) {
        O_0003 o_00032 = this.f4165O_0002;
        boolean z = o_00032 == O_0003.CPU_ACQUIRED;
        if (z) {
            O_0006.f4173O_0010.addAndGet(this.f4170O_0008, 4398046511104L);
        }
        if (o_00032 != o_0003) {
            this.f4165O_0002 = o_0003;
        }
        return z;
    }

    public final O_0012 O_0007(boolean z) {
        long jO_0005;
        int i = (int) (this.f4170O_0008.controlState & 2097151);
        if (i < 2) {
            return null;
        }
        int iO_0006 = O_0006(i);
        O_0006 o_0006 = this.f4170O_0008;
        long jMin = Long.MAX_VALUE;
        for (int i2 = 0; i2 < i; i2++) {
            iO_0006++;
            if (iO_0006 > i) {
                iO_0006 = 1;
            }
            O_0002 o_0002 = (O_0002) o_0006.f4181O_0009.O_0002(iO_0006);
            if (o_0002 != null && o_0002 != this) {
                if (z) {
                    jO_0005 = this.f4164O_0001.O_0006(o_0002.f4164O_0001);
                } else {
                    O_0015 o_0015 = this.f4164O_0001;
                    O_0015 o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01 = o_0002.f4164O_0001;
                    o_0015.getClass();
                    O_0012 o_0012O_0003 = o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01.O_0003();
                    if (o_0012O_0003 != null) {
                        O_0012 o_0012 = (O_0012) O_0015.f4199O_0002.getAndSet(o_0015, o_0012O_0003);
                        if (o_0012 != null) {
                            o_0015.O_0001(o_0012);
                        }
                        jO_0005 = -1;
                    } else {
                        jO_0005 = o_0015.O_0005(o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01, false);
                    }
                }
                if (jO_0005 == -1) {
                    O_0015 o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo02 = this.f4164O_0001;
                    o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo02.getClass();
                    O_0012 o_00122 = (O_0012) O_0015.f4199O_0002.getAndSet(o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo02, null);
                    return o_00122 == null ? o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo02.O_0003() : o_00122;
                }
                if (jO_0005 > 0) {
                    jMin = Math.min(jMin, jO_0005);
                }
            }
        }
        if (jMin == Long.MAX_VALUE) {
            jMin = 0;
        }
        this.f4167O_0006 = jMin;
        return null;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        loop0: while (true) {
            boolean z = false;
            while (true) {
                if (!this.f4170O_0008.isTerminated()) {
                    O_0003 o_0003 = this.f4165O_0002;
                    O_0003 o_00032 = O_0003.TERMINATED;
                    if (o_0003 == o_00032) {
                        break loop0;
                    }
                    O_0012 o_0012O_0001 = O_0001(this.f4169O_0009);
                    if (o_0012O_0001 != null) {
                        this.f4167O_0006 = 0L;
                        int i = o_0012O_0001.f4188O_0002.f4189O_0001;
                        this.f4166O_0003 = 0L;
                        if (this.f4165O_0002 == O_0003.PARKING) {
                            this.f4165O_0002 = O_0003.BLOCKING;
                        }
                        O_0006 o_0006 = this.f4170O_0008;
                        if (i != 0 && O_0010(O_0003.BLOCKING) && !o_0006.O_0008() && !o_0006.O_0009(o_0006.controlState)) {
                            o_0006.O_0008();
                        }
                        o_0006.getClass();
                        try {
                            o_0012O_0001.run();
                        } catch (Throwable th) {
                            Thread threadCurrentThread = Thread.currentThread();
                            threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
                        }
                        if (i != 0) {
                            O_0006.f4173O_0010.addAndGet(o_0006, -2097152L);
                            if (this.f4165O_0002 == o_00032) {
                                break;
                            }
                            this.f4165O_0002 = O_0003.DORMANT;
                            break;
                        }
                        break;
                    }
                    this.f4169O_0009 = false;
                    if (this.f4167O_0006 != 0) {
                        if (z) {
                            O_0010(O_0003.PARKING);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.f4167O_0006);
                            this.f4167O_0006 = 0L;
                            break;
                        }
                        z = true;
                    } else if (this.nextParkedWorker != O_0006.f4175O_0012) {
                        this.workerCtl = -1;
                        while (this.nextParkedWorker != O_0006.f4175O_0012 && this.workerCtl == -1 && !this.f4170O_0008.isTerminated()) {
                            O_0003 o_00033 = this.f4165O_0002;
                            O_0003 o_00034 = O_0003.TERMINATED;
                            if (o_00033 == o_00034) {
                                break;
                            }
                            O_0010(O_0003.PARKING);
                            Thread.interrupted();
                            if (this.f4166O_0003 == 0) {
                                this.f4166O_0003 = System.nanoTime() + this.f4170O_0008.f4178O_0003;
                            }
                            LockSupport.parkNanos(this.f4170O_0008.f4178O_0003);
                            if (System.nanoTime() - this.f4166O_0003 >= 0) {
                                this.f4166O_0003 = 0L;
                                O_0006 o_00062 = this.f4170O_0008;
                                synchronized (o_00062.f4181O_0009) {
                                    try {
                                        if (!o_00062.isTerminated()) {
                                            if (((int) (o_00062.controlState & 2097151)) > o_00062.f4176O_0001) {
                                                if (f4163O_0010.compareAndSet(this, -1, 1)) {
                                                    int i2 = this.indexInArray;
                                                    O_0009(0);
                                                    o_00062.O_0005(this, i2, 0);
                                                    int andDecrement = (int) (O_0006.f4173O_0010.getAndDecrement(o_00062) & 2097151);
                                                    if (andDecrement != i2) {
                                                        Object objO_0002 = o_00062.f4181O_0009.O_0002(andDecrement);
                                                        kotlin.jvm.internal.O_0007.O_0002(objO_0002);
                                                        O_0002 o_0002 = (O_0002) objO_0002;
                                                        o_00062.f4181O_0009.O_0003(i2, o_0002);
                                                        o_0002.O_0009(i2);
                                                        o_00062.O_0005(o_0002, andDecrement, i2);
                                                    }
                                                    o_00062.f4181O_0009.O_0003(andDecrement, null);
                                                    this.f4165O_0002 = o_00034;
                                                }
                                            }
                                        }
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                            }
                        }
                    } else {
                        this.f4170O_0008.O_0006(this);
                    }
                } else {
                    break loop0;
                }
            }
        }
        O_0010(O_0003.TERMINATED);
    }
}
