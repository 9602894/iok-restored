package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.O_0026;

/* JADX INFO: loaded from: classes2.dex */
public class O_0009 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f4140O_0001 = AtomicReferenceFieldUpdater.newUpdater(O_0009.class, Object.class, "_next");

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f4141O_0002 = AtomicReferenceFieldUpdater.newUpdater(O_0009.class, Object.class, "_prev");

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f4142O_0003 = AtomicReferenceFieldUpdater.newUpdater(O_0009.class, Object.class, "_removedRef");
    volatile /* synthetic */ Object _next = this;
    volatile /* synthetic */ Object _prev = this;
    private volatile /* synthetic */ Object _removedRef = null;

    public final O_0009 O_0003() {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        while (true) {
            O_0009 o_0009 = (O_0009) this._prev;
            O_0009 o_00092 = o_0009;
            while (true) {
                O_0009 o_00093 = null;
                while (true) {
                    obj = o_00092._next;
                    if (obj == this) {
                        if (o_0009 == o_00092) {
                            return o_00092;
                        }
                        do {
                            atomicReferenceFieldUpdater = f4141O_0002;
                            if (atomicReferenceFieldUpdater.compareAndSet(this, o_0009, o_00092)) {
                                return o_00092;
                            }
                        } while (atomicReferenceFieldUpdater.get(this) == o_0009);
                    } else {
                        if (O_0010()) {
                            return null;
                        }
                        if (obj == null) {
                            return o_00092;
                        }
                        if (obj instanceof O_0014) {
                            ((O_0014) obj).O_0001(o_00092);
                            break;
                        }
                        if (!(obj instanceof O_0013)) {
                            o_00093 = o_00092;
                            o_00092 = (O_0009) obj;
                        } else {
                            if (o_00093 != null) {
                                break;
                            }
                            o_00092 = (O_0009) o_00092._prev;
                        }
                    }
                }
                O_0009 o_00094 = ((O_0013) obj).f4153O_0001;
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f4140O_0001;
                    if (atomicReferenceFieldUpdater2.compareAndSet(o_00093, o_00092, o_00094)) {
                        break;
                    }
                    if (atomicReferenceFieldUpdater2.get(o_00093) != o_00092) {
                        break;
                    }
                }
                o_00092 = o_00093;
            }
        }
    }

    public final void O_0006(O_0009 o_0009) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        while (true) {
            O_0009 o_00092 = (O_0009) o_0009._prev;
            if (O_0005() != o_0009) {
                return;
            }
            do {
                atomicReferenceFieldUpdater = f4141O_0002;
                if (atomicReferenceFieldUpdater.compareAndSet(o_0009, o_00092, this)) {
                    if (O_0010()) {
                        o_0009.O_0003();
                        return;
                    }
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(o_0009) == o_00092);
        }
    }

    public final Object O_0005() {
        while (true) {
            Object obj = this._next;
            if (!(obj instanceof O_0014)) {
                return obj;
            }
            ((O_0014) obj).O_0001(this);
        }
    }

    public final O_0009 O_0009() {
        O_0009 o_0009;
        Object objO_0005 = O_0005();
        O_0013 o_0013 = objO_0005 instanceof O_0013 ? (O_0013) objO_0005 : null;
        return (o_0013 == null || (o_0009 = o_0013.f4153O_0001) == null) ? (O_0009) objO_0005 : o_0009;
    }

    public final O_0009 O_0008() {
        O_0009 o_0009O_0003 = O_0003();
        if (o_0009O_0003 == null) {
            Object obj = this._prev;
            while (true) {
                o_0009O_0003 = (O_0009) obj;
                if (!o_0009O_0003.O_0010()) {
                    break;
                }
                obj = o_0009O_0003._prev;
            }
        }
        return o_0009O_0003;
    }

    public boolean O_0010() {
        return O_0005() instanceof O_0013;
    }

    public final void O_0007() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        while (true) {
            Object objO_0005 = O_0005();
            if (objO_0005 instanceof O_0013) {
                O_0009 o_0009 = ((O_0013) objO_0005).f4153O_0001;
                return;
            }
            if (objO_0005 == this) {
                return;
            }
            O_0009 o_00092 = (O_0009) objO_0005;
            O_0013 o_0013 = (O_0013) o_00092._removedRef;
            if (o_0013 == null) {
                o_0013 = new O_0013(o_00092);
                f4142O_0003.lazySet(o_00092, o_0013);
            }
            do {
                atomicReferenceFieldUpdater = f4140O_0001;
                if (atomicReferenceFieldUpdater.compareAndSet(this, objO_0005, o_0013)) {
                    o_00092.O_0003();
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == objO_0005);
        }
    }

    public String toString() {
        return new kotlin.jvm.internal.O_0004(this) { // from class: kotlinx.coroutines.internal.O_0005
            @Override // kotlin.jvm.internal.O_0004, kotlin.jvm.internal.O_0013
            public Object get() {
                return this.receiver.getClass().getSimpleName();
            }
        } + '@' + O_0026.O_0003(this);
    }
}
