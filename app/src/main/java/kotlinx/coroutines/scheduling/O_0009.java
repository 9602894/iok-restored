package kotlinx.coroutines.scheduling;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0009 extends O_0007 {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final O_0009 f4184O_0002;

    static {
        int i = O_0004.f4192O_0002;
        int i2 = O_0004.f4193O_0003;
        long j = O_0004.f4194O_0006;
        O_0009 o_0009 = new O_0009();
        o_0009.f4186O_0001 = new O_0006(i, i2, j);
        f4184O_0002 = o_0009;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // kotlinx.coroutines.O_0018
    public final String toString() {
        return "Dispatchers.Default";
    }
}
