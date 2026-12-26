package okio;

import java.io.IOException;

import java.io.Closeable;

/* JADX INFO: loaded from: classes2.dex */
public interface Source extends Closeable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close() throws IOException;

    long read(Buffer buffer, long j) throws IOException;

    Timeout timeout() throws IOException;
}
