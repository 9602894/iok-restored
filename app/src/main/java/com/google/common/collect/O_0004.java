package com.google.common.collect;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes2.dex */
public class O_0004 extends O_0010 implements SortedMap {

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public SortedSet f3408O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final /* synthetic */ O_0019 f3409O_0009;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O_0004(O_0019 o_0019, SortedMap sortedMap) {
        super(o_0019, sortedMap);
        this.f3409O_0009 = o_0019;
    }

    public SortedSet O_0002() {
        return new O_0011(this.f3409O_0009, O_0006());
    }

    @Override // com.google.common.collect.O_0010, java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: O_0003, reason: merged with bridge method [inline-methods] */
    public SortedSet keySet() {
        SortedSet sortedSet = this.f3408O_0005;
        if (sortedSet != null) {
            return sortedSet;
        }
        SortedSet sortedSetO_0002 = O_0002();
        this.f3408O_0005 = sortedSetO_0002;
        return sortedSetO_0002;
    }

    public SortedMap O_0006() {
        return (SortedMap) this.f3403O_0003;
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return O_0006().comparator();
    }

    @Override // java.util.SortedMap
    public final Object firstKey() {
        return O_0006().firstKey();
    }

    public SortedMap headMap(Object obj) {
        return new O_0004(this.f3409O_0009, O_0006().headMap(obj));
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        return O_0006().lastKey();
    }

    public SortedMap subMap(Object obj, Object obj2) {
        return new O_0004(this.f3409O_0009, O_0006().subMap(obj, obj2));
    }

    public SortedMap tailMap(Object obj) {
        return new O_0004(this.f3409O_0009, O_0006().tailMap(obj));
    }
}
