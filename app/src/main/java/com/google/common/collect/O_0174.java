package com.google.common.collect;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class O_0174 implements Comparable<O_0174>, java.io.Serializable {
    private final String name;
    private final int ordinal;
    private O_0174(String str, int i) { this.name = str; this.ordinal = i; }
    public final String name() { return this.name; }
    public final int ordinal() { return this.ordinal; }
    public int compareTo(O_0174 other) { return Integer.compare(this.ordinal, other.ordinal); }
    public String toString() { return this.name; }

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final /* synthetic */ O_0174[] f3588O_0001;
    public static final O_0174 VALUE;

    static {
        O_0174 o_0174 = new O_0174("VALUE", 0);
        VALUE = o_0174;
        f3588O_0001 = new O_0174[]{o_0174};
    }

    public static O_0174 valueOf(String str) {
        for (O_0174 v : values()) { if (v.name().equals(str)) return v; } throw new IllegalArgumentException(str);
    }

    public static O_0174[] values() {
        return (O_0174[]) f3588O_0001.clone();
    }
}
