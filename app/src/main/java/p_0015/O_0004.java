package p_0015;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class O_0004 implements Comparable<O_0004>, java.io.Serializable {
    private final String name;
    private final int ordinal;
    private O_0004(String str, int i) { this.name = str; this.ordinal = i; }
    public final String name() { return this.name; }
    public final int ordinal() { return this.ordinal; }
    public int compareTo(O_0004 other) { return Integer.compare(this.ordinal, other.ordinal); }
    public String toString() { return this.name; }
    public static final O_0004 DECODE_DATA;
    public static final O_0004 INITIALIZE;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final /* synthetic */ O_0004[] f259O_0001;
    public static final O_0004 SWITCH_TO_SOURCE_SERVICE;

    static {
        O_0004 o_0004 = new O_0004("INITIALIZE", 0);
        INITIALIZE = o_0004;
        O_0004 o_00042 = new O_0004("SWITCH_TO_SOURCE_SERVICE", 1);
        SWITCH_TO_SOURCE_SERVICE = o_00042;
        O_0004 o_00043 = new O_0004("DECODE_DATA", 2);
        DECODE_DATA = o_00043;
        f259O_0001 = new O_0004[]{o_0004, o_00042, o_00043};
    }

    public static O_0004 valueOf(String str) {
        for (O_0004 v : values()) { if (v.name().equals(str)) return v; } throw new IllegalArgumentException(str);
    }

    public static O_0004[] values() {
        return (O_0004[]) f259O_0001.clone();
    }
}
