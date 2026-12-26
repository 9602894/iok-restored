package kotlin.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0040 extends p_0050.O_0003 {
    public static O_0019 O_0020() {
        O_0019 o_0019 = O_0019.INSTANCE;
        kotlin.jvm.internal.O_0007.O_0003(o_0019, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.emptyMap, V of kotlin.collections.MapsKt__MapsKt.emptyMap>");
        return o_0019;
    }

    public static int O_0025(int i) {
        if (i < 0) {
            return i;
        }
        if (i < 3) {
            return i + 1;
        }
        if (i < 1073741824) {
            return (int) ((i / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    public static Map O_0031(ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return O_0020();
        }
        if (size == 1) {
            p_0048.O_0005 pair = (p_0048.O_0005) arrayList.get(0);
            kotlin.jvm.internal.O_0007.O_0005(pair, "pair");
            Map mapSingletonMap = Collections.singletonMap(pair.getFirst(), pair.getSecond());
            kotlin.jvm.internal.O_0007.O_0006(mapSingletonMap, "singletonMap(pair.first, pair.second)");
            return mapSingletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(O_0025(arrayList.size()));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            p_0048.O_0005 o_0005 = (p_0048.O_0005) it.next();
            linkedHashMap.put(o_0005.component1(), o_0005.component2());
        }
        return linkedHashMap;
    }
}
