package com.google.common.collect;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0053 extends O_0059 implements Serializable {
    static final O_0053 INSTANCE = new O_0053();
    private static final long serialVersionUID = 0;

    private Object readResolve() {
        return INSTANCE;
    }

    @Override // java.util.Comparator
    public int compare(@CheckForNull Object obj, @CheckForNull Object obj2) {
        return 0;
    }

    @Override // com.google.common.collect.O_0059
    public <E> O_0027 immutableSortedCopy(Iterable<E> iterable) {
        return O_0027.copyOf(iterable);
    }

    @Override // com.google.common.collect.O_0059
    public <S> O_0059 reverse() {
        return this;
    }

    @Override // com.google.common.collect.O_0059
    public <E> List<E> sortedCopy(Iterable<E> iterable) {
        iterable.getClass();
        if (iterable instanceof Collection) {
            return new ArrayList((Collection) iterable);
        }
        Iterator<E> it = iterable.iterator();
        ArrayList arrayList = new ArrayList();
        O_0039.O_0001(arrayList, it);
        return arrayList;
    }

    public String toString() {
        return "Ordering.allEqual()";
    }
}
