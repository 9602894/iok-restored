package kotlin.coroutines.intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class O_0001 {
    public static final O_0001 COROUTINE_SUSPENDED;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final /* synthetic */ O_0001[] f4017O_0001;
    public static final O_0001 RESUMED;
    public static final O_0001 UNDECIDED;

    static {
        O_0001 o_0001 = new O_0001("COROUTINE_SUSPENDED", 0);
        COROUTINE_SUSPENDED = o_0001;
        O_0001 o_00012 = new O_0001("UNDECIDED", 1);
        UNDECIDED = o_00012;
        O_0001 o_00013 = new O_0001("RESUMED", 2);
        RESUMED = o_00013;
        f4017O_0001 = new O_0001[]{o_0001, o_00012, o_00013};
    }

    public static O_0001 valueOf(String str) {
        return (O_0001) Enum.valueOf(O_0001.class, str);
    }

    public static O_0001[] values() {
        return (O_0001[]) f4017O_0001.clone();
    }
}
