package com.google.common.util.concurrent;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class O_0017 implements Comparable<O_0017>, java.io.Serializable {
    private final String name;
    private final int ordinal;
    private O_0017(String str, int i) { this.name = str; this.ordinal = i; }
    public final String name() { return this.name; }
    public final int ordinal() { return this.ordinal; }
    public int compareTo(O_0017 other) { return Integer.compare(this.ordinal, other.ordinal); }
    public String toString() { return this.name; }
    public static final O_0017 ALL_INPUT_FUTURES_PROCESSED;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final /* synthetic */ O_0017[] f3762O_0001;
    public static final O_0017 OUTPUT_FUTURE_DONE;

    static {
        O_0017 o_0017 = new O_0017("OUTPUT_FUTURE_DONE", 0);
        OUTPUT_FUTURE_DONE = o_0017;
        O_0017 o_00172 = new O_0017("ALL_INPUT_FUTURES_PROCESSED", 1);
        ALL_INPUT_FUTURES_PROCESSED = o_00172;
        f3762O_0001 = new O_0017[]{o_0017, o_00172};
    }

    public static O_0017 valueOf(String str) {
        for (O_0017 v : values()) { if (v.name().equals(str)) return v; } throw new IllegalArgumentException(str);
    }

    public static O_0017[] values() {
        return (O_0017[]) f3762O_0001.clone();
    }
}
