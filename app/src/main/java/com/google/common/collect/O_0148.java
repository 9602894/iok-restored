package com.google.common.collect;

import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0148 extends O_0072 {
    static final O_0148 NATURAL_EMPTY_SET = new O_0148(O_0027.of(), O_0059.natural());
    final transient O_0027 elements;

    public O_0148(O_0027 o_0027, Comparator<Object> comparator) {
        super(comparator);
        this.elements = o_0027;
    }

    @Override // com.google.common.collect.O_0058, com.google.common.collect.O_0062
    public O_0027 asList() {
        return this.elements;
    }

    @Override // com.google.common.collect.O_0072, java.util.NavigableSet
    @CheckForNull
    public Object ceiling(Object obj) {
        int iTailIndex = tailIndex(obj, true);
        if (iTailIndex == size()) {
            return null;
        }
        return this.elements.get(iTailIndex);
    }

    @Override // com.google.common.collect.O_0062, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@CheckForNull Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            return Collections.binarySearch(this.elements, obj, unsafeComparator()) >= 0;
        } catch (ClassCastException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection<?> collection) {
        if (collection instanceof O_0098) {
            collection = ((O_0098) collection).elementSet();
        }
        if (!O_0039.O_0019(comparator(), collection) || collection.size() <= 1) {
            return super.containsAll(collection);
        }
        O_0078 it = iterator();
        Iterator<?> it2 = collection.iterator();
        if (!it.hasNext()) {
            return false;
        }
        Object next = it2.next();
        Object next2 = it.next();
        while (true) {
            try {
                int iUnsafeCompare = unsafeCompare(next2, next);
                if (iUnsafeCompare < 0) {
                    if (!it.hasNext()) {
                        return false;
                    }
                    next2 = it.next();
                } else if (iUnsafeCompare == 0) {
                    if (!it2.hasNext()) {
                        return true;
                    }
                    next = it2.next();
                } else if (iUnsafeCompare > 0) {
                    return false;
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
    }

    @Override // com.google.common.collect.O_0062
    public int copyIntoArray(Object[] objArr, int i) {
        return this.elements.copyIntoArray(objArr, i);
    }

    @Override // com.google.common.collect.O_0072
    public O_0072 createDescendingSet() {
        Comparator comparatorReverseOrder = Collections.reverseOrder(this.comparator);
        return isEmpty() ? O_0072.emptySet(comparatorReverseOrder) : new O_0148(this.elements.reverse(), comparatorReverseOrder);
    }

    @Override // com.google.common.collect.O_0058, java.util.Collection, java.util.Set
    public boolean equals(@CheckForNull Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        if (size() != set.size()) {
            return false;
        }
        if (isEmpty()) {
            return true;
        }
        if (!O_0039.O_0019(this.comparator, set)) {
            return containsAll(set);
        }
        Iterator it = set.iterator();
        try {
            O_0078 it2 = iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                Object next2 = it.next();
                if (next2 == null || unsafeCompare(next, next2) != 0) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NoSuchElementException unused) {
            return false;
        }
    }

    @Override // com.google.common.collect.O_0072, java.util.SortedSet
    public Object first() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.elements.get(0);
    }

    @Override // com.google.common.collect.O_0072, java.util.NavigableSet
    @CheckForNull
    public Object floor(Object obj) {
        int iHeadIndex = headIndex(obj, true) - 1;
        if (iHeadIndex == -1) {
            return null;
        }
        return this.elements.get(iHeadIndex);
    }

    public O_0148 getSubSet(int i, int i2) {
        if (i == 0 && i2 == size()) {
            return this;
        }
        return i < i2 ? new O_0148(this.elements.subList(i, i2), this.comparator) : O_0072.emptySet(this.comparator);
    }

    public int headIndex(Object obj, boolean z) {
        O_0027 o_0027 = this.elements;
        obj.getClass();
        int iBinarySearch = Collections.binarySearch(o_0027, obj, comparator());
        if (iBinarySearch >= 0) {
            return z ? iBinarySearch + 1 : iBinarySearch;
        }
        return ~iBinarySearch;
    }

    @Override // com.google.common.collect.O_0072
    public O_0072 headSetImpl(Object obj, boolean z) {
        return getSubSet(0, headIndex(obj, z));
    }

    @Override // com.google.common.collect.O_0072, java.util.NavigableSet
    @CheckForNull
    public Object higher(Object obj) {
        int iTailIndex = tailIndex(obj, false);
        if (iTailIndex == size()) {
            return null;
        }
        return this.elements.get(iTailIndex);
    }

    @Override // com.google.common.collect.O_0072
    public int indexOf(@CheckForNull Object obj) {
        if (obj == null) {
            return -1;
        }
        try {
            int iBinarySearch = Collections.binarySearch(this.elements, obj, unsafeComparator());
            if (iBinarySearch >= 0) {
                return iBinarySearch;
            }
            return -1;
        } catch (ClassCastException unused) {
            return -1;
        }
    }

    @Override // com.google.common.collect.O_0062
    @CheckForNull
    public Object[] internalArray() {
        return this.elements.internalArray();
    }

    @Override // com.google.common.collect.O_0062
    public int internalArrayEnd() {
        return this.elements.internalArrayEnd();
    }

    @Override // com.google.common.collect.O_0062
    public int internalArrayStart() {
        return this.elements.internalArrayStart();
    }

    @Override // com.google.common.collect.O_0062
    public boolean isPartialView() {
        return this.elements.isPartialView();
    }

    @Override // com.google.common.collect.O_0072, java.util.SortedSet
    public Object last() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.elements.get(size() - 1);
    }

    @Override // com.google.common.collect.O_0072, java.util.NavigableSet
    @CheckForNull
    public Object lower(Object obj) {
        int iHeadIndex = headIndex(obj, false) - 1;
        if (iHeadIndex == -1) {
            return null;
        }
        return this.elements.get(iHeadIndex);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.elements.size();
    }

    @Override // com.google.common.collect.O_0072
    public O_0072 subSetImpl(Object obj, boolean z, Object obj2, boolean z2) {
        return tailSetImpl(obj, z).headSetImpl(obj2, z2);
    }

    public int tailIndex(Object obj, boolean z) {
        O_0027 o_0027 = this.elements;
        obj.getClass();
        int iBinarySearch = Collections.binarySearch(o_0027, obj, comparator());
        if (iBinarySearch >= 0) {
            return z ? iBinarySearch : iBinarySearch + 1;
        }
        return ~iBinarySearch;
    }

    @Override // com.google.common.collect.O_0072
    public O_0072 tailSetImpl(Object obj, boolean z) {
        return getSubSet(tailIndex(obj, z), size());
    }

    public Comparator<Object> unsafeComparator() {
        return this.comparator;
    }

    @Override // com.google.common.collect.O_0072, com.google.common.collect.O_0058, com.google.common.collect.O_0062
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // com.google.common.collect.O_0072, java.util.NavigableSet
    public O_0078 descendingIterator() {
        return this.elements.reverse().iterator();
    }

    @Override // com.google.common.collect.O_0072, com.google.common.collect.O_0058, com.google.common.collect.O_0062, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public O_0078 iterator() {
        return this.elements.iterator();
    }
}
