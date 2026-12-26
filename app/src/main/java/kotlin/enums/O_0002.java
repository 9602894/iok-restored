package kotlin.enums;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.O_0012;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0002 extends O_0012 implements Function0 {
    final /* synthetic */ Enum<Object>[] $entries;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O_0002(Enum<Object>[] enumArr) {
        super(0);
        this.$entries = enumArr;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Enum<Object>[] invoke() {
        return this.$entries;
    }
}
