package com.google.common.collect;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0247 extends O_0233 {
    public O_0247(Iterator arg0) {}

    public O_0247(java.util.Iterator<java.util.Map.Entry<Object, Object>> arg0) {}

    @Override // com.google.common.collect.O_0233
    public final Object O_0001(Object obj) {
        return ((Map.Entry) obj).getKey();
    }
}
