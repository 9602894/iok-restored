package kotlin.coroutines;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.O_0016;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0005 extends kotlin.jvm.internal.O_0012 implements Function2<p_0048.O_0013, O_0012, p_0048.O_0013> {
    final /* synthetic */ O_0004[] $elements;
    final /* synthetic */ O_0016 $index;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O_0005(O_0004[] o_0004Arr, O_0016 o_0016) {
        super(2);
        this.$elements = o_0004Arr;
        this.$index = o_0016;
    }


    public final p_0048.O_0013 invoke(p_0048.O_0013 o_0013, O_0012 element) {
        kotlin.jvm.internal.O_0007.O_0005(o_0013, "<anonymous parameter 0>");
        kotlin.jvm.internal.O_0007.O_0005(element, "element");
        O_0004[] o_0004Arr = this.$elements;
        O_0016 o_0016 = this.$index;
        int i = o_0016.element;
        o_0016.element = i + 1;
        o_0004Arr[i] = element;
        return p_0048.O_0013.f1681O_0001;
    }
}
