package com.google.common.collect;

import java.util.Map;
import javax.annotation.CheckForNull;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'KEY' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0167 implements com.google.common.base.O_0004 {
    public static final O_0167 KEY;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final /* synthetic */ O_0167[] f3632O_0001;
    public static final O_0167 VALUE;

    static {
        final String str = "KEY";
        final int i = 0;
        O_0167 o_0167 = new O_0167(str, i) { // from class: com.google.common.collect.O_0360
            @Override // com.google.common.collect.O_0167, com.google.common.base.O_0004
            @CheckForNull
            public Object apply(Map.Entry<?, ?> entry) {
                return entry.getKey();
            }
        };
        KEY = o_0167;
        final String str2 = "VALUE";
        final int i2 = 1;
        O_0167 o_01672 = new O_0167(str2, i2) { // from class: com.google.common.collect.O_0361
            @Override // com.google.common.collect.O_0167, com.google.common.base.O_0004
            @CheckForNull
            public Object apply(Map.Entry<?, ?> entry) {
                return entry.getValue();
            }
        };
        VALUE = o_01672;
        f3632O_0001 = new O_0167[]{o_0167, o_01672};
    }

    public O_0167(String str, int i, O_0247 o_0247) {
        super(str, i);
    }

    public static O_0167 valueOf(String str) {
        return (O_0167) Enum.valueOf(O_0167.class, str);
    }

    public static O_0167[] values() {
        return (O_0167[]) f3632O_0001.clone();
    }

    public abstract /* synthetic */ Object apply(Object obj);
}
