package com.google.common.collect;

/* JADX INFO: loaded from: classes2.dex */
public class O_0141 extends O_0234 implements O_0195 {

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public volatile O_0122 f3621O_0003;

    public O_0141(Object obj, int i) {
        super(obj, i);
        this.f3621O_0003 = O_0109.unsetWeakValueReference();
    }

    @Override // com.google.common.collect.O_0195
    public final O_0122 O_0002() {
        return this.f3621O_0003;
    }

    @Override // com.google.common.collect.O_0052
    public final Object getValue() {
        return this.f3621O_0003.get();
    }
}
