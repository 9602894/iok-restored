package kotlinx.coroutines;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0094 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final ThreadLocal f4122O_0001 = new ThreadLocal();

    public static O_0061 O_0001() {
        ThreadLocal threadLocal = f4122O_0001;
        O_0061 o_0061 = (O_0061) threadLocal.get();
        if (o_0061 != null) {
            return o_0061;
        }
        O_0003 o_0003 = new O_0003(Thread.currentThread());
        threadLocal.set(o_0003);
        return o_0003;
    }
}
