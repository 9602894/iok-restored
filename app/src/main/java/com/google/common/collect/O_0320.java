package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0320 implements Serializable {
    private final O_0027 ranges;

    public O_0320(O_0027 o_0027) {
        this.ranges = o_0027;
    }

    public Object readResolve() {
        if (this.ranges.isEmpty()) {
            return O_0111.of();
        }
        return this.ranges.equals(O_0027.of(O_0036.all())) ? O_0111.all() : new O_0111(this.ranges);
    }
}
