package kotlinx.coroutines.internal;

import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.O_0091;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0017 extends kotlin.jvm.internal.O_0012 implements Function2<O_0091, kotlin.coroutines.O_0012, O_0091> {
    public static final O_0017 INSTANCE = new O_0017();

    public O_0017() {
        super(2);
    }

    // kotlin.jvm.functions.Function2
    public final O_0091 invoke(O_0091 o_0091, kotlin.coroutines.O_0012 o_0012) {
        if (o_0091 != null) {
            return o_0091;
        }
        if (o_0012 instanceof O_0091) {
            return (O_0091) o_0012;
        }
        return null;
    }
}
