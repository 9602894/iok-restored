package p_0032;

/* JADX INFO: loaded from: classes.dex */
public abstract class O_0010 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final O_0008 f817O_0001 = new O_0008(0);

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final O_0008 f818O_0002 = new O_0008(1);

    public static void O_0001(String str, boolean z) {
        if (!z) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void O_0002(Object obj) {
        O_0003(obj, "Argument must not be null");
    }

    public static void O_0003(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }
}
