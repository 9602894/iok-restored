package p_0022;

import android.os.Process;

/* JADX INFO: loaded from: classes.dex */
public final class O_0001 extends Thread {
    public O_0001(O_0028 arg0) {}

    public O_0001(Runnable arg0) {}

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(9);
        super.run();
    }
}
