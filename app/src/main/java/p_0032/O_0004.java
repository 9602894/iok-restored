package p_0032;

import java.io.FilterInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class O_0004 extends FilterInputStream {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public int f826O_0001;

    public O_0004(O_0009 o_0009) {
        super(o_0009);
        this.f826O_0001 = Integer.MIN_VALUE;
    }

    public final long O_0001(long j) {
        int i = this.f826O_0001;
        if (i == 0) {
            return -1L;
        }
        return (i == Integer.MIN_VALUE || j <= ((long) i)) ? j : i;
    }

    public final void O_0002(long j) {
        int i = this.f826O_0001;
        if (i == Integer.MIN_VALUE || j == -1) {
            return;
        }
        this.f826O_0001 = (int) (((long) i) - j);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() {
        int i = this.f826O_0001;
        try { return i == Integer.MIN_VALUE ? super.available() : Math.min(i, super.available()); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int i) {
        super.mark(i);
        this.f826O_0001 = i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        if (O_0001(1L) == -1) {
            return -1;
        }
        int i = super.read();
        O_0002(1L);
        return i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() {
        try { super.reset(); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        this.f826O_0001 = Integer.MIN_VALUE;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j) throws IOException {
        long jO_0001 = O_0001(j);
        if (jO_0001 == -1) {
            return 0L;
        }
        long jSkip = super.skip(jO_0001);
        O_0002(jSkip);
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int iO_0001 = (int) O_0001(i2);
        if (iO_0001 == -1) {
            return -1;
        }
        int i3 = super.read(bArr, i, iO_0001);
        O_0002(i3);
        return i3;
    }
}
