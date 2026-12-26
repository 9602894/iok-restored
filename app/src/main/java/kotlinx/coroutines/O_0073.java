package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0073 extends kotlinx.coroutines.internal.O_0009 implements O_0032, O_0057, Function1<Throwable, p_0048.O_0013> {

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public O_0042 f4108O_0006;

    @Override // kotlinx.coroutines.O_0057
    public final O_0060 O_0002() {
        return null;
    }

    public final O_0042 O_0012() {
        O_0042 o_0042 = this.f4108O_0006;
        if (o_0042 != null) {
            return o_0042;
        }
        kotlin.jvm.internal.O_0007.O_0010("job");
        throw null;
    }

    public abstract void O_0014(Throwable th);

    @Override // kotlin.jvm.functions.Function1
    public final p_0048.O_0013 invoke(Throwable th) {
        O_0014(th);
        return p_0048.O_0013.f1681O_0001;
    }

    @Override // kotlinx.coroutines.O_0032
    public final void dispose() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        O_0042 o_0042O_0012 = O_0012();
        while (true) {
            Object objO_0016 = o_0042O_0012.O_0016();
            if (!(objO_0016 instanceof O_0073)) {
                if (!(objO_0016 instanceof O_0057) || ((O_0057) objO_0016).O_0002() == null) {
                    return;
                }
                O_0007();
                return;
            }
            if (objO_0016 != this) {
                return;
            }
            O_0035 o_0035 = O_0026.f4090O_0010;
            do {
                atomicReferenceFieldUpdater = O_0042.f4118O_0001;
                if (atomicReferenceFieldUpdater.compareAndSet(o_0042O_0012, objO_0016, o_0035)) {
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(o_0042O_0012) == objO_0016);
        }
    }

    @Override // kotlinx.coroutines.O_0057
    public final boolean isActive() {
        return true;
    }

    @Override // kotlinx.coroutines.internal.O_0009
    public final String toString() {
        return getClass().getSimpleName() + '@' + O_0026.O_0003(this) + "[job@" + O_0026.O_0003(O_0012()) + ']';
    }
}
