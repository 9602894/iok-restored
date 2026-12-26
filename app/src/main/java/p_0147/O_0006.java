package p_0147;

import p_0048.O_0010;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0006 {
    private static volatile Choreographer choreographer;

    static {
        Object objM1constructorimpl;
        try {
            objM1constructorimpl = O_0010.m1constructorimpl(new O_0003(O_0001(Looper.getMainLooper())));
        } catch (Throwable th) {
            objM1constructorimpl = O_0010.m1constructorimpl(p_0047.O_0001.O_0006(th));
        }
        if (O_0010.m6isFailureimpl(objM1constructorimpl)) {
            objM1constructorimpl = null;
        }
    }

    public static final Handler O_0001(Looper looper) throws IllegalAccessException, InvocationTargetException {
        if (Build.VERSION.SDK_INT < 28) {
            try {
                try { return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
            } catch (Exception unused) {
                return new Handler(looper);
            }
        }
        Object objInvoke = null;
        try { objInvoke = Handler.class.getDeclaredMethod("createAsync", Looper.class).invoke(null, looper); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
        if (objInvoke != null) {
            return (Handler) objInvoke;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.os.Handler");
    }
}
