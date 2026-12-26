package p_0087;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0003 extends p_0065.O_0012 {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final O_0009 f1853O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final org.eclipse.jetty.http.O_0014 f1854O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public boolean f1855O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public p_0024.O_0004 f1856O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public OutputStreamWriter f1857O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public char[] f1858O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public p_0057.O_0001 f1859O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public final /* synthetic */ O_0009 f1860O_0007;

    public O_0003(O_0009 o_0009) throws IOException {
        this.f1860O_0007 = o_0009;
        this.f1853O_0002 = o_0009;
        this.f1854O_0003 = o_0009.f1875O_0013;
    }

    @Override // p_0065.O_0012
    public final void O_0001(String str) throws IOException {
        if (this.f1855O_0006) {
            throw new IOException("Closed");
        }
        O_0009 o_0009 = this.f1860O_0007;
        if (o_0009.f1878O_0015 == null) {
            o_0009.f1878O_0015 = new O_0003(o_0009);
        }
        if (o_0009.f1879O_0016 == null) {
            o_0009.f1879O_0016 = new O_0006(o_0009);
            o_0009.f1869O_0009.getClass();
            o_0009.f1880O_0017 = new O_0002(o_0009.f1879O_0016);
        }
        O_0006 o_0006 = o_0009.f1879O_0016;
        O_0003 o_0003 = o_0006.f1861O_0001;
        o_0006.f1862O_0002 = 1;
        o_0003.getClass();
        if (o_0003.f1859O_0010 == null) {
            o_0003.f1859O_0010 = new p_0057.O_0001(512);
        }
        o_0009.f1880O_0017.print(str);
    }

    public final void O_0002() throws p_0024.O_0017 {
        long jO_0009 = this.f1853O_0002.O_0009();
        org.eclipse.jetty.http.O_0014 o_0014 = this.f1854O_0003;
        o_0014.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jO_0009 + jCurrentTimeMillis;
        p_0024.O_0008 o_0008 = o_0014.f4286O_0017;
        p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 = o_0014.f4285O_0016;
        if ((o_0008 == null || ((p_0024.O_0001) o_0008).O_0020() <= 0) && ((o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 == null || ((p_0024.O_0001) o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001).O_0020() <= 0) && !o_0014.O_0022())) {
            return;
        }
        o_0014.O_0016();
        while (jCurrentTimeMillis < j) {
            if ((o_0008 == null || ((p_0024.O_0001) o_0008).O_0020() <= 0) && (o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 == null || ((p_0024.O_0001) o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001).O_0020() <= 0)) {
                return;
            }
            p_0024.O_0016 o_0016 = o_0014.f4271O_0002;
            if (!o_0016.isOpen() || o_0016.O_0007()) {
                throw new p_0024.O_0017();
            }
            o_0014.O_0001(j - jCurrentTimeMillis);
            jCurrentTimeMillis = System.currentTimeMillis();
        }
    }

    public final void O_0003() {
        this.f1855O_0006 = false;
    }

    public final void O_0006(Object obj) {
        p_0120.O_0009 o_0009;
        if (this.f1855O_0006) {
            try { throw new IOException("Closed"); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
        }
        if (this.f1854O_0003.f4278O_0007 > 0) {
            throw new IllegalStateException("!empty");
        }
        if (obj instanceof p_0120.O_0009) {
            p_0120.O_0009 o_00092 = (p_0120.O_0009) obj;
            org.eclipse.jetty.http.O_0012 o_0012 = this.f1860O_0007.f1876O_0004;
            p_0024.O_0010 o_0010 = org.eclipse.jetty.http.O_0004.f4337O_0012;
            long jO_0002 = o_00092.O_0002();
            o_0012.getClass();
            o_0012.O_0009(o_0010, new p_0024.O_0004(org.eclipse.jetty.http.O_0012.O_0003(jO_0002)));
            o_0009 = o_00092;
            try { obj = o_00092.O_0001(); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
        } else {
            o_0009 = null;
        }
        if (obj instanceof p_0024.O_0008) {
            this.f1854O_0003.O_0011((p_0024.O_0008) obj, true);
            this.f1860O_0007.O_0005(true);
            return;
        }
        if (!(obj instanceof InputStream)) {
            throw new IllegalArgumentException("unknown content type?");
        }
        InputStream inputStream = (InputStream) obj;
        try {
            int iO_0013 = 0;
            try { iO_0013 = this.f1854O_0003.f4285O_0016.O_0013(inputStream, this.f1854O_0003.O_0020()); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
            while (iO_0013 >= 0 && !this.f1860O_0007.f1726O_0002.O_0007()) {
                this.f1854O_0003.O_0003();
                try { this.f1860O_0007.f1878O_0015.flush(); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
                try { iO_0013 = this.f1854O_0003.f4285O_0016.O_0013(inputStream, this.f1854O_0003.O_0020()); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
            }
            this.f1854O_0003.O_0003();
            try { this.f1860O_0007.f1878O_0015.flush(); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
        } finally {
            if (o_0009 != null) {
                o_0009.O_0006();
            } else {
                try { inputStream.close(); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
            }
        }
    }

    public final void O_0005(p_0024.O_0001 o_0001) {
        p_0024.O_0008 o_0008;
        org.eclipse.jetty.http.O_0014 o_0014 = this.f1854O_0003;
        if (o_0014.f4282O_0004 || o_0014.f4272O_0003 != 0 || (((o_0008 = o_0014.f4286O_0017) != null && ((p_0024.O_0001) o_0008).O_0020() > 0) || o_0014.f4328O_0025 || o_0014.f4281O_0013)) {
            throw new IllegalStateException();
        }
        o_0014.f4280O_0014 = true;
        o_0014.f4286O_0017 = o_0001;
        o_0014.f4325O_0021 = true;
        o_0014.f4272O_0003 = 3;
        long jO_0020 = o_0001.O_0020();
        o_0014.f4278O_0007 = jO_0020;
        o_0014.f4279O_0012 = jO_0020;
    }

    public final void O_0009(p_0024.O_0004 o_0004) throws IOException {
        p_0024.O_0016 o_0016;
        if (this.f1855O_0006) {
            throw new IOException("Closed");
        }
        org.eclipse.jetty.http.O_0014 o_0014 = this.f1854O_0003;
        if (!o_0014.f4271O_0002.isOpen()) {
            throw new p_0024.O_0017();
        }
        do {
            boolean zO_0022 = o_0014.O_0022();
            o_0016 = o_0014.f4271O_0002;
            O_0009 o_0009 = this.f1853O_0002;
            if (!zO_0022) {
                o_0014.O_0011(o_0004, false);
                long j = o_0014.f4279O_0012;
                if (j >= 0 && o_0014.f4278O_0007 >= j) {
                    flush();
                    close();
                } else if (o_0014.O_0022()) {
                    o_0009.O_0005(false);
                }
                while (o_0004.O_0020() > 0 && o_0016.isOpen()) {
                    o_0014.O_0001(o_0009.O_0009());
                }
                return;
            }
            o_0014.O_0001(o_0009.O_0009());
            if (this.f1855O_0006) {
                throw new IOException("Closed");
            }
        } while (o_0016.isOpen());
        throw new p_0024.O_0017();
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.f1855O_0006) {
            return;
        }
        O_0009 o_0009 = this.f1860O_0007;
        o_0009.getClass();
        if (this.f1854O_0003.O_0006()) {
            try {
                o_0009.O_0005(false);
                o_0009.f1875O_0013.O_0016();
            } catch (Exception e) {
                if (!(e instanceof p_0024.O_0017)) {
                    throw new p_0024.O_0017(e);
                }
                throw e;
            }
        } else {
            o_0009.O_0005(true);
        }
        this.f1855O_0006 = true;
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() throws p_0024.O_0017 {
        if (!this.f1854O_0003.O_0006()) {
            this.f1860O_0007.O_0005(false);
        }
        O_0002();
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        O_0009(new p_0024.O_0004(i, i2, 2, bArr));
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        O_0009(new p_0024.O_0004(bArr));
    }

    @Override // java.io.OutputStream
    public final void write(int i) throws IOException {
        p_0024.O_0004 o_0004 = this.f1856O_0005;
        if (o_0004 == null) {
            this.f1856O_0005 = new p_0024.O_0004(1);
        } else {
            o_0004.clear();
        }
        this.f1856O_0005.O_0028((byte) i);
        O_0009(this.f1856O_0005);
    }
}
