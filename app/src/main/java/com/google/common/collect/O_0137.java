package com.google.common.collect;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0137 extends O_0059 implements Serializable {
    private static final long serialVersionUID = 0;
    final O_0049 rankMap;

    public O_0137(O_0049 o_0049) {
        this.rankMap = o_0049;
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        Integer num = (Integer) this.rankMap.get(obj);
        if (num == null) {
            throw new O_0275(obj);
        }
        int iIntValue = num.intValue();
        Integer num2 = (Integer) this.rankMap.get(obj2);
        if (num2 != null) {
            return iIntValue - num2.intValue();
        }
        throw new O_0275(obj2);
    }

    @Override // java.util.Comparator
    public boolean equals(@CheckForNull Object obj) {
        if (obj instanceof O_0137) {
            return this.rankMap.equals(((O_0137) obj).rankMap);
        }
        return false;
    }

    public int hashCode() {
        return this.rankMap.hashCode();
    }

    public String toString() {
        return "Ordering.explicit(" + this.rankMap.keySet() + ")";
    }

    public O_0137(List<Object> list) {
        this(buildRankMap(list));
    }

    private static O_0049 buildRankMap(List<Object> list) {
        O_0093 o_0093 = new O_0093(list.size());
        Iterator<Object> it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            o_0093.O_0003(it.next(), Integer.valueOf(i));
            i++;
        }
        return o_0093.O_0001();
    }
}
