package com.google.common.collect;

import java.util.AbstractMap;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0152 extends O_0173 {
    public O_0152() { super(); }

    public O_0152(int arg0) { super(arg0); }

    @Override // com.google.common.collect.O_0173
    public final int O_0002(Iterable iterable) {
        if (iterable instanceof Set) {
            return Math.max(4, ((Set) iterable).size());
        }
        return 4;
    }

    @Override // com.google.common.collect.O_0173
    public final O_0128 O_0003(int i) {
        return O_0058.builderWithExpectedSize(i);
    }

    @Override // com.google.common.collect.O_0173
    public final O_0173 O_0006(Object obj, Object obj2) {
        super.O_0006(obj, obj2);
        return this;
    }

    public final O_0121 O_0008() {
        AbstractMap abstractMap = this.f3534O_0001;
        return abstractMap == null ? O_0121.of() : O_0121.fromMapBuilderEntries(abstractMap.entrySet(), null);
    }

    public final void O_0010(Object obj, Object obj2) {
        super.O_0006(obj, obj2);
    }
}
