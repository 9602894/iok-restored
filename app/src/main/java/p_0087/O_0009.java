package p_0087;

import androidx.media3.exoplayer.dash.DashMediaSource;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Properties;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0009 extends p_0024.O_0006 {

    /* JADX INFO: renamed from: O_0028, reason: collision with root package name */
    public static final p_0034.O_0006 f1866O_0028;
    public static final ThreadLocal O_0029;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public int f1867O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final p_0027.O_0002 f1868O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final O_0021 f1869O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public final org.eclipse.jetty.http.O_0021 f1870O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public final org.eclipse.jetty.http.O_0015 f1871O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public final org.eclipse.jetty.http.O_0012 f1872O_0007;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public final O_0017 f1873O_0012;

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public volatile O_0015 f1874O_0014;

    /* JADX INFO: renamed from: O_0013, reason: collision with root package name */
    public final org.eclipse.jetty.http.O_0014 f1875O_0013;

    /* JADX INFO: renamed from: O_0004, reason: collision with root package name */
    public final org.eclipse.jetty.http.O_0012 f1876O_0004;

    /* JADX INFO: renamed from: O_0011, reason: collision with root package name */
    public final O_0022 f1877O_0011;

    /* JADX INFO: renamed from: O_0015, reason: collision with root package name */
    public volatile O_0003 f1878O_0015;

    /* JADX INFO: renamed from: O_0016, reason: collision with root package name */
    public volatile O_0006 f1879O_0016;

    /* JADX INFO: renamed from: O_0017, reason: collision with root package name */
    public volatile O_0002 f1880O_0017;

    /* JADX INFO: renamed from: O_0022, reason: collision with root package name */
    public int f1881O_0022;

    /* JADX INFO: renamed from: O_0018, reason: collision with root package name */
    public String f1882O_0018;

    /* JADX INFO: renamed from: O_0021, reason: collision with root package name */
    public boolean f1883O_0021;

    /* JADX INFO: renamed from: O_0019, reason: collision with root package name */
    public boolean f1884O_0019;

    /* JADX INFO: renamed from: O_0020, reason: collision with root package name */
    public boolean f1885O_0020;

    /* JADX INFO: renamed from: O_0025, reason: collision with root package name */
    public boolean f1886O_0025;

    /* JADX INFO: renamed from: O_0031, reason: collision with root package name */
    public boolean f1887O_0031;
    public boolean O_0040;

    /* JADX INFO: renamed from: O_0026, reason: collision with root package name */
    public boolean f1888O_0026;

    static {
        Properties properties = p_0034.O_0003.f1983O_0001;
        f1866O_0028 = p_0034.O_0003.O_0001(O_0009.class.getName());
        O_0029 = new ThreadLocal();
    }

    public O_0009(p_0027.O_0002 o_0002, p_0027.O_0001 o_0001, O_0021 o_0021) {
        super(o_0001);
        this.f1881O_0022 = -2;
        this.f1883O_0021 = false;
        this.f1884O_0019 = false;
        this.f1885O_0020 = false;
        this.f1886O_0025 = false;
        this.f1887O_0031 = false;
        this.O_0040 = false;
        this.f1888O_0026 = false;
        this.f1870O_0008 = "UTF-8".equals(org.eclipse.jetty.util.O_0021.f4495O_0001) ? new org.eclipse.jetty.http.O_0021() : new org.eclipse.jetty.http.O_0002();
        this.f1868O_0005 = o_0002;
        this.f1871O_0010 = new org.eclipse.jetty.http.O_0015(o_0002.O_0005(), o_0001, new O_0005(this, 0));
        this.f1872O_0007 = new org.eclipse.jetty.http.O_0012();
        this.f1876O_0004 = new org.eclipse.jetty.http.O_0012();
        this.f1873O_0012 = new O_0017(this);
        this.f1877O_0011 = new O_0022(this);
        org.eclipse.jetty.http.O_0014 o_0014 = new org.eclipse.jetty.http.O_0014(o_0002.O_0003(), o_0001);
        this.f1875O_0013 = o_0014;
        o_0014.f4287O_0022 = o_0021.f1944O_0007;
        this.f1869O_0009 = o_0021;
    }

    @Override // p_0024.O_0015
    public final boolean O_0002() {
        return this.f1875O_0013.O_0009() && (this.f1871O_0010.O_0005(-14) || this.O_0040);
    }

    public final void O_0005(boolean z) {
        org.eclipse.jetty.http.O_0012 o_0012 = this.f1876O_0004;
        org.eclipse.jetty.http.O_0014 o_0014 = this.f1875O_0013;
        if (!o_0014.O_0006()) {
            O_0022 o_0022 = this.f1877O_0011;
            o_0014.O_0013(o_0022.f1933O_0002, o_0022.f1934O_0003);
            try {
                if (this.f1884O_0019 && o_0022.f1933O_0002 != 100) {
                    o_0014.O_0014(false);
                }
                o_0014.O_0015(o_0012, z);
            } catch (RuntimeException e) {
                ((p_0034.O_0005) f1866O_0028).O_0015("header full: " + e, new Object[0]);
                o_0022.O_0015();
                o_0014.O_0025();
                o_0014.O_0013(TbsListener.ErrorCode.INFO_CODE_MINIQB, null);
                o_0014.O_0015(o_0012, true);
                o_0014.O_0002();
                try { throw new org.eclipse.jetty.http.O_0005(TbsListener.ErrorCode.INFO_CODE_MINIQB); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
            }
        }
        if (z) {
            o_0014.O_0002();
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [p_0102.O_0005, org.eclipse.jetty.util.component.O_0001] */
    /* JADX WARN: Type inference failed for: r1v2, types: [p_0102.O_0005, org.eclipse.jetty.util.component.O_0001] */
    public final int O_0009() {
        p_0027.O_0002 o_0002 = this.f1868O_0005;
        var r1 = o_0002.f1839O_0006;
        boolean zIsLowOnThreads = r1 != null ? ((p_0102.O_0005) r1).isLowOnThreads() : ((p_0102.O_0005) o_0002.f1838O_0003.f1942O_0008).isLowOnThreads();
        p_0024.O_0016 o_0016 = this.f1726O_0002;
        if (zIsLowOnThreads && o_0016.O_0008() == o_0002.f1844O_0007) {
            return o_0002.f1845O_0012;
        }
        return o_0016.O_0008() > 0 ? o_0016.O_0008() : o_0002.f1844O_0007;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 11581. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public void O_0008() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1158
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p_0087.O_0009.O_0008():void");
    }

    public final void O_0010() {
        this.f1871O_0010.O_0010();
        this.f1871O_0010.O_0007();
        org.eclipse.jetty.http.O_0012 o_0012 = this.f1872O_0007;
        o_0012.f4315O_0001.clear();
        o_0012.f4316O_0002.clear();
        O_0017 o_0017 = this.f1873O_0012;
        if (o_0017.f1917O_0014 == 2) {
            try {
                throw null;
            } catch (Exception e) {
                ((p_0034.O_0005) O_0017.O_0040).O_0014(e);
            }
        }
        O_0007 o_0007 = o_0017.f1907O_0001;
        synchronized (o_0007) {
            int i = o_0007.f1896O_0006;
            if (i == 1 || i == 6) {
                throw new IllegalStateException(o_0007.O_0007());
            }
            o_0007.f1896O_0006 = 0;
            o_0007.f1897O_0005 = true;
            o_0007.f1898O_0009 = false;
            o_0007.f1899O_0008 = false;
            o_0007.O_0002();
            o_0007.f1900O_0010 = DashMediaSource.DEFAULT_FALLBACK_TARGET_LIVE_OFFSET_MS;
        }
        o_0017.f1908O_0002 = true;
        o_0017.f1916O_0012 = false;
        if (o_0017.f1911O_0005 != null) {
            throw new IllegalStateException("Request in context!");
        }
        if (o_0017.f1909O_0003 != null) {
            o_0017.f1909O_0003.f2853O_0002.clear();
        }
        o_0017.f1913O_0008 = null;
        o_0017.f1911O_0005 = null;
        o_0017.f1927O_0019 = null;
        o_0017.f1918O_0013 = null;
        o_0017.f1919O_0004 = null;
        o_0017.f1920O_0011 = 0;
        o_0017.f1921O_0015 = "HTTP/1.1";
        o_0017.f1922O_0016 = null;
        o_0017.f1923O_0017 = null;
        o_0017.f1924O_0022 = null;
        o_0017.f1926O_0021 = null;
        o_0017.f1925O_0018 = "http";
        o_0017.f1928O_0020 = null;
        o_0017.f1929O_0025 = 0L;
        o_0017.f1930O_0031 = null;
        o_0017.f1917O_0014 = 0;
        this.f1875O_0013.O_0025();
        this.f1875O_0013.O_0010();
        org.eclipse.jetty.http.O_0012 o_00122 = this.f1876O_0004;
        o_00122.f4315O_0001.clear();
        o_00122.f4316O_0002.clear();
        O_0022 o_0022 = this.f1877O_0011;
        o_0022.f1933O_0002 = 200;
        o_0022.f1934O_0003 = null;
        o_0022.f1935O_0006 = null;
        o_0022.f1936O_0005 = null;
        o_0022.f1937O_0009 = null;
        o_0022.f1938O_0008 = 0;
        org.eclipse.jetty.http.O_0021 o_0021 = this.f1870O_0008;
        o_0021.f4379O_0013 = 0;
        o_0021.f4378O_0014 = 0;
        o_0021.f4377O_0012 = 0;
        o_0021.f4376O_0007 = 0;
        o_0021.f4375O_0010 = 0;
        o_0021.f4373O_0009 = 0;
        o_0021.f4372O_0005 = 0;
        o_0021.f4371O_0006 = 0;
        o_0021.f4370O_0003 = 0;
        o_0021.f4368O_0001 = org.eclipse.jetty.http.O_0021.f4367O_0011;
        o_0021.f4369O_0002 = "";
        this.f1879O_0016 = null;
        this.f1888O_0026 = false;
    }

    @Override // p_0024.O_0015
    public final void onClose() {
        ((p_0034.O_0005) f1866O_0028).O_0006("closed {}", this);
    }

    @Override // p_0024.O_0006
    public final String toString() {
        return String.format("%s,g=%s,p=%s,r=%d", super.toString(), this.f1875O_0013, this.f1871O_0010, Integer.valueOf(this.f1867O_0006));
    }
}
