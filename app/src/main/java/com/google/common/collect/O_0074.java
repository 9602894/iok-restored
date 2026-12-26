package com.google.common.collect;

import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0074 extends O_0072 {
    private final O_0072 forward;

    public O_0074(O_0072 o_0072) {
        super(O_0059.from(o_0072.comparator()).reverse());
        this.forward = o_0072;
    }

    @Override // com.google.common.collect.O_0072, java.util.NavigableSet
    @CheckForNull
    public Object ceiling(Object obj) {
        return this.forward.floor(obj);
    }

    @Override // com.google.common.collect.O_0062, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@CheckForNull Object obj) {
        return this.forward.contains(obj);
    }

    @Override // com.google.common.collect.O_0072
    public O_0072 createDescendingSet() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.O_0072, java.util.NavigableSet
    @CheckForNull
    public Object floor(Object obj) {
        return this.forward.ceiling(obj);
    }

    @Override // com.google.common.collect.O_0072
    public O_0072 headSetImpl(Object obj, boolean z) {
        return this.forward.tailSet(obj, z).descendingSet();
    }

    @Override // com.google.common.collect.O_0072, java.util.NavigableSet
    @CheckForNull
    public Object higher(Object obj) {
        return this.forward.lower(obj);
    }

    @Override // com.google.common.collect.O_0072
    public int indexOf(@CheckForNull Object obj) {
        int iIndexOf = this.forward.indexOf(obj);
        return iIndexOf == -1 ? iIndexOf : (size() - 1) - iIndexOf;
    }

    @Override // com.google.common.collect.O_0062
    public boolean isPartialView() {
        return this.forward.isPartialView();
    }

    @Override // com.google.common.collect.O_0072, java.util.NavigableSet
    @CheckForNull
    public Object lower(Object obj) {
        return this.forward.higher(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.forward.size();
    }

    @Override // com.google.common.collect.O_0072
    public O_0072 subSetImpl(Object obj, boolean z, Object obj2, boolean z2) {
        return this.forward.subSet(obj2, z2, obj, z).descendingSet();
    }

    @Override // com.google.common.collect.O_0072
    public O_0072 tailSetImpl(Object obj, boolean z) {
        return this.forward.headSet(obj, z).descendingSet();
    }

    @Override // com.google.common.collect.O_0072, com.google.common.collect.O_0058, com.google.common.collect.O_0062
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // com.google.common.collect.O_0072, java.util.NavigableSet
    public O_0078 descendingIterator() {
        return this.forward.iterator();
    }

    @Override // com.google.common.collect.O_0072, java.util.NavigableSet
    public O_0072 descendingSet() {
        return this.forward;
    }

    @Override // com.google.common.collect.O_0072, com.google.common.collect.O_0058, com.google.common.collect.O_0062, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public O_0078 iterator() {
        return this.forward.descendingIterator();
    }
}
