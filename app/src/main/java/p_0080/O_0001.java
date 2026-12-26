package p_0080;

import java.util.logging.Level;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0001 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final p_0007.O_0009 f2068O_0001 = new p_0007.O_0009(14, false);

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final O_0006 f2069O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public volatile boolean f2070O_0003;

    public O_0001(O_0006 o_0006) {
        this.f2069O_0002 = o_0006;
    }

    @Override // java.lang.Runnable
    public final void run() {
        while (true) {
            try {
                try {
                    O_0007 o_0007O_0021 = this.f2068O_0001.O_0021();
                    if (o_0007O_0021 == null) {
                        synchronized (this) {
                            o_0007O_0021 = this.f2068O_0001.O_0018();
                            if (o_0007O_0021 == null) {
                                this.f2070O_0003 = false;
                                this.f2070O_0003 = false;
                                return;
                            }
                        }
                    }
                    this.f2069O_0002.O_0003(o_0007O_0021);
                } catch (InterruptedException e) {
                    this.f2069O_0002.f2094O_0016.O_0022(Level.WARNING, Thread.currentThread().getName() + " was interruppted", e);
                    this.f2070O_0003 = false;
                    return;
                }
            } catch (Throwable th) {
                this.f2070O_0003 = false;
                throw th;
            }
        }
    }
}
