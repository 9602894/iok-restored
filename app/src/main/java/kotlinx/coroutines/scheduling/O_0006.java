package kotlinx.coroutines.scheduling;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.media3.exoplayer.Renderer;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlinx.coroutines.O_0026;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0006 implements Executor, Closeable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final int f4176O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final int f4177O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final long f4178O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final O_0008 f4179O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final O_0008 f4180O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final kotlinx.coroutines.internal.O_0004 f4181O_0009;
    private volatile /* synthetic */ int _isTerminated;
    volatile /* synthetic */ long controlState;
    private volatile /* synthetic */ long parkedWorkersStack;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public static final p_0008.O_0002 f4175O_0012 = new p_0008.O_0002("NOT_IN_STACK", 1);

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f4172O_0008 = AtomicLongFieldUpdater.newUpdater(O_0006.class, "parkedWorkersStack");

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f4173O_0010 = AtomicLongFieldUpdater.newUpdater(O_0006.class, "controlState");

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f4174O_0007 = AtomicIntegerFieldUpdater.newUpdater(O_0006.class, "_isTerminated");

    public O_0006(int i, int i2, long j) {
        this.f4176O_0001 = i;
        this.f4177O_0002 = i2;
        this.f4178O_0003 = j;
        if (i < 1) {
            throw new IllegalArgumentException(p_0008.O_0001.O_0009(i, "Core pool size ", " should be at least 1").toString());
        }
        if (i2 < i) {
            throw new IllegalArgumentException(("Max pool size " + i2 + " should be greater than or equals to core pool size " + i).toString());
        }
        if (i2 > 2097150) {
            throw new IllegalArgumentException(p_0008.O_0001.O_0009(i2, "Max pool size ", " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j <= 0) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j + " must be positive").toString());
        }
        this.f4179O_0006 = new O_0008();
        this.f4180O_0005 = new O_0008();
        this.parkedWorkersStack = 0L;
        this.f4181O_0009 = new kotlinx.coroutines.internal.O_0004(i + 1);
        this.controlState = ((long) i) << 42;
        this._isTerminated = 0;
    }

    public static /* synthetic */ void O_0003(O_0006 o_0006, Runnable runnable, boolean z, int i) {
        O_0014 o_0014 = O_0004.f4196O_0009;
        if ((i & 4) != 0) {
            z = false;
        }
        o_0006.O_0002(runnable, o_0014, z);
    }

    public final int O_0001() {
        synchronized (this.f4181O_0009) {
            if (this._isTerminated != 0) {
                return -1;
            }
            long j = this.controlState;
            int i = (int) (j & 2097151);
            int i2 = i - ((int) ((j & 4398044413952L) >> 21));
            if (i2 < 0) {
                i2 = 0;
            }
            if (i2 >= this.f4176O_0001) {
                return 0;
            }
            if (i >= this.f4177O_0002) {
                return 0;
            }
            int i3 = ((int) (this.controlState & 2097151)) + 1;
            if (i3 <= 0 || this.f4181O_0009.O_0002(i3) != null) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            O_0002 o_0002 = new O_0002(this, i3);
            this.f4181O_0009.O_0003(i3, o_0002);
            if (i3 != ((int) (2097151 & f4173O_0010.incrementAndGet(this)))) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            o_0002.start();
            return i2 + 1;
        }
    }

    public final void O_0002(Runnable runnable, O_0014 o_0014, boolean z) {
        O_0012 o_0013;
        O_0003 o_0003;
        O_0004.f4195O_0005.getClass();
        long jNanoTime = System.nanoTime();
        if (runnable instanceof O_0012) {
            o_0013 = (O_0012) runnable;
            o_0013.f4187O_0001 = jNanoTime;
            o_0013.f4188O_0002 = o_0014;
        } else {
            o_0013 = new O_0013(runnable, jNanoTime, o_0014);
        }
        Thread threadCurrentThread = Thread.currentThread();
        O_0012 o_0012O_0001 = null;
        O_0002 o_0002 = threadCurrentThread instanceof O_0002 ? (O_0002) threadCurrentThread : null;
        if (o_0002 == null || !kotlin.jvm.internal.O_0007.O_0001(o_0002.f4170O_0008, this)) {
            o_0002 = null;
        }
        if (o_0002 == null || (o_0003 = o_0002.f4165O_0002) == O_0003.TERMINATED || (o_0013.f4188O_0002.f4189O_0001 == 0 && o_0003 == O_0003.BLOCKING)) {
            o_0012O_0001 = o_0013;
        } else {
            o_0002.f4169O_0009 = true;
            O_0015 o_0015 = o_0002.f4164O_0001;
            if (z) {
                o_0012O_0001 = o_0015.O_0001(o_0013);
            } else {
                o_0015.getClass();
                O_0012 o_0012 = (O_0012) O_0015.f4199O_0002.getAndSet(o_0015, o_0013);
                if (o_0012 != null) {
                    o_0012O_0001 = o_0015.O_0001(o_0012);
                }
            }
        }
        if (o_0012O_0001 != null) {
            if (!(o_0012O_0001.f4188O_0002.f4189O_0001 == 1 ? this.f4180O_0005.O_0001(o_0012O_0001) : this.f4179O_0006.O_0001(o_0012O_0001))) {
                throw new RejectedExecutionException("DefaultDispatcher was terminated");
            }
        }
        boolean z2 = z && o_0002 != null;
        if (o_0013.f4188O_0002.f4189O_0001 == 0) {
            if (z2 || O_0008() || O_0009(this.controlState)) {
                return;
            }
            O_0008();
            return;
        }
        long jAddAndGet = f4173O_0010.addAndGet(this, PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE);
        if (z2 || O_0008() || O_0009(jAddAndGet)) {
            return;
        }
        O_0008();
    }

    public final void O_0006(O_0002 o_0002) {
        long j;
        long j2;
        int iO_0002;
        if (o_0002.O_0003() != f4175O_0012) {
            return;
        }
        do {
            j = this.parkedWorkersStack;
            j2 = (PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE + j) & (-2097152);
            iO_0002 = o_0002.O_0002();
            o_0002.O_0008(this.f4181O_0009.O_0002((int) (2097151 & j)));
        } while (!f4172O_0008.compareAndSet(this, j, j2 | ((long) iO_0002)));
    }

    public final void O_0005(O_0002 o_0002, int i, int i2) {
        while (true) {
            long j = this.parkedWorkersStack;
            int iO_0002 = (int) (2097151 & j);
            long j2 = (PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE + j) & (-2097152);
            if (iO_0002 == i) {
                if (i2 == 0) {
                    Object objO_0003 = o_0002.O_0003();
                    while (true) {
                        if (objO_0003 == f4175O_0012) {
                            iO_0002 = -1;
                            break;
                        }
                        if (objO_0003 == null) {
                            iO_0002 = 0;
                            break;
                        }
                        O_0002 o_00022 = (O_0002) objO_0003;
                        iO_0002 = o_00022.O_0002();
                        if (iO_0002 != 0) {
                            break;
                        } else {
                            objO_0003 = o_00022.O_0003();
                        }
                    }
                } else {
                    iO_0002 = i2;
                }
            }
            if (iO_0002 >= 0) {
                if (f4172O_0008.compareAndSet(this, j, j2 | ((long) iO_0002))) {
                    return;
                }
            }
        }
    }

    public final boolean O_0009(long j) {
        int i = ((int) (2097151 & j)) - ((int) ((j & 4398044413952L) >> 21));
        if (i < 0) {
            i = 0;
        }
        int i2 = this.f4176O_0001;
        if (i < i2) {
            int iO_0001 = O_0001();
            if (iO_0001 == 1 && i2 > 1) {
                O_0001();
            }
            if (iO_0001 > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean O_0008() {
        p_0008.O_0002 o_0002;
        int iO_0002;
        while (true) {
            long j = this.parkedWorkersStack;
            O_0002 o_00022 = (O_0002) this.f4181O_0009.O_0002((int) (2097151 & j));
            if (o_00022 == null) {
                o_00022 = null;
            } else {
                long j2 = (PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE + j) & (-2097152);
                Object objO_0003 = o_00022.O_0003();
                while (true) {
                    o_0002 = f4175O_0012;
                    if (objO_0003 == o_0002) {
                        iO_0002 = -1;
                        break;
                    }
                    if (objO_0003 == null) {
                        iO_0002 = 0;
                        break;
                    }
                    O_0002 o_00023 = (O_0002) objO_0003;
                    iO_0002 = o_00023.O_0002();
                    if (iO_0002 != 0) {
                        break;
                    }
                    objO_0003 = o_00023.O_0003();
                }
                if (iO_0002 >= 0) {
                    if (f4172O_0008.compareAndSet(this, j, ((long) iO_0002) | j2)) {
                        o_00022.O_0008(o_0002);
                    } else {
                        continue;
                    }
                } else {
                    continue;
                }
            }
            if (o_00022 == null) {
                return false;
            }
            if (O_0002.f4163O_0010.compareAndSet(o_00022, -1, 0)) {
                LockSupport.unpark(o_00022);
                return true;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0085  */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        int i;
        O_0012 o_0012O_0001;
        if (f4174O_0007.compareAndSet(this, 0, 1)) {
            Thread threadCurrentThread = Thread.currentThread();
            O_0002 o_0002 = threadCurrentThread instanceof O_0002 ? (O_0002) threadCurrentThread : null;
            if (o_0002 == null || !kotlin.jvm.internal.O_0007.O_0001(o_0002.f4170O_0008, this)) {
                o_0002 = null;
            }
            synchronized (this.f4181O_0009) {
                i = (int) (this.controlState & 2097151);
            }
            if (1 <= i) {
                int i2 = 1;
                while (true) {
                    Object objO_0002 = this.f4181O_0009.O_0002(i2);
                    kotlin.jvm.internal.O_0007.O_0002(objO_0002);
                    O_0002 o_00022 = (O_0002) objO_0002;
                    if (o_00022 != o_0002) {
                        while (o_00022.isAlive()) {
                            LockSupport.unpark(o_00022);
                            try {
                                o_00022.join(Renderer.DEFAULT_DURATION_TO_PROGRESS_US);
                            } catch (InterruptedException e) {
                                throw throwUnchecked(e);
                            }
                        }
                        O_0015 o_0015 = o_00022.f4164O_0001;
                        O_0008 o_0008 = this.f4180O_0005;
                        o_0015.getClass();
                        O_0012 o_0012 = (O_0012) O_0015.f4199O_0002.getAndSet(o_0015, null);
                        if (o_0012 != null) {
                            o_0008.O_0001(o_0012);
                        }
                        while (true) {
                            O_0012 o_0012O_0003 = o_0015.O_0003();
                            if (o_0012O_0003 == null) {
                                break;
                            } else {
                                o_0008.O_0001(o_0012O_0003);
                            }
                        }
                    }
                    if (i2 == i) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            this.f4180O_0005.O_0002();
            this.f4179O_0006.O_0002();
            while (true) {
                if (o_0002 != null) {
                    o_0012O_0001 = o_0002.O_0001(true);
                    if (o_0012O_0001 == null) {
                        o_0012O_0001 = (O_0012) this.f4179O_0006.O_0006();
                        if (o_0012O_0001 == null) {
                            break;

                        }
                    }
                } else {
                    o_0012O_0001 = (O_0012) this.f4179O_0006.O_0006();
                    if (o_0012O_0001 == null && (o_0012O_0001 = (O_0012) this.f4180O_0005.O_0006()) == null) {
                        break;
                    }
                }
                try {
                    o_0012O_0001.run();
                } catch (Throwable th) {
                    Thread threadCurrentThread2 = Thread.currentThread();
                    threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
                }
            }
            if (o_0002 != null) {
                o_0002.O_0010(O_0003.TERMINATED);
            }
            this.parkedWorkersStack = 0L;
            this.controlState = 0L;
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        O_0003(this, runnable, false, 6);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public final boolean isTerminated() {
        return this._isTerminated != 0;
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        int iO_0001 = this.f4181O_0009.O_0001();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < iO_0001; i6++) {
            O_0002 o_0002 = (O_0002) this.f4181O_0009.O_0002(i6);
            if (o_0002 != null) {
                int iO_0002 = o_0002.f4164O_0001.O_0002();
                int i7 = O_0001.f4162O_0001[o_0002.f4165O_0002.ordinal()];
                if (i7 == 1) {
                    i3++;
                } else if (i7 == 2) {
                    i2++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(iO_0002);
                    sb.append('b');
                    arrayList.add(sb.toString());
                } else if (i7 == 3) {
                    i++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(iO_0002);
                    sb2.append('c');
                    arrayList.add(sb2.toString());
                } else if (i7 == 4) {
                    i4++;
                    if (iO_0002 > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(iO_0002);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else if (i7 == 5) {
                    i5++;
                }
            }
        }
        long j = this.controlState;
        return "DefaultDispatcher@" + O_0026.O_0003(this) + "[Pool Size {core = " + this.f4176O_0001 + ", max = " + this.f4177O_0002 + "}, Worker States {CPU = " + i + ", blocking = " + i2 + ", parked = " + i3 + ", dormant = " + i4 + ", terminated = " + i5 + "}, running workers queues = " + arrayList + ", global CPU queue size = " + this.f4179O_0006.O_0003() + ", global blocking queue size = " + this.f4180O_0005.O_0003() + ", Control State {created workers= " + ((int) (2097151 & j)) + ", blocking tasks = " + ((int) ((4398044413952L & j) >> 21)) + ", CPUs acquired = " + (this.f4176O_0001 - ((int) ((9223367638808264704L & j) >> 42))) + "}]";
    }

    private static <E extends Throwable> RuntimeException throwUnchecked(Throwable th) throws E {
        throw (E) th;
    }
}
