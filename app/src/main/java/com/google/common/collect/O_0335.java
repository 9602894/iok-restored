package com.google.common.collect;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0335 extends O_0178 {
    final /* synthetic */ O_0143 this$0;

    public O_0335(O_0143 o_0143) {
        this.this$0 = o_0143;
    }

    @Override // com.google.common.collect.O_0178, com.google.common.collect.O_0027, com.google.common.collect.O_0062
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // com.google.common.collect.O_0178
    public O_0072 delegateCollection() {
        return this.this$0;
    }

    @Override // java.util.List
    public Comparable get(int i) {
        org.eclipse.jetty.util.O_0007.O_0008(i, size());
        O_0143 o_0143 = this.this$0;
        return o_0143.domain.offset(o_0143.first(), i);
    }
}
