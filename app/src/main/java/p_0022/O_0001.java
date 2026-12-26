package p_0022;

import android.os.Process;
import com.google.common.util.concurrent.O_0028;

/* JADX INFO: loaded from: classes.dex */
public final class O_0001 extends Thread {
    public O_0001(O_0028 arg0) { super(arg0); }

    public O_0001(Runnable arg0) { super(arg0); }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(9);
        super.run();
    }
}
