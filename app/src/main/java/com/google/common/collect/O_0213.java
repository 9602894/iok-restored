package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Objects;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0213 extends O_0072 {

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public transient Integer f3550O_0003;
    public final O_0067 domain;
    final /* synthetic */ O_0111 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O_0213(O_0111 o_0111, O_0067 o_0067) {
        super(O_0059.natural());
        this.this$0 = o_0111;
        this.domain = o_0067;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // com.google.common.collect.O_0062, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@CheckForNull Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            return this.this$0.contains((Comparable) obj);
        } catch (ClassCastException unused) {
            return false;
        }
    }

    @Override // com.google.common.collect.O_0072
    public O_0072 createDescendingSet() {
        return new O_0074(this);
    }

    @Override // com.google.common.collect.O_0072
    public int indexOf(@CheckForNull Object obj) {
        if (!contains(obj)) {
            return -1;
        }
        Objects.requireNonNull(obj);
        Comparable comparable = (Comparable) obj;
        O_0078 it = this.this$0.f3554O_0001.iterator();
        long size = 0;
        while (it.hasNext()) {
            O_0036 o_0036 = (O_0036) it.next();
            if (o_0036.contains(comparable)) {
                return com.bumptech.glide.O_0003.O_0016(size + ((long) O_0077.create(o_0036, this.domain).indexOf(comparable)));
            }
            size += (long) O_0077.create(o_0036, this.domain).size();
        }
        throw new AssertionError("impossible");
    }

    @Override // com.google.common.collect.O_0062
    public boolean isPartialView() {
        return this.this$0.f3554O_0001.isPartialView();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        Integer numValueOf = this.f3550O_0003;
        if (numValueOf == null) {
            O_0078 it = this.this$0.f3554O_0001.iterator();
            long size = 0;
            while (it.hasNext()) {
                size += (long) O_0077.create((O_0036) it.next(), this.domain).size();
                if (size >= 2147483647L) {
                    break;
                }
            }
            numValueOf = Integer.valueOf(com.bumptech.glide.O_0003.O_0016(size));
            this.f3550O_0003 = numValueOf;
        }
        return numValueOf.intValue();
    }

    public O_0072 subSet(O_0036 o_0036) {
        return this.this$0.m741subRangeSet(o_0036).asSet(this.domain);
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return this.this$0.f3554O_0001.toString();
    }

    @Override // com.google.common.collect.O_0072, com.google.common.collect.O_0058, com.google.common.collect.O_0062
    public Object writeReplace() {
        return new O_0319(this.this$0.f3554O_0001, this.domain);
    }

    @Override // com.google.common.collect.O_0072, java.util.NavigableSet
    public O_0078 descendingIterator() {
        return new O_0249(this, 1);
    }

    // com.google.common.collect.O_0072
    public O_0072 headSetImpl(Comparable comparable, boolean z) {
        return subSet(O_0036.upTo(comparable, O_0045.forBoolean(z)));
    }

    @Override // com.google.common.collect.O_0072, com.google.common.collect.O_0058, com.google.common.collect.O_0062, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public O_0078 iterator() {
        return new O_0249(this, 0);
    }

    // com.google.common.collect.O_0072
    public O_0072 subSetImpl(Comparable comparable, boolean z, Comparable comparable2, boolean z2) {
        return (z || z2 || O_0036.compareOrThrow(comparable, comparable2) != 0) ? subSet(O_0036.range(comparable, O_0045.forBoolean(z), comparable2, O_0045.forBoolean(z2))) : O_0072.of();
    }

    // com.google.common.collect.O_0072
    public O_0072 tailSetImpl(Comparable comparable, boolean z) {
        return subSet(O_0036.downTo(comparable, O_0045.forBoolean(z)));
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
