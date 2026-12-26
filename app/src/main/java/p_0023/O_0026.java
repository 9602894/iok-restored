package p_0023;

import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final class O_0026 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ Runnable f1531O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ long f1532O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ p_0007.O_0009 f1533O_0003;

    public O_0026(p_0007.O_0009 o_0009, Runnable runnable, long j) {
        this.f1533O_0003 = o_0009;
        this.f1531O_0001 = runnable;
        this.f1532O_0002 = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f1531O_0001.run();
        ((Handler) this.f1533O_0003.f82O_0002).postDelayed(this, this.f1532O_0002);
    }
}
