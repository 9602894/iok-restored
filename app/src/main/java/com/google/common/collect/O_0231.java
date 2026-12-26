package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0231 implements Serializable {
    private static final long serialVersionUID = 0;
    final Object[] elements;

    public O_0231(Object[] objArr) {
        this.elements = objArr;
    }

    public Object readResolve() {
        return O_0027.copyOf(this.elements);
    }
}
