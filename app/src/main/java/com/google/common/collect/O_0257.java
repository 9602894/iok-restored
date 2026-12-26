package com.google.common.collect;

import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class O_0257 implements Serializable {
    private static final long serialVersionUID = 0;
    private final Object keys;
    private final Object values;

    public O_0257(O_0049 o_0049) {
        Object[] objArr = new Object[o_0049.size()];
        Object[] objArr2 = new Object[o_0049.size()];
        O_0078 it = o_0049.entrySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            objArr[i] = entry.getKey();
            objArr2[i] = entry.getValue();
            i++;
        }
        this.keys = objArr;
        this.values = objArr2;
    }

    public final Object legacyReadResolve() {
        Object[] objArr = (Object[]) this.keys;
        Object[] objArr2 = (Object[]) this.values;
        O_0093 o_0093MakeBuilder = makeBuilder(objArr.length);
        for (int i = 0; i < objArr.length; i++) {
            o_0093MakeBuilder.O_0003(objArr[i], objArr2[i]);
        }
        return o_0093MakeBuilder.O_0001();
    }

    public O_0093 makeBuilder(int i) {
        return new O_0093(i);
    }

    public final Object readResolve() {
        Object obj = this.keys;
        if (!(obj instanceof O_0058)) {
            return legacyReadResolve();
        }
        O_0058 o_0058 = (O_0058) obj;
        O_0062 o_0062 = (O_0062) this.values;
        O_0093 o_0093MakeBuilder = makeBuilder(o_0058.size());
        O_0078 it = o_0058.iterator();
        O_0078 it2 = o_0062.iterator();
        while (it.hasNext()) {
            o_0093MakeBuilder.O_0003(it.next(), it2.next());
        }
        return o_0093MakeBuilder.O_0001();
    }
}
