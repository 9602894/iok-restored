package com.google.common.collect;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0233 implements Iterator {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final Iterator f3698O_0001;

    public O_0233(Iterator it) {
        it.getClass();
        this.f3698O_0001 = it;
    }

    public abstract Object O_0001(Object obj);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f3698O_0001.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return O_0001(this.f3698O_0001.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f3698O_0001.remove();
    }
}
