package p_0022;

import android.os.Process;

/* JADX INFO: loaded from: classes.dex */
public final class O_0001 extends Thread {
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(9);
        super.run();
    }
}
