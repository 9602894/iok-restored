package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0147 implements Serializable {
    private static final long serialVersionUID = 0;
    final O_0062 collection;

    public O_0147(O_0062 o_0062) {
        this.collection = o_0062;
    }

    public Object readResolve() {
        return this.collection.asList();
    }
}
