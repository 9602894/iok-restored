package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0336 implements Serializable {
    final O_0067 domain;
    final O_0036 range;

    public O_0336(O_0036 o_0036, O_0067 o_0067, O_0263 o_0263) {
        this.range = o_0036;
        this.domain = o_0067;
    }

    private Object readResolve() {
        return new O_0143(this.range, this.domain);
    }
}
