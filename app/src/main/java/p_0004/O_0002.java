package p_0004;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class O_0002 implements Comparable<O_0002>, java.io.Serializable {
    private final String name;
    private final int ordinal;
    private O_0002(String str, int i) { this.name = str; this.ordinal = i; }
    public final String name() { return this.name; }
    public final int ordinal() { return this.ordinal; }
    public int compareTo(O_0002 other) { return Integer.compare(this.ordinal, other.ordinal); }
    public String toString() { return this.name; }
    public static final O_0002 DEFAULT;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final /* synthetic */ O_0002[] f186O_0001;
    public static final O_0002 PREFER_ARGB_8888;
    public static final O_0002 PREFER_RGB_565;

    static {
        O_0002 o_0002 = new O_0002("PREFER_ARGB_8888", 0);
        PREFER_ARGB_8888 = o_0002;
        O_0002 o_00022 = new O_0002("PREFER_RGB_565", 1);
        PREFER_RGB_565 = o_00022;
        f186O_0001 = new O_0002[]{o_0002, o_00022};
        DEFAULT = o_0002;
    }

    public static O_0002 valueOf(String str) {
        for (O_0002 v : values()) { if (v.name().equals(str)) return v; } throw new IllegalArgumentException(str);
    }

    public static O_0002[] values() {
        return (O_0002[]) f186O_0001.clone();
    }
}
