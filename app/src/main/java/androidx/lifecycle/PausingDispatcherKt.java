package androidx.lifecycle;

import p_0048.O_0013;
import p_0081.O_0007;
import com.tencent.smtt.sdk.TbsListener;
import kotlin.coroutines.O_0008;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.O_0021;
import kotlinx.coroutines.O_0020;
import kotlinx.coroutines.O_0026;
import kotlinx.coroutines.O_0043;
import kotlinx.coroutines.O_0051;
import kotlinx.coroutines.internal.O_0012;

/* JADX INFO: loaded from: classes.dex */
public final class PausingDispatcherKt {

    /* JADX INFO: renamed from: androidx.lifecycle.PausingDispatcherKt$whenStateAtLeast$2, reason: invalid class name */
    @p_0081.O_0005(c = "androidx.lifecycle.PausingDispatcherKt$whenStateAtLeast$2", f = "PausingDispatcher.kt", l = {TbsListener.ErrorCode.APK_VERSION_ERROR}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends O_0007 implements Function2<O_0020, O_0008, Object> {
        final /* synthetic */ Function2<O_0020, O_0008, Object> $block;
        final /* synthetic */ Lifecycle.State $minState;
        final /* synthetic */ Lifecycle $this_whenStateAtLeast;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(Lifecycle lifecycle, Lifecycle.State state, Function2<? super O_0020, ? super O_0008, ? extends Object> function2, O_0008 o_0008) {
            super(2, o_0008);
            this.$this_whenStateAtLeast = lifecycle;
            this.$minState = state;
            this.$block = (Function2) function2;
        }

        @Override // p_0081.O_0001
        public final O_0008 create(Object obj, O_0008 o_0008) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$this_whenStateAtLeast, this.$minState, this.$block, o_0008);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // p_0081.O_0001
        public final Object invokeSuspend(Object obj) throws Throwable {
            LifecycleController lifecycleController;
            kotlin.coroutines.intrinsics.O_0001 o_0001 = kotlin.coroutines.intrinsics.O_0001.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                lifecycleController = (LifecycleController) this.L$0;
                try {
                    throwOnFailure(obj);
                    lifecycleController.finish();
                    return obj;
                } catch (Throwable th) {
                    lifecycleController.finish();
                    throw throwUnchecked(th);
                }
            }
            throwOnFailure(obj);
            O_0051 o_0051 = (O_0051) ((O_0020) this.L$0).getCoroutineContext().get(O_0021.f4079O_0002);
            if (o_0051 == null) {
                throw new IllegalStateException("when[State] methods should have a parent job");
            }
            PausingDispatcher pausingDispatcher = new PausingDispatcher();
            LifecycleController lifecycleController2 = new LifecycleController(this.$this_whenStateAtLeast, this.$minState, pausingDispatcher.dispatchQueue, o_0051);
            try {
                Function2<O_0020, O_0008, Object> function2 = this.$block;
                this.L$0 = lifecycleController2;
                this.label = 1;
                obj = O_0026.O_0013(pausingDispatcher, function2, this);
                if (obj == o_0001) {
                    return o_0001;
                }
                lifecycleController = lifecycleController2;
                lifecycleController.finish();
                return obj;
            } catch (Throwable th2) {
                lifecycleController = lifecycleController2;
                lifecycleController.finish();
                throw throwUnchecked(th2);
            }
        }

        private static void throwOnFailure(Object obj) {
            try {
                p_0047.O_0001.O_0029(obj);
            } catch (Throwable th) {
                throw throwUnchecked(th);
            }
        }

        private static <E extends Throwable> RuntimeException throwUnchecked(Throwable th) throws E {
            throw (E) th;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(O_0020 o_0020, O_0008 o_0008) {
            try { return ((AnonymousClass2) create(o_0020, o_0008)).invokeSuspend(O_0013.f1681O_0001); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        }
    }

    public static final <T> Object whenCreated(LifecycleOwner lifecycleOwner, Function2<? super O_0020, ? super O_0008, ? extends Object> function2, O_0008 o_0008) {
        return whenCreated(lifecycleOwner.getLifecycle(), function2, o_0008);
    }

    public static final <T> Object whenResumed(LifecycleOwner lifecycleOwner, Function2<? super O_0020, ? super O_0008, ? extends Object> function2, O_0008 o_0008) {
        return whenResumed(lifecycleOwner.getLifecycle(), function2, o_0008);
    }

    public static final <T> Object whenStarted(LifecycleOwner lifecycleOwner, Function2<? super O_0020, ? super O_0008, ? extends Object> function2, O_0008 o_0008) {
        return whenStarted(lifecycleOwner.getLifecycle(), function2, o_0008);
    }

    public static final <T> Object whenStateAtLeast(Lifecycle lifecycle, Lifecycle.State state, Function2<? super O_0020, ? super O_0008, ? extends Object> function2, O_0008 o_0008) {
        kotlinx.coroutines.scheduling.O_0009 o_0009 = O_0043.f4096O_0001;
        return O_0026.O_0013(O_0012.f4152O_0001.f1704O_0006, new AnonymousClass2(lifecycle, state, function2, null), o_0008);
    }

    public static final <T> Object whenCreated(Lifecycle lifecycle, Function2<? super O_0020, ? super O_0008, ? extends Object> function2, O_0008 o_0008) {
        return whenStateAtLeast(lifecycle, Lifecycle.State.CREATED, function2, o_0008);
    }

    public static final <T> Object whenResumed(Lifecycle lifecycle, Function2<? super O_0020, ? super O_0008, ? extends Object> function2, O_0008 o_0008) {
        return whenStateAtLeast(lifecycle, Lifecycle.State.RESUMED, function2, o_0008);
    }

    public static final <T> Object whenStarted(Lifecycle lifecycle, Function2<? super O_0020, ? super O_0008, ? extends Object> function2, O_0008 o_0008) {
        return whenStateAtLeast(lifecycle, Lifecycle.State.STARTED, function2, o_0008);
    }
}
