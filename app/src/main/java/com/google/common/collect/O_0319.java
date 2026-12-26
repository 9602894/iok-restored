package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0319 implements Serializable {
    private final O_0067 domain;
    private final O_0027 ranges;

    public O_0319(O_0027 o_0027, O_0067 o_0067) {
        this.ranges = o_0027;
        this.domain = o_0067;
    }

    public Object readResolve() {
        return new O_0111(this.ranges).asSet(this.domain);
    }
}
