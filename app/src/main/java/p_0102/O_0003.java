package p_0102;

import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.Properties;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.fourthline.cling.model.ServiceReference;

/* JADX INFO: loaded from: classes2.dex */
public class O_0003 extends org.eclipse.jetty.util.component.O_0001 implements O_0005, Executor {

    /* JADX INFO: renamed from: O_0016, reason: collision with root package name */
    public static final p_0034.O_0006 f2040O_0016;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public BlockingQueue f2046O_0009;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final AtomicInteger f2041O_0001 = new AtomicInteger();

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final AtomicInteger f2042O_0002 = new AtomicInteger();

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final AtomicLong f2043O_0003 = new AtomicLong();

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final org.eclipse.jetty.util.O_0003 f2044O_0006 = new org.eclipse.jetty.util.O_0003();

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final Object f2045O_0005 = new Object();

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public final int f2048O_0010 = 60000;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public int f2049O_0007 = 254;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public int f2050O_0012 = 8;

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public final int f2051O_0014 = -1;

    /* JADX INFO: renamed from: O_0013, reason: collision with root package name */
    public final int f2052O_0013 = 5;

    /* JADX INFO: renamed from: O_0004, reason: collision with root package name */
    public boolean f2053O_0004 = false;

    /* JADX INFO: renamed from: O_0011, reason: collision with root package name */
    public final int f2054O_0011 = 100;

    /* JADX INFO: renamed from: O_0015, reason: collision with root package name */
    public final p_0015.O_0001 f2055O_0015 = new p_0015.O_0001(this, 13);

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public String f2047O_0008 = "qtp" + super.hashCode();

    static {
        Properties properties = p_0034.O_0003.f1983O_0001;
        f2040O_0016 = p_0034.O_0003.O_0001(O_0003.class.getName());
    }

    public final void O_0014(int i) {
        AtomicInteger atomicInteger = this.f2041O_0001;
        if (atomicInteger.compareAndSet(i, i + 1)) {
            try {
                Thread thread = new Thread(this.f2055O_0015);
                thread.setDaemon(this.f2053O_0004);
                thread.setPriority(this.f2052O_0013);
                thread.setName(this.f2047O_0008 + "-" + thread.getId());
                this.f2044O_0006.add(thread);
                thread.start();
            } catch (Throwable th) {
                atomicInteger.decrementAndGet();
                throw th;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.AbstractCollection, java.util.concurrent.BlockingQueue] */
    @Override // p_0102.O_0005
    public final boolean dispatch(Runnable runnable) {
        int i;
        if (isRunning()) {
            int size = this.f2046O_0009.size();
            int i2 = this.f2042O_0002.get();
            if (this.f2046O_0009.offer(runnable)) {
                if ((i2 == 0 || size > i2) && (i = this.f2041O_0001.get()) < this.f2049O_0007) {
                    O_0014(i);
                }
                return true;
            }
        }
        ((p_0034.O_0005) f2040O_0016).O_0006("Dispatched {} to stopped {}", runnable, this);
        return false;
    }

    @Override // org.eclipse.jetty.util.component.O_0001
    public final void doStart() {
        BlockingQueue o_0001;
        try { super.doStart(); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
        AtomicInteger atomicInteger = this.f2041O_0001;
        atomicInteger.set(0);
        if (this.f2046O_0009 == null) {
            int i = this.f2051O_0014;
            if (i > 0) {
                o_0001 = new ArrayBlockingQueue(i);
            } else {
                int i2 = this.f2050O_0012;
                o_0001 = new org.eclipse.jetty.util.O_0001(i2, i2);
            }
            this.f2046O_0009 = o_0001;
        }
        for (int i3 = atomicInteger.get(); isRunning() && i3 < this.f2050O_0012; i3 = atomicInteger.get()) {
            O_0014(i3);
        }
    }

    /* JADX WARN: Type inference failed for: r5v13, types: [java.util.AbstractCollection, java.util.concurrent.BlockingQueue] */
    @Override // org.eclipse.jetty.util.component.O_0001
    public final void doStop() throws InterruptedException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        while (this.f2041O_0001.get() > 0 && System.currentTimeMillis() - jCurrentTimeMillis < this.f2054O_0011 / 2) {
            Thread.sleep(1L);
        }
        this.f2046O_0009.clear();
        O_0002 o_0002 = new O_0002(0);
        int i = this.f2042O_0002.get();
        while (true) {
            int i2 = i - 1;
            if (i <= 0) {
                break;
            }
            this.f2046O_0009.offer(o_0002);
            i = i2;
        }
        Thread.yield();
        if (this.f2041O_0001.get() > 0) {
            Iterator it = this.f2044O_0006.f4465O_0002.iterator();
            while (it.hasNext()) {
                ((Thread) it.next()).interrupt();
            }
        }
        while (this.f2041O_0001.get() > 0 && System.currentTimeMillis() - jCurrentTimeMillis < this.f2054O_0011) {
            Thread.sleep(1L);
        }
        Thread.yield();
        int size = this.f2044O_0006.f4464O_0001.size();
        if (size > 0) {
            p_0034.O_0005 o_0005 = (p_0034.O_0005) f2040O_0016;
            o_0005.O_0015(size + " threads could not be stopped", new Object[0]);
            if (size == 1 || o_0005.O_0004()) {
                for (Thread thread : (Iterable<Thread>) (Iterable) (this.f2044O_0006.f4465O_0002)) {
                    ((p_0034.O_0005) f2040O_0016).O_0013("Couldn't stop " + thread, new Object[0]);
                    for (StackTraceElement stackTraceElement : thread.getStackTrace()) {
                        ((p_0034.O_0005) f2040O_0016).O_0013(" at " + stackTraceElement, new Object[0]);
                    }
                }
            }
        }
        synchronized (this.f2045O_0005) {
            this.f2045O_0005.notifyAll();
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        if (!dispatch(runnable)) {
            throw new RejectedExecutionException();
        }
    }

    @Override // p_0102.O_0005
    public final boolean isLowOnThreads() {
        return this.f2041O_0001.get() == this.f2049O_0007 && this.f2046O_0009.size() >= this.f2042O_0002.get();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f2047O_0008);
        sb.append("{");
        sb.append(this.f2050O_0012);
        sb.append("<=");
        sb.append(this.f2042O_0002.get());
        sb.append("<=");
        sb.append(this.f2041O_0001.get());
        sb.append(ServiceReference.DELIMITER);
        sb.append(this.f2049O_0007);
        sb.append(",");
        java.util.Collection abstractCollection = this.f2046O_0009;
        return p_0008.O_0001.O_0011(sb, "}", abstractCollection == null ? -1 : abstractCollection.size());
    }
}
