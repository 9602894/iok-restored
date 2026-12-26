package com.google.common.collect;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0305 extends O_0040 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ Map.Entry f3522O_0001;

    public O_0305(Map.Entry entry) {
        this.f3522O_0001 = entry;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f3522O_0001.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return O_0058.of(this.f3522O_0001.getValue());
    }
}
