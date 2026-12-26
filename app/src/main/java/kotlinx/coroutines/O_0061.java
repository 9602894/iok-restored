package kotlinx.coroutines;

import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0061 extends O_0018 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public long f4100O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public boolean f4101O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public p_0032.O_0002 f4102O_0003;

    public final void O_0001() {
        long j = this.f4100O_0001 - IjkMediaMeta.AV_CH_WIDE_RIGHT;
        this.f4100O_0001 = j;
        if (j <= 0 && this.f4101O_0002) {
            shutdown();
        }
    }

    public final void O_0002(O_0055 o_0055) {
        p_0032.O_0002 o_0002 = this.f4102O_0003;
        if (o_0002 == null) {
            o_0002 = new p_0032.O_0002();
            o_0002.f808O_0003 = new Object[16];
            this.f4102O_0003 = o_0002;
        }
        Object[] objArr = (Object[]) o_0002.f808O_0003;
        int i = o_0002.f807O_0002;
        objArr[i] = o_0055;
        int length = (objArr.length - 1) & (i + 1);
        o_0002.f807O_0002 = length;
        int i2 = o_0002.f806O_0001;
        if (length == i2) {
            int length2 = objArr.length;
            Object[] objArr2 = new Object[length2 << 1];
            kotlin.collections.O_0012.O_0021(objArr, objArr2, 0, i2, 0, 10);
            Object[] objArr3 = (Object[]) o_0002.f808O_0003;
            int length3 = objArr3.length;
            int i3 = o_0002.f806O_0001;
            kotlin.collections.O_0012.O_0021(objArr3, objArr2, length3 - i3, 0, i3, 4);
            o_0002.f808O_0003 = objArr2;
            o_0002.f806O_0001 = 0;
            o_0002.f807O_0002 = length2;
        }
    }

    public abstract Thread O_0003();

    public final void O_0006(boolean z) {
        this.f4100O_0001 = (z ? IjkMediaMeta.AV_CH_WIDE_RIGHT : 1L) + this.f4100O_0001;
        if (z) {
            return;
        }
        this.f4101O_0002 = true;
    }

    public final boolean O_0005() {
        p_0032.O_0002 o_0002 = this.f4102O_0003;
        if (o_0002 == null) {
            return false;
        }
        int i = o_0002.f806O_0001;
        Object obj = null;
        if (i != o_0002.f807O_0002) {
            Object[] objArr = (Object[]) o_0002.f808O_0003;
            Object obj2 = objArr[i];
            objArr[i] = null;
            o_0002.f806O_0001 = (i + 1) & (objArr.length - 1);
            if (obj2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type T of kotlinx.coroutines.internal.ArrayQueue");
            }
            obj = obj2;
        }
        O_0055 o_0055 = (O_0055) obj;
        if (o_0055 == null) {
            return false;
        }
        o_0055.run();
        return true;
    }

    @Override // kotlinx.coroutines.O_0018
    public final O_0018 limitedParallelism(int i) {
        kotlinx.coroutines.internal.O_0001.O_0001(i);
        return this;
    }

    public abstract void shutdown();
}
