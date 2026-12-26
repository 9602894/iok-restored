package com.google.common.collect;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0203 extends AbstractSet {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f3607O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ O_0109 f3608O_0002;

    public /* synthetic */ O_0203(O_0109 o_0109, int i) {
        this.f3607O_0001 = i;
        this.f3608O_0002 = o_0109;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f3607O_0001) {
            case 0:
                this.f3608O_0002.clear();
                break;
            default:
                this.f3608O_0002.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        Map.Entry entry;
        Object key;
        O_0109 o_0109;
        Object obj2;
        switch (this.f3607O_0001) {
            case 0:
                return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && (obj2 = (o_0109 = this.f3608O_0002).get(key)) != null && o_0109.valueEquivalence().equivalent(entry.getValue(), obj2);
            default:
                return this.f3608O_0002.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        switch (this.f3607O_0001) {
            case 0:
                break;
        }
        return this.f3608O_0002.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f3607O_0001) {
            case 0:
                return new O_0254(this.f3608O_0002, 0);
            default:
                return new O_0254(this.f3608O_0002, 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        Map.Entry entry;
        Object key;
        switch (this.f3607O_0001) {
            case 0:
                return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && this.f3608O_0002.remove(key, entry.getValue());
            default:
                return this.f3608O_0002.remove(obj) != null;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f3607O_0001) {
            case 0:
                break;
        }
        return this.f3608O_0002.size();
    }
}
