package p_0014;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class O_0001 implements Callable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f106O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Object f107O_0002;

    public /* synthetic */ O_0001(Object obj, int i) {
        this.f106O_0001 = i;
        this.f107O_0002 = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f106O_0001) {
            case 0:
                synchronized (((O_0005) this.f107O_0002)) {
                    try {
                        O_0005 o_0005 = (O_0005) this.f107O_0002;
                        if (o_0005.f127O_0007 == null) {
                            return null;
                        }
                        o_0005.O_0011();
                        if (((O_0005) this.f107O_0002).O_0008()) {
                            ((O_0005) this.f107O_0002).O_0013();
                            ((O_0005) this.f107O_0002).f129O_0014 = 0;
                        }
                        return null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            default:
                ((androidx.media3.exoplayer.O_0002) this.f107O_0002).run();
                return null;
        }
    }
}
