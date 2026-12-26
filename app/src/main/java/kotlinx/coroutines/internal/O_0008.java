package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
public class O_0008 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f4143O_0001 = AtomicReferenceFieldUpdater.newUpdater(O_0008.class, Object.class, "_cur");
    private volatile /* synthetic */ Object _cur = new O_0007(8, false);

    public final boolean O_0001(Runnable runnable) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        while (true) {
            O_0007 o_0007 = (O_0007) this._cur;
            int iO_0001 = o_0007.O_0001(runnable);
            if (iO_0001 == 0) {
                return true;
            }
            if (iO_0001 == 1) {
                O_0007 o_0007O_0005 = o_0007.O_0005();
                do {
                    atomicReferenceFieldUpdater = f4143O_0001;
                    if (atomicReferenceFieldUpdater.compareAndSet(this, o_0007, o_0007O_0005)) {
                        break;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == o_0007);
            } else if (iO_0001 == 2) {
                return false;
            }
        }
    }

    public final void O_0002() {
        while (true) {
            O_0007 o_0007 = (O_0007) this._cur;
            if (o_0007.O_0002()) {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4143O_0001;
            O_0007 o_0007O_0005 = o_0007.O_0005();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, o_0007, o_0007O_0005) && atomicReferenceFieldUpdater.get(this) == o_0007) {
            }
        }
    }

    public final int O_0003() {
        return ((O_0007) this._cur).O_0003();
    }

    public final Object O_0006() {
        while (true) {
            O_0007 o_0007 = (O_0007) this._cur;
            Object objO_0009 = o_0007.O_0009();
            if (objO_0009 != O_0007.f4147O_0008) {
                return objO_0009;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4143O_0001;
            O_0007 o_0007O_0005 = o_0007.O_0005();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, o_0007, o_0007O_0005) && atomicReferenceFieldUpdater.get(this) == o_0007) {
            }
        }
    }
}
