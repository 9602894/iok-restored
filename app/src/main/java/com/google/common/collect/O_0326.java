package com.google.common.collect;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0326 extends O_0027 {
    final /* synthetic */ O_0190 this$0;

    public O_0326(O_0190 o_0190) {
        this.this$0 = o_0190;
    }

    @Override // java.util.List
    public Object get(int i) {
        return this.this$0.get(i);
    }

    @Override // com.google.common.collect.O_0062
    public boolean isPartialView() {
        return this.this$0.isPartialView();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.this$0.size();
    }

    @Override // com.google.common.collect.O_0027, com.google.common.collect.O_0062
    public Object writeReplace() {
        return super.writeReplace();
    }
}
