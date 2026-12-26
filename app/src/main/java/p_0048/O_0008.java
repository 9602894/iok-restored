package p_0048;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0008 implements Serializable {
    public final Throwable exception;

    public O_0008(Throwable exception) {
        kotlin.jvm.internal.O_0007.O_0005(exception, "exception");
        this.exception = exception;
    }

    public boolean equals(Object obj) {
        return (obj instanceof O_0008) && kotlin.jvm.internal.O_0007.O_0001(this.exception, ((O_0008) obj).exception);
    }

    public int hashCode() {
        return this.exception.hashCode();
    }

    public String toString() {
        return "Failure(" + this.exception + ')';
    }
}
