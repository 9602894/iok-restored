package kotlin.collections;

import java.util.Collection;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0011 extends O_0004 {
    public static int O_0053(Iterable iterable) {
        kotlin.jvm.internal.O_0007.O_0005(iterable, "<this>");
        if (iterable instanceof Collection) {
            return ((Collection) iterable).size();
        }
        return 10;
    }
}
