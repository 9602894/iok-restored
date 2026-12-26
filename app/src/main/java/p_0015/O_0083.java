package p_0015;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public final class O_0083 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public boolean f397O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final Handler f398O_0002 = new Handler(Looper.getMainLooper(), new O_0061());

    public final synchronized void O_0001(O_0035 o_0035, boolean z) {
        try {
            if (this.f397O_0001 || z) {
                this.f398O_0002.obtainMessage(1, o_0035).sendToTarget();
            } else {
                this.f397O_0001 = true;
                o_0035.recycle();
                this.f397O_0001 = false;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
