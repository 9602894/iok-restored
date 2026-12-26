package p_0087;

import java.io.IOException;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0002 extends PrintWriter {
    public O_0002(O_0006 arg0) { super(arg0); }

    @Override // java.io.PrintWriter, java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this.lock) {
            try {
                this.out.close();
            } catch (IOException unused) {
                setError();
            }
        }
    }
}
