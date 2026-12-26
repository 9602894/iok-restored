package p_0102;

import java.util.Properties;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0008 {

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public static final p_0034.O_0006 f2063O_0005;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public Object f2064O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public long f2065O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public volatile long f2066O_0003 = System.currentTimeMillis();

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public O_0009 f2067O_0006;

    static {
        Properties properties = p_0034.O_0003.f1983O_0001;
        f2063O_0005 = p_0034.O_0003.O_0001(O_0008.class.getName());
    }

    public O_0008() {
        O_0009 o_0009 = new O_0009();
        this.f2067O_0006 = o_0009;
        this.f2064O_0001 = new Object();
        o_0009.f2061O_0003 = this;
    }

    public final void O_0001() {
        synchronized (this.f2064O_0001) {
            O_0009 o_0009 = this.f2067O_0006;
            o_0009.f2060O_0002 = o_0009;
            o_0009.f2059O_0001 = o_0009;
        }
    }

    public final O_0009 O_0002() {
        synchronized (this.f2064O_0001) {
            try {
                long j = this.f2066O_0003 - this.f2065O_0002;
                O_0009 o_0009 = this.f2067O_0006;
                O_0009 o_00092 = o_0009.f2059O_0001;
                if (o_00092 == o_0009) {
                    return null;
                }
                if (o_00092.f2062O_0006 > j) {
                    return null;
                }
                o_00092.O_0003();
                return o_00092;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final long O_0003() {
        synchronized (this.f2064O_0001) {
            try {
                O_0009 o_0009 = this.f2067O_0006;
                O_0009 o_00092 = o_0009.f2059O_0001;
                if (o_00092 == o_0009) {
                    return -1L;
                }
                long j = (this.f2065O_0002 + o_00092.f2062O_0006) - this.f2066O_0003;
                if (j < 0) {
                    j = 0;
                }
                return j;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void O_0006(O_0009 o_0009, long j) {
        synchronized (this.f2064O_0001) {
            try {
                if (o_0009.f2062O_0006 != 0) {
                    o_0009.O_0003();
                    o_0009.f2062O_0006 = 0L;
                }
                o_0009.f2061O_0003 = this;
                o_0009.f2062O_0006 = this.f2066O_0003 + j;
                O_0009 o_00092 = this.f2067O_0006.f2060O_0002;
                while (o_00092 != this.f2067O_0006 && o_00092.f2062O_0006 > o_0009.f2062O_0006) {
                    o_00092 = o_00092.f2060O_0002;
                }
                O_0009 o_00093 = o_00092.f2059O_0001;
                o_00093.f2060O_0002 = o_0009;
                o_00092.f2059O_0001 = o_0009;
                o_0009.f2059O_0001 = o_00093;
                o_00092.f2059O_0001.f2060O_0002 = o_00092;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void O_0005(long j) {
        O_0009 o_0009;
        this.f2066O_0003 = j;
        long j2 = this.f2066O_0003 - this.f2065O_0002;
        while (true) {
            try {
                synchronized (this.f2064O_0001) {
                    try {
                        O_0009 o_00092 = this.f2067O_0006;
                        o_0009 = o_00092.f2059O_0001;
                        if (o_0009 != o_00092 && o_0009.f2062O_0006 <= j2) {
                            o_0009.O_0003();
                        }
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                o_0009.O_0002();
            } catch (Throwable th2) {
                ((p_0034.O_0005) f2063O_0005).O_0011("EXCEPTION ", th2);
            }
        }
    }

    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(super.toString());
        O_0009 o_0009 = this.f2067O_0006;
        for (O_0009 o_00092 = o_0009.f2059O_0001; o_00092 != o_0009; o_00092 = o_00092.f2059O_0001) {
            stringBuffer.append("-->");
            stringBuffer.append(o_00092);
        }
        return stringBuffer.toString();
    }
}
