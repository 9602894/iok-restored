package p_0032;

import p_0020.O_0026;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
public final class O_0009 extends InputStream {

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public static final ArrayDeque f813O_0003;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public O_0026 f814O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public IOException f815O_0002;

    static {
        char[] cArr = O_0016.f831O_0001;
        f813O_0003 = new ArrayDeque(0);
    }

    public final void O_0001() {
        this.f815O_0002 = null;
        this.f814O_0001 = null;
        ArrayDeque arrayDeque = f813O_0003;
        synchronized (arrayDeque) {
            arrayDeque.offer(this);
        }
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.f814O_0001.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f814O_0001.close();
    }

    @Override // java.io.InputStream
    public final void mark(int i) {
        this.f814O_0001.mark(i);
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        this.f814O_0001.getClass();
        return true;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        try {
            return this.f814O_0001.read();
        } catch (IOException e) {
            this.f815O_0002 = e;
            throw e;
        }
    }

    @Override // java.io.InputStream
    public final synchronized void reset() {
        this.f814O_0001.reset();
    }

    @Override // java.io.InputStream
    public final long skip(long j) throws IOException {
        try {
            return this.f814O_0001.skip(j);
        } catch (IOException e) {
            this.f815O_0002 = e;
            throw e;
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        try {
            return this.f814O_0001.read(bArr);
        } catch (IOException e) {
            this.f815O_0002 = e;
            throw e;
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        try {
            return this.f814O_0001.read(bArr, i, i2);
        } catch (IOException e) {
            this.f815O_0002 = e;
            throw e;
        }
    }
}
