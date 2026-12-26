package com.google.common.collect;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.TreeMap;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public class O_0132 extends O_0043 implements Serializable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public transient O_0183 f3721O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public transient O_0183 f3722O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public transient O_0225 f3723O_0003;
    final NavigableMap<O_0046, O_0036> rangesByLowerBound;

    public static O_0036 access$600(O_0132 o_0132, O_0036 o_0036) {
        o_0132.getClass();
        o_0036.getClass();
        Map.Entry<O_0046, O_0036> entryFloorEntry = o_0132.rangesByLowerBound.floorEntry(o_0036.lowerBound);
        if (entryFloorEntry == null || !entryFloorEntry.getValue().encloses(o_0036)) {
            return null;
        }
        return entryFloorEntry.getValue();
    }

    public static <C extends Comparable<?>> O_0132 create() {
        return new O_0132(new TreeMap());
    }

    public final void O_0001(O_0036 o_0036) {
        if (o_0036.isEmpty()) {
            this.rangesByLowerBound.remove(o_0036.lowerBound);
        } else {
            this.rangesByLowerBound.put(o_0036.lowerBound, o_0036);
        }
    }

    public void add(O_0036 o_0036) {
        o_0036.getClass();
        if (o_0036.isEmpty()) {
            return;
        }
        O_0046 o_0046 = o_0036.lowerBound;
        O_0046 o_00462 = o_0036.upperBound;
        Map.Entry<O_0046, O_0036> entryLowerEntry = this.rangesByLowerBound.lowerEntry(o_0046);
        if (entryLowerEntry != null) {
            O_0036 value = entryLowerEntry.getValue();
            if (value.upperBound.compareTo(o_0046) >= 0) {
                if (value.upperBound.compareTo(o_00462) >= 0) {
                    o_00462 = value.upperBound;
                }
                o_0046 = value.lowerBound;
            }
        }
        Map.Entry<O_0046, O_0036> entryFloorEntry = this.rangesByLowerBound.floorEntry(o_00462);
        if (entryFloorEntry != null) {
            O_0036 value2 = entryFloorEntry.getValue();
            if (value2.upperBound.compareTo(o_00462) >= 0) {
                o_00462 = value2.upperBound;
            }
        }
        this.rangesByLowerBound.subMap(o_0046, o_00462).clear();
        O_0001(O_0036.create(o_0046, o_00462));
    }

    public void addAll(O_0116 o_0116) {
        addAll(o_0116.asRanges());
    }

    public Set<O_0036> asDescendingSetOfRanges() {
        O_0183 o_0183 = this.f3722O_0002;
        if (o_0183 != null) {
            return o_0183;
        }
        O_0183 o_01832 = new O_0183(this.rangesByLowerBound.descendingMap().values());
        this.f3722O_0002 = o_01832;
        return o_01832;
    }

    @Override // com.google.common.collect.O_0116
    public Set<O_0036> asRanges() {
        O_0183 o_0183 = this.f3721O_0001;
        if (o_0183 != null) {
            return o_0183;
        }
        O_0183 o_01832 = new O_0183(this.rangesByLowerBound.values());
        this.f3721O_0001 = o_01832;
        return o_01832;
    }

    public void clear() {
        remove(O_0036.all());
    }

    @Override // com.google.common.collect.O_0116
    public O_0116 complement() {
        O_0225 o_0225 = this.f3723O_0003;
        if (o_0225 != null) {
            return o_0225;
        }
        O_0225 o00O00O0000OoOOoO000o0oooOo0o0O0ooOO0o01 = new O_0225(this);
        this.f3723O_0003 = o00O00O0000OoOOoO000o0oooOo0o0O0ooOO0o01;
        return o00O00O0000OoOOoO000o0oooOo0o0O0ooOO0o01;
    }

    public boolean contains(Comparable comparable) {
        return rangeContaining(comparable) != null;
    }

    @Override // com.google.common.collect.O_0116
    public boolean encloses(O_0036 o_0036) {
        o_0036.getClass();
        Map.Entry<O_0046, O_0036> entryFloorEntry = this.rangesByLowerBound.floorEntry(o_0036.lowerBound);
        return entryFloorEntry != null && entryFloorEntry.getValue().encloses(o_0036);
    }

    public boolean enclosesAll(O_0116 o_0116) {
        return enclosesAll(o_0116.asRanges());
    }


    public boolean intersects(O_0036 o_0036) {
        o_0036.getClass();
        Map.Entry<O_0046, O_0036> entryCeilingEntry = this.rangesByLowerBound.ceilingEntry(o_0036.lowerBound);
        if (entryCeilingEntry != null && entryCeilingEntry.getValue().isConnected(o_0036) && !entryCeilingEntry.getValue().intersection(o_0036).isEmpty()) {
            return true;
        }
        Map.Entry<O_0046, O_0036> entryLowerEntry = this.rangesByLowerBound.lowerEntry(o_0036.lowerBound);
        return (entryLowerEntry == null || !entryLowerEntry.getValue().isConnected(o_0036) || entryLowerEntry.getValue().intersection(o_0036).isEmpty()) ? false : true;
    }

    @Override // com.google.common.collect.O_0116
    public boolean isEmpty() {
        return asRanges().isEmpty();
    }

    @CheckForNull
    public O_0036 rangeContaining(Comparable<?> comparable) {
        comparable.getClass();
        Map.Entry<O_0046, O_0036> entryFloorEntry = this.rangesByLowerBound.floorEntry(O_0046.belowValue(comparable));
        if (entryFloorEntry == null || !entryFloorEntry.getValue().contains(comparable)) {
            return null;
        }
        return entryFloorEntry.getValue();
    }

    public void remove(O_0036 o_0036) {
        o_0036.getClass();
        if (o_0036.isEmpty()) {
            return;
        }
        Map.Entry<O_0046, O_0036> entryLowerEntry = this.rangesByLowerBound.lowerEntry(o_0036.lowerBound);
        if (entryLowerEntry != null) {
            O_0036 value = entryLowerEntry.getValue();
            if (value.upperBound.compareTo(o_0036.lowerBound) >= 0) {
                if (o_0036.hasUpperBound() && value.upperBound.compareTo(o_0036.upperBound) >= 0) {
                    O_0001(O_0036.create(o_0036.upperBound, value.upperBound));
                }
                O_0001(O_0036.create(value.lowerBound, o_0036.lowerBound));
            }
        }
        Map.Entry<O_0046, O_0036> entryFloorEntry = this.rangesByLowerBound.floorEntry(o_0036.upperBound);
        if (entryFloorEntry != null) {
            O_0036 value2 = entryFloorEntry.getValue();
            if (o_0036.hasUpperBound() && value2.upperBound.compareTo(o_0036.upperBound) >= 0) {
                O_0001(O_0036.create(o_0036.upperBound, value2.upperBound));
            }
        }
        this.rangesByLowerBound.subMap(o_0036.lowerBound, o_0036.upperBound).clear();
    }

    public void removeAll(O_0116 o_0116) {
        removeAll(o_0116.asRanges());
    }

    public O_0036 span() {
        Map.Entry<O_0046, O_0036> entryFirstEntry = this.rangesByLowerBound.firstEntry();
        Map.Entry<O_0046, O_0036> entryLastEntry = this.rangesByLowerBound.lastEntry();
        if (entryFirstEntry == null || entryLastEntry == null) {
            throw new NoSuchElementException();
        }
        return O_0036.create(entryFirstEntry.getValue().lowerBound, entryLastEntry.getValue().upperBound);
    }

    public O_0116 subRangeSet(O_0036 o_0036) {
        return o_0036.equals(O_0036.all()) ? this : new O_0294(this, o_0036);
    }

    public O_0132(NavigableMap navigableMap) {
        this.rangesByLowerBound = navigableMap;
    }

    public static <C extends Comparable<?>> O_0132 create(O_0116 o_0116) {
        O_0132 o_0132Create = create();
        o_0132Create.addAll(o_0116);
        return o_0132Create;
    }

    public void addAll(Iterable iterable) {
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            add((O_0036) it.next());
        }
    }

    public boolean enclosesAll(Iterable iterable) {
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            if (!encloses((O_0036) it.next())) {
                return false;
            }
        }
        return true;
    }

    public void removeAll(Iterable iterable) {
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            remove((O_0036) it.next());
        }
    }

    public static <C extends Comparable<?>> O_0132 create(Iterable<O_0036> iterable) {
        O_0132 o_0132Create = create();
        o_0132Create.addAll(iterable);
        return o_0132Create;
    }
}
