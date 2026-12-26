package com.google.common.collect;

import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0324 extends O_0257 {
    private static final long serialVersionUID = 0;
    private final Comparator<Object> comparator;

    public O_0324(O_0099 o_0099) {
        super(o_0099);
        this.comparator = o_0099.comparator();
    }

    @Override // com.google.common.collect.O_0257
    public O_0130 makeBuilder(int i) {
        return new O_0130(this.comparator);
    }
}
