package kotlin.collections;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0001 extends kotlin.jvm.internal.O_0012 implements Function1 {
    final /* synthetic */ O_0002 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O_0001(O_0002 o_0002) {
        super(1);
        this.this$0 = o_0002;
    }

    @Override // kotlin.jvm.functions.Function1
    public final CharSequence invoke(Object obj) {
        return obj == this.this$0 ? "(this Collection)" : String.valueOf(obj);
    }
}
