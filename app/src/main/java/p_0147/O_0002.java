package p_0147;

import android.os.Build;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import kotlin.coroutines.O_0012;
import kotlin.coroutines.O_0004;
import kotlinx.coroutines.O_0021;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0002 extends kotlin.coroutines.O_0001 implements O_0012 {
    private volatile Object _preHandler;

    public O_0002() {
        super(O_0021.f4078O_0001);
        this._preHandler = this;
    }

    public void O_0001(O_0004 o_0004, Throwable th) {
        Method declaredMethod = null;
        int i = Build.VERSION.SDK_INT;
        if (26 > i || i >= 28) {
            return;
        }
        Object obj = this._preHandler;
        if (obj != this) {
            declaredMethod = (Method) obj;
        } else {
            try {
                declaredMethod = Thread.class.getDeclaredMethod("getUncaughtExceptionPreHandler", null);
                if (!Modifier.isPublic(declaredMethod.getModifiers()) || !Modifier.isStatic(declaredMethod.getModifiers())) {
                    declaredMethod = null;
                }
            } catch (Throwable unused) {
            }
            this._preHandler = declaredMethod;
        }
        Object objInvoke = null;
        try { objInvoke = declaredMethod != null ? declaredMethod.invoke(null, null) : null; } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = objInvoke instanceof Thread.UncaughtExceptionHandler ? (Thread.UncaughtExceptionHandler) objInvoke : null;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(Thread.currentThread(), th);
        }
    }
}
