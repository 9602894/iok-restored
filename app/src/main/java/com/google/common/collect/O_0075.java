package com.google.common.collect;

import java.util.Map;
import java.util.TreeMap;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class O_0075 implements Function {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f3449O_0001;

    public /* synthetic */ O_0075(int i) {
        this.f3449O_0001 = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f3449O_0001) {
            case 0:
                return ((O_0165) obj).O_0001();
            case 1:
                return ((O_0066) obj).O_0002();
            case 2:
                return ((O_0108) obj).O_0002();
            case 3:
                return O_0034.copyOf((O_0088) obj);
            case 4:
                return O_0125.copyFromEntries(((O_0098) obj).entrySet());
            case 5:
                return O_0121.copyOf((O_0088) obj);
            case 6:
                return ((O_0093) obj).O_0001();
            case 7:
                return ((O_0140) obj).O_0002();
            case 8:
                return ((O_0095) obj).O_0008();
            case 9:
                return ((O_0152) obj).O_0008();
            case 10:
                return O_0049.copyOf((Map) obj);
            case 11:
                return ((O_0130) obj).O_0001();
            default:
                return O_0099.copyOfSorted((TreeMap) obj);
        }
    }
}
