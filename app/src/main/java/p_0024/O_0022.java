package p_0024;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0022 extends O_0003 {

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final ConcurrentLinkedQueue f1735O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public final ConcurrentLinkedQueue f1736O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public final ConcurrentLinkedQueue f1737O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public final AtomicInteger f1738O_0007;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public final int f1739O_0012;

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public final boolean f1740O_0014;

    /* JADX INFO: renamed from: O_0013, reason: collision with root package name */
    public final boolean f1741O_0013;

    public O_0022(O_0014 o_0014, int i, O_0014 o_00142, int i2, O_0014 o_00143, int i3) {
        super(o_0014, i, o_00142, i2, o_00143);
        this.f1738O_0007 = new AtomicInteger();
        this.f1735O_0009 = new ConcurrentLinkedQueue();
        this.f1736O_0008 = new ConcurrentLinkedQueue();
        this.f1737O_0010 = new ConcurrentLinkedQueue();
        this.f1740O_0014 = o_0014 == o_00143;
        this.f1741O_0013 = o_00142 == o_00143;
        this.f1739O_0012 = i3;
    }

    @Override // p_0024.O_0003
    public final O_0008 O_0001() {
        O_0008 o_0008 = (O_0008) this.f1736O_0008.poll();
        if (o_0008 == null) {
            return O_0009();
        }
        this.f1738O_0007.decrementAndGet();
        return o_0008;
    }

    @Override // p_0024.O_0003
    public final O_0008 O_0002(int i) {
        O_0008 o_0008;
        AtomicInteger atomicInteger;
        if (this.f1740O_0014 && i == this.f1720O_0002) {
            return O_0003();
        }
        if (this.f1741O_0013 && i == this.f1722O_0006) {
            return O_0001();
        }
        ConcurrentLinkedQueue concurrentLinkedQueue = this.f1737O_0010;
        Object objPoll = concurrentLinkedQueue.poll();
        while (true) {
            o_0008 = (O_0008) objPoll;
            atomicInteger = this.f1738O_0007;
            if (o_0008 == null || o_0008.O_0001() == i) {
                break;
            }
            atomicInteger.decrementAndGet();
            objPoll = concurrentLinkedQueue.poll();
        }
        if (o_0008 == null) {
            return O_0008(i);
        }
        atomicInteger.decrementAndGet();
        return o_0008;
    }

    @Override // p_0024.O_0003
    public final O_0008 O_0003() {
        O_0008 o_0008 = (O_0008) this.f1735O_0009.poll();
        if (o_0008 == null) {
            return O_0010();
        }
        this.f1738O_0007.decrementAndGet();
        return o_0008;
    }

    @Override // p_0024.O_0003
    public final void O_0007(O_0008 o_0008) {
        o_0008.clear();
        if (o_0008.O_0012() || ((O_0001) o_0008).O_0019()) {
            return;
        }
        AtomicInteger atomicInteger = this.f1738O_0007;
        if (atomicInteger.incrementAndGet() > this.f1739O_0012) {
            atomicInteger.decrementAndGet();
            return;
        }
        if (O_0005(o_0008)) {
            this.f1735O_0009.add(o_0008);
        } else if (O_0006(o_0008)) {
            this.f1736O_0008.add(o_0008);
        } else {
            this.f1737O_0010.add(o_0008);
        }
    }

    public final String toString() {
        String simpleName = O_0022.class.getSimpleName();
        Integer numValueOf = Integer.valueOf(this.f1735O_0009.size());
        int i = this.f1739O_0012;
        return String.format("%s [%d/%d@%d,%d/%d@%d,%d/%d@-]", simpleName, numValueOf, Integer.valueOf(i), Integer.valueOf(this.f1720O_0002), Integer.valueOf(this.f1736O_0008.size()), Integer.valueOf(i), Integer.valueOf(this.f1722O_0006), Integer.valueOf(this.f1737O_0010.size()), Integer.valueOf(i));
    }
}
