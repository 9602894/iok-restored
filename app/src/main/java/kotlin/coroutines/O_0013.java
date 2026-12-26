package kotlin.coroutines;

import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0013 extends kotlin.jvm.internal.O_0012 implements Function2<O_0004, O_0012, O_0004> {
    public static final O_0013 INSTANCE = new O_0013();

    public O_0013() {
        super(2);
    }

    // kotlin.jvm.functions.Function2
    public final O_0004 invoke(O_0004 acc, O_0012 element) {
        O_0009 o_0009;
        kotlin.jvm.internal.O_0007.O_0005(acc, "acc");
        kotlin.jvm.internal.O_0007.O_0005(element, "element");
        O_0004 o_0004MinusKey = acc.minusKey(element.getKey());
        O_0011 o_0011 = O_0011.INSTANCE;
        if (o_0004MinusKey == o_0011) {
            return element;
        }
        O_0010 o_0010 = O_0010.f4016O_0001;
        O_0007 o_0007 = (O_0007) o_0004MinusKey.get(o_0010);
        if (o_0007 == null) {
            o_0009 = new O_0009(o_0004MinusKey, element);
        } else {
            O_0004 o_0004MinusKey2 = o_0004MinusKey.minusKey(o_0010);
            if (o_0004MinusKey2 == o_0011) {
                return new O_0009(element, o_0007);
            }
            o_0009 = new O_0009(new O_0009(o_0004MinusKey2, element), o_0007);
        }
        return o_0009;
    }
}
