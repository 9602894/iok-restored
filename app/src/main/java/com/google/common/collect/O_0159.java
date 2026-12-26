package com.google.common.collect;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0159 extends O_0040 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final O_0036 f3701O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final Object f3702O_0002;

    public O_0159(O_0036 o_0036, Object obj) {
        this.f3701O_0001 = o_0036;
        this.f3702O_0002 = obj;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f3701O_0001;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f3702O_0002;
    }
}
