package p_0035;

import android.util.Log;
import androidx.core.util.Pools;

/* JADX INFO: loaded from: classes.dex */
public final class O_0006 implements Pools.Pool {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final O_0003 f834O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final O_0009 f835O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final Pools.SynchronizedPool f836O_0003;

    public O_0006(Pools.SynchronizedPool synchronizedPool, O_0003 o_0003, O_0009 o_0009) {
        this.f836O_0003 = synchronizedPool;
        this.f834O_0001 = o_0003;
        this.f835O_0002 = o_0009;
    }

    @Override // androidx.core.util.Pools.Pool
    public final Object acquire() {
        Object objAcquire = this.f836O_0003.acquire();
        if (objAcquire == null) {
            objAcquire = this.f834O_0001.O_0005();
            if (Log.isLoggable("FactoryPools", 2)) {
                Log.v("FactoryPools", "Created new " + objAcquire.getClass());
            }
        }
        if (objAcquire instanceof O_0005) {
            ((O_0005) objAcquire).O_0002().f838O_0001 = false;
        }
        return objAcquire;
    }

    @Override // androidx.core.util.Pools.Pool
    public final boolean release(Object obj) {
        if (obj instanceof O_0005) {
            ((O_0005) obj).O_0002().f838O_0001 = true;
        }
        this.f835O_0002.O_0010(obj);
        return this.f836O_0003.release(obj);
    }
}
