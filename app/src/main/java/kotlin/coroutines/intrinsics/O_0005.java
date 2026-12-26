package kotlin.coroutines.intrinsics;

import kotlin.coroutines.O_0008;
import kotlin.coroutines.O_0004;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.O_0007;
import kotlin.jvm.internal.O_0021;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0005 extends p_0081.O_0003 {
    final /* synthetic */ Object $receiver$inlined;
    final /* synthetic */ Function2 $this_createCoroutineUnintercepted$inlined;
    private int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O_0005(O_0008 o_0008, O_0004 o_0004, Function2 function2, Object obj) {
        super(o_0008, o_0004);
        this.$this_createCoroutineUnintercepted$inlined = function2;
        this.$receiver$inlined = obj;
        O_0007.O_0003(o_0008, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
    }

    @Override // p_0081.O_0001
    public Object invokeSuspend(Object obj) throws Throwable {
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.label = 2;
            if (obj instanceof p_0048.O_0008) { throw throwUnchecked(((p_0048.O_0008) obj).exception); }
            return obj;
        }
        this.label = 1;
        if (obj instanceof p_0048.O_0008) { throw throwUnchecked(((p_0048.O_0008) obj).exception); }
        O_0007.O_0003(this.$this_createCoroutineUnintercepted$inlined, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1>, kotlin.Any?>");
        Function2 function2 = this.$this_createCoroutineUnintercepted$inlined;
        O_0021.O_0001(2, function2);
        return function2.invoke(this.$receiver$inlined, this);
    }

    private static <E extends Throwable> RuntimeException throwUnchecked(Throwable th) throws E {
        throw (E) th;
    }
}
