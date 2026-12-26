package com.google.common.collect;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0308 extends O_0027 {
    final /* synthetic */ O_0216 this$0;
    final /* synthetic */ O_0027 val$entryList;

    public O_0308(O_0216 o_0216, O_0027 o_0027) {
        this.val$entryList = o_0027;
        this.this$0 = o_0216;
    }

    @Override // java.util.List
    public Object get(int i) {
        return ((Map.Entry) this.val$entryList.get(i)).getValue();
    }

    @Override // com.google.common.collect.O_0062
    public boolean isPartialView() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.val$entryList.size();
    }

    @Override // com.google.common.collect.O_0027, com.google.common.collect.O_0062
    public Object writeReplace() {
        return super.writeReplace();
    }
}
