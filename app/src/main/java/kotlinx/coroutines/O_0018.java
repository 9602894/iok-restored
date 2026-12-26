package kotlinx.coroutines;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0018 extends kotlin.coroutines.O_0001 implements kotlin.coroutines.O_0007 {
    public static final O_0022 Key = new O_0022(kotlin.coroutines.O_0010.f4016O_0001, O_0017.INSTANCE);

    public O_0018() {
        super(kotlin.coroutines.O_0010.f4016O_0001);
    }

    public abstract void dispatch(kotlin.coroutines.O_0004 o_0004, Runnable runnable);

    public void dispatchYield(kotlin.coroutines.O_0004 o_0004, Runnable runnable) {
        dispatch(o_0004, runnable);
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.O_0012] */
    @Override // kotlin.coroutines.O_0001, kotlin.coroutines.O_0004
    public <E extends kotlin.coroutines.O_0012> E get(kotlin.coroutines.O_0014 key) {
        kotlin.jvm.internal.O_0007.O_0005(key, "key");
        if (!(key instanceof O_0022)) {
            if (kotlin.coroutines.O_0010.f4016O_0001 == key) {
                return this;
            }
            return null;
        }
        O_0022 o_0022 = (O_0022) key;
        kotlin.coroutines.O_0014 key2 = getKey();
        kotlin.jvm.internal.O_0007.O_0005(key2, "key");
        if (key2 != o_0022 && o_0022.f4077O_0002 != key2) {
            return null;
        }
        E e = (E) o_0022.f4076O_0001.invoke(this);
        if (e instanceof kotlin.coroutines.O_0012) {
            return e;
        }
        return null;
    }

    @Override // kotlin.coroutines.O_0007
    public final <T> kotlin.coroutines.O_0008 interceptContinuation(kotlin.coroutines.O_0008 o_0008) {
        return new kotlinx.coroutines.internal.O_0003(this, o_0008);
    }

    public boolean isDispatchNeeded(kotlin.coroutines.O_0004 o_0004) {
        return !(this instanceof O_0082);
    }

    public O_0018 limitedParallelism(int i) {
        kotlinx.coroutines.internal.O_0001.O_0001(i);
        return new kotlinx.coroutines.internal.O_0006(this, i);
    }

    /* JADX WARN: Type inference failed for: r3v4, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.O_0012] */
    @Override // kotlin.coroutines.O_0001, kotlin.coroutines.O_0004
    public kotlin.coroutines.O_0004 minusKey(kotlin.coroutines.O_0014 key) {
        kotlin.jvm.internal.O_0007.O_0005(key, "key");
        if (key instanceof O_0022) {
            O_0022 o_0022 = (O_0022) key;
            kotlin.coroutines.O_0014 key2 = getKey();
            kotlin.jvm.internal.O_0007.O_0005(key2, "key");
            if ((key2 == o_0022 || o_0022.f4077O_0002 == key2) && ((kotlin.coroutines.O_0012) o_0022.f4076O_0001.invoke(this)) != null) {
                return kotlin.coroutines.O_0011.INSTANCE;
            }
        } else if (kotlin.coroutines.O_0010.f4016O_0001 == key) {
            return kotlin.coroutines.O_0011.INSTANCE;
        }
        return this;
    }

    public final O_0018 plus(O_0018 o_0018) {
        return o_0018;
    }

    @Override // kotlin.coroutines.O_0007
    public final void releaseInterceptedContinuation(kotlin.coroutines.O_0008 o_0008) {
        ((kotlinx.coroutines.internal.O_0003) o_0008).O_0007();
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + O_0026.O_0003(this);
    }
}
