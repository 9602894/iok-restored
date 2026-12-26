package p_0024;

import java.io.EOFException;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0017 extends EOFException {
    public O_0017() {
    }

    public O_0017(String str) {
        super(str);
    }

    public O_0017(Throwable th) {
        if (th != null) {
            initCause(th);
        }
    }
}
