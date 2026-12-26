package com.google.common.collect;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0120 extends O_0078 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ O_0078 f3515O_0001;

    public O_0120(O_0078 o_0078) {
        this.f3515O_0001 = o_0078;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f3515O_0001.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return ((Map.Entry) this.f3515O_0001.next()).getKey();
    }
}
