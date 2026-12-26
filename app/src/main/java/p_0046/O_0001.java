package p_0046;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class O_0001 implements Comparable<O_0001>, java.io.Serializable {
    private final String name;
    private final int ordinal;
    private O_0001(String str, int i) { this.name = str; this.ordinal = i; }
    public final String name() { return this.name; }
    public final int ordinal() { return this.ordinal; }
    public int compareTo(O_0001 other) { return Integer.compare(this.ordinal, other.ordinal); }
    public String toString() { return this.name; }
    public static final O_0001 BASIC;
    public static final O_0001 BODY;
    public static final O_0001 HEADERS;
    public static final O_0001 NONE;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final /* synthetic */ O_0001[] f1627O_0001;

    static {
        O_0001 o_0001 = new O_0001("NONE", 0);
        NONE = o_0001;
        O_0001 o_00012 = new O_0001("BASIC", 1);
        BASIC = o_00012;
        O_0001 o_00013 = new O_0001("HEADERS", 2);
        HEADERS = o_00013;
        O_0001 o_00014 = new O_0001("BODY", 3);
        BODY = o_00014;
        f1627O_0001 = new O_0001[]{o_0001, o_00012, o_00013, o_00014};
    }

    public static O_0001 valueOf(String str) {
        for (O_0001 v : values()) { if (v.name().equals(str)) return v; } throw new IllegalArgumentException(str);
    }

    public static O_0001[] values() {
        return (O_0001[]) f1627O_0001.clone();
    }
}
