package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0339 implements Serializable {
    private static final long serialVersionUID = 0;
    final int[] counts;
    final Object[] elements;

    public O_0339(O_0098 o_0098) {
        int size = o_0098.entrySet().size();
        this.elements = new Object[size];
        this.counts = new int[size];
        int i = 0;
        for (O_0097 o_0097 : (Iterable<O_0097>) o_0098.entrySet()) {
            this.elements[i] = o_0097.getElement();
            this.counts[i] = o_0097.getCount();
            i++;
        }
    }

    public Object readResolve() {
        O_0079 o_0079 = new O_0079(this.elements.length);
        int i = 0;
        while (true) {
            Object[] objArr = this.elements;
            if (i >= objArr.length) {
                break;
            }
            Object obj = objArr[i];
            int i2 = this.counts[i];
            if (i2 != 0) {
                obj.getClass();
                o_0079.O_0013(o_0079.O_0006(obj) + i2, obj);
            }
            i++;
        }
        return o_0079.f3650O_0003 == 0 ? O_0125.of() : new O_0181(o_0079);
    }
}
