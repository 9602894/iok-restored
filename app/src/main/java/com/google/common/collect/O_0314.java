package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0314 implements Serializable {
    final O_0112 multimap;

    public O_0314(O_0112 o_0112) {
        this.multimap = o_0112;
    }

    public Object readResolve() {
        return this.multimap.keys();
    }
}
