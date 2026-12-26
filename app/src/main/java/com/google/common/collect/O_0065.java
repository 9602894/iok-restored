package com.google.common.collect;

import java.io.Serializable;
import p_0037.O_0171;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0065 implements Serializable {
    private static final long serialVersionUID = 0;
    private final O_0067 domain;

    public O_0065(O_0067 o_0067, O_0171 o_0171) {
        this.domain = o_0067;
    }

    private Object readResolve() {
        return new O_0104(this.domain);
    }
}
