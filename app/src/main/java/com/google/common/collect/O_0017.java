package com.google.common.collect;

import java.util.Collection;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes2.dex */
public class O_0017 extends O_0015 implements List {

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final /* synthetic */ O_0019 f3417O_0009;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O_0017(O_0019 o_0019, Object obj, List list, O_0015 o_0015) {
        super(o_0019, obj, list, o_0015);
        this.f3417O_0009 = o_0019;
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        O_0002();
        boolean zIsEmpty = this.f3412O_0002.isEmpty();
        ((List) this.f3412O_0002).add(i, obj);
        O_0019.access$208(this.f3417O_0009);
        if (zIsEmpty) {
            O_0001();
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = ((List) this.f3412O_0002).addAll(i, collection);
        if (zAddAll) {
            O_0019.access$212(this.f3417O_0009, this.f3412O_0002.size() - size);
            if (size == 0) {
                O_0001();
            }
        }
        return zAddAll;
    }

    @Override // java.util.List
    public final Object get(int i) {
        O_0002();
        return ((List) this.f3412O_0002).get(i);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        O_0002();
        return ((List) this.f3412O_0002).indexOf(obj);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        O_0002();
        return ((List) this.f3412O_0002).lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        O_0002();
        return new O_0016(this);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        O_0002();
        Object objRemove = ((List) this.f3412O_0002).remove(i);
        O_0019.access$210(this.f3417O_0009);
        O_0003();
        return objRemove;
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        O_0002();
        return ((List) this.f3412O_0002).set(i, obj);
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        O_0002();
        List<Object> listSubList = ((List) this.f3412O_0002).subList(i, i2);
        O_0015 o_0015 = this.f3413O_0003;
        if (o_0015 == null) {
            o_0015 = this;
        }
        return this.f3417O_0009.wrapList(this.f3411O_0001, listSubList, o_0015);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        O_0002();
        return new O_0016(this, i);
    }
}
