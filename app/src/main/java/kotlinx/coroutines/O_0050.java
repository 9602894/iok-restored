package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0050 extends O_0061 implements O_0030 {

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f4099O_0006 = AtomicReferenceFieldUpdater.newUpdater(O_0050.class, Object.class, "_queue");
    private volatile /* synthetic */ Object _queue = null;
    private volatile /* synthetic */ Object _delayed = null;
    private volatile /* synthetic */ int _isCompleted = 0;

    static {
        AtomicReferenceFieldUpdater.newUpdater(O_0050.class, Object.class, "_delayed");
    }

    public void O_0009(Runnable runnable) {
        loop0: while (true) {
            Object obj = this._queue;
            if (this._isCompleted == 0) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4099O_0006;
                if (obj == null) {
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, null, runnable)) {
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == null);
                } else if (obj instanceof kotlinx.coroutines.internal.O_0007) {
                    kotlinx.coroutines.internal.O_0007 o_0007 = (kotlinx.coroutines.internal.O_0007) obj;
                    int iO_0001 = o_0007.O_0001(runnable);
                    if (iO_0001 == 0) {
                        break;
                    }
                    if (iO_0001 == 1) {
                        kotlinx.coroutines.internal.O_0007 o_0007O_0005 = o_0007.O_0005();
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, o_0007O_0005) && atomicReferenceFieldUpdater.get(this) == obj) {
                        }
                    } else if (iO_0001 != 2) {
                    }
                } else if (obj != O_0026.f4083O_0001) {
                    kotlinx.coroutines.internal.O_0007 o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1 = new kotlinx.coroutines.internal.O_0007(8, true);
                    o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1.O_0001((Runnable) obj);
                    o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1.O_0001(runnable);
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, obj, o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1)) {
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == obj);
                }
            }
            O_0028.f4091O_0005.O_0009(runnable);
            return;
        }
        Thread threadO_0003 = O_0003();
        if (Thread.currentThread() != threadO_0003) {
            LockSupport.unpark(threadO_0003);
        }
    }

    public final long O_0008() {
        p_0032.O_0002 o_0002 = this.f4102O_0003;
        if (((o_0002 == null || o_0002.f806O_0001 == o_0002.f807O_0002) ? Long.MAX_VALUE : 0L) == 0) {
            return 0L;
        }
        Object obj = this._queue;
        if (obj != null) {
            if (!(obj instanceof kotlinx.coroutines.internal.O_0007)) {
                return obj == O_0026.f4083O_0001 ? Long.MAX_VALUE : 0L;
            }
            if (!((kotlinx.coroutines.internal.O_0007) obj).O_0006()) {
                return 0L;
            }
        }
        return Long.MAX_VALUE;
    }

    public final boolean O_0010() {
        p_0032.O_0002 o_0002 = this.f4102O_0003;
        if (!(o_0002 == null || o_0002.f806O_0001 == o_0002.f807O_0002)) {
            return false;
        }
        Object obj = this._queue;
        if (obj != null) {
            if (obj instanceof kotlinx.coroutines.internal.O_0007) {
                return ((kotlinx.coroutines.internal.O_0007) obj).O_0006();
            }
            if (obj != O_0026.f4083O_0001) {
                return false;
            }
        }
        return true;
    }

    public final long O_0007() {
        Runnable runnable;
        if (O_0005()) {
            return 0L;
        }
        loop0: while (true) {
            Object obj = this._queue;
            runnable = null;
            if (obj == null) {
                break;
            }
            if (obj instanceof kotlinx.coroutines.internal.O_0007) {
                kotlinx.coroutines.internal.O_0007 o_0007 = (kotlinx.coroutines.internal.O_0007) obj;
                Object objO_0009 = o_0007.O_0009();
                if (objO_0009 != kotlinx.coroutines.internal.O_0007.f4147O_0008) {
                    runnable = (Runnable) objO_0009;
                    break;
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4099O_0006;
                kotlinx.coroutines.internal.O_0007 o_0007O_0005 = o_0007.O_0005();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, o_0007O_0005) && atomicReferenceFieldUpdater.get(this) == obj) {
                }
            } else {
                if (obj == O_0026.f4083O_0001) {
                    break;
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f4099O_0006;
                do {
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, obj, null)) {
                        runnable = (Runnable) obj;
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater2.get(this) == obj);
            }
        }
        if (runnable == null) {
            return O_0008();
        }
        runnable.run();
        return 0L;
    }

    public final void O_0012() {
        this._queue = null;
        this._delayed = null;
    }

    @Override // kotlinx.coroutines.O_0018
    public final void dispatch(kotlin.coroutines.O_0004 o_0004, Runnable runnable) {
        O_0009(runnable);
    }

    @Override // kotlinx.coroutines.O_0061
    public void shutdown() {
        O_0094.f4122O_0001.set(null);
        this._isCompleted = 1;
        loop0: while (true) {
            Object obj = this._queue;
            p_0008.O_0002 o_0002 = O_0026.f4083O_0001;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4099O_0006;
            if (obj == null) {
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, null, o_0002)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == null);
            } else if (obj instanceof kotlinx.coroutines.internal.O_0007) {
                ((kotlinx.coroutines.internal.O_0007) obj).O_0002();
                break;
            } else {
                if (obj == o_0002) {
                    break;
                }
                kotlinx.coroutines.internal.O_0007 o_0007 = new kotlinx.coroutines.internal.O_0007(8, true);
                o_0007.O_0001((Runnable) obj);
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj, o_0007)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == obj);
            }
        }
        while (O_0007() <= 0) {
        }
        System.nanoTime();
    }
}
