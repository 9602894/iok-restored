package p_0065;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class O_0006 implements Comparable<O_0006>, java.io.Serializable {
    private final String name;
    private final int ordinal;
    private O_0006(String str, int i) { this.name = str; this.ordinal = i; }
    public final String name() { return this.name; }
    public final int ordinal() { return this.ordinal; }
    public int compareTo(O_0006 other) { return Integer.compare(this.ordinal, other.ordinal); }
    public String toString() { return this.name; }
    public static final O_0006 ASYNC;
    public static final O_0006 ERROR;
    public static final O_0006 FORWARD;
    public static final O_0006 INCLUDE;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final /* synthetic */ O_0006[] f1672O_0001;
    public static final O_0006 REQUEST;

    static {
        O_0006 o_0006 = new O_0006("FORWARD", 0);
        FORWARD = o_0006;
        O_0006 o_00062 = new O_0006("INCLUDE", 1);
        INCLUDE = o_00062;
        O_0006 o_00063 = new O_0006("REQUEST", 2);
        REQUEST = o_00063;
        O_0006 o_00064 = new O_0006("ASYNC", 3);
        ASYNC = o_00064;
        O_0006 o_00065 = new O_0006("ERROR", 4);
        ERROR = o_00065;
        f1672O_0001 = new O_0006[]{o_0006, o_00062, o_00063, o_00064, o_00065};
    }

    public static O_0006 valueOf(String str) {
        for (O_0006 v : values()) { if (v.name().equals(str)) return v; } throw new IllegalArgumentException(str);
    }

    public static O_0006[] values() {
        return (O_0006[]) f1672O_0001.clone();
    }
}
