package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0205 extends O_0059 implements Serializable {
    static final O_0205 INSTANCE = new O_0205();
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public transient O_0059 f3643O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public transient O_0059 f3644O_0002;

    private Object readResolve() {
        return INSTANCE;
    }

    @Override // com.google.common.collect.O_0059
    public <S extends Comparable<?>> O_0059 nullsFirst() {
        O_0059 o_0059 = this.f3643O_0001;
        if (o_0059 != null) {
            return o_0059;
        }
        O_0059 o_0059NullsFirst = super.nullsFirst();
        this.f3643O_0001 = o_0059NullsFirst;
        return o_0059NullsFirst;
    }

    @Override // com.google.common.collect.O_0059
    public <S extends Comparable<?>> O_0059 nullsLast() {
        O_0059 o_0059 = this.f3644O_0002;
        if (o_0059 != null) {
            return o_0059;
        }
        O_0059 o_0059NullsLast = super.nullsLast();
        this.f3644O_0002 = o_0059NullsLast;
        return o_0059NullsLast;
    }

    @Override // com.google.common.collect.O_0059
    public <S extends Comparable<?>> O_0059 reverse() {
        return O_0289.INSTANCE;
    }

    public String toString() {
        return "Ordering.natural()";
    }

    @Override // java.util.Comparator
    public int compare(Comparable<?> comparable, Comparable<?> comparable2) {
        comparable.getClass();
        comparable2.getClass();
        return comparable.compareTo(comparable2);
    }
}
