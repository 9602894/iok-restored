package kotlin.coroutines;

import java.io.Serializable;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0011 implements O_0004, Serializable {
    public static final O_0011 INSTANCE = new O_0011();
    private static final long serialVersionUID = 0;

    private final Object readResolve() {
        return INSTANCE;
    }

    @Override // kotlin.coroutines.O_0004
    public <R> R fold(R r, Function2<? super R, ? super O_0012, ? extends R> operation) {
        kotlin.jvm.internal.O_0007.O_0005(operation, "operation");
        return r;
    }

    @Override // kotlin.coroutines.O_0004
    public <E extends O_0012> E get(O_0014 key) {
        kotlin.jvm.internal.O_0007.O_0005(key, "key");
        return null;
    }

    public int hashCode() {
        return 0;
    }

    @Override // kotlin.coroutines.O_0004
    public O_0004 minusKey(O_0014 key) {
        kotlin.jvm.internal.O_0007.O_0005(key, "key");
        return this;
    }

    @Override // kotlin.coroutines.O_0004
    public O_0004 plus(O_0004 context) {
        kotlin.jvm.internal.O_0007.O_0005(context, "context");
        return context;
    }

    public String toString() {
        return "EmptyCoroutineContext";
    }
}
