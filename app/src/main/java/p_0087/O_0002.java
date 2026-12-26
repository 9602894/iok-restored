package p_0087;

import java.io.IOException;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0002 extends PrintWriter {
    @Override // java.io.PrintWriter, java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (((PrintWriter) this).lock) {
            try {
                ((PrintWriter) this).out.close();
            } catch (IOException unused) {
                setError();
            }
        }
    }
}
