package p_0087;

import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Properties;
import org.fourthline.cling.model.ServiceReference;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0022 implements p_0104.O_0003 {

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public static final p_0034.O_0006 f1931O_0010;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final O_0009 f1932O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public int f1933O_0002 = 200;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public String f1934O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public String f1935O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public p_0024.O_0010 f1936O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public String f1937O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public volatile int f1938O_0008;

    static {
        Properties properties = p_0034.O_0003.f1983O_0001;
        f1931O_0010 = p_0034.O_0003.O_0001(O_0022.class.getName());
    }

    public O_0022(O_0009 o_0009) {
        this.f1932O_0001 = o_0009;
    }

    @Override // p_0104.O_0003
    public final void O_0001(String str, long j) {
        O_0009 o_0009 = this.f1932O_0001;
        o_0009.getClass();
        org.eclipse.jetty.http.O_0012 o_0012 = o_0009.f1876O_0004;
        o_0012.getClass();
        o_0012.O_0009(org.eclipse.jetty.http.O_0004.f4332O_0005.O_0021(str), new p_0024.O_0004(org.eclipse.jetty.http.O_0012.O_0003(j)));
    }

    @Override // p_0065.O_0004
    public final void O_0002(String str) {
        p_0024.O_0010 o_0010;
        if (O_0012()) {
            return;
        }
        this.f1932O_0001.getClass();
        if (str == null) {
            this.f1937O_0009 = null;
            this.f1935O_0006 = null;
            this.f1936O_0005 = null;
            this.f1932O_0001.f1876O_0004.O_0010(org.eclipse.jetty.http.O_0004.f4336O_0007);
            return;
        }
        int iIndexOf = str.indexOf(59);
        if (iIndexOf <= 0) {
            this.f1935O_0006 = str;
            p_0024.O_0010 o_0010O_0011 = org.eclipse.jetty.http.O_0020.f4386O_0003.O_0011(str);
            this.f1936O_0005 = o_0010O_0011;
            String str2 = this.f1937O_0009;
            if (str2 == null) {
                if (o_0010O_0011 == null) {
                    this.f1932O_0001.f1876O_0004.O_0008(org.eclipse.jetty.http.O_0004.f4336O_0007, str);
                    return;
                } else {
                    o_0010O_0011.toString();
                    this.f1932O_0001.f1876O_0004.O_0009(org.eclipse.jetty.http.O_0004.f4336O_0007, this.f1936O_0005);
                    return;
                }
            }
            if (o_0010O_0011 == null) {
                StringBuilder sbO_0025 = p_0008.O_0001.O_0025(str, ";charset=");
                sbO_0025.append(org.eclipse.jetty.util.O_0011.O_0001(this.f1937O_0009));
                this.f1932O_0001.f1876O_0004.O_0008(org.eclipse.jetty.http.O_0004.f4336O_0007, sbO_0025.toString());
                return;
            }
            HashMap map = o_0010O_0011.f1728O_0015;
            o_0010 = map != null ? (p_0024.O_0010) map.get(str2) : null;
            if (o_0010 != null) {
                o_0010.toString();
                this.f1932O_0001.f1876O_0004.O_0009(org.eclipse.jetty.http.O_0004.f4336O_0007, o_0010);
                return;
            }
            this.f1932O_0001.f1876O_0004.O_0008(org.eclipse.jetty.http.O_0004.f4336O_0007, this.f1935O_0006 + ";charset=" + org.eclipse.jetty.util.O_0011.O_0001(this.f1937O_0009));
            return;
        }
        String strTrim = str.substring(0, iIndexOf).trim();
        this.f1935O_0006 = strTrim;
        p_0015.O_0008 o_0008 = org.eclipse.jetty.http.O_0020.f4386O_0003;
        this.f1936O_0005 = o_0008.O_0011(strTrim);
        int i = iIndexOf + 1;
        int iIndexOf2 = str.indexOf("charset=", i);
        if (iIndexOf2 < 0) {
            this.f1936O_0005 = null;
            if (this.f1937O_0009 != null) {
                StringBuilder sbO00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001 = p_0008.O_0001.O_0025(str, ";charset=");
                sbO00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001.append(org.eclipse.jetty.util.O_0011.O_0001(this.f1937O_0009));
                str = sbO00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001.toString();
            }
            this.f1932O_0001.f1876O_0004.O_0008(org.eclipse.jetty.http.O_0004.f4336O_0007, str);
            return;
        }
        int i2 = iIndexOf2 + 8;
        int iIndexOf3 = str.indexOf(32, i2);
        if (this.f1938O_0008 != 2) {
            if ((iIndexOf2 != i || iIndexOf3 >= 0) && !(iIndexOf2 == iIndexOf + 2 && iIndexOf3 < 0 && str.charAt(i) == ' ')) {
                if (iIndexOf3 > 0) {
                    this.f1937O_0009 = org.eclipse.jetty.util.O_0011.O_0002(str.substring(i2, iIndexOf3));
                    this.f1932O_0001.f1876O_0004.O_0008(org.eclipse.jetty.http.O_0004.f4336O_0007, str);
                    return;
                } else {
                    this.f1937O_0009 = org.eclipse.jetty.util.O_0011.O_0002(str.substring(i2));
                    this.f1932O_0001.f1876O_0004.O_0008(org.eclipse.jetty.http.O_0004.f4336O_0007, str);
                    return;
                }
            }
            this.f1936O_0005 = o_0008.O_0011(this.f1935O_0006);
            String strO_0002 = org.eclipse.jetty.util.O_0011.O_0002(str.substring(i2));
            this.f1937O_0009 = strO_0002;
            p_0024.O_0010 o_00102 = this.f1936O_0005;
            if (o_00102 == null) {
                this.f1932O_0001.f1876O_0004.O_0008(org.eclipse.jetty.http.O_0004.f4336O_0007, str);
                return;
            }
            HashMap map2 = o_00102.f1728O_0015;
            o_0010 = map2 != null ? (p_0024.O_0010) map2.get(strO_0002) : null;
            if (o_0010 == null) {
                this.f1932O_0001.f1876O_0004.O_0008(org.eclipse.jetty.http.O_0004.f4336O_0007, str);
                return;
            } else {
                o_0010.toString();
                this.f1932O_0001.f1876O_0004.O_0009(org.eclipse.jetty.http.O_0004.f4336O_0007, o_0010);
                return;
            }
        }
        if ((iIndexOf2 != i || iIndexOf3 >= 0) && !(iIndexOf2 == iIndexOf + 2 && iIndexOf3 < 0 && str.charAt(i) == ' ')) {
            if (iIndexOf3 < 0) {
                this.f1932O_0001.f1876O_0004.O_0008(org.eclipse.jetty.http.O_0004.f4336O_0007, str.substring(0, iIndexOf2) + ";charset=" + org.eclipse.jetty.util.O_0011.O_0001(this.f1937O_0009));
                return;
            }
            this.f1932O_0001.f1876O_0004.O_0008(org.eclipse.jetty.http.O_0004.f4336O_0007, str.substring(0, iIndexOf2) + str.substring(iIndexOf3) + ";charset=" + org.eclipse.jetty.util.O_0011.O_0001(this.f1937O_0009));
            return;
        }
        p_0024.O_0010 o_00103 = this.f1936O_0005;
        if (o_00103 == null) {
            this.f1932O_0001.f1876O_0004.O_0008(org.eclipse.jetty.http.O_0004.f4336O_0007, this.f1935O_0006 + ";charset=" + this.f1937O_0009);
            return;
        }
        String str3 = this.f1937O_0009;
        HashMap map3 = o_00103.f1728O_0015;
        o_0010 = map3 != null ? (p_0024.O_0010) map3.get(str3) : null;
        if (o_0010 != null) {
            o_0010.toString();
            this.f1932O_0001.f1876O_0004.O_0009(org.eclipse.jetty.http.O_0004.f4336O_0007, o_0010);
            return;
        }
        this.f1932O_0001.f1876O_0004.O_0008(org.eclipse.jetty.http.O_0004.f4336O_0007, this.f1935O_0006 + ";charset=" + this.f1937O_0009);
    }

    @Override // p_0104.O_0003
    public final void O_0003(int i, String str) {
        try {
            O_0003Impl(i, str);
        } catch (RuntimeException | Error e) {
            throw e;
        } catch (Throwable th) {
            throw new RuntimeException(th);
        }
    }

    private void O_0003Impl(int i, String str) throws IOException {
        Object obj;
        org.eclipse.jetty.http.O_0017 o_0017;
        org.eclipse.jetty.http.O_0017 o_00172;
        this.f1932O_0001.getClass();
        if (O_0012()) {
            ((p_0034.O_0005) f1931O_0010).O_0015("Committed before " + i + " " + str, new Object[0]);
        }
        O_0016();
        this.f1937O_0009 = null;
        O_0007("Expires", null);
        O_0007(p_0074.O_0001.HEAD_KEY_LAST_MODIFIED, null);
        O_0007("Cache-Control", null);
        O_0007("Content-Type", null);
        O_0007("Content-Length", null);
        this.f1938O_0008 = 0;
        O_0017(i, str);
        if (str == null) {
            if (i <= 507) {
                o_00172 = org.eclipse.jetty.http.O_0022.f4365O_0001[i];
            } else {
                org.eclipse.jetty.http.O_0017[] o_0017Arr = org.eclipse.jetty.http.O_0022.f4365O_0001;
                o_00172 = null;
            }
            str = o_00172 != null ? o_00172.getMessage() : Integer.toString(i);
        }
        if (i != 204 && i != 304 && i != 206 && i >= 200) {
            O_0017 o_00173 = this.f1932O_0001.f1873O_0012;
            org.eclipse.jetty.servlet.O_0008 o_0008 = o_00173.f1911O_0005;
            if (o_0008 != null) {
                o_0008.f4418O_0001.getClass();
            }
            Iterator it = this.f1932O_0001.f1868O_0005.f1838O_0003.f4504O_0001.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                org.eclipse.jetty.util.component.O_0002 o_0002 = (org.eclipse.jetty.util.component.O_0002) it.next();
                if (p_0095.O_0005.class.isInstance(o_0002.f4502O_0001)) {
                    obj = o_0002.f4502O_0001;
                    break;
                }
            }
            if (obj != null) {
                throw new ClassCastException();
            }
            O_0007("Cache-Control", "must-revalidate,no-cache,no-store");
            O_0002("text/html;charset=ISO-8859-1");
            org.eclipse.jetty.util.O_0002 o_00022 = new org.eclipse.jetty.util.O_0002();
            if (str != null) {
                str = org.eclipse.jetty.util.O_0022.O_0006(org.eclipse.jetty.util.O_0022.O_0006(org.eclipse.jetty.util.O_0022.O_0006(str, "&", "&amp;"), "<", "&lt;"), ">", "&gt;");
            }
            String strO_0008 = o_00173.O_0008();
            if (strO_0008 != null) {
                strO_0008 = org.eclipse.jetty.util.O_0022.O_0006(org.eclipse.jetty.util.O_0022.O_0006(org.eclipse.jetty.util.O_0022.O_0006(strO_0008, "&", "&amp;"), "<", "&lt;"), ">", "&gt;");
            }
            o_00022.write("<html>\n<head>\n<meta http-equiv=\"Content-Type\" content=\"text/html;charset=ISO-8859-1\"/>\n");
            o_00022.write("<title>Error ");
            o_00022.write(Integer.toString(i));
            o_00022.O_0001(1);
            byte[] bArr = o_00022.f4460O_0001;
            int i2 = o_00022.f4461O_0002;
            o_00022.f4461O_0002 = i2 + 1;
            bArr[i2] = (byte) 32;
            if (str == null) {
                if (i <= 507) {
                    o_0017 = org.eclipse.jetty.http.O_0022.f4365O_0001[i];
                } else {
                    org.eclipse.jetty.http.O_0017[] o_0017Arr2 = org.eclipse.jetty.http.O_0022.f4365O_0001;
                    o_0017 = null;
                }
                str = o_0017 != null ? o_0017.getMessage() : Integer.toString(i);
            }
            o_00022.write(str);
            o_00022.write("</title>\n</head>\n<body>\n<h2>HTTP ERROR: ");
            o_00022.write(Integer.toString(i));
            o_00022.write("</h2>\n<p>Problem accessing ");
            o_00022.write(strO_0008);
            o_00022.write(". Reason:\n<pre>    ");
            o_00022.write(str);
            o_00022.write("</pre>");
            o_00022.write("</p>\n");
            if (this.f1932O_0001.f1869O_0009.f1944O_0007) {
                o_00022.write("<hr /><i><small>Powered by Jetty:// ");
                o_00022.write(O_0021.f1940O_0013);
                o_00022.write("</small></i>");
            }
            for (int i3 = 0; i3 < 20; i3++) {
                o_00022.write("\n                                                ");
            }
            o_00022.write("\n</body>\n</html>\n");
            O_0010(o_00022.f4461O_0002);
            O_0006().write(o_00022.f4460O_0001, 0, o_00022.f4461O_0002);
            o_00022.f4460O_0001 = null;
        } else if (i != 206) {
            this.f1932O_0001.f1872O_0007.O_0010(org.eclipse.jetty.http.O_0004.f4336O_0007);
            this.f1932O_0001.f1872O_0007.O_0010(org.eclipse.jetty.http.O_0004.f4334O_0008);
            this.f1937O_0009 = null;
            this.f1935O_0006 = null;
            this.f1936O_0005 = null;
        }
        O_0004();
    }

    @Override // p_0065.O_0004
    public final p_0065.O_0012 O_0006() {
        if (this.f1938O_0008 != 0 && this.f1938O_0008 != 1) {
            throw new IllegalStateException("WRITER");
        }
        O_0009 o_0009 = this.f1932O_0001;
        if (o_0009.f1878O_0015 == null) {
            try { o_0009.f1878O_0015 = new O_0003(o_0009); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
        }
        O_0003 o_0003 = o_0009.f1878O_0015;
        this.f1938O_0008 = 1;
        return o_0003;
    }

    @Override // p_0104.O_0003
    public final void O_0005(String str, String str2) {
        O_0009 o_0009 = this.f1932O_0001;
        o_0009.getClass();
        if ("Content-Type".equalsIgnoreCase(str)) {
            O_0002(str2);
            return;
        }
        org.eclipse.jetty.http.O_0012 o_0012 = o_0009.f1876O_0004;
        o_0012.getClass();
        if (str2 != null) {
            o_0012.O_0001(org.eclipse.jetty.http.O_0004.f4332O_0005.O_0021(str), org.eclipse.jetty.http.O_0012.O_0002(str2));
        }
        if ("Content-Length".equalsIgnoreCase(str)) {
            o_0009.f1875O_0013.O_0012(Long.parseLong(str2));
        }
    }

    @Override // p_0104.O_0003
    public final void O_0009(int i) {
        try {
            O_0009Impl(i);
        } catch (RuntimeException | Error e) {
            throw e;
        } catch (Throwable th) {
            throw new RuntimeException(th);
        }
    }

    private void O_0009Impl(int i) throws IOException {
        O_0009 o_0009 = this.f1932O_0001;
        if (i == -1) {
            o_0009.f1726O_0002.close();
            return;
        }
        if (i != 102) {
            O_0003(i, null);
        } else {
            if (!o_0009.f1885O_0020 || O_0012()) {
                return;
            }
            o_0009.f1875O_0013.O_0031(102);
        }
    }

    @Override // p_0104.O_0003
    public final boolean O_0008() {
        return this.f1932O_0001.f1876O_0004.f4316O_0002.containsKey(org.eclipse.jetty.http.O_0004.f4332O_0005.O_0021(p_0074.O_0001.HEAD_KEY_LAST_MODIFIED));
    }

    @Override // p_0065.O_0004
    public final void O_0010(int i) {
        if (O_0012()) {
            return;
        }
        this.f1932O_0001.getClass();
        long j = i;
        this.f1932O_0001.f1875O_0013.O_0012(j);
        if (i > 0) {
            org.eclipse.jetty.http.O_0012 o_0012 = this.f1932O_0001.f1876O_0004;
            o_0012.getClass();
            p_0024.O_0010 o_0010O_0021 = org.eclipse.jetty.http.O_0004.f4332O_0005.O_0021("Content-Length");
            p_0024.O_0004 o_0004 = new p_0024.O_0004(32);
            p_0024.O_0012.O_0001(o_0004, j);
            o_0012.O_0009(o_0010O_0021, o_0004);
            org.eclipse.jetty.http.O_0014 o_0014 = this.f1932O_0001.f1875O_0013;
            long j2 = o_0014.f4279O_0012;
            if (j2 < 0 || o_0014.f4278O_0007 < j2) {
                return;
            }
            if (this.f1938O_0008 == 2) {
                throw null;
            }
            if (this.f1938O_0008 == 1) {
                try {
                    O_0006().close();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

    @Override // p_0104.O_0003
    public final void O_0007(String str, String str2) {
        if ("Content-Type".equalsIgnoreCase(str)) {
            O_0002(str2);
            return;
        }
        O_0009 o_0009 = this.f1932O_0001;
        o_0009.getClass();
        org.eclipse.jetty.http.O_0012 o_0012 = o_0009.f1876O_0004;
        o_0012.getClass();
        if (str2 == null) {
            o_0012.O_0010(org.eclipse.jetty.http.O_0004.f4332O_0005.O_0021(str));
        } else {
            o_0012.O_0009(org.eclipse.jetty.http.O_0004.f4332O_0005.O_0021(str), org.eclipse.jetty.http.O_0012.O_0002(str2));
        }
        if ("Content-Length".equalsIgnoreCase(str)) {
            org.eclipse.jetty.http.O_0014 o_0014 = o_0009.f1875O_0013;
            if (str2 == null) {
                o_0014.O_0012(-1L);
            } else {
                o_0014.O_0012(Long.parseLong(str2));
            }
        }
    }

    @Override // p_0065.O_0004
    public final boolean O_0012() {
        return this.f1932O_0001.f1875O_0013.O_0006();
    }

    @Override // p_0104.O_0003
    public final void O_0014(int i) {
        O_0017(i, null);
    }

    @Override // p_0104.O_0003
    public final void O_0013(String str) {
        try {
            O_0013Impl(str);
        } catch (RuntimeException | Error e) {
            throw e;
        } catch (Throwable th) {
            throw new RuntimeException(th);
        }
    }

    private void O_0013Impl(String str) throws org.eclipse.jetty.http.O_0005 {
        String strO_0022;
        int iLastIndexOf;
        org.eclipse.jetty.http.O_0021 o_0021;
        O_0009 o_0009 = this.f1932O_0001;
        o_0009.getClass();
        if (str == null) {
            throw new IllegalArgumentException();
        }
        String str2 = org.eclipse.jetty.util.O_0021.f4495O_0001;
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt != ':') {
                if ((cCharAt < 'a' || cCharAt > 'z') && ((cCharAt < 'A' || cCharAt > 'Z') && (i <= 0 || !((cCharAt >= '0' && cCharAt <= '9') || cCharAt == '.' || cCharAt == '+' || cCharAt == '-')))) {
                    break;
                }
            }
            O_0016();
            O_0007("Location", str);
            O_0017(302, null);
            O_0004();
        }
        O_0017 o_0017 = o_0009.f1873O_0012;
        StringBuilder sb = new StringBuilder(48);
        String str3 = o_0017.f1925O_0018;
        if (o_0017.f1920O_0011 <= 0) {
            if (o_0017.f1927O_0019 == null) {
                o_0017.O_0010();
            }
            if (o_0017.f1920O_0011 <= 0) {
                if (o_0017.f1927O_0019 == null || (o_0021 = o_0017.f1930O_0031) == null) {
                    p_0024.O_0016 o_0016 = o_0017.f1915O_0007;
                    o_0017.f1920O_0011 = o_0016 == null ? 0 : o_0016.getLocalPort();
                } else {
                    o_0017.f1920O_0011 = o_0021.O_0005();
                }
            }
        }
        int i2 = o_0017.f1920O_0011;
        if (i2 <= 0) {
            i2 = o_0017.f1925O_0018.equalsIgnoreCase("https") ? 443 : 80;
        }
        sb.append(str3);
        sb.append("://");
        sb.append(o_0017.O_0010());
        if (i2 > 0 && ((str3.equalsIgnoreCase("http") && i2 != 80) || (str3.equalsIgnoreCase("https") && i2 != 443))) {
            sb.append(':');
            sb.append(i2);
        }
        if (str.startsWith(ServiceReference.DELIMITER)) {
            strO_0022 = org.eclipse.jetty.util.O_0021.O_0022(str);
        } else {
            String strO_0008 = o_0009.f1873O_0012.O_0008();
            if (!strO_0008.endsWith(ServiceReference.DELIMITER)) {
                strO_0008 = (!ServiceReference.DELIMITER.equals(strO_0008) && (iLastIndexOf = strO_0008.lastIndexOf(47, strO_0008.length() + (-2))) >= 0) ? strO_0008.substring(0, iLastIndexOf + 1) : null;
            }
            strO_0022 = org.eclipse.jetty.util.O_0021.O_0022(org.eclipse.jetty.util.O_0021.O_0017(strO_0008, str));
            if (!strO_0022.startsWith(ServiceReference.DELIMITER)) {
                sb.append('/');
            }
        }
        if (strO_0022 == null) {
            throw new IllegalStateException("path cannot be above root");
        }
        sb.append(strO_0022);
        str = sb.toString();
        O_0016();
        O_0007("Location", str);
        O_0017(302, null);
        O_0004();
    }

    public final void O_0004() throws org.eclipse.jetty.http.O_0005 {
        O_0009 o_0009 = this.f1932O_0001;
        org.eclipse.jetty.http.O_0012 o_0012 = o_0009.f1876O_0004;
        org.eclipse.jetty.http.O_0014 o_0014 = o_0009.f1875O_0013;
        if (!o_0014.O_0006()) {
            O_0022 o_0022 = o_0009.f1877O_0011;
            o_0014.O_0013(o_0022.f1933O_0002, o_0022.f1934O_0003);
            try {
                o_0014.O_0015(o_0012, true);
            } catch (RuntimeException e) {
                p_0034.O_0005 o_0005 = (p_0034.O_0005) O_0009.f1866O_0028;
                o_0005.O_0015("header full: " + e, new Object[0]);
                o_0005.O_0005(e);
                o_0022.O_0015();
                o_0014.O_0025();
                o_0014.O_0013(TbsListener.ErrorCode.INFO_CODE_MINIQB, null);
                o_0014.O_0015(o_0012, true);
                o_0014.O_0002();
                throw new org.eclipse.jetty.http.O_0005(TbsListener.ErrorCode.INFO_CODE_MINIQB);
            }
        }
        o_0014.O_0002();
    }

    public final String O_0011() {
        return this.f1934O_0003;
    }

    public final void O_0015() {
        O_0016();
        O_0016();
        this.f1938O_0008 = 0;
        this.f1933O_0002 = 200;
        this.f1934O_0003 = null;
        org.eclipse.jetty.http.O_0012 o_0012 = this.f1932O_0001.f1876O_0004;
        o_0012.f4315O_0001.clear();
        o_0012.f4316O_0002.clear();
        org.eclipse.jetty.http.O_0007 o_0007O_0006 = this.f1932O_0001.f1872O_0007.O_0006(org.eclipse.jetty.http.O_0004.f4335O_0010);
        String strO_0003 = o_0007O_0006 != null ? p_0024.O_0012.O_0003(o_0007O_0006.f4304O_0002) : null;
        if (strO_0003 != null) {
            String[] strArrSplit = strO_0003.split(",");
            for (int i = 0; strArrSplit != null && i < strArrSplit.length; i++) {
                p_0024.O_0010 o_0010O_0011 = org.eclipse.jetty.http.O_0013.f4329O_0005.O_0011(strArrSplit[0].trim());
                if (o_0010O_0011 != null) {
                    int i2 = o_0010O_0011.f1727O_0011;
                    if (i2 == 1) {
                        o_0012.O_0009(org.eclipse.jetty.http.O_0004.f4335O_0010, org.eclipse.jetty.http.O_0013.f4330O_0009);
                    } else if (i2 != 5) {
                        if (i2 == 8) {
                            o_0012.O_0008(org.eclipse.jetty.http.O_0004.f4335O_0010, "TE");
                        }
                    } else if ("HTTP/1.0".equalsIgnoreCase(this.f1932O_0001.f1873O_0012.f1921O_0015)) {
                        o_0012.O_0008(org.eclipse.jetty.http.O_0004.f4335O_0010, p_0074.O_0001.HEAD_VALUE_CONNECTION_KEEP_ALIVE);
                    }
                }
            }
        }
    }

    public final void O_0016() {
        if (O_0012()) {
            throw new IllegalStateException("Committed");
        }
        org.eclipse.jetty.http.O_0014 o_0014 = this.f1932O_0001.f1875O_0013;
        if (o_0014.f4272O_0003 >= 3) {
            throw new IllegalStateException("Flushed");
        }
        o_0014.f4280O_0014 = false;
        o_0014.f4283O_0011 = null;
        o_0014.f4278O_0007 = 0L;
        o_0014.f4279O_0012 = -3L;
        o_0014.f4286O_0017 = null;
        p_0024.O_0008 o_0008 = o_0014.f4285O_0016;
        if (o_0008 != null) {
            o_0008.clear();
        }
    }

    public final void O_0017(int i, String str) {
        if (i <= 0) {
            throw new IllegalArgumentException();
        }
        this.f1932O_0001.getClass();
        this.f1933O_0002 = i;
        this.f1934O_0003 = str;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HTTP/1.1 ");
        sb.append(this.f1933O_0002);
        sb.append(" ");
        String str = this.f1934O_0003;
        if (str == null) {
            str = "";
        }
        sb.append(str);
        sb.append(System.getProperty("line.separator"));
        sb.append(this.f1932O_0001.f1876O_0004.toString());
        return sb.toString();
    }
}
