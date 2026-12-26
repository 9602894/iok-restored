package androidx.lifecycle;

import p_0048.O_0013;
import p_0081.O_0007;
import kotlin.coroutines.O_0008;
import kotlin.coroutines.O_0004;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.O_0020;
import kotlinx.coroutines.O_0026;
import kotlinx.coroutines.O_0051;

/* JADX INFO: loaded from: classes.dex */
public abstract class LifecycleCoroutineScope implements O_0020 {

    /* JADX INFO: renamed from: androidx.lifecycle.LifecycleCoroutineScope$launchWhenCreated$1, reason: invalid class name */
    @p_0081.O_0005(c = "androidx.lifecycle.LifecycleCoroutineScope$launchWhenCreated$1", f = "Lifecycle.kt", l = {337}, m = "invokeSuspend")
    public final class AnonymousClass1 extends O_0007 implements Function2<O_0020, O_0008, Object> {
        final /* synthetic */ Function2<O_0020, O_0008, Object> $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Function2<? super O_0020, ? super O_0008, ? extends Object> function2, O_0008 o_0008) {
            super(2, o_0008);
            this.$block = (Function2<O_0020, O_0008, Object>) function2;
        }

        @Override // p_0081.O_0001
        public final O_0008 create(Object obj, O_0008 o_0008) {
            return LifecycleCoroutineScope.this.new AnonymousClass1(this.$block, o_0008);
        }

        @Override // p_0081.O_0001
        public final Object invokeSuspend(Object obj) throws Throwable {
            kotlin.coroutines.intrinsics.O_0001 o_0001 = kotlin.coroutines.intrinsics.O_0001.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                p_0047.O_0001.O_0029(obj);
                Lifecycle lifecycle$lifecycle_common = LifecycleCoroutineScope.this.getLifecycle$lifecycle_common();
                Function2<O_0020, O_0008, Object> function2 = this.$block;
                this.label = 1;
                if (PausingDispatcherKt.whenCreated(lifecycle$lifecycle_common, function2, this) == o_0001) {
                    return o_0001;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p_0047.O_0001.O_0029(obj);
            }
            return O_0013.f1681O_0001;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(O_0020 o_0020, O_0008 o_0008) {
            try { return ((AnonymousClass1) create(o_0020, o_0008)).invokeSuspend(O_0013.f1681O_0001); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.LifecycleCoroutineScope$launchWhenResumed$1, reason: invalid class name and case insensitive filesystem */
    @p_0081.O_0005(c = "androidx.lifecycle.LifecycleCoroutineScope$launchWhenResumed$1", f = "Lifecycle.kt", l = {375}, m = "invokeSuspend")
    public final class C00411 extends O_0007 implements Function2<O_0020, O_0008, Object> {
        final /* synthetic */ Function2<O_0020, O_0008, Object> $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C00411(Function2<? super O_0020, ? super O_0008, ? extends Object> function2, O_0008 o_0008) {
            super(2, o_0008);
            this.$block = (Function2<O_0020, O_0008, Object>) function2;
        }

        @Override // p_0081.O_0001
        public final O_0008 create(Object obj, O_0008 o_0008) {
            return LifecycleCoroutineScope.this.new C00411(this.$block, o_0008);
        }

        @Override // p_0081.O_0001
        public final Object invokeSuspend(Object obj) throws Throwable {
            kotlin.coroutines.intrinsics.O_0001 o_0001 = kotlin.coroutines.intrinsics.O_0001.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                p_0047.O_0001.O_0029(obj);
                Lifecycle lifecycle$lifecycle_common = LifecycleCoroutineScope.this.getLifecycle$lifecycle_common();
                Function2<O_0020, O_0008, Object> function2 = this.$block;
                this.label = 1;
                if (PausingDispatcherKt.whenResumed(lifecycle$lifecycle_common, function2, this) == o_0001) {
                    return o_0001;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p_0047.O_0001.O_0029(obj);
            }
            return O_0013.f1681O_0001;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(O_0020 o_0020, O_0008 o_0008) {
            try { return ((C00411) create(o_0020, o_0008)).invokeSuspend(O_0013.f1681O_0001); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.LifecycleCoroutineScope$launchWhenStarted$1, reason: invalid class name and case insensitive filesystem */
    @p_0081.O_0005(c = "androidx.lifecycle.LifecycleCoroutineScope$launchWhenStarted$1", f = "Lifecycle.kt", l = {356}, m = "invokeSuspend")
    public final class C00421 extends O_0007 implements Function2<O_0020, O_0008, Object> {
        final /* synthetic */ Function2<O_0020, O_0008, Object> $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C00421(Function2<? super O_0020, ? super O_0008, ? extends Object> function2, O_0008 o_0008) {
            super(2, o_0008);
            this.$block = (Function2<O_0020, O_0008, Object>) function2;
        }

        @Override // p_0081.O_0001
        public final O_0008 create(Object obj, O_0008 o_0008) {
            return LifecycleCoroutineScope.this.new C00421(this.$block, o_0008);
        }

        @Override // p_0081.O_0001
        public final Object invokeSuspend(Object obj) throws Throwable {
            kotlin.coroutines.intrinsics.O_0001 o_0001 = kotlin.coroutines.intrinsics.O_0001.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                p_0047.O_0001.O_0029(obj);
                Lifecycle lifecycle$lifecycle_common = LifecycleCoroutineScope.this.getLifecycle$lifecycle_common();
                Function2<O_0020, O_0008, Object> function2 = this.$block;
                this.label = 1;
                if (PausingDispatcherKt.whenStarted(lifecycle$lifecycle_common, function2, this) == o_0001) {
                    return o_0001;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p_0047.O_0001.O_0029(obj);
            }
            return O_0013.f1681O_0001;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(O_0020 o_0020, O_0008 o_0008) {
            try { return ((C00421) create(o_0020, o_0008)).invokeSuspend(O_0013.f1681O_0001); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        }
    }

    @Override // kotlinx.coroutines.O_0020
    public abstract /* synthetic */ O_0004 getCoroutineContext();

    public abstract Lifecycle getLifecycle$lifecycle_common();

    public final O_0051 launchWhenCreated(Function2<? super O_0020, ? super O_0008, ? extends Object> block) {
        kotlin.jvm.internal.O_0007.O_0005(block, "block");
        return O_0026.O_0008(this, null, new AnonymousClass1(block, null), 3);
    }

    public final O_0051 launchWhenResumed(Function2<? super O_0020, ? super O_0008, ? extends Object> block) {
        kotlin.jvm.internal.O_0007.O_0005(block, "block");
        return O_0026.O_0008(this, null, new C00411(block, null), 3);
    }

    public final O_0051 launchWhenStarted(Function2<? super O_0020, ? super O_0008, ? extends Object> block) {
        kotlin.jvm.internal.O_0007.O_0005(block, "block");
        return O_0026.O_0008(this, null, new C00421(block, null), 3);
    }
}
