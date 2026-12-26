package com.google.common.base;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class O_0012 extends O_0013 implements Serializable {
    static final O_0012 INSTANCE = new O_0012();
    private static final long serialVersionUID = 1;

    private Object readResolve() {
        return INSTANCE;
    }

    @Override // com.google.common.base.O_0013
    public boolean doEquivalent(Object obj, Object obj2) {
        return false;
    }

    @Override // com.google.common.base.O_0013
    public int doHash(Object obj) {
        return System.identityHashCode(obj);
    }
}
