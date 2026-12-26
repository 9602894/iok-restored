package com.google.common.collect;

import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0168 extends O_0080 {
    final /* synthetic */ O_0049 this$0;

    public O_0168(O_0049 o_0049, O_0120 o_0120) {
        this.this$0 = o_0049;
    }

    @Override // com.google.common.collect.O_0049, java.util.Map
    public boolean containsKey(@CheckForNull Object obj) {
        return this.this$0.containsKey(obj);
    }

    @Override // com.google.common.collect.O_0080, com.google.common.collect.O_0049
    public O_0058 createKeySet() {
        return this.this$0.keySet();
    }

    @Override // com.google.common.collect.O_0080
    public O_0078 entryIterator() {
        return new O_0200(this.this$0.entrySet().iterator(), 0);
    }

    @Override // com.google.common.collect.O_0049, java.util.Map
    public int hashCode() {
        return this.this$0.hashCode();
    }

    @Override // com.google.common.collect.O_0049
    public boolean isHashCodeFast() {
        return this.this$0.isHashCodeFast();
    }

    @Override // com.google.common.collect.O_0049
    public boolean isPartialView() {
        return this.this$0.isPartialView();
    }

    @Override // java.util.Map
    public int size() {
        return this.this$0.size();
    }

    @Override // com.google.common.collect.O_0080, com.google.common.collect.O_0049
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // com.google.common.collect.O_0049, java.util.Map
    @CheckForNull
    public O_0058 get(@CheckForNull Object obj) {
        Object obj2 = this.this$0.get(obj);
        if (obj2 == null) {
            return null;
        }
        return O_0058.of(obj2);
    }
}
