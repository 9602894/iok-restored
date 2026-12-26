package com.google.common.collect;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0032 extends O_0078 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public Object f3445O_0001;

    public O_0032(Comparable comparable) {
        this.f3445O_0001 = comparable;
    }

    public abstract Comparable O_0001(Object obj);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f3445O_0001 != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object obj = this.f3445O_0001;
        if (obj == null) {
            throw new NoSuchElementException();
        }
        this.f3445O_0001 = O_0001(obj);
        return obj;
    }
}
