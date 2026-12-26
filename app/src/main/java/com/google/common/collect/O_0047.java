package com.google.common.collect;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0047 extends AbstractSet {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f3463O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ O_0044 f3464O_0002;

    public /* synthetic */ O_0047(O_0044 o_0044, int i) {
        this.f3463O_0001 = i;
        this.f3464O_0002 = o_0044;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f3463O_0001) {
            case 0:
                this.f3464O_0002.clear();
                break;
            default:
                this.f3464O_0002.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f3463O_0001) {
            case 0:
                O_0044 o_0044 = this.f3464O_0002;
                Map<Object, Object> mapDelegateOrNull = o_0044.delegateOrNull();
                if (mapDelegateOrNull != null) {
                    return mapDelegateOrNull.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int iO_0002 = o_0044.O_0002(entry.getKey());
                    if (iO_0002 != -1 && com.bumptech.glide.O_0006.O_0010(O_0044.access$600(o_0044, iO_0002), entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return this.f3464O_0002.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f3463O_0001) {
            case 0:
                return this.f3464O_0002.entrySetIterator();
            default:
                return this.f3464O_0002.keySetIterator();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.f3463O_0001) {
            case 0:
                O_0044 o_0044 = this.f3464O_0002;
                Map<Object, Object> mapDelegateOrNull = o_0044.delegateOrNull();
                if (mapDelegateOrNull != null) {
                    return mapDelegateOrNull.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!o_0044.needsAllocArrays()) {
                        int iO_0001 = o_0044.O_0001();
                        int iO_0038 = O_0039.O_0038(entry.getKey(), entry.getValue(), iO_0001, O_0044.access$800(o_0044), o_0044.O_0006(), o_0044.O_0005(), o_0044.O_0009());
                        if (iO_0038 != -1) {
                            o_0044.moveLastEntry(iO_0038, iO_0001);
                            O_0044.access$1210(o_0044);
                            o_0044.incrementModCount();
                            return true;
                        }
                    }
                }
                return false;
            default:
                O_0044 o_00442 = this.f3464O_0002;
                Map<Object, Object> mapDelegateOrNull2 = o_00442.delegateOrNull();
                if (mapDelegateOrNull2 != null) {
                    return mapDelegateOrNull2.keySet().remove(obj);
                }
                return o_00442.O_0003(obj) != O_0044.f3470O_0008;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f3463O_0001) {
            case 0:
                break;
        }
        return this.f3464O_0002.size();
    }
}
