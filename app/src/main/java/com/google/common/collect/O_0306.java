package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0306 implements Serializable {
    private static final long serialVersionUID = 0;
    final O_0049 map;

    public O_0306(O_0049 o_0049) {
        this.map = o_0049;
    }

    public Object readResolve() {
        return this.map.entrySet();
    }
}
