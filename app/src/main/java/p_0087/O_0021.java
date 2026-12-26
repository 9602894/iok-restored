package p_0087;

import java.net.ServerSocket;
import java.util.Properties;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0021 extends p_0095.O_0009 {

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public static final p_0034.O_0006 f1939O_0014;

    /* JADX INFO: renamed from: O_0013, reason: collision with root package name */
    public static final String f1940O_0013;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final org.eclipse.jetty.util.component.O_0006 f1941O_0009 = new org.eclipse.jetty.util.component.O_0006();

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public org.eclipse.jetty.util.component.O_0001 f1942O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public O_0013[] f1943O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public final boolean f1944O_0007;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public int f1945O_0012;

    static {
        Properties properties = p_0034.O_0003.f1983O_0001;
        f1939O_0014 = p_0034.O_0003.O_0001(O_0021.class.getName());
        if (O_0021.class.getPackage() == null || !"Eclipse.org - Jetty".equals(O_0021.class.getPackage().getImplementationVendor()) || O_0021.class.getPackage().getImplementationVersion() == null) {
            f1940O_0013 = System.getProperty("jetty.version", "8.y.z-SNAPSHOT");
        } else {
            f1940O_0013 = O_0021.class.getPackage().getImplementationVersion();
        }
    }

    public O_0021() {
        new com.bumptech.glide.O_0009(1);
        this.f1944O_0007 = true;
        this.f1945O_0012 = 0;
        O_0001(this);
    }

    @Override // org.eclipse.jetty.util.component.O_0003
    public final boolean O_0014(Object obj) {
        if (!super.O_0014(obj)) {
            return false;
        }
        this.f1941O_0009.O_0002();
        return true;
    }

    @Override // org.eclipse.jetty.util.component.O_0003
    public final boolean O_0004(Object obj) {
        if (!super.O_0004(obj)) {
            return false;
        }
        this.f1941O_0009.O_0006();
        return true;
    }

    public final void O_0016(O_0009 o_0009) {
        O_0017 o_0017 = o_0009.f1873O_0012;
        String str = o_0017.f1919O_0004;
        p_0034.O_0005 o_0005 = (p_0034.O_0005) f1939O_0014;
        boolean zO_0004 = o_0005.O_0004();
        O_0022 o_0022 = o_0009.f1877O_0011;
        if (!zO_0004) {
            O_0006(str, o_0017, o_0017, o_0022);
            return;
        }
        o_0005.O_0006("REQUEST " + str + " on " + o_0009, new Object[0]);
        O_0006(str, o_0017, o_0017, o_0022);
        StringBuilder sbO_0031 = p_0008.O_0001.O_0031("RESPONSE ", str, "  ");
        sbO_0031.append(o_0022.f1933O_0002);
        sbO_0031.append(" handled=");
        sbO_0031.append(o_0017.f1916O_0012);
        o_0005.O_0006(sbO_0031.toString(), new Object[0]);
    }

    public final void O_0017(O_0009 o_0009) {
        O_0008 o_0008;
        O_0007 o_0007 = o_0009.f1873O_0012.f1907O_0001;
        synchronized (o_0007) {
            o_0008 = o_0007.f1901O_0007;
        }
        o_0008.getClass();
        O_0017 o_0017 = o_0009.f1873O_0012;
        String str = o_0017.f1919O_0004;
        O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 = o_0007.f1901O_0007;
        p_0104.O_0002 o_0002 = (p_0104.O_0002) (o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 != null ? o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001.f1670O_0001 : o_0007.f1893O_0001.f1873O_0012);
        O_0022 o_0022 = o_0007.f1893O_0001.f1877O_0011;
        p_0034.O_0005 o_0005 = (p_0034.O_0005) f1939O_0014;
        if (!o_0005.O_0004()) {
            O_0006(str, o_0017, o_0002, o_0022);
            return;
        }
        o_0005.O_0006("REQUEST " + str + " on " + o_0009, new Object[0]);
        O_0006(str, o_0017, o_0002, o_0022);
        StringBuilder sbO_0031 = p_0008.O_0001.O_0031("RESPONSE ", str, "  ");
        sbO_0031.append(o_0009.f1877O_0011.f1933O_0002);
        o_0005.O_0006(sbO_0031.toString(), new Object[0]);
    }

    public final void O_0022(O_0013[] o_0013Arr) {
        if (o_0013Arr != null) {
            for (O_0013 o_0013 : o_0013Arr) {
                ((O_0001) o_0013).f1838O_0003 = this;
            }
        }
        this.f1941O_0009.O_0009(this, this.f1943O_0010, o_0013Arr, "connector", false);
        this.f1943O_0010 = o_0013Arr;
    }

    @Override // p_0095.O_0009, p_0095.O_0001, org.eclipse.jetty.util.component.O_0003, org.eclipse.jetty.util.component.O_0001
    public final void doStart() throws Exception {
        int i;
        O_0025 o_0025 = O_0019.f1946O_0001;
        synchronized (o_0025) {
            try {
                O_0020 o_0020 = o_0025.f1953O_0009;
                i = 0;
                if (o_0020 == null || !o_0020.isAlive()) {
                    O_0020 o_00202 = new O_0020(o_0025);
                    o_0025.f1953O_0009 = o_00202;
                    o_00202.start();
                } else {
                    System.err.printf("ShutdownMonitorThread already started", new Object[0]);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        p_0034.O_0006 o_0006 = f1939O_0014;
        StringBuilder sb = new StringBuilder("jetty-");
        String str = f1940O_0013;
        sb.append(str);
        ((p_0034.O_0005) o_0006).O_0013(sb.toString(), new Object[0]);
        p_0034.O_0006 o_00062 = org.eclipse.jetty.http.O_0014.f4317O_0031;
        org.eclipse.jetty.http.O_0014.f4324O_0043 = org.eclipse.jetty.util.O_0022.O_0003("Server: Jetty(" + str + ")\r\n");
        org.eclipse.jetty.util.O_0012 o_0012 = new org.eclipse.jetty.util.O_0012();
        if (this.f1942O_0008 == null) {
            p_0102.O_0003 o_0003 = new p_0102.O_0003();
            Object obj = this.f1942O_0008;
            if (obj != null) {
                O_0004(obj);
            }
            this.f1941O_0009.O_0005(this, this.f1942O_0008, o_0003, "threadpool", false);
            this.f1942O_0008 = o_0003;
            O_0014(o_0003);
        }
        try {
            super.doStart();
        } catch (Throwable th2) {
            o_0012.add(th2);
        }
        if (this.f1943O_0010 != null && o_0012.size() == 0) {
            while (true) {
                Object[] objArr = this.f1943O_0010;
                if (i >= objArr.length) {
                    break;
                }
                try {
                    ((org.eclipse.jetty.util.component.O_0001) objArr[i]).start();
                } catch (Throwable th3) {
                    o_0012.add(th3);
                }
                i++;
            }
        }
        o_0012.ifExceptionThrow();
    }

    @Override // p_0095.O_0009, p_0095.O_0001, org.eclipse.jetty.util.component.O_0003, org.eclipse.jetty.util.component.O_0001
    public final void doStop() {
        try {
            doStopImpl();
        } catch (RuntimeException | Error e) {
            throw e;
        } catch (Throwable th) {
            throw new RuntimeException(th);
        }
    }

    private void doStopImpl() throws Exception {
        int i;
        org.eclipse.jetty.util.O_0012 o_0012 = new org.eclipse.jetty.util.O_0012();
        if (this.f1945O_0012 > 0) {
            O_0013[] o_0013Arr = this.f1943O_0010;
            if (o_0013Arr != null) {
                int length = o_0013Arr.length;
                while (true) {
                    int i2 = length - 1;
                    if (length <= 0) {
                        break;
                    }
                    ((p_0034.O_0005) f1939O_0014).O_0013("Graceful shutdown {}", this.f1943O_0010[i2]);
                    try {
                        p_0027.O_0002 o_0002 = (p_0027.O_0002) this.f1943O_0010[i2];
                        ServerSocket serverSocket = o_0002.f1958O_0018;
                        if (serverSocket != null) {
                            serverSocket.close();
                        }
                        o_0002.f1958O_0018 = null;
                        o_0002.f1960O_0019 = -2;
                    } catch (Throwable th) {
                        o_0012.add(th);
                    }
                    length = i2;
                }
            }
            for (O_0004 o_0004 : (O_0004[]) org.eclipse.jetty.util.O_0010.toArray(O_0011(null, O_0018.class), O_0018.class)) {
                O_0018 o_0018 = (O_0018) o_0004;
                ((p_0034.O_0005) f1939O_0014).O_0013("Graceful shutdown {}", o_0018);
                p_0095.O_0003 o_0003 = (p_0095.O_0003) o_0018;
                synchronized (o_0003) {
                    try {
                        o_0003.f1976O_0021 = true;
                        if (!o_0003.isRunning()) {
                            i = 0;
                        } else if (o_0003.f1976O_0021) {
                            i = 2;
                        } else {
                            i = o_0003.f1977O_0019 ? 1 : 3;
                        }
                        o_0003.f1978O_0020 = i;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            Thread.sleep(this.f1945O_0012);
        }
        O_0013[] o_0013Arr2 = this.f1943O_0010;
        try {
            if (o_0013Arr2 != null) {
                int length2 = o_0013Arr2.length;
                while (true) {
                    int i3 = length2 - 1;
                    if (length2 <= 0) {
                        break;
                    }
                    try {
                        ((org.eclipse.jetty.util.component.O_0001) this.f1943O_0010[i3]).stop();
                    } catch (Throwable th3) {
                        o_0012.add(th3);
                    }
                    length2 = i3;
                }
                super.doStop();
                o_0012.ifExceptionThrow();
            }
            super.doStop();
        } catch (Throwable th4) {
            o_0012.add(th4);
        }
        o_0012.ifExceptionThrow();
    }

    public final String toString() {
        return O_0021.class.getName() + "@" + Integer.toHexString(hashCode());
    }
}
