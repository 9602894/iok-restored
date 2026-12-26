package p_0208;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0001 extends Error {
    public O_0001() {
        super("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    public O_0001(String str) {
        super(str);
    }

    public O_0001(String str, Throwable th) {
        super(str, th);
    }

    public O_0001(Throwable th) {
        super(th);
    }
}
