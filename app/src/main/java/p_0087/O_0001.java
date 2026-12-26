package p_0087;

import java.io.IOException;
import java.net.ServerSocket;
import java.util.Properties;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0001 extends org.eclipse.jetty.util.component.O_0003 implements org.eclipse.jetty.http.O_0003, O_0013 {

    /* JADX INFO: renamed from: O_0022, reason: collision with root package name */
    public static final p_0034.O_0006 f1837O_0022;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public O_0021 f1838O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public org.eclipse.jetty.util.component.O_0001 f1839O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public String f1840O_0005;

    /* JADX INFO: renamed from: O_0013, reason: collision with root package name */
    public transient Thread[] f1847O_0013;

    /* JADX INFO: renamed from: O_0017, reason: collision with root package name */
    public final org.eclipse.jetty.http.O_0006 f1852O_0017;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public int f1841O_0009 = 0;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public final int f1842O_0008 = 1;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public final boolean f1843O_0010 = true;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public final int f1844O_0007 = 200000;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public final int f1845O_0012 = -1;

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public final int f1846O_0014 = -1;

    /* JADX INFO: renamed from: O_0004, reason: collision with root package name */
    public final AtomicLong f1848O_0004 = new AtomicLong(-1);

    /* JADX INFO: renamed from: O_0011, reason: collision with root package name */
    public final p_0015.O_0008 f1849O_0011 = new p_0015.O_0008(11);

    /* JADX INFO: renamed from: O_0015, reason: collision with root package name */
    public final p_0007.O_0005 f1850O_0015 = new p_0007.O_0005(2);

    /* JADX INFO: renamed from: O_0016, reason: collision with root package name */
    public final p_0007.O_0005 f1851O_0016 = new p_0007.O_0005(2);

    static {
        Properties properties = p_0034.O_0003.f1983O_0001;
        f1837O_0022 = p_0034.O_0003.O_0001(O_0001.class.getName());
    }

    public O_0001() {
        org.eclipse.jetty.http.O_0006 o_0006 = new org.eclipse.jetty.http.O_0006();
        this.f1852O_0017 = o_0006;
        O_0014(o_0006);
    }

    @Override // org.eclipse.jetty.http.O_0003
    public final p_0024.O_0003 O_0003() {
        return this.f1852O_0017.f4298O_0014;
    }

    @Override // org.eclipse.jetty.http.O_0003
    public final p_0024.O_0003 O_0005() {
        return this.f1852O_0017.f4297O_0012;
    }

    public abstract void O_0011() throws IOException, InterruptedException;

    public abstract void O_0022() throws IOException;

    /* JADX WARN: Type inference failed for: r2v8, types: [p_0102.O_0005, org.eclipse.jetty.util.component.O_0001] */
    /* JADX WARN: Type inference failed for: r3v4, types: [p_0102.O_0005, org.eclipse.jetty.util.component.O_0001] */
    @Override // org.eclipse.jetty.util.component.O_0003, org.eclipse.jetty.util.component.O_0001
    public void doStart() throws Exception {
        int i = 1;
        if (this.f1838O_0003 == null) {
            throw new IllegalStateException("No server");
        }
        this.O_0022();
        if (this.f1839O_0006 == null) {
            org.eclipse.jetty.util.component.O_0001 o_0001 = this.f1838O_0003.f1942O_0008;
            this.f1839O_0006 = o_0001;
            O_0013(o_0001, false);
        }
        super.doStart();
        synchronized (this) {
            try {
                this.f1847O_0013 = new Thread[this.f1842O_0008];
                for (int i2 = 0; i2 < this.f1847O_0013.length; i2++) {
                    if (!((p_0102.O_0005) this.f1839O_0006).dispatch(new p_0106.O_0008(this, i2, i))) {
                        throw new IllegalStateException("!accepting");
                    }
                }
                if (((p_0102.O_0005) this.f1839O_0006).isLowOnThreads()) {
                    ((p_0034.O_0005) f1837O_0022).O_0015("insufficient threads configured for {}", this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ((p_0034.O_0005) f1837O_0022).O_0013("Started {}", this);
    }

    @Override // org.eclipse.jetty.util.component.O_0003, org.eclipse.jetty.util.component.O_0001
    public void doStop() {
        Thread[] threadArr;
        try {
            p_0027.O_0002 o_0002 = (p_0027.O_0002) this;
            ServerSocket serverSocket = o_0002.f1958O_0018;
            if (serverSocket != null) {
                serverSocket.close();
            }
            o_0002.f1958O_0018 = null;
            o_0002.f1960O_0019 = -2;
        } catch (IOException e) {
            ((p_0034.O_0005) f1837O_0022).O_0016(e);
        }
        try { super.doStop(); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
        synchronized (this) {
            threadArr = this.f1847O_0013;
            this.f1847O_0013 = null;
        }
        if (threadArr != null) {
            for (Thread thread : threadArr) {
                if (thread != null) {
                    thread.interrupt();
                }
            }
        }
    }

    public final String toString() {
        String simpleName = getClass().getSimpleName();
        String str = this.f1840O_0005;
        if (str == null) {
            str = "0.0.0.0";
        }
        p_0027.O_0002 o_0002 = (p_0027.O_0002) this;
        return String.format("%s@%s:%d", simpleName, str, Integer.valueOf(o_0002.f1960O_0019 <= 0 ? this.f1841O_0009 : o_0002.f1960O_0019));
    }
}
