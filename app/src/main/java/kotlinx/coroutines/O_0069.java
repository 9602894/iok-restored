package kotlinx.coroutines;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0069 extends CancellationException {
    public final transient O_0051 coroutine;

    public O_0069(String str, O_0051 o_0051) {
        super(str);
        this.coroutine = o_0051;
    }

    public O_0069 createCopy() {
        String message = getMessage();
        if (message == null) {
            message = "";
        }
        O_0069 o_0069 = new O_0069(message, this.coroutine);
        o_0069.initCause(this);
        return o_0069;
    }

    public O_0069(String str) {
        this(str, null);
    }
}
