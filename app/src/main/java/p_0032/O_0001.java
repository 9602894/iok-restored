package p_0032;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class O_0001 extends InputStream {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final ByteBuffer f804O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public int f805O_0002 = -1;

    public O_0001(ByteBuffer byteBuffer) {
        this.f804O_0001 = byteBuffer;
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.f804O_0001.remaining();
    }

    @Override // java.io.InputStream
    public final synchronized void mark(int i) {
        this.f805O_0002 = this.f804O_0001.position();
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public final int read() {
        ByteBuffer byteBuffer = this.f804O_0001;
        if (byteBuffer.hasRemaining()) {
            return byteBuffer.get() & 255;
        }
        return -1;
    }

    @Override // java.io.InputStream
    public final synchronized void reset() {
        int i = this.f805O_0002;
        if (i == -1) {
            try { throw new IOException("Cannot reset to unset mark position"); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
        }
        this.f804O_0001.position(i);
    }

    @Override // java.io.InputStream
    public final long skip(long j) {
        ByteBuffer byteBuffer = this.f804O_0001;
        if (!byteBuffer.hasRemaining()) {
            return -1L;
        }
        long jMin = Math.min(j, byteBuffer.remaining());
        byteBuffer.position((int) (((long) byteBuffer.position()) + jMin));
        return jMin;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        ByteBuffer byteBuffer = this.f804O_0001;
        if (!byteBuffer.hasRemaining()) {
            return -1;
        }
        int iMin = Math.min(i2, byteBuffer.remaining());
        byteBuffer.get(bArr, i, iMin);
        return iMin;
    }
}
