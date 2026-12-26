package kotlinx.coroutines;

import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0015 extends kotlin.jvm.internal.O_0012 implements Function2<kotlin.coroutines.O_0004, kotlin.coroutines.O_0012, kotlin.coroutines.O_0004> {
    final /* synthetic */ boolean $isNewCoroutine;
    final /* synthetic */ kotlin.jvm.internal.O_0017 $leftoverContext;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O_0015(kotlin.jvm.internal.O_0017 o_0017, boolean z) {
        super(2);
        this.$leftoverContext = o_0017;
        this.$isNewCoroutine = z;
    }

    // kotlin.jvm.functions.Function2
    public final kotlin.coroutines.O_0004 invoke(kotlin.coroutines.O_0004 o_0004, kotlin.coroutines.O_0012 o_0012) {
        return o_0004.plus(o_0012);
    }
}
