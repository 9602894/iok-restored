package p_0017;

import p_0015.O_0025;
import p_0015.O_0035;
import p_0032.O_0013;

/* JADX INFO: loaded from: classes.dex */
public final class O_0005 extends O_0013 {
    public O_0005(int arg0) { super((long) arg0); }


    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public O_0025 f453O_0006;

    @Override // p_0032.O_0013
    public final int O_0002(Object obj) {
        O_0035 o_0035 = (O_0035) obj;
        if (o_0035 == null) {
            return 1;
        }
        return o_0035.getSize();
    }

    @Override // p_0032.O_0013
    public final void O_0003(Object obj, Object obj2) {
        O_0035 o_0035 = (O_0035) obj2;
        O_0025 o_0025 = this.f453O_0006;
        if (o_0025 == null || o_0035 == null) {
            return;
        }
        o_0025.f318O_0005.O_0001(o_0035, true);
    }

    public final void O_0009(int i) {
        long j;
        if (i >= 40) {
            O_0005(0L);
        } else if (i >= 20 || i == 15) {
            synchronized (this) {
                j = this.f824O_0002;
            }
            O_0005(j / 2);
        }
    }
}
