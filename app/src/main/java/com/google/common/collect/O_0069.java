package com.google.common.collect;

import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0069 extends O_0064 {
    public static O_0064 O_0010(int i) {
        if (i < 0) {
            return O_0064.f3493O_0002;
        }
        return i > 0 ? O_0064.f3494O_0003 : O_0064.f3492O_0001;
    }

    @Override // com.google.common.collect.O_0064
    public final O_0064 O_0001(int i, int i2) {
        return O_0010(Integer.compare(i, i2));
    }

    @Override // com.google.common.collect.O_0064
    public final O_0064 O_0002(long j, long j2) {
        return O_0010(Long.compare(j, j2));
    }

    @Override // com.google.common.collect.O_0064
    public final O_0064 O_0003(Comparable comparable, Comparable comparable2) {
        return O_0010(comparable.compareTo(comparable2));
    }

    @Override // com.google.common.collect.O_0064
    public final O_0064 O_0006(Comparator comparator, Object obj, Object obj2) {
        return O_0010(comparator.compare(obj, obj2));
    }

    @Override // com.google.common.collect.O_0064
    public final O_0064 O_0005(boolean z, boolean z2) {
        return O_0010(Boolean.compare(z, z2));
    }

    @Override // com.google.common.collect.O_0064
    public final O_0064 O_0009(boolean z, boolean z2) {
        return O_0010(Boolean.compare(z2, z));
    }

    @Override // com.google.common.collect.O_0064
    public final int O_0008() {
        return 0;
    }
}
