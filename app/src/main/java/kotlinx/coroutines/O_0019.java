package kotlinx.coroutines;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceConfigurationError;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0019 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final List f4080O_0001;

    static {
        try {
            Iterator it = Arrays.asList(new p_0147.O_0002()).iterator();
            kotlin.jvm.internal.O_0007.O_0005(it, "<this>");
            f4080O_0001 = kotlin.sequences.O_0007.O_0061(new kotlin.sequences.O_0001(new kotlin.sequences.O_0012(it, 1)));
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }

    public static final void O_0001(kotlin.coroutines.O_0004 o_0004, Throwable th) {
        Throwable runtimeException;
        Iterator it = f4080O_0001.iterator();
        while (it.hasNext()) {
            try {
                ((p_0147.O_0002) it.next()).O_0001(o_0004, th);
            } catch (Throwable th2) {
                Thread threadCurrentThread = Thread.currentThread();
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler = threadCurrentThread.getUncaughtExceptionHandler();
                if (th == th2) {
                    runtimeException = th;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                    p_0050.O_0003.O_0001(runtimeException, th);
                }
                uncaughtExceptionHandler.uncaughtException(threadCurrentThread, runtimeException);
            }
        }
        Thread threadCurrentThread2 = Thread.currentThread();
        try {
            p_0050.O_0003.O_0001(th, new O_0038(o_0004));
            p_0048.O_0010.m1constructorimpl(p_0048.O_0013.f1681O_0001);
        } catch (Throwable th3) {
            p_0048.O_0010.m1constructorimpl(p_0047.O_0001.O_0006(th3));
        }
        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
    }
}
