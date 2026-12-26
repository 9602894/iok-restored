package p_0027;

import p_0015.O_0008;
import p_0024.O_0015;
import p_0024.O_0016;
import p_0087.O_0009;
import p_0034.O_0003;
import p_0034.O_0006;
import p_0034.O_0005;
import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Properties;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0002 extends p_0087.O_0001 {

    /* JADX INFO: renamed from: O_0020, reason: collision with root package name */
    public static final O_0006 f1957O_0020;

    /* JADX INFO: renamed from: O_0018, reason: collision with root package name */
    public ServerSocket f1958O_0018;

    /* JADX INFO: renamed from: O_0019, reason: collision with root package name */
    public volatile int f1960O_0019 = -1;

    /* JADX INFO: renamed from: O_0021, reason: collision with root package name */
    public final HashSet f1959O_0021 = new HashSet();

    static {
        Properties properties = O_0003.f1983O_0001;
        f1957O_0020 = O_0003.O_0001(O_0002.class.getName());
    }

    public static void O_0015(O_0002 o_0002) {
        if (o_0002.f1848O_0004.get() == -1) {
            return;
        }
        O_0008 o_0008 = o_0002.f1849O_0011;
        long jAddAndGet = ((AtomicLong) o_0008.f233O_0003).addAndGet(1L);
        ((AtomicLong) o_0008.f234O_0006).addAndGet(1L);
        AtomicLong atomicLong = (AtomicLong) o_0008.f232O_0002;
        for (long j = atomicLong.get(); jAddAndGet > j && !atomicLong.compareAndSet(j, jAddAndGet); j = atomicLong.get()) {
        }
    }

    public static void O_0016(O_0002 o_0002, O_0015 o_0015) {
        o_0002.getClass();
        o_0015.onClose();
        if (o_0002.f1848O_0004.get() == -1) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - ((p_0024.O_0006) o_0015).f1725O_0001;
        o_0002.f1850O_0015.O_0006(o_0015 instanceof O_0009 ? ((O_0009) o_0015).f1867O_0006 : 0);
        O_0008 o_0008 = o_0002.f1849O_0011;
        long jAddAndGet = ((AtomicLong) o_0008.f233O_0003).addAndGet(-1L);
        AtomicLong atomicLong = (AtomicLong) o_0008.f232O_0002;
        for (long j = atomicLong.get(); jAddAndGet > j && !atomicLong.compareAndSet(j, jAddAndGet); j = atomicLong.get()) {
        }
        o_0002.f1851O_0016.O_0006(jCurrentTimeMillis);
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [p_0102.O_0005, org.eclipse.jetty.util.component.O_0001] */
    @Override // p_0087.O_0001
    public final void O_0011() throws IOException, InterruptedException {
        Socket socketAccept = this.f1958O_0018.accept();
        try {
            socketAccept.setTcpNoDelay(true);
            int i = this.f1846O_0014;
            if (i >= 0) {
                socketAccept.setSoLinger(true, i / 1000);
            } else {
                socketAccept.setSoLinger(false, 0);
            }
        } catch (Exception e) {
            ((O_0005) p_0087.O_0001.f1837O_0022).O_0014(e);
        }
        O_0001 o_0001 = new O_0001(this, socketAccept);
        var r2 = this.f1839O_0006;
        if (r2 == null || !((p_0102.O_0005) r2).dispatch(o_0001)) {
            ((O_0005) f1957O_0020).O_0015("dispatch failed for {}", o_0001.f1954O_0012);
            o_0001.close();
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [p_0102.O_0005, org.eclipse.jetty.util.component.O_0001] */
    /* JADX WARN: Type inference failed for: r0v2, types: [p_0102.O_0005, org.eclipse.jetty.util.component.O_0001] */
    public final void O_0017(O_0016 o_0016) throws SocketException {
        O_0001 o_0001 = (O_0001) o_0016;
        var r0 = this.f1839O_0006;
        o_0001.O_0001((r0 != null ? ((p_0102.O_0005) r0).isLowOnThreads() : ((p_0102.O_0005) this.f1838O_0003.f1942O_0008).isLowOnThreads()) ? this.f1845O_0012 : this.f1844O_0007);
    }

    public final void O_0022() throws SocketException {
        ServerSocket serverSocket = this.f1958O_0018;
        if (serverSocket == null || serverSocket.isClosed()) {
            String str = this.f1840O_0005;
            int i = this.f1841O_0009;
            try { this.f1958O_0018 = str == null ? new ServerSocket(i, 0) : new ServerSocket(i, 0, InetAddress.getByName(str)); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        }
        this.f1958O_0018.setReuseAddress(this.f1843O_0010);
        this.f1960O_0019 = this.f1958O_0018.getLocalPort();
        if (this.f1960O_0019 > 0) {
            return;
        }
        throw new IllegalStateException("port not allocated for " + this);
    }

    @Override // p_0087.O_0001, org.eclipse.jetty.util.component.O_0003, org.eclipse.jetty.util.component.O_0001
    public final void doStart() {
        this.f1959O_0021.clear();
        try { super.doStart(); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
    }

    @Override // p_0087.O_0001, org.eclipse.jetty.util.component.O_0003, org.eclipse.jetty.util.component.O_0001
    public final void doStop() {
        super.doStop();
        HashSet hashSet = new HashSet();
        synchronized (this.f1959O_0021) {
            hashSet.addAll(this.f1959O_0021);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((O_0001) ((O_0016) it.next())).close();
        }
    }
}
