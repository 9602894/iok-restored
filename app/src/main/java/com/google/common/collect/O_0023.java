package com.google.common.collect;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0023 implements Iterator {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public int f3477O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public int f3478O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public int f3479O_0003 = -1;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final /* synthetic */ O_0056 f3480O_0006;

    public O_0023(O_0056 o_0056) {
        this.f3480O_0006 = o_0056;
        this.f3477O_0001 = o_0056.f3483O_0003;
        this.f3478O_0002 = o_0056.firstEntryIndex();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f3478O_0002 >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        O_0056 o_0056 = this.f3480O_0006;
        if (o_0056.f3483O_0003 != this.f3477O_0001) {
            throw new ConcurrentModificationException();
        }
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i = this.f3478O_0002;
        this.f3479O_0003 = i;
        Object objAccess$100 = O_0056.access$100(o_0056, i);
        this.f3478O_0002 = o_0056.getSuccessor(this.f3478O_0002);
        return objAccess$100;
    }

    @Override // java.util.Iterator
    public final void remove() {
        O_0056 o_0056 = this.f3480O_0006;
        if (o_0056.f3483O_0003 != this.f3477O_0001) {
            throw new ConcurrentModificationException();
        }
        O_0039.O_0010(this.f3479O_0003 >= 0);
        this.f3477O_0001 += 32;
        o_0056.remove(O_0056.access$100(o_0056, this.f3479O_0003));
        this.f3478O_0002 = o_0056.adjustAfterRemove(this.f3478O_0002, this.f3479O_0003);
        this.f3479O_0003 = -1;
    }
}
