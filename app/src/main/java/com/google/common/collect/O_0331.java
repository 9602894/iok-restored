package com.google.common.collect;

import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0331 extends O_0288 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ Map.Entry f3635O_0001;

    public O_0331(Map.Entry entry) {
        this.f3635O_0001 = entry;
    }

    @Override // com.google.common.collect.O_0097
    public final int getCount() {
        return ((Collection) this.f3635O_0001.getValue()).size();
    }

    @Override // com.google.common.collect.O_0097
    public final Object getElement() {
        return this.f3635O_0001.getKey();
    }
}
