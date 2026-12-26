package com.google.common.collect;

import java.util.AbstractMap;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0095 extends O_0173 {
    public O_0095() { super(); }

    public O_0095(int arg0) { super(arg0); }

    @Override // com.google.common.collect.O_0173
    public final O_0173 O_0006(Object obj, Object obj2) {
        super.O_0006(obj, obj2);
        return this;
    }

    public final O_0034 O_0008() {
        AbstractMap abstractMap = this.f3534O_0001;
        return abstractMap == null ? O_0034.of() : O_0034.fromMapBuilderEntries(abstractMap.entrySet(), null);
    }

    public final void O_0010(Object obj, Object obj2) {
        super.O_0006(obj, obj2);
    }
}
