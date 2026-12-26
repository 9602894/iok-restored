package kotlinx.coroutines;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0064 extends kotlinx.coroutines.internal.O_0011 {
    public O_0064(kotlin.coroutines.O_0008 arg0, kotlin.coroutines.O_0004 arg1) { super(arg0, arg1); }


    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public ThreadLocal f4124O_0006;

    @Override // kotlinx.coroutines.internal.O_0011, kotlinx.coroutines.O_0042
    public final void O_0003(Object obj) {
        ThreadLocal threadLocal = this.f4124O_0006;
        p_0048.O_0005 o_0005 = (p_0048.O_0005) threadLocal.get();
        if (o_0005 != null) {
            kotlinx.coroutines.internal.O_0018.O_0001((kotlin.coroutines.O_0004) o_0005.component1(), o_0005.component2());
            threadLocal.set(null);
        }
        Object objO_0010 = O_0026.O_0010(obj);
        kotlin.coroutines.O_0008 o_0008 = this.f4154O_0003;
        kotlin.coroutines.O_0004 context = o_0008.getContext();
        Object objO_0002 = kotlinx.coroutines.internal.O_0018.O_0002(context, null);
        O_0064 o_0064O_0014 = objO_0002 != kotlinx.coroutines.internal.O_0018.f4156O_0001 ? O_0026.O_0014(o_0008, context, objO_0002) : null;
        try {
            try { o_0008.resumeWith(objO_0010); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        } finally {
            if (o_0064O_0014 == null || o_0064O_0014.O_0030()) {
                kotlinx.coroutines.internal.O_0018.O_0001(context, objO_0002);
            }
        }
    }

    public final boolean O_0030() {
        ThreadLocal threadLocal = this.f4124O_0006;
        if (threadLocal.get() == null) {
            return false;
        }
        threadLocal.set(null);
        return true;
    }
}
