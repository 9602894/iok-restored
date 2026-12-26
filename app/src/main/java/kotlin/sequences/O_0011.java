package kotlin.sequences;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0011 extends kotlin.jvm.internal.O_0012 implements Function1 {
    public static final O_0011 INSTANCE = new O_0011();

    public O_0011() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(Object obj) {
        return Boolean.valueOf(obj == null);
    }
}
