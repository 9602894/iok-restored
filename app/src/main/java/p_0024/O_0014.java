package p_0024;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class O_0014 implements Comparable<O_0014>, java.io.Serializable {
    private final String name;
    private final int ordinal;
    private O_0014(String str, int i) { this.name = str; this.ordinal = i; }
    public final String name() { return this.name; }
    public final int ordinal() { return this.ordinal; }
    public int compareTo(O_0014 other) { return Integer.compare(this.ordinal, other.ordinal); }
    public String toString() { return this.name; }
    public static final O_0014 BYTE_ARRAY;
    public static final O_0014 DIRECT;
    public static final O_0014 INDIRECT;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final /* synthetic */ O_0014[] f1732O_0001;

    static {
        O_0014 o_0014 = new O_0014("BYTE_ARRAY", 0);
        BYTE_ARRAY = o_0014;
        O_0014 o_00142 = new O_0014("DIRECT", 1);
        DIRECT = o_00142;
        O_0014 o_00143 = new O_0014("INDIRECT", 2);
        INDIRECT = o_00143;
        f1732O_0001 = new O_0014[]{o_0014, o_00142, o_00143};
    }

    public static O_0014 valueOf(String str) {
        for (O_0014 v : values()) { if (v.name().equals(str)) return v; } throw new IllegalArgumentException(str);
    }

    public static O_0014[] values() {
        return (O_0014[]) f1732O_0001.clone();
    }
}
