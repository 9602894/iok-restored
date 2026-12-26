package androidx.lifecycle;

import p_0048.O_0013;
import p_0081.O_0007;
import kotlin.coroutines.O_0008;
import kotlin.coroutines.O_0004;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.O_0021;
import kotlinx.coroutines.O_0020;
import kotlinx.coroutines.O_0026;
import kotlinx.coroutines.O_0043;
import kotlinx.coroutines.O_0051;
import kotlinx.coroutines.O_0071;
import kotlinx.coroutines.O_0042;
import kotlinx.coroutines.internal.O_0012;

/* JADX INFO: loaded from: classes.dex */
public final class LifecycleCoroutineScopeImpl extends LifecycleCoroutineScope implements LifecycleEventObserver {
    private final O_0004 coroutineContext;
    private final Lifecycle lifecycle;

    /* JADX INFO: renamed from: androidx.lifecycle.LifecycleCoroutineScopeImpl$register$1, reason: invalid class name */
    @p_0081.O_0005(c = "androidx.lifecycle.LifecycleCoroutineScopeImpl$register$1", f = "Lifecycle.kt", l = {}, m = "invokeSuspend")
    public final class AnonymousClass1 extends O_0007 implements Function2<O_0020, O_0008, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public AnonymousClass1(O_0008 o_0008) {
            super(2, o_0008);
        }

        @Override // p_0081.O_0001
        public final O_0008 create(Object obj, O_0008 o_0008) {
            AnonymousClass1 anonymousClass1 = LifecycleCoroutineScopeImpl.this.new AnonymousClass1(o_0008);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // p_0081.O_0001
        public final Object invokeSuspend(Object obj) throws Throwable {
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p_0047.O_0001.O_0029(obj);
            O_0020 o_0020 = (O_0020) this.L$0;
            if (LifecycleCoroutineScopeImpl.this.getLifecycle$lifecycle_common().getCurrentState().compareTo(Lifecycle.State.INITIALIZED) >= 0) {
                LifecycleCoroutineScopeImpl.this.getLifecycle$lifecycle_common().addObserver(LifecycleCoroutineScopeImpl.this);
            } else {
                O_0051 o_0051 = (O_0051) o_0020.getCoroutineContext().get(O_0021.f4079O_0002);
                if (o_0051 != null) {
                    O_0042 o_0042 = (O_0042) o_0051;
                    o_0042.O_0006(new O_0071(o_0042.O_0009(), null, o_0042));
                }
            }
            return O_0013.f1681O_0001;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(O_0020 o_0020, O_0008 o_0008) {
            try { return ((AnonymousClass1) create(o_0020, o_0008)).invokeSuspend(O_0013.f1681O_0001); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        }
    }

    public LifecycleCoroutineScopeImpl(Lifecycle lifecycle, O_0004 coroutineContext) {
        O_0051 o_0051;
        kotlin.jvm.internal.O_0007.O_0005(lifecycle, "lifecycle");
        kotlin.jvm.internal.O_0007.O_0005(coroutineContext, "coroutineContext");
        this.lifecycle = lifecycle;
        this.coroutineContext = coroutineContext;
        if (getLifecycle$lifecycle_common().getCurrentState() != Lifecycle.State.DESTROYED || (o_0051 = (O_0051) getCoroutineContext().get(O_0021.f4079O_0002)) == null) {
            return;
        }
        O_0042 o_0042 = (O_0042) o_0051;
        o_0042.O_0006(new O_0071(o_0042.O_0009(), null, o_0042));
    }

    @Override // androidx.lifecycle.LifecycleCoroutineScope, kotlinx.coroutines.O_0020
    public O_0004 getCoroutineContext() {
        return this.coroutineContext;
    }

    @Override // androidx.lifecycle.LifecycleCoroutineScope
    public Lifecycle getLifecycle$lifecycle_common() {
        return this.lifecycle;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        kotlin.jvm.internal.O_0007.O_0005(source, "source");
        kotlin.jvm.internal.O_0007.O_0005(event, "event");
        if (getLifecycle$lifecycle_common().getCurrentState().compareTo(Lifecycle.State.DESTROYED) <= 0) {
            getLifecycle$lifecycle_common().removeObserver(this);
            O_0051 o_0051 = (O_0051) getCoroutineContext().get(O_0021.f4079O_0002);
            if (o_0051 != null) {
                O_0042 o_0042 = (O_0042) o_0051;
                o_0042.O_0006(new O_0071(o_0042.O_0009(), null, o_0042));
            }
        }
    }

    public final void register() {
        kotlinx.coroutines.scheduling.O_0009 o_0009 = O_0043.f4096O_0001;
        O_0026.O_0008(this, O_0012.f4152O_0001.f1704O_0006, new AnonymousClass1(null), 2);
    }
}
