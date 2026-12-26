package com.google.common.collect;

import java.util.Collection;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0018 extends O_0015 implements Set {

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final /* synthetic */ O_0035 f3419O_0009;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O_0018(O_0035 o_0035, Object obj, Set set) {
        super(o_0035, obj, set, null);
        this.f3419O_0009 = o_0035;
    }

    @Override // com.google.common.collect.O_0015, java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zO_0041 = O_0039.O_0041((Set) this.f3412O_0002, collection);
        if (zO_0041) {
            O_0019.access$212(this.f3419O_0009, this.f3412O_0002.size() - size);
            O_0003();
        }
        return zO_0041;
    }
}
