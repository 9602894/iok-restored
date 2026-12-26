package p_0020;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class O_0016 implements Comparable<O_0016>, java.io.Serializable {
    private final String name;
    private final int ordinal;
    private O_0016(String str, int i) { this.name = str; this.ordinal = i; }
    public final String name() { return this.name; }
    public final int ordinal() { return this.ordinal; }
    public int compareTo(O_0016 other) { return Integer.compare(this.ordinal, other.ordinal); }
    public String toString() { return this.name; }
    public static final O_0016 MEMORY;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final /* synthetic */ O_0016[] f603O_0001;
    public static final O_0016 QUALITY;

    static {
        O_0016 o_0016 = new O_0016("MEMORY", 0);
        MEMORY = o_0016;
        O_0016 o00000OOoOOO00O00o0ooooooooO000ooooO0001 = new O_0016("QUALITY", 1);
        QUALITY = o00000OOoOOO00O00o0ooooooooO000ooooO0001;
        f603O_0001 = new O_0016[]{o_0016, o00000OOoOOO00O00o0ooooooooO000ooooO0001};
    }

    public static O_0016 valueOf(String str) {
        for (O_0016 v : values()) { if (v.name().equals(str)) return v; } throw new IllegalArgumentException(str);
    }

    public static O_0016[] values() {
        return (O_0016[]) f603O_0001.clone();
    }
}
