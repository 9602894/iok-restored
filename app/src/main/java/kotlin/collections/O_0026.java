package kotlin.collections;

import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0026 extends p_0047.O_0001 {
    public static LinkedHashSet O_0043(Set set, Set elements) {
        kotlin.jvm.internal.O_0007.O_0005(set, "<this>");
        kotlin.jvm.internal.O_0007.O_0005(elements, "elements");
        LinkedHashSet linkedHashSet = new LinkedHashSet(O_0040.O_0025(set.size() + Integer.valueOf(elements.size()).intValue()));
        linkedHashSet.addAll(set);
        linkedHashSet.addAll(elements);
        return linkedHashSet;
    }
}
