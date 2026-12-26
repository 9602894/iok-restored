package com.google.common.collect;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0102 extends O_0238 {
    final /* synthetic */ O_0080 this$0;

    public O_0102(O_0080 o_0080) {
        this.this$0 = o_0080;
    }

    @Override // com.google.common.collect.O_0238
    public O_0049 map() {
        return this.this$0;
    }

    @Override // com.google.common.collect.O_0238, com.google.common.collect.O_0058, com.google.common.collect.O_0062
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // com.google.common.collect.O_0058, com.google.common.collect.O_0062, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public O_0078 iterator() {
        return this.this$0.entryIterator();
    }
}
