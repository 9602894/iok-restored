package com.google.common.collect;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0318 extends O_0027 {
    final /* synthetic */ O_0111 this$0;
    final /* synthetic */ int val$fromIndex;
    final /* synthetic */ int val$length;
    final /* synthetic */ O_0036 val$range;

    public O_0318(O_0111 o_0111, int i, int i2, O_0036 o_0036) {
        this.val$length = i;
        this.val$fromIndex = i2;
        this.val$range = o_0036;
        this.this$0 = o_0111;
    }

    @Override // com.google.common.collect.O_0062
    public boolean isPartialView() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.val$length;
    }

    @Override // com.google.common.collect.O_0027, com.google.common.collect.O_0062
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // java.util.List
    public O_0036 get(int i) {
        org.eclipse.jetty.util.O_0007.O_0008(i, this.val$length);
        return (i == 0 || i == this.val$length + (-1)) ? ((O_0036) this.this$0.f3554O_0001.get(i + this.val$fromIndex)).intersection(this.val$range) : (O_0036) this.this$0.f3554O_0001.get(i + this.val$fromIndex);
    }
}
