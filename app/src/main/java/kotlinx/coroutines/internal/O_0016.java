package kotlinx.coroutines.internal;

import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.O_0091;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0016 extends kotlin.jvm.internal.O_0012 implements Function2<Object, kotlin.coroutines.O_0012, Object> {
    public static final O_0016 INSTANCE = new O_0016();

    public O_0016() {
        super(2);
    }

    // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, kotlin.coroutines.O_0012 o_0012) {
        if (!(o_0012 instanceof O_0091)) {
            return obj;
        }
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        int iIntValue = num != null ? num.intValue() : 1;
        return iIntValue == 0 ? o_0012 : Integer.valueOf(iIntValue + 1);
    }
}
