package p_0087;

import androidx.media3.exoplayer.dash.DashMediaSource;
import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Locale;
import java.util.Properties;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0017 implements p_0104.O_0002 {
    public static final p_0034.O_0006 O_0040;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final O_0007 f1907O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public boolean f1908O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public volatile com.bumptech.glide.O_0009 f1909O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final O_0009 f1910O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public org.eclipse.jetty.servlet.O_0008 f1911O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public boolean f1912O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public String f1913O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public p_0065.O_0006 f1914O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public final p_0024.O_0016 f1915O_0007;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public boolean f1916O_0012;

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public int f1917O_0014;

    /* JADX INFO: renamed from: O_0013, reason: collision with root package name */
    public String f1918O_0013;

    /* JADX INFO: renamed from: O_0004, reason: collision with root package name */
    public String f1919O_0004;

    /* JADX INFO: renamed from: O_0011, reason: collision with root package name */
    public int f1920O_0011;

    /* JADX INFO: renamed from: O_0015, reason: collision with root package name */
    public String f1921O_0015;

    /* JADX INFO: renamed from: O_0016, reason: collision with root package name */
    public String f1922O_0016;

    /* JADX INFO: renamed from: O_0017, reason: collision with root package name */
    public String f1923O_0017;

    /* JADX INFO: renamed from: O_0022, reason: collision with root package name */
    public String f1924O_0022;

    /* JADX INFO: renamed from: O_0018, reason: collision with root package name */
    public String f1925O_0018;

    /* JADX INFO: renamed from: O_0021, reason: collision with root package name */
    public O_0031 f1926O_0021;

    /* JADX INFO: renamed from: O_0019, reason: collision with root package name */
    public String f1927O_0019;

    /* JADX INFO: renamed from: O_0020, reason: collision with root package name */
    public String f1928O_0020;

    /* JADX INFO: renamed from: O_0025, reason: collision with root package name */
    public long f1929O_0025;

    /* JADX INFO: renamed from: O_0031, reason: collision with root package name */
    public org.eclipse.jetty.http.O_0021 f1930O_0031;

    static {
        Properties properties = p_0034.O_0003.f1983O_0001;
        O_0040 = p_0034.O_0003.O_0001(O_0017.class.getName());
        Collections.singleton(Locale.getDefault());
    }

    public O_0017(O_0009 o_0009) {
        O_0007 o_0007 = new O_0007();
        o_0007.f1900O_0010 = DashMediaSource.DEFAULT_FALLBACK_TARGET_LIVE_OFFSET_MS;
        o_0007.f1896O_0006 = 0;
        o_0007.f1897O_0005 = true;
        this.f1907O_0001 = o_0007;
        this.f1908O_0002 = true;
        this.f1916O_0012 = false;
        this.f1917O_0014 = 0;
        this.f1921O_0015 = "HTTP/1.1";
        this.f1925O_0018 = "http";
        this.f1910O_0006 = o_0009;
        synchronized (o_0007) {
            o_0007.f1893O_0001 = o_0009;
        }
        this.f1915O_0007 = o_0009.f1726O_0002;
        o_0009.f1868O_0005.getClass();
    }

    public final O_0007 O_0001() {
        boolean z;
        O_0007 o_0007 = this.f1907O_0001;
        synchronized (o_0007) {
            z = o_0007.f1897O_0005;
        }
        if (!z || o_0007.O_0014()) {
            return o_0007;
        }
        throw new IllegalStateException(o_0007.O_0007());
    }

    public final O_0007 O_0002() {
        return this.f1907O_0001;
    }

    public final Object O_0003(String str) {
        if ("org.eclipse.jetty.io.EndPoint.maxIdleTime".equalsIgnoreCase(str)) {
            return new Long(this.f1910O_0006.f1726O_0002.O_0008());
        }
        Object obj = this.f1909O_0003 == null ? null : this.f1909O_0003.f2853O_0002.get(str);
        return (obj == null && "org.eclipse.jetty.continuation".equals(str)) ? this.f1907O_0001 : obj;
    }

    public final O_0015 O_0006() {
        int i = this.f1917O_0014;
        if (i != 0 && i != 1) {
            throw new IllegalStateException("READER");
        }
        this.f1917O_0014 = 1;
        O_0009 o_0009 = this.f1910O_0006;
        if (o_0009.f1884O_0019) {
            if (o_0009.f1871O_0010.O_0002() == null || ((p_0024.O_0001) o_0009.f1871O_0010.O_0002()).O_0020() < 2) {
                if (o_0009.f1875O_0013.O_0006()) {
                    throw new IllegalStateException("Committed before 100 Continues");
                }
                o_0009.f1875O_0013.O_0031(100);
            }
            o_0009.f1884O_0019 = false;
        }
        if (o_0009.f1874O_0014 == null) {
            o_0009.f1874O_0014 = new O_0015(o_0009);
        }
        return o_0009.f1874O_0014;
    }

    public final String O_0005() {
        return this.f1918O_0013;
    }

    public final String O_0009() {
        org.eclipse.jetty.http.O_0021 o_0021;
        if (this.f1923O_0017 == null && (o_0021 = this.f1930O_0031) != null) {
            String str = this.f1922O_0016;
            if (str == null) {
                this.f1923O_0017 = o_0021.O_0009();
            } else {
                int i = o_0021.f4377O_0012;
                int i2 = o_0021.f4378O_0014;
                this.f1923O_0017 = i == i2 ? null : org.eclipse.jetty.util.O_0022.O_0005(str, o_0021.f4368O_0001, i + 1, (i2 - i) - 1);
            }
        }
        return this.f1923O_0017;
    }

    public final String O_0008() {
        org.eclipse.jetty.http.O_0021 o_0021;
        if (this.f1924O_0022 == null && (o_0021 = this.f1930O_0031) != null) {
            this.f1924O_0022 = o_0021.O_0006();
        }
        return this.f1924O_0022;
    }

    public final String O_0010() {
        String str = this.f1927O_0019;
        if (str != null) {
            return str;
        }
        org.eclipse.jetty.http.O_0021 o_0021 = this.f1930O_0031;
        if (o_0021 == null) {
            throw new IllegalStateException("No uri");
        }
        this.f1927O_0019 = o_0021.O_0003();
        this.f1920O_0011 = this.f1930O_0031.O_0005();
        String str2 = this.f1927O_0019;
        if (str2 != null) {
            return str2;
        }
        org.eclipse.jetty.http.O_0007 o_0007O_0006 = this.f1910O_0006.f1872O_0007.O_0006(org.eclipse.jetty.http.O_0004.f4333O_0009);
        String str3 = null;
        p_0024.O_0008 o_0008 = o_0007O_0006 == null ? null : o_0007O_0006.f4304O_0002;
        if (o_0008 == null) {
            if (this.f1910O_0006 != null) {
                p_0024.O_0016 o_0016 = this.f1915O_0007;
                if (o_0016 != null) {
                    String strO_0009 = o_0016.O_0009();
                    if (strO_0009 != null && strO_0009.indexOf(58) >= 0) {
                        strO_0009 = p_0008.O_0001.O_0014("[", strO_0009, "]");
                    }
                    str3 = strO_0009;
                }
                this.f1927O_0019 = str3;
                p_0024.O_0016 o00000OOoOOO00O00o0ooooooooO000ooooO0001 = this.f1915O_0007;
                this.f1920O_0011 = o00000OOoOOO00O00o0ooooooooO000ooooO0001 != null ? o00000OOoOOO00O00o0ooooooooO000ooooO0001.getLocalPort() : 0;
                String str4 = this.f1927O_0019;
                if (str4 != null && !"0.0.0.0".equals(str4)) {
                    return this.f1927O_0019;
                }
            }
            try {
                this.f1927O_0019 = InetAddress.getLocalHost().getHostAddress();
            } catch (UnknownHostException e) {
                ((p_0034.O_0005) O_0040).O_0014(e);
            }
            return this.f1927O_0019;
        }
        p_0024.O_0001 o_0001 = (p_0024.O_0001) o_0008;
        int i = o_0001.f1711O_0006;
        while (true) {
            int i2 = i - 1;
            if (i <= o_0001.f1710O_0003) {
                break;
            }
            char cO_0008 = (char) (o_0008.O_0008(i2) & 255);
            if (cO_0008 == ':') {
                int i3 = o_0001.f1710O_0003;
                this.f1927O_0019 = p_0024.O_0012.O_0003(o_0008.O_0005(i3, i2 - i3));
                try {
                    try {
                        this.f1920O_0011 = p_0024.O_0012.O_0006(o_0008.O_0005(i, (((p_0024.O_0001) o_0008).f1711O_0006 - i2) - 1));
                    } catch (IOException e2) {
                        throw new RuntimeException(e2);
                    }
                } catch (NumberFormatException unused) {
                    O_0009 o_0009 = this.f1910O_0006;
                    if (o_0009 != null) {
                        o_0009.f1875O_0013.O_0007(TbsListener.ErrorCode.INFO_CODE_BASE, "Bad Host header");
                    }
                }
                return this.f1927O_0019;
            }
            if (cO_0008 == ']') {
                break;
            }
            i = i2;
        }
        if (this.f1927O_0019 == null || this.f1920O_0011 < 0) {
            this.f1927O_0019 = p_0024.O_0012.O_0003(o_0008);
            this.f1920O_0011 = 0;
        }
        return this.f1927O_0019;
    }

    public final String O_0007() {
        if (this.f1928O_0020 == null) {
            this.f1928O_0020 = "";
        }
        return this.f1928O_0020;
    }

    public final boolean O_0012() {
        return this.f1907O_0001.O_0014();
    }

    public final void O_0014(Object obj, String str) {
        if (this.f1909O_0003 != null) {
            this.f1909O_0003.f2853O_0002.get(str);
        }
        if (str.startsWith("org.eclipse.jetty.")) {
            if ("org.eclipse.jetty.server.Request.queryEncoding".equals(str)) {
                this.f1922O_0016 = obj == null ? null : obj.toString();
                this.f1923O_0017 = null;
            } else if ("org.eclipse.jetty.server.sendContent".equals(str)) {
                try {
                    ((O_0003) this.f1910O_0006.f1877O_0011.O_0006()).O_0006(obj);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            } else if ("org.eclipse.jetty.server.ResponseBuffer".equals(str)) {
                try {
                    ByteBuffer byteBuffer = (ByteBuffer) obj;
                    synchronized (byteBuffer) {
                        try {
                            ((O_0003) this.f1910O_0006.f1877O_0011.O_0006()).O_0005(byteBuffer.isDirect() ? new p_0106.O_0003(byteBuffer) : new p_0106.O_0006(byteBuffer));
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } catch (IOException e2) {
                    throw new RuntimeException(e2);
                }
            } else if ("org.eclipse.jetty.io.EndPoint.maxIdleTime".equalsIgnoreCase(str)) {
                try {
                    this.f1910O_0006.f1726O_0002.O_0001(Integer.valueOf(obj.toString()).intValue());
                } catch (IOException e3) {
                    throw new RuntimeException(e3);
                }
            }
        }
        if (this.f1909O_0003 == null) {
            this.f1909O_0003 = new com.bumptech.glide.O_0009(1);
        }
        this.f1909O_0003.O_0001(obj, str);
    }

    public final void O_0013(boolean z) {
        this.f1916O_0012 = z;
    }

    public final void O_0004(String str) {
        this.f1919O_0004 = str;
    }

    public final void O_0011() {
        this.f1924O_0022 = "";
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f1916O_0012 ? "[" : "(");
        sb.append(this.f1918O_0013);
        sb.append(" ");
        sb.append(this.f1930O_0031);
        sb.append(this.f1916O_0012 ? "]@" : ")@");
        sb.append(hashCode());
        sb.append(" ");
        sb.append(super.toString());
        return sb.toString();
    }
}
