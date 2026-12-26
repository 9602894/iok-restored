package p_0004;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class O_0003 implements Comparable<O_0003>, java.io.Serializable {
    private final String name;
    private final int ordinal;
    private O_0003(String str, int i) { this.name = str; this.ordinal = i; }
    public final String name() { return this.name; }
    public final int ordinal() { return this.ordinal; }
    public int compareTo(O_0003 other) { return Integer.compare(this.ordinal, other.ordinal); }
    public String toString() { return this.name; }
    public static final O_0003 NONE;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final /* synthetic */ O_0003[] f187O_0001;
    public static final O_0003 SOURCE;
    public static final O_0003 TRANSFORMED;

    static {
        O_0003 o_0003 = new O_0003("SOURCE", 0);
        SOURCE = o_0003;
        O_0003 o_00032 = new O_0003("TRANSFORMED", 1);
        TRANSFORMED = o_00032;
        O_0003 o_00033 = new O_0003("NONE", 2);
        NONE = o_00033;
        f187O_0001 = new O_0003[]{o_0003, o_00032, o_00033};
    }

    public static O_0003 valueOf(String str) {
        for (O_0003 v : values()) { if (v.name().equals(str)) return v; } throw new IllegalArgumentException(str);
    }

    public static O_0003[] values() {
        return (O_0003[]) f187O_0001.clone();
    }
}
