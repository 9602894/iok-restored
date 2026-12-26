package p_0038;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class O_0008 implements Comparable<O_0008>, java.io.Serializable {
    private final String name;
    private final int ordinal;
    private O_0008(String str, int i) { this.name = str; this.ordinal = i; }
    public final String name() { return this.name; }
    public final int ordinal() { return this.ordinal; }
    public int compareTo(O_0008 other) { return Integer.compare(this.ordinal, other.ordinal); }
    public String toString() { return this.name; }
    public static final O_0008 CLEARED;
    public static final O_0008 COMPLETE;
    public static final O_0008 FAILED;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final /* synthetic */ O_0008[] f745O_0001;
    public static final O_0008 PENDING;
    public static final O_0008 RUNNING;
    public static final O_0008 WAITING_FOR_SIZE;

    static {
        O_0008 o_0008 = new O_0008("PENDING", 0);
        PENDING = o_0008;
        O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 = new O_0008(org.eclipse.jetty.util.component.O_0001.RUNNING, 1);
        RUNNING = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001;
        O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002 = new O_0008("WAITING_FOR_SIZE", 2);
        WAITING_FOR_SIZE = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002;
        O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo003 = new O_0008("COMPLETE", 3);
        COMPLETE = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo003;
        O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo004 = new O_0008(org.eclipse.jetty.util.component.O_0001.FAILED, 4);
        FAILED = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo004;
        O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo005 = new O_0008("CLEARED", 5);
        CLEARED = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo005;
        f745O_0001 = new O_0008[]{o_0008, o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001, o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002, o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo003, o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo004, o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo005};
    }

    public static O_0008 valueOf(String str) {
        for (O_0008 v : values()) { if (v.name().equals(str)) return v; } throw new IllegalArgumentException(str);
    }

    public static O_0008[] values() {
        return (O_0008[]) f745O_0001.clone();
    }
}
