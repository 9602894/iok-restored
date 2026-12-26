package kotlinx.coroutines.scheduling;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0015 {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f4199O_0002 = AtomicReferenceFieldUpdater.newUpdater(O_0015.class, Object.class, "lastScheduledTask");

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f4200O_0003 = AtomicIntegerFieldUpdater.newUpdater(O_0015.class, "producerIndex");

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f4201O_0006 = AtomicIntegerFieldUpdater.newUpdater(O_0015.class, "consumerIndex");

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f4202O_0005 = AtomicIntegerFieldUpdater.newUpdater(O_0015.class, "blockingTasksInBuffer");

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final AtomicReferenceArray f4203O_0001 = new AtomicReferenceArray(128);
    private volatile /* synthetic */ Object lastScheduledTask = null;
    private volatile /* synthetic */ int producerIndex = 0;
    private volatile /* synthetic */ int consumerIndex = 0;
    private volatile /* synthetic */ int blockingTasksInBuffer = 0;

    public final O_0012 O_0001(O_0012 o_0012) {
        if (o_0012.f4188O_0002.f4189O_0001 == 1) {
            f4202O_0005.incrementAndGet(this);
        }
        if (this.producerIndex - this.consumerIndex == 127) {
            return o_0012;
        }
        int i = this.producerIndex & 127;
        while (this.f4203O_0001.get(i) != null) {
            Thread.yield();
        }
        this.f4203O_0001.lazySet(i, o_0012);
        f4200O_0003.incrementAndGet(this);
        return null;
    }

    public final int O_0002() {
        return this.lastScheduledTask != null ? (this.producerIndex - this.consumerIndex) + 1 : this.producerIndex - this.consumerIndex;
    }

    public final O_0012 O_0003() {
        O_0012 o_0012;
        while (true) {
            int i = this.consumerIndex;
            if (i - this.producerIndex == 0) {
                return null;
            }
            int i2 = i & 127;
            if (f4201O_0006.compareAndSet(this, i, i + 1) && (o_0012 = (O_0012) this.f4203O_0001.getAndSet(i2, null)) != null) {
                if (o_0012.f4188O_0002.f4189O_0001 == 1) {
                    f4202O_0005.decrementAndGet(this);
                }
                return o_0012;
            }
        }
    }

    public final long O_0006(O_0015 o_0015) {
        int i = o_0015.producerIndex;
        AtomicReferenceArray atomicReferenceArray = o_0015.f4203O_0001;
        for (int i2 = o_0015.consumerIndex; i2 != i; i2++) {
            int i3 = i2 & 127;
            if (o_0015.blockingTasksInBuffer == 0) {
                break;
            }
            O_0012 o_0012 = (O_0012) atomicReferenceArray.get(i3);
            if (o_0012 != null && o_0012.f4188O_0002.f4189O_0001 == 1) {
                do {
                    if (atomicReferenceArray.compareAndSet(i3, o_0012, null)) {
                        f4202O_0005.decrementAndGet(o_0015);
                        O_0012 o_00122 = (O_0012) f4199O_0002.getAndSet(this, o_0012);
                        if (o_00122 == null) {
                            return -1L;
                        }
                        O_0001(o_00122);
                        return -1L;
                    }
                } while (atomicReferenceArray.get(i3) == o_0012);
            }
        }
        return O_0005(o_0015, true);
    }

    public final long O_0005(O_0015 o_0015, boolean z) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        while (true) {
            O_0012 o_0012 = (O_0012) o_0015.lastScheduledTask;
            if (o_0012 == null) {
                return -2L;
            }
            if (z && o_0012.f4188O_0002.f4189O_0001 != 1) {
                return -2L;
            }
            O_0004.f4195O_0005.getClass();
            long jNanoTime = System.nanoTime() - o_0012.f4187O_0001;
            long j = O_0004.f4191O_0001;
            if (jNanoTime < j) {
                return j - jNanoTime;
            }
            do {
                atomicReferenceFieldUpdater = f4199O_0002;
                if (atomicReferenceFieldUpdater.compareAndSet(o_0015, o_0012, null)) {
                    O_0012 o_00122 = (O_0012) atomicReferenceFieldUpdater.getAndSet(this, o_0012);
                    if (o_00122 == null) {
                        return -1L;
                    }
                    O_0001(o_00122);
                    return -1L;
                }
            } while (atomicReferenceFieldUpdater.get(o_0015) == o_0012);
        }
    }
}
