package kotlinx.coroutines;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0017 extends kotlin.jvm.internal.O_0012 implements Function1<kotlin.coroutines.O_0012, O_0018> {
    public static final O_0017 INSTANCE = new O_0017();

    public O_0017() {
        super(1);
    }

    // kotlin.jvm.functions.Function1
    public final O_0018 invoke(kotlin.coroutines.O_0012 o_0012) {
        if (o_0012 instanceof O_0018) {
            return (O_0018) o_0012;
        }
        return null;
    }
}
