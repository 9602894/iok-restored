package com.bumptech.glide;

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
    public static final O_0008 HIGH;
    public static final O_0008 IMMEDIATE;
    public static final O_0008 LOW;
    public static final O_0008 NORMAL;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final /* synthetic */ O_0008[] f2854O_0001;

    static {
        O_0008 o_0008 = new O_0008("IMMEDIATE", 0);
        IMMEDIATE = o_0008;
        O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 = new O_0008("HIGH", 1);
        HIGH = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001;
        O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002 = new O_0008("NORMAL", 2);
        NORMAL = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002;
        O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo003 = new O_0008("LOW", 3);
        LOW = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo003;
        f2854O_0001 = new O_0008[]{o_0008, o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001, o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002, o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo003};
    }

    public static O_0008 valueOf(String str) {
        for (O_0008 v : values()) { if (v.name().equals(str)) return v; } throw new IllegalArgumentException(str);
    }

    public static O_0008[] values() {
        return (O_0008[]) f2854O_0001.clone();
    }
}
