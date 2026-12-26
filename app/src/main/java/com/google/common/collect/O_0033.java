package com.google.common.collect;

import java.util.Comparator;
import java.util.TreeMap;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class O_0033 implements Supplier {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f3455O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Object f3456O_0002;

    public /* synthetic */ O_0033(Object obj, int i) {
        this.f3455O_0001 = i;
        this.f3456O_0002 = obj;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f3455O_0001) {
            case 0:
                return new O_0140((Comparator) this.f3456O_0002);
            case 1:
                return new O_0130((Comparator) this.f3456O_0002);
            case 2:
                return new TreeMap((Comparator) this.f3456O_0002);
            default:
                ((O_0271) this.f3456O_0002).f3634O_0001.getClass();
                return new O_0210(O_0089.createWithExpectedSize(8), new O_0237(2));
        }
    }
}
