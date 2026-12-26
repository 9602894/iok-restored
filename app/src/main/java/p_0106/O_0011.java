package p_0106;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0011 implements p_0024.O_0005 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ O_0015 f1818O_0001;

    public O_0011(O_0015 o_0015) {
        this.f1818O_0001 = o_0015;
    }

    @Override // p_0024.O_0016
    public final void O_0001(int i) {
        this.f1818O_0001.f1831O_0011.O_0001(i);
    }

    @Override // p_0024.O_0016
    public final int O_0002(p_0024.O_0008 o_0008) {
        p_0024.O_0001 o_0001 = (p_0024.O_0001) o_0008;
        int iO_0020 = o_0001.O_0020();
        this.f1818O_0001.O_0009(o_0001, null);
        int iO_00202 = o_0001.O_0020() - iO_0020;
        if (iO_00202 == 0 && O_0012()) {
            return -1;
        }
        return iO_00202;
    }

    @Override // p_0024.O_0016
    public final void O_0003() {
        O_0015 o_0015 = this.f1818O_0001;
        ((p_0034.O_0005) o_0015.f1821O_0006).O_0006("{} ssl endp.ishut!", o_0015.f1823O_0009);
    }

    @Override // p_0024.O_0016
    public final boolean O_0006(long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = j > 0 ? j + jCurrentTimeMillis : Long.MAX_VALUE;
        while (jCurrentTimeMillis < j2) {
            O_0015 o_0015 = this.f1818O_0001;
            if (o_0015.O_0009(null, null)) {
                break;
            }
            o_0015.f1726O_0002.O_0006(j2 - jCurrentTimeMillis);
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        return jCurrentTimeMillis < j2;
    }

    @Override // p_0024.O_0016
    public final boolean O_0005() {
        return false;
    }

    @Override // p_0024.O_0016
    public final String O_0009() {
        return this.f1818O_0001.f1831O_0011.O_0009();
    }

    @Override // p_0024.O_0016
    public final int O_0008() {
        return this.f1818O_0001.f1831O_0011.O_0008();
    }

    @Override // p_0024.O_0005
    public final void O_0010(p_0087.O_0010 o_0010) {
        this.f1818O_0001.f1831O_0011.O_0010(o_0010);
    }

    @Override // p_0024.O_0016
    public final boolean O_0007() {
        boolean z;
        synchronized (this.f1818O_0001) {
            try {
                z = this.f1818O_0001.f1835O_0022 || !isOpen() || this.f1818O_0001.f1822O_0005.isOutboundDone();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // p_0024.O_0016
    public final boolean O_0012() {
        boolean z;
        O_0006 o_0006;
        O_0006 o_00062;
        synchronized (this.f1818O_0001) {
            try {
                z = this.f1818O_0001.f1726O_0002.O_0012() && ((o_0006 = this.f1818O_0001.f1829O_0013) == null || !o_0006.O_0021()) && ((o_00062 = this.f1818O_0001.f1828O_0014) == null || !o_00062.O_0021());
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // p_0024.O_0005
    public final void O_0014() {
        this.f1818O_0001.f1831O_0011.O_0014();
    }

    @Override // p_0024.O_0016
    public final void O_0013() {
        synchronized (this.f1818O_0001) {
            try {
                O_0015 o_0015 = this.f1818O_0001;
                ((p_0034.O_0005) o_0015.f1821O_0006).O_0006("{} ssl endp.oshut {}", o_0015.f1823O_0009, this);
                O_0015 o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01 = this.f1818O_0001;
                o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01.f1835O_0022 = true;
                o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01.f1822O_0005.closeOutbound();
            } catch (Exception e) {
                try { throw new IOException(e); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
            }
        }
        flush();
    }

    @Override // p_0024.O_0005
    public final boolean O_0004() {
        return this.f1818O_0001.f1836O_0018.getAndSet(false);
    }

    @Override // p_0024.O_0016
    public final boolean O_0011(long j) {
        return this.f1818O_0001.f1726O_0002.O_0011(j);
    }

    @Override // p_0024.O_0011
    public final p_0024.O_0015 O_0015() {
        return this.f1818O_0001.f1824O_0008;
    }

    @Override // p_0024.O_0016
    public final int O_0016(p_0024.O_0008 o_0008, p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001) {
        if (o_0008 != null && ((p_0024.O_0001) o_0008).O_0021()) {
            return O_0019(o_0008);
        }
        if (o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 == null || !((p_0024.O_0001) o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001).O_0021()) {
            return 0;
        }
        return O_0019(o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001);
    }

    @Override // p_0024.O_0016
    public final String O_0017() {
        return this.f1818O_0001.f1831O_0011.O_0017();
    }

    @Override // p_0024.O_0005
    public final void O_0022(p_0087.O_0010 o_0010, long j) {
        this.f1818O_0001.f1831O_0011.O_0022(o_0010, j);
    }

    @Override // p_0024.O_0005
    public final void O_0018() {
        this.f1818O_0001.f1831O_0011.O_0018();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p_0024.O_0011
    public final void O_0021(p_0024.O_0006 o_0006) {
        this.f1818O_0001.f1824O_0008 = (O_0001) o_0006;
    }

    @Override // p_0024.O_0016
    public final int O_0019(p_0024.O_0008 o_0008) {
        p_0024.O_0001 o_0001 = (p_0024.O_0001) o_0008;
        int iO_0020 = o_0001.O_0020();
        this.f1818O_0001.O_0009(null, o_0001);
        return iO_0020 - o_0001.O_0020();
    }

    @Override // p_0024.O_0016
    public final void close() {
        O_0015 o_0015 = this.f1818O_0001;
        ((p_0034.O_0005) o_0015.f1821O_0006).O_0006("{} ssl endp.close", o_0015.f1823O_0009);
        o_0015.f1726O_0002.close();
    }

    @Override // p_0024.O_0016
    public final void flush() {
        this.f1818O_0001.O_0009(null, null);
    }

    @Override // p_0024.O_0016
    public final int getLocalPort() {
        return this.f1818O_0001.f1831O_0011.getLocalPort();
    }

    @Override // p_0024.O_0016
    public final Object getTransport() {
        return this.f1818O_0001.f1726O_0002;
    }

    @Override // p_0024.O_0016
    public final boolean isOpen() {
        return this.f1818O_0001.f1726O_0002.isOpen();
    }

    public final String toString() {
        O_0015 o_0015 = this.f1818O_0001;
        O_0006 o_0006 = o_0015.f1828O_0014;
        O_0006 o_00062 = o_0015.f1830O_0004;
        O_0006 o_00063 = o_0015.f1829O_0013;
        return String.format("SSL %s i/o/u=%d/%d/%d ishut=%b oshut=%b {%s}", o_0015.f1822O_0005.getHandshakeStatus(), Integer.valueOf(o_0006 == null ? -1 : o_0006.O_0020()), Integer.valueOf(o_00062 == null ? -1 : o_00062.O_0020()), Integer.valueOf(o_00063 != null ? o_00063.O_0020() : -1), Boolean.valueOf(o_0015.f1834O_0017), Boolean.valueOf(o_0015.f1835O_0022), o_0015.f1824O_0008);
    }
}
