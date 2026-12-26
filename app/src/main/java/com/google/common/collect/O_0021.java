package com.google.common.collect;

import java.util.Comparator;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes2.dex */
public class O_0021 extends O_0015 implements SortedSet {

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final /* synthetic */ O_0192 f3420O_0009;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O_0021(O_0192 o_0192, Object obj, SortedSet sortedSet, O_0015 o_0015) {
        super(o_0192, obj, sortedSet, o_0015);
        this.f3420O_0009 = o_0192;
    }

    public SortedSet O_0006() {
        return (SortedSet) this.f3412O_0002;
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return O_0006().comparator();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        O_0002();
        return O_0006().first();
    }

    @Override // java.util.SortedSet
    public final SortedSet headSet(Object obj) {
        O_0002();
        SortedSet sortedSetHeadSet = O_0006().headSet(obj);
        O_0015 o_0015 = this.f3413O_0003;
        if (o_0015 == null) {
            o_0015 = this;
        }
        return new O_0021(this.f3420O_0009, this.f3411O_0001, sortedSetHeadSet, o_0015);
    }

    @Override // java.util.SortedSet
    public final Object last() {
        O_0002();
        return O_0006().last();
    }

    @Override // java.util.SortedSet
    public final SortedSet subSet(Object obj, Object obj2) {
        O_0002();
        SortedSet sortedSetSubSet = O_0006().subSet(obj, obj2);
        O_0015 o_0015 = this.f3413O_0003;
        if (o_0015 == null) {
            o_0015 = this;
        }
        return new O_0021(this.f3420O_0009, this.f3411O_0001, sortedSetSubSet, o_0015);
    }

    @Override // java.util.SortedSet
    public final SortedSet tailSet(Object obj) {
        O_0002();
        SortedSet sortedSetTailSet = O_0006().tailSet(obj);
        O_0015 o_0015 = this.f3413O_0003;
        if (o_0015 == null) {
            o_0015 = this;
        }
        return new O_0021(this.f3420O_0009, this.f3411O_0001, sortedSetTailSet, o_0015);
    }
}
