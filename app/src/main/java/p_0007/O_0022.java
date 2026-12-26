package p_0007;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public abstract class O_0022 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final Handler f99O_0001 = new Handler(Looper.getMainLooper());

    public static final void O_0001(Runnable runnable) {
        if (kotlin.jvm.internal.O_0007.O_0001(Thread.currentThread(), Looper.getMainLooper().getThread())) {
            runnable.run();
        } else {
            f99O_0001.post(runnable);
        }
    }
}
