package kotlinx.coroutines;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0038 extends RuntimeException {
    private final kotlin.coroutines.O_0004 context;

    public O_0038(kotlin.coroutines.O_0004 o_0004) {
        this.context = o_0004;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public String getLocalizedMessage() {
        return this.context.toString();
    }
}
