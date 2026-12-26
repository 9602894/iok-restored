package com.google.common.collect;

import java.util.AbstractMap;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0209 extends AbstractMap {
    public abstract Iterator O_0001();

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        O_0039.O_0007(O_0001());
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return new O_0009(this, 2);
    }
}
