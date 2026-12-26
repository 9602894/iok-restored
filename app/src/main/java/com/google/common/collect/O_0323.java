package com.google.common.collect;

import java.util.AbstractMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0323 extends O_0027 {
    final /* synthetic */ O_0240 this$1;

    public O_0323(O_0240 o_0240) {
        this.this$1 = o_0240;
    }

    @Override // com.google.common.collect.O_0062
    public boolean isPartialView() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.this$1.this$0.size();
    }

    @Override // com.google.common.collect.O_0027, com.google.common.collect.O_0062
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // java.util.List
    public Map.Entry<Object, Object> get(int i) {
        return new AbstractMap.SimpleImmutableEntry(this.this$1.this$0.f3570O_0005.asList().get(i), this.this$1.this$0.f3571O_0009.get(i));
    }
}
