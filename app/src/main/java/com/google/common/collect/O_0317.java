package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0317 implements Serializable {
    final O_0125 multiset;

    public O_0317(O_0125 o_0125) {
        this.multiset = o_0125;
    }

    public Object readResolve() {
        return this.multiset.entrySet();
    }
}
