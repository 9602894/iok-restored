package p_0137;

import p_0110.O_0009;
import java.lang.reflect.Method;
import kotlin.jvm.internal.O_0007;

/* JADX INFO: loaded from: classes2.dex */
public class O_0002 {
    public void O_0001(Throwable cause, Throwable exception) {
        O_0007.O_0005(cause, "cause");
        O_0007.O_0005(exception, "exception");
        Method method = O_0001.f1685O_0001;
        if (method != null) {
            try { method.invoke(cause, exception); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        }
    }

    public O_0009 O_0002() {
        return new p_0110.O_0003();
    }
}
