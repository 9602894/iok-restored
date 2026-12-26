package com.google.common.collect;

import java.util.AbstractList;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0278 extends O_0233 implements ListIterator {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ int f3586O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ AbstractList f3587O_0003;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ O_0278(AbstractList abstractList, ListIterator listIterator, int i) {
        super(listIterator);
        this.f3586O_0002 = i;
        this.f3587O_0003 = abstractList;
    }

    @Override // com.google.common.collect.O_0233
    public final Object O_0001(Object obj) {
        switch (this.f3586O_0002) {
            case 0:
                return ((O_0273) this.f3587O_0003).function.apply(obj);
            default:
                return ((O_0274) this.f3587O_0003).function.apply(obj);
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return ((ListIterator) this.f3698O_0001).hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return ((ListIterator) this.f3698O_0001).nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return O_0001(((ListIterator) this.f3698O_0001).previous());
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return ((ListIterator) this.f3698O_0001).previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
