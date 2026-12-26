package com.google.common.collect;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0001 extends O_0268 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final int f3384O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public int f3385O_0002;

    public O_0001(int i, int i2) {
        org.eclipse.jetty.util.O_0007.O_0007(i2, i);
        this.f3384O_0001 = i;
        this.f3385O_0002 = i2;
    }

    public abstract Object O_0001(int i);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f3385O_0002 < this.f3384O_0001;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f3385O_0002 > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i = this.f3385O_0002;
        this.f3385O_0002 = i + 1;
        return O_0001(i);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f3385O_0002;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i = this.f3385O_0002 - 1;
        this.f3385O_0002 = i;
        return O_0001(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f3385O_0002 - 1;
    }
}
