package com.google.common.collect;

import java.util.Comparator;
import java.util.List;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'ANY_PRESENT' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0127 implements Comparable<O_0127>, java.io.Serializable {
    private final String name;
    private final int ordinal;
    private O_0127(String str, int i) { this.name = str; this.ordinal = i; }
    public final String name() { return this.name; }
    public final int ordinal() { return this.ordinal; }
    public int compareTo(O_0127 other) { return Integer.compare(this.ordinal, other.ordinal); }
    public String toString() { return this.name; }
    public static final O_0127 ANY_PRESENT;
    public static final O_0127 FIRST_AFTER;
    public static final O_0127 FIRST_PRESENT;
    public static final O_0127 LAST_BEFORE;
    public static final O_0127 LAST_PRESENT;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final /* synthetic */ O_0127[] f3692O_0001;

    static {
        final String str = "ANY_PRESENT";
        final int i = 0;
        O_0127 o_0127 = new O_0127(str, i) { // from class: com.google.common.collect.O_0365
            @Override // com.google.common.collect.O_0127
            public <E> int resultIndex(Comparator<? super E> comparator, E e, List<? extends E> list, int i2) {
                return i2;
            }
        };
        ANY_PRESENT = o_0127;
        final String str2 = "LAST_PRESENT";
        final int i2 = 1;
        O_0127 o00O0000o00O0OOoo0o0ooO00oo000oo00oOOoO1 = new O_0127(str2, i2) { // from class: com.google.common.collect.O_0366
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.O_0127
            public <E> int resultIndex(Comparator<? super E> comparator, E e, List<? extends E> list, int i3) {
                int size = list.size() - 1;
                while (i3 < size) {
                    int i4 = ((i3 + size) + 1) >>> 1;
                    if (comparator.compare(list.get(i4), e) > 0) {
                        size = i4 - 1;
                    } else {
                        i3 = i4;
                    }
                }
                return i3;
            }
        };
        LAST_PRESENT = o00O0000o00O0OOoo0o0ooO00oo000oo00oOOoO1;
        final String str3 = "FIRST_PRESENT";
        final int i3 = 2;
        O_0127 o00O0000o00O0OOoo0o0ooO00oo000oo00oOOoO2 = new O_0127(str3, i3) { // from class: com.google.common.collect.O_0367
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.O_0127
            public <E> int resultIndex(Comparator<? super E> comparator, E e, List<? extends E> list, int i4) {
                int i5 = 0;
                while (i5 < i4) {
                    int i6 = (i5 + i4) >>> 1;
                    if (comparator.compare(list.get(i6), e) < 0) {
                        i5 = i6 + 1;
                    } else {
                        i4 = i6;
                    }
                }
                return i5;
            }
        };
        FIRST_PRESENT = o00O0000o00O0OOoo0o0ooO00oo000oo00oOOoO2;
        final String str4 = "FIRST_AFTER";
        final int i4 = 3;
        O_0127 o00O0000o00O0OOoo0o0ooO00oo000oo00oOOoO3 = new O_0127(str4, i4) { // from class: com.google.common.collect.O_0368
            @Override // com.google.common.collect.O_0127
            public <E> int resultIndex(Comparator<? super E> comparator, E e, List<? extends E> list, int i5) {
                return O_0127.LAST_PRESENT.resultIndex(comparator, e, list, i5) + 1;
            }
        };
        FIRST_AFTER = o00O0000o00O0OOoo0o0ooO00oo000oo00oOOoO3;
        final String str5 = "LAST_BEFORE";
        final int i5 = 4;
        O_0127 o00O0000o00O0OOoo0o0ooO00oo000oo00oOOoO4 = new O_0127(str5, i5) { // from class: com.google.common.collect.O_0369
            @Override // com.google.common.collect.O_0127
            public <E> int resultIndex(Comparator<? super E> comparator, E e, List<? extends E> list, int i6) {
                return O_0127.FIRST_PRESENT.resultIndex(comparator, e, list, i6) - 1;
            }
        };
        LAST_BEFORE = o00O0000o00O0OOoo0o0ooO00oo000oo00oOOoO4;
        f3692O_0001 = new O_0127[]{o_0127, o00O0000o00O0OOoo0o0ooO00oo000oo00oOOoO1, o00O0000o00O0OOoo0o0ooO00oo000oo00oOOoO2, o00O0000o00O0OOoo0o0ooO00oo000oo00oOOoO3, o00O0000o00O0OOoo0o0ooO00oo000oo00oOOoO4};
    }

    public O_0127(String str, int i, Object o_0340) {
        this(str, i);
    }

    public static O_0127 valueOf(String str) {
        for (O_0127 v : values()) { if (v.name().equals(str)) return v; } throw new IllegalArgumentException(str);
    }

    public static O_0127[] values() {
        return (O_0127[]) f3692O_0001.clone();
    }

    public abstract <E> int resultIndex(Comparator<? super E> comparator, E e, List<? extends E> list, int i);
}
