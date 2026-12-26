package p_0035;

import p_0004.O_0007;
import androidx.core.util.Pools;

/* JADX INFO: loaded from: classes.dex */
public abstract class O_0008 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final O_0007 f837O_0001 = new O_0007(18);

    public static O_0006 O_0001(int i, O_0003 o_0003) {
        return new O_0006(new Pools.SynchronizedPool(i), o_0003, f837O_0001);
    }
}
