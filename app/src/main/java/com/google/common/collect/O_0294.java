package com.google.common.collect;

import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0294 extends O_0132 {
    private final O_0036 restriction;
    final /* synthetic */ O_0132 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O_0294(O_0132 o_0132, O_0036 o_0036) {
        super(new O_0194(O_0036.all(), o_0036, o_0132.rangesByLowerBound));
        this.this$0 = o_0132;
        this.restriction = o_0036;
    }

    @Override // com.google.common.collect.O_0132
    public void add(O_0036 o_0036) {
        org.eclipse.jetty.util.O_0007.O_0009(this.restriction.encloses(o_0036), "Cannot add range %s to subRangeSet(%s)", o_0036, this.restriction);
        this.this$0.add(o_0036);
    }

    @Override // com.google.common.collect.O_0132
    public void clear() {
        this.this$0.remove(this.restriction);
    }

    @Override // com.google.common.collect.O_0132
    public boolean contains(Comparable<?> comparable) {
        return this.restriction.contains(comparable) && this.this$0.contains(comparable);
    }

    @Override // com.google.common.collect.O_0132, com.google.common.collect.O_0116
    public boolean encloses(O_0036 o_0036) {
        O_0036 o_0036Access$600;
        return (this.restriction.isEmpty() || !this.restriction.encloses(o_0036) || (o_0036Access$600 = O_0132.access$600(this.this$0, o_0036)) == null || o_0036Access$600.intersection(this.restriction).isEmpty()) ? false : true;
    }

    @Override // com.google.common.collect.O_0132
    @CheckForNull
    public O_0036 rangeContaining(Comparable<?> comparable) {
        O_0036 o_0036RangeContaining;
        if (this.restriction.contains(comparable) && (o_0036RangeContaining = this.this$0.rangeContaining(comparable)) != null) {
            return o_0036RangeContaining.intersection(this.restriction);
        }
        return null;
    }

    @Override // com.google.common.collect.O_0132
    public void remove(O_0036 o_0036) {
        if (o_0036.isConnected(this.restriction)) {
            this.this$0.remove(o_0036.intersection(this.restriction));
        }
    }

    @Override // com.google.common.collect.O_0132
    public O_0116 subRangeSet(O_0036 o_0036) {
        if (o_0036.encloses(this.restriction)) {
            return this;
        }
        return o_0036.isConnected(this.restriction) ? new O_0294(this, this.restriction.intersection(o_0036)) : O_0111.of();
    }
}
