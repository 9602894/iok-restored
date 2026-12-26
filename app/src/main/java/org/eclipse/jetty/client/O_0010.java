package org.eclipse.jetty.client;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0010 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ O_0014 f4224O_0001;

    public O_0010(O_0014 o_0014) {
        this.f4224O_0001 = o_0014;
    }

    @Override // java.lang.Runnable
    public final void run() {
        while (this.f4224O_0001.isRunning()) {
            this.f4224O_0001.f4236O_0011.O_0005(System.currentTimeMillis());
            O_0014 o_0014 = this.f4224O_0001;
            o_0014.f4237O_0015.O_0005(o_0014.f4236O_0011.f2066O_0003);
            try {
                Thread.sleep(200L);
            } catch (InterruptedException unused) {
            }
        }
    }
}
