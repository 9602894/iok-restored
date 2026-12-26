package com.google.common.collect;

import java.io.Serializable;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0289 extends O_0059 implements Serializable {
    static final O_0289 INSTANCE = new O_0289();
    private static final long serialVersionUID = 0;

    private Object readResolve() {
        return INSTANCE;
    }

    @Override // com.google.common.collect.O_0059
    public <S extends Comparable<?>> O_0059 reverse() {
        return O_0059.natural();
    }

    public String toString() {
        return "Ordering.natural().reverse()";
    }

    @Override // java.util.Comparator
    public int compare(Comparable<?> comparable, Comparable<?> comparable2) {
        comparable.getClass();
        if (comparable == comparable2) {
            return 0;
        }
        return comparable2.compareTo(comparable);
    }

    @Override // com.google.common.collect.O_0059
    public <E extends Comparable<?>> E max(E e, E e2) {
        return (E) O_0205.INSTANCE.min(e, e2);
    }

    @Override // com.google.common.collect.O_0059
    public <E extends Comparable<?>> E min(E e, E e2) {
        return (E) O_0205.INSTANCE.max(e, e2);
    }

    @Override // com.google.common.collect.O_0059
    public <E extends Comparable<?>> E max(E e, E e2, E e3, E... eArr) {
        return (E) O_0205.INSTANCE.min(e, e2, e3, eArr);
    }

    @Override // com.google.common.collect.O_0059
    public <E extends Comparable<?>> E min(E e, E e2, E e3, E... eArr) {
        return (E) O_0205.INSTANCE.max(e, e2, e3, eArr);
    }

    @Override // com.google.common.collect.O_0059
    public <E extends Comparable<?>> E max(Iterator<E> it) {
        return (E) O_0205.INSTANCE.min(it);
    }

    @Override // com.google.common.collect.O_0059
    public <E extends Comparable<?>> E min(Iterator<E> it) {
        return (E) O_0205.INSTANCE.max(it);
    }

    @Override // com.google.common.collect.O_0059
    public <E extends Comparable<?>> E max(Iterable<E> iterable) {
        return (E) O_0205.INSTANCE.min(iterable);
    }

    @Override // com.google.common.collect.O_0059
    public <E extends Comparable<?>> E min(Iterable<E> iterable) {
        return (E) O_0205.INSTANCE.max(iterable);
    }
}
