package com.google.common.collect;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0130 extends O_0093 {

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public transient Object[] f3565O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public transient Object[] f3566O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final Comparator f3567O_0009;

    public O_0130(Comparator comparator) {
        super(4);
        comparator.getClass();
        this.f3567O_0009 = comparator;
        this.f3565O_0006 = new Object[4];
        this.f3566O_0005 = new Object[4];
    }

    @Override // com.google.common.collect.O_0093
    public final O_0093 O_0003(Object obj, Object obj2) {
        int i = this.f3520O_0002 + 1;
        Object[] objArr = this.f3565O_0006;
        if (i > objArr.length) {
            int iO_0003 = O_0128.O_0003(objArr.length, i);
            this.f3565O_0006 = Arrays.copyOf(this.f3565O_0006, iO_0003);
            this.f3566O_0005 = Arrays.copyOf(this.f3566O_0005, iO_0003);
        }
        O_0039.O_0005(obj, obj2);
        Object[] objArr2 = this.f3565O_0006;
        int i2 = this.f3520O_0002;
        objArr2[i2] = obj;
        this.f3566O_0005[i2] = obj2;
        this.f3520O_0002 = i2 + 1;
        return this;
    }

    @Override // com.google.common.collect.O_0093
    /* JADX INFO: renamed from: O_0005, reason: merged with bridge method [inline-methods] */
    public final O_0099 O_0001() {
        int i = this.f3520O_0002;
        Comparator comparator = this.f3567O_0009;
        if (i == 0) {
            return O_0099.emptyMap(comparator);
        }
        if (i == 1) {
            Object obj = this.f3565O_0006[0];
            Objects.requireNonNull(obj);
            Object obj2 = this.f3566O_0005[0];
            Objects.requireNonNull(obj2);
            return O_0099.O_0005(comparator, obj, obj2);
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.f3565O_0006, i);
        Arrays.sort(objArrCopyOf, comparator);
        Object[] objArr = new Object[this.f3520O_0002];
        for (int i2 = 0; i2 < this.f3520O_0002; i2++) {
            if (i2 > 0) {
                int i3 = i2 - 1;
                if (comparator.compare(objArrCopyOf[i3], objArrCopyOf[i2]) == 0) {
                    throw new IllegalArgumentException("keys required to be distinct but compared as equal: " + objArrCopyOf[i3] + " and " + objArrCopyOf[i2]);
                }
            }
            Object obj3 = this.f3565O_0006[i2];
            Objects.requireNonNull(obj3);
            int iBinarySearch = Arrays.binarySearch(objArrCopyOf, obj3, comparator);
            Object obj4 = this.f3566O_0005[i2];
            Objects.requireNonNull(obj4);
            objArr[iBinarySearch] = obj4;
        }
        return new O_0099(new O_0148(O_0027.asImmutableList(objArrCopyOf), comparator), O_0027.asImmutableList(objArr));
    }
}
