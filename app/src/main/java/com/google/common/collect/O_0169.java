package com.google.common.collect;

import java.util.AbstractMap;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0169 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final TreeMap f3703O_0001 = new TreeMap();

    public final Map O_0001() {
        return new O_0341(this, this.f3703O_0001.values());
    }

    public final Map.Entry O_0002(Long l) {
        Map.Entry entryFloorEntry = this.f3703O_0001.floorEntry(O_0046.belowValue(l));
        if (entryFloorEntry == null || !((O_0159) entryFloorEntry.getValue()).f3701O_0001.contains(l)) {
            return null;
        }
        return (Map.Entry) entryFloorEntry.getValue();
    }

    public final void O_0003(O_0036 o_0036, Object obj) {
        if (o_0036.isEmpty()) {
            return;
        }
        obj.getClass();
        boolean zIsEmpty = o_0036.isEmpty();
        TreeMap treeMap = this.f3703O_0001;
        if (!zIsEmpty) {
            Map.Entry entryLowerEntry = treeMap.lowerEntry(o_0036.lowerBound);
            if (entryLowerEntry != null) {
                O_0159 o_0159 = (O_0159) entryLowerEntry.getValue();
                if (o_0159.f3701O_0001.upperBound.compareTo(o_0036.lowerBound) > 0) {
                    O_0036 o000oOo0o0000OO0oooo00OO0OoOoo00OoO0oOo1 = o_0159.f3701O_0001;
                    if (o000oOo0o0000OO0oooo00OO0OoOoo00OoO0oOo1.upperBound.compareTo(o_0036.upperBound) > 0) {
                        O_0046 o_0046 = o_0036.upperBound;
                        O_0046 o_00462 = o000oOo0o0000OO0oooo00OO0OoOoo00OoO0oOo1.upperBound;
                        treeMap.put(o_0046, new O_0159(O_0036.create(o_0046, o_00462), ((O_0159) entryLowerEntry.getValue()).f3702O_0002));
                    }
                    O_0046 o_00463 = o000oOo0o0000OO0oooo00OO0OoOoo00OoO0oOo1.lowerBound;
                    O_0046 o_00464 = o_0036.lowerBound;
                    treeMap.put(o_00463, new O_0159(O_0036.create(o_00463, o_00464), ((O_0159) entryLowerEntry.getValue()).f3702O_0002));
                }
            }
            Map.Entry entryLowerEntry2 = treeMap.lowerEntry(o_0036.upperBound);
            if (entryLowerEntry2 != null) {
                O_0159 o_01592 = (O_0159) entryLowerEntry2.getValue();
                if (o_01592.f3701O_0001.upperBound.compareTo(o_0036.upperBound) > 0) {
                    O_0046 o_00465 = o_0036.upperBound;
                    O_0046 o_00466 = o_01592.f3701O_0001.upperBound;
                    treeMap.put(o_00465, new O_0159(O_0036.create(o_00465, o_00466), ((O_0159) entryLowerEntry2.getValue()).f3702O_0002));
                }
            }
            treeMap.subMap(o_0036.lowerBound, o_0036.upperBound).clear();
        }
        treeMap.put(o_0036.lowerBound, new O_0159(o_0036, obj));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof O_0169)) {
            return false;
        }
        return ((AbstractMap) O_0001()).equals(((O_0169) obj).O_0001());
    }

    public final int hashCode() {
        return ((AbstractMap) O_0001()).hashCode();
    }

    public final String toString() {
        return this.f3703O_0001.values().toString();
    }
}
