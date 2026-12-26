package p_0032;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class O_0005 extends FilterInputStream {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final long f811O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public int f812O_0002;

    public O_0005(InputStream inputStream, long j) {
        super(inputStream);
        this.f811O_0001 = j;
    }

    public final void O_0001(int i) throws IOException {
        if (i >= 0) {
            this.f812O_0002 += i;
            return;
        }
        long j = this.f812O_0002;
        long j2 = this.f811O_0001;
        if (j2 - j <= 0) {
            return;
        }
        StringBuilder sbO_0022 = p_0008.O_0001.O_0022(j2, "Failed to read all expected data, expected: ", ", but read: ");
        sbO_0022.append(this.f812O_0002);
        throw new IOException(sbO_0022.toString());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int available() {
        try { return (int) Math.max(this.f811O_0001 - ((long) this.f812O_0002), this.in.available()); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read() {
        int i;
        try { i = super.read(); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
        try { O_0001(i >= 0 ? 1 : -1); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
        return i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read(byte[] bArr, int i, int i2) {
        int i3;
        try { i3 = super.read(bArr, i, i2); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
        try { O_0001(i3); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
        return i3;
    }
}
