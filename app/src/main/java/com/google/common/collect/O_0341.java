package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0341 extends O_0209 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final Collection f3699O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ O_0169 f3700O_0002;

    public O_0341(O_0169 o_0169, Collection collection) {
        this.f3700O_0002 = o_0169;
        this.f3699O_0001 = collection;
    }

    @Override // com.google.common.collect.O_0209
    public final Iterator O_0001() {
        return this.f3699O_0001.iterator();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        if (!(obj instanceof O_0036)) {
            return null;
        }
        O_0036 o_0036 = (O_0036) obj;
        O_0159 o_0159 = (O_0159) this.f3700O_0002.f3703O_0001.get(o_0036.lowerBound);
        if (o_0159 == null || !o_0159.f3701O_0001.equals(o_0036)) {
            return null;
        }
        return o_0159.f3702O_0002;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f3700O_0002.f3703O_0001.size();
    }
}
