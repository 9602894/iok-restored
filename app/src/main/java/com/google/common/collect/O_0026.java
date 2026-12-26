package com.google.common.collect;

import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class O_0026 extends AbstractCollection {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f3430O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ O_0019 f3431O_0002;

    public /* synthetic */ O_0026(O_0019 o_0019, int i) {
        this.f3430O_0001 = i;
        this.f3431O_0002 = o_0019;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        switch (this.f3430O_0001) {
            case 0:
                this.f3431O_0002.clear();
                break;
            default:
                this.f3431O_0002.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        switch (this.f3430O_0001) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return this.f3431O_0002.containsEntry(entry.getKey(), entry.getValue());
            default:
                return this.f3431O_0002.containsValue(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f3430O_0001) {
            case 0:
                return this.f3431O_0002.entryIterator();
            default:
                return this.f3431O_0002.valueIterator();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        switch (this.f3430O_0001) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return this.f3431O_0002.remove(entry.getKey(), entry.getValue());
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        switch (this.f3430O_0001) {
            case 0:
                break;
        }
        return this.f3431O_0002.size();
    }
}
