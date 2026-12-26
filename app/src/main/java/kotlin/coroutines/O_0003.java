package kotlin.coroutines;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0003 implements Serializable {
    public static final O_0002 Companion = new O_0002();
    private static final long serialVersionUID = 0;
    private final O_0004[] elements;

    public O_0003(O_0004[] elements) {
        kotlin.jvm.internal.O_0007.O_0005(elements, "elements");
        this.elements = elements;
    }

    private final Object readResolve() {
        O_0004[] o_0004Arr = this.elements;
        O_0004 o_0004Plus = O_0011.INSTANCE;
        for (O_0004 o_0004 : o_0004Arr) {
            o_0004Plus = o_0004Plus.plus(o_0004);
        }
        return o_0004Plus;
    }

    public final O_0004[] getElements() {
        return this.elements;
    }
}
