package kotlin.coroutines;

import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0001 implements O_0012 {
    private final O_0014 key;

    public O_0001(O_0014 o_0014) {
        this.key = o_0014;
    }

    // kotlin.coroutines.O_0004
    public <R> R fold(R r, Function2<? super R, ? super O_0012, ? extends R> operation) {
        kotlin.jvm.internal.O_0007.O_0005(operation, "operation");
        return operation.invoke(r, this);
    }

    @Override // kotlin.coroutines.O_0004
    public <E extends O_0012> E get(O_0014 o_0014) {
        return (E) com.bumptech.glide.O_0003.O_0009(this, o_0014);
    }

    @Override // kotlin.coroutines.O_0012
    public O_0014 getKey() {
        return this.key;
    }

    @Override // kotlin.coroutines.O_0004
    public O_0004 minusKey(O_0014 o_0014) {
        return com.bumptech.glide.O_0003.O_0015(this, o_0014);
    }

    @Override // kotlin.coroutines.O_0004
    public O_0004 plus(O_0004 context) {
        kotlin.jvm.internal.O_0007.O_0005(context, "context");
        return context == O_0011.INSTANCE ? this : (O_0004) context.fold(this, O_0013.INSTANCE);
    }
}
