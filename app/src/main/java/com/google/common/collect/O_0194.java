package com.google.common.collect;

import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0194 extends O_0055 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final O_0036 f3717O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final O_0036 f3718O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final NavigableMap f3719O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final O_0198 f3720O_0006;

    public O_0194(O_0036 o_0036, O_0036 o000oOo0o0000OO0oooo00OO0OoOoo00OoO0oOo1, NavigableMap navigableMap) {
        o_0036.getClass();
        this.f3717O_0001 = o_0036;
        o000oOo0o0000OO0oooo00OO0OoOoo00OoO0oOo1.getClass();
        this.f3718O_0002 = o000oOo0o0000OO0oooo00OO0OoOoo00OoO0oOo1;
        navigableMap.getClass();
        this.f3719O_0003 = navigableMap;
        this.f3720O_0006 = new O_0198(navigableMap);
    }

    @Override // com.google.common.collect.O_0209
    public final Iterator O_0001() {
        Iterator it;
        O_0036 o_0036 = this.f3718O_0002;
        if (o_0036.isEmpty()) {
            return O_0179.f3574O_0006;
        }
        O_0036 o000oOo0o0000OO0oooo00OO0OoOoo00OoO0oOo1 = this.f3717O_0001;
        if (o000oOo0o0000OO0oooo00OO0OoOoo00OoO0oOo1.upperBound.isLessThan(o_0036.lowerBound)) {
            return O_0179.f3574O_0006;
        }
        if (o000oOo0o0000OO0oooo00OO0OoOoo00OoO0oOo1.lowerBound.isLessThan(o_0036.lowerBound)) {
            it = this.f3720O_0006.tailMap(o_0036.lowerBound, false).values().iterator();
        } else {
            it = this.f3719O_0003.tailMap((O_0046) o000oOo0o0000OO0oooo00OO0OoOoo00OoO0oOo1.lowerBound.endpoint(), o000oOo0o0000OO0oooo00OO0OoOoo00OoO0oOo1.lowerBoundType() == O_0045.CLOSED).values().iterator();
        }
        return new O_0249(this, it, (O_0046) O_0059.natural().min(o000oOo0o0000OO0oooo00OO0OoOoo00OoO0oOo1.upperBound, O_0046.belowValue(o_0036.upperBound)));
    }

    @Override // com.google.common.collect.O_0055
    public final Iterator O_0002() {
        O_0036 o_0036 = this.f3718O_0002;
        if (o_0036.isEmpty()) {
            return O_0179.f3574O_0006;
        }
        O_0046 o_0046 = (O_0046) O_0059.natural().min(this.f3717O_0001.upperBound, O_0046.belowValue(o_0036.upperBound));
        return new O_0187(this, this.f3719O_0003.headMap((O_0046) o_0046.endpoint(), o_0046.typeAsUpperBound() == O_0045.CLOSED).descendingMap().values().iterator(), 2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: O_0003, reason: merged with bridge method [inline-methods] */
    public final O_0036 get(Object obj) {
        O_0036 o_0036 = this.f3718O_0002;
        if (obj instanceof O_0046) {
            try {
                O_0046 o_0046 = (O_0046) obj;
                if (this.f3717O_0001.contains(o_0046) && o_0046.compareTo(o_0036.lowerBound) >= 0 && o_0046.compareTo(o_0036.upperBound) < 0) {
                    boolean zEquals = o_0046.equals(o_0036.lowerBound);
                    NavigableMap navigableMap = this.f3719O_0003;
                    if (zEquals) {
                        Map.Entry entryFloorEntry = navigableMap.floorEntry(o_0046);
                        O_0036 o000oOo0o0000OO0oooo00OO0OoOoo00OoO0oOo1 = (O_0036) (entryFloorEntry == null ? null : entryFloorEntry.getValue());
                        if (o000oOo0o0000OO0oooo00OO0OoOoo00OoO0oOo1 != null && o000oOo0o0000OO0oooo00OO0OoOoo00OoO0oOo1.upperBound.compareTo(o_0036.lowerBound) > 0) {
                            return o000oOo0o0000OO0oooo00OO0OoOoo00OoO0oOo1.intersection(o_0036);
                        }
                    } else {
                        O_0036 o000oOo0o0000OO0oooo00OO0OoOoo00OoO0oOo2 = (O_0036) navigableMap.get(o_0046);
                        if (o000oOo0o0000OO0oooo00OO0OoOoo00OoO0oOo2 != null) {
                            return o000oOo0o0000OO0oooo00OO0OoOoo00OoO0oOo2.intersection(o_0036);
                        }
                    }
                }
            } catch (ClassCastException unused) {
            }
        }
        return null;
    }

    public final NavigableMap O_0006(O_0036 o_0036) {
        O_0036 o000oOo0o0000OO0oooo00OO0OoOoo00OoO0oOo1 = this.f3717O_0001;
        return !o_0036.isConnected(o000oOo0o0000OO0oooo00OO0OoOoo00OoO0oOo1) ? O_0099.of() : new O_0194(o000oOo0o0000OO0oooo00OO0OoOoo00OoO0oOo1.intersection(o_0036), this.f3718O_0002, this.f3719O_0003);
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
