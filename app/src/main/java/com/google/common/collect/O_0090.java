package com.google.common.collect;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'STRONG' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0090 implements Comparable<O_0090>, java.io.Serializable {
    private final String name;
    private final int ordinal;
    private O_0090(String str, int i) { this.name = str; this.ordinal = i; }
    public final String name() { return this.name; }
    public final int ordinal() { return this.ordinal; }
    public int compareTo(O_0090 other) { return Integer.compare(this.ordinal, other.ordinal); }
    public String toString() { return this.name; }

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final /* synthetic */ O_0090[] f3609O_0001;
    public static final O_0090 STRONG;
    public static final O_0090 WEAK;

    static {
        final String str = "STRONG";
        final int i = 0;
        O_0090 o_0090 = new O_0090(str, i) { // from class: com.google.common.collect.O_0358
            @Override // com.google.common.collect.O_0090
            public com.google.common.base.O_0013 defaultEquivalence() {
                return com.google.common.base.O_0013.equals();
            }
        };
        STRONG = o_0090;
        final String str2 = "WEAK";
        final int i2 = 1;
        O_0090 o_00902 = new O_0090(str2, i2) { // from class: com.google.common.collect.O_0359
            @Override // com.google.common.collect.O_0090
            public com.google.common.base.O_0013 defaultEquivalence() {
                return com.google.common.base.O_0013.identity();
            }
        };
        WEAK = o_00902;
        f3609O_0001 = new O_0090[]{o_0090, o_00902};
    }

    public O_0090(String str, int i, O_0279 o_0279) {
        this(str, i);
    }

    public static O_0090 valueOf(String str) {
        for (O_0090 v : values()) { if (v.name().equals(str)) return v; } throw new IllegalArgumentException(str);
    }

    public static O_0090[] values() {
        return (O_0090[]) f3609O_0001.clone();
    }

    public abstract com.google.common.base.O_0013 defaultEquivalence();
}
