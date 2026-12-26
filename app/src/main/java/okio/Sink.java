package okio;

import java.io.IOException;

import java.io.Closeable;
import java.io.Flushable;

/* JADX INFO: loaded from: classes2.dex */
public interface Sink extends Closeable, Flushable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close() throws IOException, Throwable;

    void flush() throws IOException;

    Timeout timeout() throws IOException;

    void write(Buffer buffer, long j) throws IOException;
}
