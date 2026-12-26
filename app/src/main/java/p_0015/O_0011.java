package p_0015;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class O_0011 implements Comparable<O_0011>, java.io.Serializable {
    private final String name;
    private final int ordinal;
    private O_0011(String str, int i) { this.name = str; this.ordinal = i; }
    public final String name() { return this.name; }
    public final int ordinal() { return this.ordinal; }
    public int compareTo(O_0011 other) { return Integer.compare(this.ordinal, other.ordinal); }
    public String toString() { return this.name; }
    public static final O_0011 DATA_CACHE;
    public static final O_0011 ENCODE;
    public static final O_0011 FINISHED;
    public static final O_0011 INITIALIZE;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final /* synthetic */ O_0011[] f260O_0001;
    public static final O_0011 RESOURCE_CACHE;
    public static final O_0011 SOURCE;

    static {
        O_0011 o_0011 = new O_0011("INITIALIZE", 0);
        INITIALIZE = o_0011;
        O_0011 o00000O00oOOo000000OOOo00OOOo0OooOO00OO1 = new O_0011("RESOURCE_CACHE", 1);
        RESOURCE_CACHE = o00000O00oOOo000000OOOo00OOOo0OooOO00OO1;
        O_0011 o00000O00oOOo000000OOOo00OOOo0OooOO00OO2 = new O_0011("DATA_CACHE", 2);
        DATA_CACHE = o00000O00oOOo000000OOOo00OOOo0OooOO00OO2;
        O_0011 o00000O00oOOo000000OOOo00OOOo0OooOO00OO3 = new O_0011("SOURCE", 3);
        SOURCE = o00000O00oOOo000000OOOo00OOOo0OooOO00OO3;
        O_0011 o00000O00oOOo000000OOOo00OOOo0OooOO00OO4 = new O_0011("ENCODE", 4);
        ENCODE = o00000O00oOOo000000OOOo00OOOo0OooOO00OO4;
        O_0011 o00000O00oOOo000000OOOo00OOOo0OooOO00OO5 = new O_0011("FINISHED", 5);
        FINISHED = o00000O00oOOo000000OOOo00OOOo0OooOO00OO5;
        f260O_0001 = new O_0011[]{o_0011, o00000O00oOOo000000OOOo00OOOo0OooOO00OO1, o00000O00oOOo000000OOOo00OOOo0OooOO00OO2, o00000O00oOOo000000OOOo00OOOo0OooOO00OO3, o00000O00oOOo000000OOOo00OOOo0OooOO00OO4, o00000O00oOOo000000OOOo00OOOo0OooOO00OO5};
    }

    public static O_0011 valueOf(String str) {
        for (O_0011 v : values()) { if (v.name().equals(str)) return v; } throw new IllegalArgumentException(str);
    }

    public static O_0011[] values() {
        return (O_0011[]) f260O_0001.clone();
    }
}
