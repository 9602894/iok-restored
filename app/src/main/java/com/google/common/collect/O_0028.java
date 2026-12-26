package com.google.common.collect;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0028 extends O_0026 implements Set {
    public O_0028(O_0019 arg0, int arg1) { super(arg0, arg1); }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        return O_0039.O_0011(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return O_0039.O_0020(this);
    }
}
