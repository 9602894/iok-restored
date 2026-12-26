package com.google.common.collect;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0180 implements Iterator {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public Iterator f3576O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public Iterator f3577O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public Iterator f3578O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public ArrayDeque f3579O_0006;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        Iterator it;
        while (true) {
            Iterator it2 = this.f3577O_0002;
            it2.getClass();
            if (it2.hasNext()) {
                return true;
            }
            while (true) {
                Iterator it3 = this.f3578O_0003;
                if (it3 != null && it3.hasNext()) {
                    it = this.f3578O_0003;
                    break;
                }
                ArrayDeque arrayDeque = this.f3579O_0006;
                if (arrayDeque == null || arrayDeque.isEmpty()) {
                    it = null;
                    break;
                }
                this.f3578O_0003 = (Iterator) this.f3579O_0006.removeFirst();
            }
            this.f3578O_0003 = it;
            if (it == null) {
                return false;
            }
            Iterator it4 = (Iterator) it.next();
            this.f3577O_0002 = it4;
            if (it4 instanceof O_0180) {
                O_0180 o_0180 = (O_0180) it4;
                this.f3577O_0002 = o_0180.f3577O_0002;
                if (this.f3579O_0006 == null) {
                    this.f3579O_0006 = new ArrayDeque();
                }
                this.f3579O_0006.addFirst(this.f3578O_0003);
                if (o_0180.f3579O_0006 != null) {
                    while (!o_0180.f3579O_0006.isEmpty()) {
                        this.f3579O_0006.addFirst((Iterator) o_0180.f3579O_0006.removeLast());
                    }
                }
                this.f3578O_0003 = o_0180.f3578O_0003;
            }
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Iterator it = this.f3577O_0002;
        this.f3576O_0001 = it;
        return it.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        Iterator it = this.f3576O_0001;
        if (it == null) {
            throw new IllegalStateException("no calls to next() since the last call to remove()");
        }
        it.remove();
        this.f3576O_0001 = null;
    }
}
