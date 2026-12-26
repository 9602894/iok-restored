package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.NoSuchElementException;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0104 extends O_0077 {
    public O_0104(O_0067 o_0067) {
        super(o_0067);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // com.google.common.collect.O_0058, com.google.common.collect.O_0062
    public O_0027 asList() {
        return O_0027.of();
    }

    @Override // com.google.common.collect.O_0062, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@CheckForNull Object obj) {
        return false;
    }

    @Override // com.google.common.collect.O_0077, com.google.common.collect.O_0072
    public O_0072 createDescendingSet() {
        return O_0072.emptySet(O_0059.natural().reverse());
    }

    @Override // com.google.common.collect.O_0058, java.util.Collection, java.util.Set
    public boolean equals(@CheckForNull Object obj) {
        if (obj instanceof Set) {
            return ((Set) obj).isEmpty();
        }
        return false;
    }

    @Override // com.google.common.collect.O_0058, java.util.Collection, java.util.Set
    public int hashCode() {
        return 0;
    }

    @Override // com.google.common.collect.O_0077, com.google.common.collect.O_0072
    public O_0077 headSetImpl(Comparable comparable, boolean z) {
        return this;
    }

    @Override // com.google.common.collect.O_0072
    public int indexOf(@CheckForNull Object obj) {
        return -1;
    }

    @Override // com.google.common.collect.O_0077
    public O_0077 intersection(O_0077 o_0077) {
        return this;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return true;
    }

    @Override // com.google.common.collect.O_0058
    public boolean isHashCodeFast() {
        return true;
    }

    @Override // com.google.common.collect.O_0062
    public boolean isPartialView() {
        return false;
    }

    @Override // com.google.common.collect.O_0077
    public O_0036 range() {
        throw new NoSuchElementException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return 0;
    }

    @Override // com.google.common.collect.O_0077, com.google.common.collect.O_0072
    public O_0077 subSetImpl(Comparable comparable, boolean z, Comparable comparable2, boolean z2) {
        return this;
    }

    @Override // com.google.common.collect.O_0077, com.google.common.collect.O_0072
    public O_0077 tailSetImpl(Comparable comparable, boolean z) {
        return this;
    }

    @Override // com.google.common.collect.O_0077, java.util.AbstractCollection
    public String toString() {
        return "[]";
    }

    @Override // com.google.common.collect.O_0077, com.google.common.collect.O_0072, com.google.common.collect.O_0058, com.google.common.collect.O_0062
    public Object writeReplace() {
        return new O_0065(this.domain, null);
    }

    @Override // com.google.common.collect.O_0072, java.util.NavigableSet
    public O_0078 descendingIterator() {
        return O_0179.f3574O_0006;
    }

    @Override // com.google.common.collect.O_0072, java.util.SortedSet
    public Comparable first() {
        throw new NoSuchElementException();
    }

    @Override // com.google.common.collect.O_0072, com.google.common.collect.O_0058, com.google.common.collect.O_0062, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public O_0078 iterator() {
        return O_0179.f3574O_0006;
    }

    @Override // com.google.common.collect.O_0072, java.util.SortedSet
    public Comparable last() {
        throw new NoSuchElementException();
    }

    @Override // com.google.common.collect.O_0077
    public O_0036 range(O_0045 o_0045, O_0045 o0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O1) {
        throw new NoSuchElementException();
    }
    @Override // com.google.common.collect.O_0072
    public O_0072 headSetImpl(Object obj, boolean z) {
        return headSetImpl((Comparable) obj, z);
    }

    @Override // com.google.common.collect.O_0072
    public O_0072 tailSetImpl(Object obj, boolean z) {
        return tailSetImpl((Comparable) obj, z);
    }
    @Override // com.google.common.collect.O_0072
    public O_0072 subSetImpl(Object obj, boolean z, Object obj2, boolean z2) {
        return subSetImpl((Comparable) obj, z, (Comparable) obj2, z2);
    }
}
