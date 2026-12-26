package kotlinx.coroutines;

import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0011 extends kotlin.jvm.internal.O_0012 implements Function2<kotlin.coroutines.O_0004, kotlin.coroutines.O_0012, kotlin.coroutines.O_0004> {
    public static final O_0011 INSTANCE = new O_0011();

    public O_0011() {
        super(2);
    }

    // kotlin.jvm.functions.Function2
    public final kotlin.coroutines.O_0004 invoke(kotlin.coroutines.O_0004 o_0004, kotlin.coroutines.O_0012 o_0012) {
        return o_0004.plus(o_0012);
    }
}
