package com.google.common.collect;

import java.util.AbstractMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0290 extends O_0059 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final AtomicInteger f3659O_0001 = new AtomicInteger(0);

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final AbstractMap f3660O_0002;

    public O_0290() {
        AbstractMap abstractMapCreate;
        O_0114 o_0114 = new O_0114();
        O_0090 o_0090 = O_0090.WEAK;
        O_0090 o_00902 = o_0114.f3592O_0006;
        org.eclipse.jetty.util.O_0007.O_0014("Key strength was already set to %s", o_00902 == null, o_00902);
        o_0090.getClass();
        o_0114.f3592O_0006 = o_0090;
        if (o_0090 != O_0090.STRONG) {
            o_0114.f3589O_0001 = true;
        }
        if (o_0114.f3589O_0001) {
            abstractMapCreate = O_0109.create(o_0114);
        } else {
            int i = o_0114.f3590O_0002;
            i = i == -1 ? 16 : i;
            int i2 = o_0114.f3591O_0003;
            abstractMapCreate = new ConcurrentHashMap(i, 0.75f, i2 == -1 ? 4 : i2);
        }
        this.f3660O_0002 = abstractMapCreate;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.AbstractMap, java.util.Map, java.util.concurrent.ConcurrentMap] */
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        if (obj == obj2) {
            return 0;
        }
        if (obj == null) {
            return -1;
        }
        if (obj2 == null) {
            return 1;
        }
        int iIdentityHashCode = System.identityHashCode(obj);
        int iIdentityHashCode2 = System.identityHashCode(obj2);
        if (iIdentityHashCode != iIdentityHashCode2) {
            return iIdentityHashCode < iIdentityHashCode2 ? -1 : 1;
        }
        var r0 = this.f3660O_0002;
        Integer numValueOf = (Integer) r0.get(obj);
        AtomicInteger atomicInteger = this.f3659O_0001;
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(atomicInteger.getAndIncrement());
            Integer num = (Integer) r0.putIfAbsent(obj, numValueOf);
            if (num != null) {
                numValueOf = num;
            }
        }
        Integer numValueOf2 = (Integer) r0.get(obj2);
        if (numValueOf2 == null) {
            numValueOf2 = Integer.valueOf(atomicInteger.getAndIncrement());
            Integer num2 = (Integer) r0.putIfAbsent(obj2, numValueOf2);
            if (num2 != null) {
                numValueOf2 = num2;
            }
        }
        int iCompareTo = numValueOf.compareTo(numValueOf2);
        if (iCompareTo != null) {
            return iCompareTo;
        }
        throw new AssertionError();
    }

    public final String toString() {
        return "Ordering.arbitrary()";
    }
}
