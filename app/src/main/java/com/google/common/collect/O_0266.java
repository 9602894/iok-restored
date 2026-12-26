package com.google.common.collect;

import java.io.Serializable;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0266 implements com.google.common.base.O_0026, Serializable {
    private final int expectedValuesPerKey;

    public O_0266(int i) {
        O_0039.O_0009(i, "expectedValuesPerKey");
        this.expectedValuesPerKey = i;
    }

    @Override // com.google.common.base.O_0026
    public Set<Object> get() {
        return O_0091.createWithExpectedSize(this.expectedValuesPerKey);
    }
}
