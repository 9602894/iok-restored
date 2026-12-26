package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0002 extends O_0014 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f4130O_0001 = AtomicReferenceFieldUpdater.newUpdater(O_0002.class, Object.class, "_consensus");
    private volatile /* synthetic */ Object _consensus = O_0001.f4126O_0001;

    @Override // kotlinx.coroutines.internal.O_0014
    public final Object O_0001(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj2 = this._consensus;
        p_0008.O_0002 o_0002 = O_0001.f4126O_0001;
        if (obj2 == o_0002) {
            p_0008.O_0002 o_0002O_0003 = O_0003(obj);
            obj2 = this._consensus;
            if (obj2 == o_0002) {
                do {
                    atomicReferenceFieldUpdater = f4130O_0001;
                    if (atomicReferenceFieldUpdater.compareAndSet(this, o_0002, o_0002O_0003)) {
                        obj2 = o_0002O_0003;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == o_0002);
                obj2 = this._consensus;
            }
        }
        O_0002(obj, obj2);
        return obj2;
    }

    public abstract void O_0002(Object obj, Object obj2);

    public abstract p_0008.O_0002 O_0003(Object obj);
}
