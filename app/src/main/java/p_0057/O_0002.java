package p_0057;

import com.facebook.crypto.cipher.NativeGCMCipher;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class O_0002 extends InputStream {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final O_0006 f854O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final NativeGCMCipher f855O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public byte[] f856O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public boolean f857O_0006 = false;

    public O_0002(ByteArrayInputStream byteArrayInputStream, NativeGCMCipher nativeGCMCipher, int i) {
        this.f854O_0001 = new O_0006(byteArrayInputStream, i);
        this.f855O_0002 = nativeGCMCipher;
    }

    public final void O_0001() throws p_0083.O_0002 {
        NativeGCMCipher nativeGCMCipher = this.f855O_0002;
        if (this.f857O_0006) {
            return;
        }
        this.f857O_0006 = true;
        try {
            O_0006 o_0006 = this.f854O_0001;
            if (o_0006.f866O_0003 != o_0006.f865O_0002) {
                throw new IOException("Not enough tail data");
            }
            byte[] bArr = o_0006.f864O_0001;
            nativeGCMCipher.O_0001(bArr, bArr.length);
            nativeGCMCipher.O_0003();
        } catch (Throwable th) {
            nativeGCMCipher.O_0003();
            try { throw th; } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        }
    }

    @Override // java.io.InputStream
    public final int available() {
        try { return this.f854O_0001.available(); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        O_0006 o_0006 = this.f854O_0001;
        try {
            O_0001();
        } finally {
            o_0006.close();
        }
    }

    @Override // java.io.InputStream
    public final void mark(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    @Override // java.io.InputStream
    public final int read() {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.InputStream
    public final synchronized void reset() {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.InputStream
    public final long skip(long j) throws IOException {
        if (this.f856O_0003 == null) {
            this.f856O_0003 = new byte[256];
        }
        long j2 = 0;
        while (j > 0) {
            int i = read(this.f856O_0003, 0, (int) Math.min(j, 256L));
            if (i < 0) {
                break;
            }
            long j3 = i;
            j2 += j3;
            j -= j3;
        }
        if (j2 == 0) {
            return -1L;
        }
        return j2;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) {
        try { return read(bArr, 0, bArr.length); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = i + i2;
        if (bArr.length >= i3) {
            int i4 = this.f854O_0001.read(bArr, i, i2);
            if (i4 == -1) {
                O_0001();
                return -1;
            }
            return this.f855O_0002.O_0010(bArr, i, i4, bArr, i);
        }
        throw new ArrayIndexOutOfBoundsException(i3);
    }
}
