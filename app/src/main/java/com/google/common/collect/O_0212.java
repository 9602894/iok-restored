package com.google.common.collect;

import java.io.Serializable;
import java.util.Collections;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.SortedSet;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0212 extends O_0107 implements NavigableSet, Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public transient O_0212 f3690O_0001;
    private final NavigableSet<Object> delegate;
    private final SortedSet<Object> unmodifiableDelegate;

    public O_0212(NavigableSet<Object> navigableSet) {
        navigableSet.getClass();
        this.delegate = navigableSet;
        this.unmodifiableDelegate = Collections.unmodifiableSortedSet(navigableSet);
    }

    @Override // java.util.NavigableSet
    @CheckForNull
    public Object ceiling(Object obj) {
        return this.delegate.ceiling(obj);
    }

    @Override // java.util.NavigableSet
    public Iterator<Object> descendingIterator() {
        Iterator<Object> itDescendingIterator = this.delegate.descendingIterator();
        itDescendingIterator.getClass();
        return itDescendingIterator instanceof O_0078 ? (O_0078) itDescendingIterator : new O_0200(itDescendingIterator, 2);
    }

    @Override // java.util.NavigableSet
    public NavigableSet<Object> descendingSet() {
        O_0212 o_0212 = this.f3690O_0001;
        if (o_0212 != null) {
            return o_0212;
        }
        O_0212 o_02122 = new O_0212(this.delegate.descendingSet());
        this.f3690O_0001 = o_02122;
        o_02122.f3690O_0001 = this;
        return o_02122;
    }

    @Override // java.util.NavigableSet
    @CheckForNull
    public Object floor(Object obj) {
        return this.delegate.floor(obj);
    }

    @Override // java.util.NavigableSet
    public NavigableSet<Object> headSet(Object obj, boolean z) {
        return O_0039.O_0057(this.delegate.headSet(obj, z));
    }

    @Override // java.util.NavigableSet
    @CheckForNull
    public Object higher(Object obj) {
        return this.delegate.higher(obj);
    }

    @Override // java.util.NavigableSet
    @CheckForNull
    public Object lower(Object obj) {
        return this.delegate.lower(obj);
    }

    @Override // java.util.NavigableSet
    @CheckForNull
    public Object pollFirst() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    @CheckForNull
    public Object pollLast() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    public NavigableSet<Object> subSet(Object obj, boolean z, Object obj2, boolean z2) {
        return O_0039.O_0057(this.delegate.subSet(obj, z, obj2, z2));
    }

    @Override // java.util.NavigableSet
    public NavigableSet<Object> tailSet(Object obj, boolean z) {
        return O_0039.O_0057(this.delegate.tailSet(obj, z));
    }

    @Override // com.google.common.collect.O_0123, com.google.common.collect.O_0208, com.google.common.collect.O_0160
    public SortedSet<Object> delegate() {
        return this.unmodifiableDelegate;
    }
}
