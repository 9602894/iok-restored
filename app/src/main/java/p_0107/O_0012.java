package p_0107;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class O_0012 implements Comparable<O_0012>, java.io.Serializable {
    private final String name;
    private final int ordinal;
    private O_0012(String str, int i) { this.name = str; this.ordinal = i; }
    public final String name() { return this.name; }
    public final int ordinal() { return this.ordinal; }
    public int compareTo(O_0012 other) { return Integer.compare(this.ordinal, other.ordinal); }
    public String toString() { return this.name; }
    public static final O_0012 INTERNAL;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final /* synthetic */ O_0012[] f1700O_0001;
    public static final O_0012 PRIVATE;
    public static final O_0012 PROTECTED;
    public static final O_0012 PUBLIC;

    static {
        O_0012 o_0012 = new O_0012("PUBLIC", 0);
        PUBLIC = o_0012;
        O_0012 o_00122 = new O_0012("PROTECTED", 1);
        PROTECTED = o_00122;
        O_0012 o_00123 = new O_0012("INTERNAL", 2);
        INTERNAL = o_00123;
        O_0012 o_00124 = new O_0012("PRIVATE", 3);
        PRIVATE = o_00124;
        f1700O_0001 = new O_0012[]{o_0012, o_00122, o_00123, o_00124};
    }

    public static O_0012 valueOf(String str) {
        for (O_0012 v : values()) { if (v.name().equals(str)) return v; } throw new IllegalArgumentException(str);
    }

    public static O_0012[] values() {
        return (O_0012[]) f1700O_0001.clone();
    }
}
