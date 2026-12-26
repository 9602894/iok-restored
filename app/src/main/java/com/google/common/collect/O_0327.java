package com.google.common.collect;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0327 extends O_0078 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final Object f3584O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public boolean f3585O_0002;

    public O_0327(Object obj) {
        this.f3584O_0001 = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f3585O_0002;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f3585O_0002) {
            throw new NoSuchElementException();
        }
        this.f3585O_0002 = true;
        return this.f3584O_0001;
    }
}
