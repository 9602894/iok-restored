package com.google.common.collect;

import java.util.AbstractMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0337 extends O_0027 {
    final /* synthetic */ O_0243 this$0;

    public O_0337(O_0243 o_0243) {
        this.this$0 = o_0243;
    }

    @Override // com.google.common.collect.O_0062
    public boolean isPartialView() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.this$0.f3672O_0009;
    }

    @Override // com.google.common.collect.O_0027, com.google.common.collect.O_0062
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // java.util.List
    public Map.Entry<Object, Object> get(int i) {
        org.eclipse.jetty.util.O_0007.O_0008(i, this.this$0.f3672O_0009);
        int i2 = i * 2;
        Object obj = this.this$0.f3670O_0006[this.this$0.f3671O_0005 + i2];
        Objects.requireNonNull(obj);
        Object obj2 = this.this$0.f3670O_0006[i2 + (this.this$0.f3671O_0005 ^ 1)];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }
}
