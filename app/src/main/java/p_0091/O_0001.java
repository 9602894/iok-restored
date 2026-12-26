package p_0091;

import java.io.IOException;
import java.io.OutputStream;
import org.eclipse.jetty.util.O_0007;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0001 extends OutputStream {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f1609O_0001;

    public /* synthetic */ O_0001(int i) {
        this.f1609O_0001 = i;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        switch (this.f1609O_0001) {
            case 1:
                break;
            default:
                super.close();
                break;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        switch (this.f1609O_0001) {
            case 1:
                break;
            default:
                super.flush();
                break;
        }
    }

    public String toString() {
        switch (this.f1609O_0001) {
            case 0:
                return "ByteStreams.nullOutputStream()";
            default:
                return super.toString();
        }
    }

    @Override // java.io.OutputStream
    public final void write(int i) {
        int i2 = this.f1609O_0001;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        switch (this.f1609O_0001) {
            case 0:
                bArr.getClass();
                break;
        }
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        switch (this.f1609O_0001) {
            case 0:
                bArr.getClass();
                O_0007.O_0012(i, i2 + i, bArr.length);
                break;
        }
    }

    private final void O_0001() {
    }

    private final void O_0002() {
    }

    private final void O_0003(int i) {
    }

    private final void O_0006(int i) {
    }

    private final void O_0005(byte[] bArr) {
    }

    private final void O_0009(byte[] bArr, int i, int i2) {
    }
}
