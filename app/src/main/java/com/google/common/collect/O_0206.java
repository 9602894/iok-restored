package com.google.common.collect;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0206 extends O_0055 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final NavigableMap f3709O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final O_0198 f3710O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final O_0036 f3711O_0003;

    public O_0206(NavigableMap navigableMap, O_0036 o_0036) {
        this.f3709O_0001 = navigableMap;
        this.f3710O_0002 = new O_0198(navigableMap);
        this.f3711O_0003 = o_0036;
    }

    @Override // com.google.common.collect.O_0209
    public final Iterator O_0001() {
        Collection collectionValues;
        O_0046 o_0046BelowAll;
        O_0036 o_0036 = this.f3711O_0003;
        boolean zHasLowerBound = o_0036.hasLowerBound();
        O_0198 o_0198 = this.f3710O_0002;
        if (zHasLowerBound) {
            collectionValues = o_0198.tailMap((O_0046) o_0036.lowerEndpoint(), o_0036.lowerBoundType() == O_0045.CLOSED).values();
        } else {
            collectionValues = o_0198.values();
        }
        O_0153 o_0153O_0029 = O_0039.O_0029(collectionValues.iterator());
        if (o_0036.contains(O_0046.belowAll()) && (!o_0153O_0029.hasNext() || ((O_0036) o_0153O_0029.O_0001()).lowerBound != O_0046.belowAll())) {
            o_0046BelowAll = O_0046.belowAll();
        } else {
            if (!o_0153O_0029.hasNext()) {
                return O_0179.f3574O_0006;
            }
            o_0046BelowAll = ((O_0036) o_0153O_0029.next()).upperBound;
        }
        return new O_0293(this, o_0046BelowAll, o_0153O_0029, 0);
    }

    @Override // com.google.common.collect.O_0055
    public final Iterator O_0002() {
        O_0046 o_0046;
        O_0036 o_0036 = this.f3711O_0003;
        O_0153 o_0153O_0029 = O_0039.O_0029(this.f3710O_0002.headMap(o_0036.hasUpperBound() ? (O_0046) o_0036.upperEndpoint() : O_0046.aboveAll(), o_0036.hasUpperBound() && o_0036.upperBoundType() == O_0045.CLOSED).descendingMap().values().iterator());
        boolean zHasNext = o_0153O_0029.hasNext();
        NavigableMap navigableMap = this.f3709O_0001;
        if (zHasNext) {
            o_0046 = ((O_0036) o_0153O_0029.O_0001()).upperBound == O_0046.aboveAll() ? ((O_0036) o_0153O_0029.next()).lowerBound : (O_0046) navigableMap.higherKey(((O_0036) o_0153O_0029.O_0001()).upperBound);
        } else {
            if (!o_0036.contains(O_0046.belowAll()) || navigableMap.containsKey(O_0046.belowAll())) {
                return O_0179.f3574O_0006;
            }
            o_0046 = (O_0046) navigableMap.higherKey(O_0046.belowAll());
        }
        return new O_0293(this, (O_0046) com.bumptech.glide.O_0003.O_0006(o_0046, O_0046.aboveAll()), o_0153O_0029, 1);
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: O_0003, reason: merged with bridge method [inline-methods] */
    public final O_0036 get(Object obj) {
        if (obj instanceof O_0046) {
            try {
                O_0046 o_0046 = (O_0046) obj;
                Map.Entry entryFirstEntry = O_0006(O_0036.downTo(o_0046, O_0045.forBoolean(true))).firstEntry();
                if (entryFirstEntry != null && ((O_0046) entryFirstEntry.getKey()).equals(o_0046)) {
                    return (O_0036) entryFirstEntry.getValue();
                }
            } catch (ClassCastException unused) {
            }
        }
        return null;
    }

    public final NavigableMap O_0006(O_0036 o_0036) {
        O_0036 o000oOo0o0000OO0oooo00OO0OoOoo00OoO0oOo1 = this.f3711O_0003;
        if (!o000oOo0o0000OO0oooo00OO0OoOoo00OoO0oOo1.isConnected(o_0036)) {
            return O_0099.of();
        }
        return new O_0206(this.f3709O_0001, o_0036.intersection(o000oOo0o0000OO0oooo00OO0OoOoo00OoO0oOo1));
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
    public final int size() {
        return O_0039.O_0055((O_0078) O_0001());
    }

    @Override // java.util.NavigableMap
    public final NavigableMap subMap(Object obj, boolean z, Object obj2, boolean z2) {
        return O_0006(O_0036.range((O_0046) obj, O_0045.forBoolean(z), (O_0046) obj2, O_0045.forBoolean(z2)));
    }

    @Override // java.util.NavigableMap
    public final NavigableMap tailMap(Object obj, boolean z) {
        return O_0006(O_0036.downTo((O_0046) obj, O_0045.forBoolean(z)));
    }
}
