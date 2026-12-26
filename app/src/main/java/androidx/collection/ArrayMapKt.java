package androidx.collection;

import p_0032.O_0006;
import p_0048.O_0005;
import kotlin.jvm.internal.O_0007;

/* JADX INFO: loaded from: classes.dex */
public final class ArrayMapKt {
    public static final <K, V> ArrayMap<K, V> arrayMapOf() {
        return new ArrayMap<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V> ArrayMap<K, V> arrayMapOf(O_0005... pairs) {
        O_0007.O_0005(pairs, "pairs");
        O_0006 o_0006 = (O_0006) (ArrayMap<K, V>) new ArrayMap(pairs.length);
        for (O_0005 o_0005 : pairs) {
            o_0006.put(o_0005.getFirst(), o_0005.getSecond());
        }
        return o_0006;
    }
}
