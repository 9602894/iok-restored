package p_0015;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class O_0031 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f321O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final p_0038.O_0010 f322O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ O_0028 f323O_0003;

    public /* synthetic */ O_0031(O_0028 o_0028, p_0038.O_0010 o_0010, int i) {
        this.f321O_0001 = i;
        this.f323O_0003 = o_0028;
        this.f322O_0002 = o_0010;
    }

    private final void O_0001() {
        p_0038.O_0010 o_0010 = this.f322O_0002;
        o_0010.f748O_0002.O_0001();
        synchronized (o_0010.f749O_0003) {
            synchronized (this.f323O_0003) {
                try {
                    O_0026 o_0026 = this.f323O_0003.f329O_0001;
                    p_0038.O_0010 o_00102 = this.f322O_0002;
                    o_0026.getClass();
                    if (((ArrayList) o_0026.f327O_0002).contains(new O_0040(o_00102, p_0032.O_0010.f818O_0002))) {
                        O_0028 o_0028 = this.f323O_0003;
                        p_0038.O_0010 o_00103 = this.f322O_0002;
                        o_0028.getClass();
                        try {
                            o_00103.O_0010(o_0028.f345O_0017, 5);
                        } catch (Throwable th) {
                            throw new O_0006(th);
                        }
                    }
                    this.f323O_0003.O_0006();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f321O_0001) {
            case 0:
                O_0001();
                return;
            default:
                p_0038.O_0010 o_0010 = this.f322O_0002;
                o_0010.f748O_0002.O_0001();
                synchronized (o_0010.f749O_0003) {
                    synchronized (this.f323O_0003) {
                        try {
                            O_0026 o_0026 = this.f323O_0003.f329O_0001;
                            p_0038.O_0010 o_00102 = this.f322O_0002;
                            o_0026.getClass();
                            if (((ArrayList) o_0026.f327O_0002).contains(new O_0040(o_00102, p_0032.O_0010.f818O_0002))) {
                                this.f323O_0003.f347O_0018.O_0002();
                                O_0028 o_0028 = this.f323O_0003;
                                p_0038.O_0010 o_00103 = this.f322O_0002;
                                o_0028.getClass();
                                try {
                                    o_00103.O_0014(o_0028.f347O_0018, o_0028.f343O_0015, o_0028.f350O_0020);
                                    this.f323O_0003.O_0012(this.f322O_0002);
                                } catch (Throwable th) {
                                    throw new O_0006(th);
                                }
                            }
                            this.f323O_0003.O_0006();
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                return;
        }
    }
}
