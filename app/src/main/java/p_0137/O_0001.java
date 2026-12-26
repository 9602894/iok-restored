package p_0137;

import java.lang.reflect.Method;
import kotlin.jvm.internal.O_0007;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0001 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final Method f1685O_0001;

    static {
        Method method;
        Method[] throwableMethods = Throwable.class.getMethods();
        O_0007.O_0006(throwableMethods, "throwableMethods");
        int length = throwableMethods.length;
        int i = 0;
        while (true) {
            method = null;
            if (i >= length) {
                break;
            }
            Method method2 = throwableMethods[i];
            if (O_0007.O_0001(method2.getName(), "addSuppressed")) {
                Class<?>[] parameterTypes = method2.getParameterTypes();
                O_0007.O_0006(parameterTypes, "it.parameterTypes");
                if (O_0007.O_0001(parameterTypes.length == 1 ? parameterTypes[0] : null, Throwable.class)) {
                    method = method2;
                    break;
                }
            }
            i++;
        }
        f1685O_0001 = method;
        int length2 = throwableMethods.length;
        for (int i2 = 0; i2 < length2 && !O_0007.O_0001(throwableMethods[i2].getName(), "getSuppressed"); i2++) {
        }
    }
}
