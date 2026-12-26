package kotlinx.coroutines;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0083 extends kotlin.jvm.internal.O_0012 implements Function1<kotlin.coroutines.O_0012, O_0045> {
    public static final O_0083 INSTANCE = new O_0083();

    public O_0083() {
        super(1);
    }

    // kotlin.jvm.functions.Function1
    public final O_0045 invoke(kotlin.coroutines.O_0012 o_0012) {
        if (o_0012 instanceof O_0045) {
            return (O_0045) o_0012;
        }
        return null;
    }
}
