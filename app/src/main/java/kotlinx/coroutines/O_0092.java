package kotlinx.coroutines;

import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0092 implements kotlin.coroutines.O_0012, kotlin.coroutines.O_0014 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final O_0092 f4125O_0001 = new O_0092();

    @Override // kotlin.coroutines.O_0004
    public final <R> R fold(R obj, Function2<? super R, ? super kotlin.coroutines.O_0012, ? extends R> operation) {
        kotlin.jvm.internal.O_0007.O_0005(operation, "operation");
        return operation.invoke(obj, this);
    }

    @Override // kotlin.coroutines.O_0004
    public final <E extends kotlin.coroutines.O_0012> E get(kotlin.coroutines.O_0014 o_0014) {
        return (E) com.bumptech.glide.O_0003.O_0009(this, o_0014);
    }

    @Override // kotlin.coroutines.O_0012
    public final kotlin.coroutines.O_0014 getKey() {
        return this;
    }

    @Override // kotlin.coroutines.O_0004
    public final kotlin.coroutines.O_0004 minusKey(kotlin.coroutines.O_0014 o_0014) {
        return com.bumptech.glide.O_0003.O_0015(this, o_0014);
    }

    @Override // kotlin.coroutines.O_0004
    public final kotlin.coroutines.O_0004 plus(kotlin.coroutines.O_0004 context) {
        kotlin.jvm.internal.O_0007.O_0005(context, "context");
        return context == kotlin.coroutines.O_0011.INSTANCE ? this : (kotlin.coroutines.O_0004) context.fold(this, kotlin.coroutines.O_0013.INSTANCE);
    }
}
