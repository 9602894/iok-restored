package p_0077;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class O_0001 {
    public static final O_0001 DEFAULT;
    public static final O_0001 FIRST_CACHE_THEN_REQUEST;
    public static final O_0001 IF_NONE_CACHE_REQUEST;
    public static final O_0001 NO_CACHE;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final /* synthetic */ O_0001[] f1622O_0001;
    public static final O_0001 REQUEST_FAILED_READ_CACHE;

    static {
        O_0001 o_0001 = new O_0001("DEFAULT", 0);
        DEFAULT = o_0001;
        O_0001 o_00012 = new O_0001("NO_CACHE", 1);
        NO_CACHE = o_00012;
        O_0001 o_00013 = new O_0001("REQUEST_FAILED_READ_CACHE", 2);
        REQUEST_FAILED_READ_CACHE = o_00013;
        O_0001 o_00014 = new O_0001("IF_NONE_CACHE_REQUEST", 3);
        IF_NONE_CACHE_REQUEST = o_00014;
        O_0001 o_00015 = new O_0001("FIRST_CACHE_THEN_REQUEST", 4);
        FIRST_CACHE_THEN_REQUEST = o_00015;
        f1622O_0001 = new O_0001[]{o_0001, o_00012, o_00013, o_00014, o_00015};
    }

    public static O_0001 valueOf(String str) {
        return (O_0001) Enum.valueOf(O_0001.class, str);
    }

    public static O_0001[] values() {
        return (O_0001[]) f1622O_0001.clone();
    }
}
