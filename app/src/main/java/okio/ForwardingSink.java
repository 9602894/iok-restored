package okio;

import java.io.EOFException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ForwardingSink implements Sink {
    private final Sink delegate;

    public ForwardingSink(Sink sink) {
        if (sink == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.delegate = sink;
    }

    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try { this.delegate.close(); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
    }

    public final Sink delegate() {
        return this.delegate;
    }

    @Override // okio.Sink, java.io.Flushable
    public void flush() {
        try { this.delegate.flush(); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
    }

    @Override // okio.Sink
    public Timeout timeout() {
        try { return this.delegate.timeout(); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
    }

    public String toString() {
        return getClass().getSimpleName() + "(" + this.delegate.toString() + ")";
    }

    @Override // okio.Sink
    public void write(Buffer buffer, long j) throws EOFException {
        try { this.delegate.write(buffer, j); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
    }
}
