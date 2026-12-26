package com.google.common.collect;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0016 extends O_0008 implements ListIterator {

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final /* synthetic */ O_0017 f3416O_0005;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O_0016(O_0017 o_0017) {
        super(o_0017);
        this.f3416O_0005 = o_0017;
    }

    public final ListIterator O_0002() {
        O_0001();
        return (ListIterator) this.f3398O_0002;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        O_0017 o_0017 = this.f3416O_0005;
        boolean zIsEmpty = o_0017.isEmpty();
        O_0002().add(obj);
        O_0019.access$208(o_0017.f3417O_0009);
        if (zIsEmpty) {
            o_0017.O_0001();
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return O_0002().hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return O_0002().nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return O_0002().previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return O_0002().previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        O_0002().set(obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O_0016(O_0017 o_0017, int i) {
        super(o_0017, ((List) o_0017.f3412O_0002).listIterator(i));
        this.f3416O_0005 = o_0017;
    }
}
