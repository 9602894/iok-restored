package kotlinx.coroutines.scheduling;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class O_0003 implements Comparable<O_0003>, java.io.Serializable {
    private final String name;
    private final int ordinal;
    private O_0003(String str, int i) { this.name = str; this.ordinal = i; }
    public final String name() { return this.name; }
    public final int ordinal() { return this.ordinal; }
    public int compareTo(O_0003 other) { return Integer.compare(this.ordinal, other.ordinal); }
    public String toString() { return this.name; }
    public static final O_0003 BLOCKING;
    public static final O_0003 CPU_ACQUIRED;
    public static final O_0003 DORMANT;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final /* synthetic */ O_0003[] f4171O_0001;
    public static final O_0003 PARKING;
    public static final O_0003 TERMINATED;

    static {
        O_0003 o_0003 = new O_0003("CPU_ACQUIRED", 0);
        CPU_ACQUIRED = o_0003;
        O_0003 o_00032 = new O_0003("BLOCKING", 1);
        BLOCKING = o_00032;
        O_0003 o_00033 = new O_0003("PARKING", 2);
        PARKING = o_00033;
        O_0003 o_00034 = new O_0003("DORMANT", 3);
        DORMANT = o_00034;
        O_0003 o_00035 = new O_0003("TERMINATED", 4);
        TERMINATED = o_00035;
        f4171O_0001 = new O_0003[]{o_0003, o_00032, o_00033, o_00034, o_00035};
    }

    public static O_0003 valueOf(String str) {
        for (O_0003 v : values()) { if (v.name().equals(str)) return v; } throw new IllegalArgumentException(str);
    }

    public static O_0003[] values() {
        return (O_0003[]) f4171O_0001.clone();
    }
}
