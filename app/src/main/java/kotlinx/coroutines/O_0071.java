package kotlinx.coroutines;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0071 extends CancellationException {
    public final transient O_0051 job;

    public O_0071(String str, Throwable th, O_0051 o_0051) {
        super(str);
        this.job = o_0051;
        if (th != null) {
            initCause(th);
        }
    }

    public O_0071 createCopy() {
        return null;
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof O_0071) {
                O_0071 o_0071 = (O_0071) obj;
                if (!kotlin.jvm.internal.O_0007.O_0001(o_0071.getMessage(), getMessage()) || !kotlin.jvm.internal.O_0007.O_0001(o_0071.job, this.job) || !kotlin.jvm.internal.O_0007.O_0001(o_0071.getCause(), getCause())) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public int hashCode() {
        String message = getMessage();
        kotlin.jvm.internal.O_0007.O_0002(message);
        int iHashCode = (this.job.hashCode() + (message.hashCode() * 31)) * 31;
        Throwable cause = getCause();
        return iHashCode + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public String toString() {
        return super.toString() + "; job=" + this.job;
    }
}
