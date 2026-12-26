package com.google.common.base;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public abstract class O_0003 implements Iterator {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public O_0002 f3365O_0001 = O_0002.NOT_READY;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public Object f3366O_0002;

    public abstract Object O_0001();

    @Override // java.util.Iterator
    public final boolean hasNext() {
        O_0002 o_0002 = this.f3365O_0001;
        O_0002 o_00022 = O_0002.FAILED;
        if (o_0002 == o_00022) {
            throw new IllegalStateException();
        }
        int iOrdinal = o_0002.ordinal();
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal == 2) {
            return false;
        }
        this.f3365O_0001 = o_00022;
        this.f3366O_0002 = O_0001();
        if (this.f3365O_0001 == O_0002.DONE) {
            return false;
        }
        this.f3365O_0001 = O_0002.READY;
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f3365O_0001 = O_0002.NOT_READY;
        Object obj = this.f3366O_0002;
        this.f3366O_0002 = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
