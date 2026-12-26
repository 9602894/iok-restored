package com.google.common.collect;

import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0198 extends O_0055 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final NavigableMap f3715O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final O_0036 f3716O_0002;

    public O_0198(NavigableMap navigableMap) {
        this.f3715O_0001 = navigableMap;
        this.f3716O_0002 = O_0036.all();
    }

    @Override // com.google.common.collect.O_0209
    public final Iterator O_0001() {
        Map.Entry entryLowerEntry;
        Iterator it;
        O_0036 o_0036 = this.f3716O_0002;
        boolean zHasLowerBound = o_0036.hasLowerBound();
        NavigableMap navigableMap = this.f3715O_0001;
        if (zHasLowerBound && (entryLowerEntry = navigableMap.lowerEntry((O_0046) o_0036.lowerEndpoint())) != null) {
            it = o_0036.lowerBound.isLessThan(((O_0036) entryLowerEntry.getValue()).upperBound) ? navigableMap.tailMap((O_0046) entryLowerEntry.getKey(), true).values().iterator() : navigableMap.tailMap((O_0046) o_0036.lowerEndpoint(), true).values().iterator();
        } else {
            it = navigableMap.values().iterator();
        }
        return new O_0187(this, it, 0);
    }

    @Override // com.google.common.collect.O_0055
    public final Iterator O_0002() {
        O_0036 o_0036 = this.f3716O_0002;
        boolean zHasUpperBound = o_0036.hasUpperBound();
        NavigableMap navigableMap = this.f3715O_0001;
        O_0153 o_0153O_0029 = O_0039.O_0029((zHasUpperBound ? navigableMap.headMap((O_0046) o_0036.upperEndpoint(), false).descendingMap().values() : navigableMap.descendingMap().values()).iterator());
        if (o_0153O_0029.hasNext() && o_0036.upperBound.isLessThan(((O_0036) o_0153O_0029.O_0001()).upperBound)) {
            o_0153O_0029.next();
        }
        return new O_0187(this, o_0153O_0029, 1);
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: O_0003, reason: merged with bridge method [inline-methods] */
    public final O_0036 get(Object obj) {
        Map.Entry entryLowerEntry;
        if (obj instanceof O_0046) {
            try {
                O_0046 o_0046 = (O_0046) obj;
                if (this.f3716O_0002.contains(o_0046) && (entryLowerEntry = this.f3715O_0001.lowerEntry(o_0046)) != null && ((O_0036) entryLowerEntry.getValue()).upperBound.equals(o_0046)) {
                    return (O_0036) entryLowerEntry.getValue();
                }
            } catch (ClassCastException unused) {
            }
        }
        return null;
    }

    public final NavigableMap O_0006(O_0036 o_0036) {
        O_0036 o000oOo0o0000OO0oooo00OO0OoOoo00OoO0oOo1 = this.f3716O_0002;
        return o_0036.isConnected(o000oOo0o0000OO0oooo00OO0OoOoo00OoO0oOo1) ? new O_0198(this.f3715O_0001, o_0036.intersection(o000oOo0o0000OO0oooo00OO0OoOoo00OoO0oOo1)) : O_0099.of();
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return O_0059.natural();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.NavigableMap
    public final NavigableMap headMap(Object obj, boolean z) {
        return O_0006(O_0036.upTo((O_0046) obj, O_0045.forBoolean(z)));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        if (this.f3716O_0002.equals(O_0036.all())) {
            return this.f3715O_0001.isEmpty();
        }
        return !((O_0003) O_0001()).hasNext();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f3716O_0002.equals(O_0036.all()) ? this.f3715O_0001.size() : O_0039.O_0055((O_0078) O_0001());
    }

    @Override // java.util.NavigableMap
    public final NavigableMap subMap(Object obj, boolean z, Object obj2, boolean z2) {
        return O_0006(O_0036.range((O_0046) obj, O_0045.forBoolean(z), (O_0046) obj2, O_0045.forBoolean(z2)));
    }

    @Override // java.util.NavigableMap
    public final NavigableMap tailMap(Object obj, boolean z) {
        return O_0006(O_0036.downTo((O_0046) obj, O_0045.forBoolean(z)));
    }

    public O_0198(NavigableMap navigableMap, O_0036 o_0036) {
        this.f3715O_0001 = navigableMap;
        this.f3716O_0002 = o_0036;
    }
}
