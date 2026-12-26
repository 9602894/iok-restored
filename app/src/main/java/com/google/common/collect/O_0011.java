package com.google.common.collect;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes2.dex */
public class O_0011 extends O_0007 implements SortedSet {

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ O_0019 f3410O_0003;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O_0011(O_0019 o_0019, SortedMap sortedMap) {
        super(o_0019, sortedMap);
        this.f3410O_0003 = o_0019;
    }

    public SortedMap O_0002() {
        return (SortedMap) this.f3633O_0001;
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return O_0002().comparator();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        return O_0002().firstKey();
    }

    public SortedSet headSet(Object obj) {
        return new O_0011(this.f3410O_0003, O_0002().headMap(obj));
    }

    @Override // java.util.SortedSet
    public final Object last() {
        return O_0002().lastKey();
    }

    public SortedSet subSet(Object obj, Object obj2) {
        return new O_0011(this.f3410O_0003, O_0002().subMap(obj, obj2));
    }

    public SortedSet tailSet(Object obj) {
        return new O_0011(this.f3410O_0003, O_0002().tailMap(obj));
    }
}
