package androidx.lifecycle;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.coroutines.O_0013;
import kotlin.coroutines.O_0004;
import kotlin.coroutines.O_0011;
import kotlin.jvm.internal.O_0007;
import kotlinx.coroutines.O_0043;
import kotlinx.coroutines.O_0089;
import kotlinx.coroutines.internal.O_0012;

/* JADX INFO: loaded from: classes.dex */
public final class LifecycleKt {
    public static final LifecycleCoroutineScope getCoroutineScope(Lifecycle lifecycle) {
        O_0007.O_0005(lifecycle, "<this>");
        while (true) {
            LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImpl = (LifecycleCoroutineScopeImpl) lifecycle.getInternalScopeRef().get();
            if (lifecycleCoroutineScopeImpl != null) {
                return lifecycleCoroutineScopeImpl;
            }
            O_0004 o_0089 = new O_0089(null);
            kotlinx.coroutines.scheduling.O_0009 o_0009 = O_0043.f4096O_0001;
            p_0147.O_0003 context = O_0012.f4152O_0001.f1704O_0006;
            O_0007.O_0005(context, "context");
            if ((Object) context != O_0011.INSTANCE) {
                o_0089 = (O_0004) context.fold(o_0089, O_0013.INSTANCE);
            }
            LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImpl2 = new LifecycleCoroutineScopeImpl(lifecycle, o_0089);
            AtomicReference<Object> internalScopeRef = lifecycle.getInternalScopeRef();
            do {
                if (internalScopeRef.compareAndSet(null, lifecycleCoroutineScopeImpl2)) {
                    lifecycleCoroutineScopeImpl2.register();
                    return lifecycleCoroutineScopeImpl2;
                }
            } while (internalScopeRef.get() == null);
        }
    }
}
