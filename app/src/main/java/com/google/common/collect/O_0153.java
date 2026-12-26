package com.google.common.collect;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0153 implements Iterator {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final Iterator f3581O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public boolean f3582O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public Object f3583O_0003;

    public O_0153(Iterator it) {
        it.getClass();
        this.f3581O_0001 = it;
    }

    public final Object O_0001() {
        if (!this.f3582O_0002) {
            this.f3583O_0003 = this.f3581O_0001.next();
            this.f3582O_0002 = true;
        }
        return this.f3583O_0003;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f3582O_0002 || this.f3581O_0001.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.f3582O_0002) {
            return this.f3581O_0001.next();
        }
        Object obj = this.f3583O_0003;
        this.f3582O_0002 = false;
        this.f3583O_0003 = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        org.eclipse.jetty.util.O_0007.O_0013(!this.f3582O_0002, "Can't remove after you've peeked at next");
        this.f3581O_0001.remove();
    }
}
