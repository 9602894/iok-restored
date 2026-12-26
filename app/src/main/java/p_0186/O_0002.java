package p_0186;

import kotlin.jvm.internal.O_0007;

/* JADX INFO: loaded from: classes2.dex */
public class O_0002 extends p_0137.O_0002 {
    @Override // p_0137.O_0002
    public final void O_0001(Throwable cause, Throwable exception) {
        O_0007.O_0005(cause, "cause");
        O_0007.O_0005(exception, "exception");
        Integer num = O_0001.f1687O_0001;
        if (num == null || num.intValue() >= 19) {
            cause.addSuppressed(exception);
        } else {
            super.O_0001(cause, exception);
        }
    }
}
