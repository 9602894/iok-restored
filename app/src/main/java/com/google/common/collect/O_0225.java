package com.google.common.collect;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0225 extends O_0132 {
    final /* synthetic */ O_0132 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O_0225(O_0132 o_0132) {
        super(new O_0206(o_0132.rangesByLowerBound, O_0036.all()));
        this.this$0 = o_0132;
    }

    @Override // com.google.common.collect.O_0132
    public void add(O_0036 o_0036) {
        this.this$0.remove(o_0036);
    }

    @Override // com.google.common.collect.O_0132, com.google.common.collect.O_0116
    public O_0116 complement() {
        return this.this$0;
    }

    @Override // com.google.common.collect.O_0132
    public boolean contains(Comparable<?> comparable) {
        return !this.this$0.contains(comparable);
    }

    @Override // com.google.common.collect.O_0132
    public void remove(O_0036 o_0036) {
        this.this$0.add(o_0036);
    }
}
