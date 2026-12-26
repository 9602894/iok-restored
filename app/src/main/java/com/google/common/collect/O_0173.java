package com.google.common.collect;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;

/* JADX INFO: loaded from: classes2.dex */
public class O_0173 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public AbstractMap f3534O_0001;

    public O_0173() {
    }

    public O_0173(int i) {
        if (i > 0) {
            this.f3534O_0001 = new LinkedHashMap(O_0039.O_0003(i));
        }
    }

    public final void O_0001(O_0173 o_0173) {
        AbstractMap abstractMap = o_0173.f3534O_0001;
        if (abstractMap != null) {
            for (Map.Entry entry : (Iterable<Map.Entry>) abstractMap.entrySet()) {
                O_0009(entry.getKey(), ((O_0128) entry.getValue()).O_0002());
            }
        }
    }

    public int O_0002(Iterable iterable) {
        if (iterable instanceof Collection) {
            return Math.max(4, ((Collection) iterable).size());
        }
        return 4;
    }

    public O_0128 O_0003(int i) {
        return O_0027.builderWithExpectedSize(i);
    }

    public O_0173 O_0006(Object obj, Object obj2) {
        O_0039.O_0005(obj, obj2);
        AbstractMap abstractMapCreate = this.f3534O_0001;
        if (abstractMapCreate == null) {
            abstractMapCreate = O_0044.create();
            this.f3534O_0001 = abstractMapCreate;
        }
        O_0128 o_0128O_0003 = (O_0128) abstractMapCreate.get(obj);
        if (o_0128O_0003 == null) {
            o_0128O_0003 = O_0003(4);
            AbstractMap abstractMapCreate2 = this.f3534O_0001;
            if (abstractMapCreate2 == null) {
                abstractMapCreate2 = O_0044.create();
                this.f3534O_0001 = abstractMapCreate2;
            }
            abstractMapCreate2.put(obj, o_0128O_0003);
        }
        o_0128O_0003.O_0001(obj2);
        return this;
    }

    public void O_0005(Map.Entry entry) {
        O_0006(entry.getKey(), entry.getValue());
    }

    public void O_0009(Object obj, Iterable iterable) {
        if (obj == null) {
            throw new NullPointerException("null key in entry: null=" + O_0039.O_0083(iterable));
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            AbstractMap abstractMapCreate = this.f3534O_0001;
            if (abstractMapCreate == null) {
                abstractMapCreate = O_0044.create();
                this.f3534O_0001 = abstractMapCreate;
            }
            O_0128 o_0128O_0003 = (O_0128) abstractMapCreate.get(obj);
            if (o_0128O_0003 == null) {
                o_0128O_0003 = O_0003(O_0002(iterable));
                AbstractMap abstractMapCreate2 = this.f3534O_0001;
                if (abstractMapCreate2 == null) {
                    abstractMapCreate2 = O_0044.create();
                    this.f3534O_0001 = abstractMapCreate2;
                }
                abstractMapCreate2.put(obj, o_0128O_0003);
            }
            while (it.hasNext()) {
                Object next = it.next();
                O_0039.O_0005(obj, next);
                o_0128O_0003.O_0001(next);
            }
        }
    }
}
