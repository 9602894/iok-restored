package com.google.common.collect;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'NEXT_LOWER' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0136 {
    public static final O_0136 INVERTED_INSERTION_INDEX;
    public static final O_0136 NEXT_HIGHER;
    public static final O_0136 NEXT_LOWER;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final /* synthetic */ O_0136[] f3691O_0001;

    static {
        final String str = "NEXT_LOWER";
        final int i = 0;
        O_0136 o_0136 = new O_0136(str, i) { // from class: com.google.common.collect.O_0362
            @Override // com.google.common.collect.O_0136
            public int resultIndex(int i2) {
                return i2 - 1;
            }
        };
        NEXT_LOWER = o_0136;
        final String str2 = "NEXT_HIGHER";
        final int i2 = 1;
        O_0136 o_01362 = new O_0136(str2, i2) { // from class: com.google.common.collect.O_0363
            @Override // com.google.common.collect.O_0136
            public int resultIndex(int i3) {
                return i3;
            }
        };
        NEXT_HIGHER = o_01362;
        final String str3 = "INVERTED_INSERTION_INDEX";
        final int i3 = 2;
        O_0136 o_01363 = new O_0136(str3, i3) { // from class: com.google.common.collect.O_0364
            @Override // com.google.common.collect.O_0136
            public int resultIndex(int i4) {
                return ~i4;
            }
        };
        INVERTED_INSERTION_INDEX = o_01363;
        f3691O_0001 = new O_0136[]{o_0136, o_01362, o_01363};
    }

    public O_0136(String str, int i, O_0340 o_0340) {
        super(str, i);
    }

    public static O_0136 valueOf(String str) {
        return (O_0136) Enum.valueOf(O_0136.class, str);
    }

    public static O_0136[] values() {
        return (O_0136[]) f3691O_0001.clone();
    }

    public abstract int resultIndex(int i);
}
