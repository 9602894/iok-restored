package com.google.common.collect;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0301 implements Iterator {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final O_0031 f3637O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final Iterator f3638O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public O_0097 f3639O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public int f3640O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public int f3641O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public boolean f3642O_0009;

    public O_0301(O_0031 o_0031, Iterator it) {
        this.f3637O_0001 = o_0031;
        this.f3638O_0002 = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f3640O_0006 > 0 || this.f3638O_0002.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        if (this.f3640O_0006 == 0) {
            O_0097 o_0097 = (O_0097) this.f3638O_0002.next();
            this.f3639O_0003 = o_0097;
            int count = o_0097.getCount();
            this.f3640O_0006 = count;
            this.f3641O_0005 = count;
        }
        this.f3640O_0006--;
        this.f3642O_0009 = true;
        O_0097 o000oO0O0OO000oOO0OOO0oo0O0OO0OO00OOOoo1 = this.f3639O_0003;
        Objects.requireNonNull(o000oO0O0OO000oOO0OOO0oo0O0OO0OO00OOOoo1);
        return o000oO0O0OO000oOO0OOO0oo0O0OO0OO00OOOoo1.getElement();
    }

    @Override // java.util.Iterator
    public final void remove() {
        O_0039.O_0010(this.f3642O_0009);
        if (this.f3641O_0005 == 1) {
            this.f3638O_0002.remove();
        } else {
            O_0097 o_0097 = this.f3639O_0003;
            Objects.requireNonNull(o_0097);
            this.f3637O_0001.remove(o_0097.getElement());
        }
        this.f3641O_0005--;
        this.f3642O_0009 = false;
    }
}
