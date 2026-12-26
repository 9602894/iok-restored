package p_0020;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class O_0026 extends FilterInputStream {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public volatile byte[] f628O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public int f629O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public int f630O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public int f631O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public int f632O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final p_0016.O_0008 f633O_0009;

    public O_0026(InputStream inputStream, p_0016.O_0008 o_0008) {
        super(inputStream);
        this.f631O_0006 = -1;
        this.f633O_0009 = o_0008;
        this.f628O_0001 = (byte[]) o_0008.O_0006(65536, byte[].class);
    }

    public static void O_0003() throws IOException {
        throw new IOException("BufferedInputStream is closed");
    }

    public final int O_0001(InputStream inputStream, byte[] bArr) throws IOException {
        int i = this.f631O_0006;
        if (i != -1) {
            int i2 = this.f632O_0005 - i;
            int i3 = this.f630O_0003;
            if (i2 < i3) {
                if (i == 0 && i3 > bArr.length && this.f629O_0002 == bArr.length) {
                    int length = bArr.length * 2;
                    if (length <= i3) {
                        i3 = length;
                    }
                    byte[] bArr2 = (byte[]) this.f633O_0009.O_0006(i3, byte[].class);
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    this.f628O_0001 = bArr2;
                    this.f633O_0009.O_0010(bArr);
                    bArr = bArr2;
                } else if (i > 0) {
                    System.arraycopy(bArr, i, bArr, 0, bArr.length - i);
                }
                int i4 = this.f632O_0005 - this.f631O_0006;
                this.f632O_0005 = i4;
                this.f631O_0006 = 0;
                this.f629O_0002 = 0;
                int i5 = inputStream.read(bArr, i4, bArr.length - i4);
                int i6 = this.f632O_0005;
                if (i5 > 0) {
                    i6 += i5;
                }
                this.f629O_0002 = i6;
                return i5;
            }
        }
        int i7 = inputStream.read(bArr);
        if (i7 > 0) {
            this.f631O_0006 = -1;
            this.f632O_0005 = 0;
            this.f629O_0002 = i7;
        }
        return i7;
    }

    public final synchronized void O_0002() {
        if (this.f628O_0001 != null) {
            this.f633O_0009.O_0010(this.f628O_0001);
            this.f628O_0001 = null;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int available() {
        InputStream inputStream;
        inputStream = this.in;
        if (this.f628O_0001 == null || inputStream == null) {
            try { O_0003(); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
            throw null;
        }
        try { return (this.f629O_0002 - this.f632O_0005) + inputStream.available(); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.f628O_0001 != null) {
            this.f633O_0009.O_0010(this.f628O_0001);
            this.f628O_0001 = null;
        }
        InputStream inputStream = this.in;
        this.in = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int i) {
        this.f630O_0003 = Math.max(this.f630O_0003, i);
        this.f631O_0006 = this.f632O_0005;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return true;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read() throws IOException {
        byte[] bArr = this.f628O_0001;
        InputStream inputStream = this.in;
        if (bArr == null || inputStream == null) {
            try { O_0003(); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
            throw null;
        }
        if (this.f632O_0005 >= this.f629O_0002 && O_0001(inputStream, bArr) == -1) {
            return -1;
        }
        if (bArr != this.f628O_0001 && (bArr = this.f628O_0001) == null) {
            try { O_0003(); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
            throw null;
        }
        int i = this.f629O_0002;
        int i2 = this.f632O_0005;
        if (i - i2 <= 0) {
            return -1;
        }
        this.f632O_0005 = i2 + 1;
        return bArr[i2] & 255;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() {
        if (this.f628O_0001 == null) {
            try { throw new IOException("Stream is closed"); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        }
        int i = this.f631O_0006;
        if (-1 == i) {
            try { throw new O_0040("Mark has been invalidated, pos: " + this.f632O_0005 + " markLimit: " + this.f630O_0003); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        }
        this.f632O_0005 = i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized long skip(long j) throws IOException {
        if (j < 1) {
            return 0L;
        }
        byte[] bArr = this.f628O_0001;
        if (bArr == null) {
            try { O_0003(); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
            throw null;
        }
        InputStream inputStream = this.in;
        if (inputStream == null) {
            try { O_0003(); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
            throw null;
        }
        int i = this.f629O_0002;
        int i2 = this.f632O_0005;
        if (i - i2 >= j) {
            this.f632O_0005 = (int) (((long) i2) + j);
            return j;
        }
        long j2 = ((long) i) - ((long) i2);
        this.f632O_0005 = i;
        if (this.f631O_0006 == -1 || j > this.f630O_0003) {
            long jSkip = 0;
            try { jSkip = inputStream.skip(j - j2); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
            if (jSkip > 0) {
                this.f631O_0006 = -1;
            }
            return j2 + jSkip;
        }
        if (O_0001(inputStream, bArr) == -1) {
            return j2;
        }
        int i3 = this.f629O_0002;
        int i4 = this.f632O_0005;
        if (i3 - i4 >= j - j2) {
            this.f632O_0005 = (int) ((((long) i4) + j) - j2);
            return j;
        }
        long j3 = (j2 + ((long) i3)) - ((long) i4);
        this.f632O_0005 = i3;
        return j3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read(byte[] bArr, int i, int i2) throws IOException {
        int i3;
        int i4;
        byte[] bArr2 = this.f628O_0001;
        if (bArr2 == null) {
            try { O_0003(); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
            throw null;
        }
        if (i2 == 0) {
            return 0;
        }
        InputStream inputStream = this.in;
        if (inputStream != null) {
            int i5 = this.f632O_0005;
            int i6 = this.f629O_0002;
            if (i5 < i6) {
                int i7 = i6 - i5;
                if (i7 >= i2) {
                    i7 = i2;
                }
                System.arraycopy(bArr2, i5, bArr, i, i7);
                this.f632O_0005 += i7;
                if (i7 == i2 || inputStream.available() == 0) {
                    return i7;
                }
                i += i7;
                i3 = i2 - i7;
            } else {
                i3 = i2;
            }
            while (true) {
                if (this.f631O_0006 == -1 && i3 >= bArr2.length) {
                    try { i4 = inputStream.read(bArr, i, i3); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
                    if (i4 == -1) {
                        return i3 != i2 ? i2 - i3 : -1;
                    }
                } else {
                    if (O_0001(inputStream, bArr2) == -1) {
                        return i3 != i2 ? i2 - i3 : -1;
                    }
                    if (bArr2 != this.f628O_0001 && (bArr2 = this.f628O_0001) == null) {
                        try { O_0003(); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
                        throw null;
                    }
                    int i8 = this.f629O_0002;
                    int i9 = this.f632O_0005;
                    i4 = i8 - i9;
                    if (i4 >= i3) {
                        i4 = i3;
                    }
                    System.arraycopy(bArr2, i9, bArr, i, i4);
                    this.f632O_0005 += i4;
                }
                i3 -= i4;
                if (i3 == 0) {
                    return i2;
                }
                if (inputStream.available() == 0) {
                    return i2 - i3;
                }
                i += i4;
            }
        } else {
            try { O_0003(); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
            throw null;
        }
    }
}
