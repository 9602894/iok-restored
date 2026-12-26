package kotlin.coroutines;

import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0006 extends kotlin.jvm.internal.O_0012 implements Function2<String, O_0012, String> {
    public static final O_0006 INSTANCE = new O_0006();

    public O_0006() {
        super(2);
    }

    // kotlin.jvm.functions.Function2
    public final String invoke(String acc, O_0012 element) {
        kotlin.jvm.internal.O_0007.O_0005(acc, "acc");
        kotlin.jvm.internal.O_0007.O_0005(element, "element");
        if (acc.length() == 0) {
            return element.toString();
        }
        return acc + ", " + element;
    }
}
