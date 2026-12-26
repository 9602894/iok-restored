package com.google.common.collect;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0250 extends O_0027 {
    private final boolean positiveBoundedAbove;
    private final boolean positiveBoundedBelow;
    private final int size;
    final /* synthetic */ O_0111 this$0;

    public O_0250(O_0111 o_0111) {
        this.this$0 = o_0111;
        boolean zHasLowerBound = ((O_0036) o_0111.f3554O_0001.get(0)).hasLowerBound();
        this.positiveBoundedBelow = zHasLowerBound;
        boolean zHasUpperBound = ((O_0036) O_0039.O_0017(o_0111.f3554O_0001)).hasUpperBound();
        this.positiveBoundedAbove = zHasUpperBound;
        int size = o_0111.f3554O_0001.size();
        size = zHasLowerBound ? size : size - 1;
        this.size = zHasUpperBound ? size + 1 : size;
    }

    @Override // com.google.common.collect.O_0062
    public boolean isPartialView() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.size;
    }

    @Override // com.google.common.collect.O_0027, com.google.common.collect.O_0062
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // java.util.List
    public O_0036 get(int i) {
        O_0046 o_0046BelowAll;
        org.eclipse.jetty.util.O_0007.O_0008(i, this.size);
        if (this.positiveBoundedBelow) {
            o_0046BelowAll = i == 0 ? O_0046.belowAll() : ((O_0036) this.this$0.f3554O_0001.get(i - 1)).upperBound;
        } else {
            o_0046BelowAll = ((O_0036) this.this$0.f3554O_0001.get(i)).upperBound;
        }
        return O_0036.create(o_0046BelowAll, (this.positiveBoundedAbove && i == this.size + (-1)) ? O_0046.aboveAll() : ((O_0036) this.this$0.f3554O_0001.get(i + (!this.positiveBoundedBelow ? 1 : 0))).lowerBound);
    }
}
