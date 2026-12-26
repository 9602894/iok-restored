package com.google.common.collect;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0329 extends O_0119 implements Serializable {
    private static final long serialVersionUID = 3;
    final int concurrencyLevel;
    transient ConcurrentMap<Object, Object> delegate;
    final com.google.common.base.O_0013 keyEquivalence;
    final O_0090 keyStrength;
    final com.google.common.base.O_0013 valueEquivalence;
    final O_0090 valueStrength;

    public O_0329(O_0090 o_0090, O_0090 o_00902, com.google.common.base.O_0013 o_0013, com.google.common.base.O_0013 o_00132, int i, ConcurrentMap<Object, Object> concurrentMap) {
        this.keyStrength = o_0090;
        this.valueStrength = o_00902;
        this.keyEquivalence = o_0013;
        this.valueEquivalence = o_00132;
        this.concurrencyLevel = i;
        this.delegate = concurrentMap;
    }

    public void readEntries(ObjectInputStream objectInputStream) {
        while (true) {
            Object object = null;
            try { object = objectInputStream.readObject(); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
            if (object == null) {
                return;
            }
            try { this.delegate.put(object, objectInputStream.readObject()); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
        }
    }

    public O_0114 readMapMaker(ObjectInputStream objectInputStream) {
        int i = 0;
        try { i = objectInputStream.readInt(); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
        O_0114 o_0114 = new O_0114();
        org.eclipse.jetty.util.O_0007.O_0005(i >= 0);
        o_0114.f3590O_0002 = i;
        O_0090 o_0090 = this.keyStrength;
        O_0090 o_00902 = o_0114.f3592O_0006;
        org.eclipse.jetty.util.O_0007.O_0014("Key strength was already set to %s", o_00902 == null, o_00902);
        o_0090.getClass();
        o_0114.f3592O_0006 = o_0090;
        O_0090 o_00903 = O_0090.STRONG;
        if (o_0090 != o_00903) {
            o_0114.f3589O_0001 = true;
        }
        O_0090 o_00904 = this.valueStrength;
        O_0090 o_00905 = o_0114.f3593O_0005;
        org.eclipse.jetty.util.O_0007.O_0014("Value strength was already set to %s", o_00905 == null, o_00905);
        o_00904.getClass();
        o_0114.f3593O_0005 = o_00904;
        if (o_00904 != o_00903) {
            o_0114.f3589O_0001 = true;
        }
        com.google.common.base.O_0013 o_0013 = this.keyEquivalence;
        com.google.common.base.O_0013 o_00132 = o_0114.f3594O_0009;
        org.eclipse.jetty.util.O_0007.O_0014("key equivalence was already set to %s", o_00132 == null, o_00132);
        o_0013.getClass();
        o_0114.f3594O_0009 = o_0013;
        o_0114.f3589O_0001 = true;
        int i2 = this.concurrencyLevel;
        int i3 = o_0114.f3591O_0003;
        if (!(i3 == -1)) {
            throw new IllegalStateException(p_0050.O_0003.O_0015("concurrency level was already set to %s", Integer.valueOf(i3)));
        }
        org.eclipse.jetty.util.O_0007.O_0005(i2 > 0);
        o_0114.f3591O_0003 = i2;
        return o_0114;
    }

    public void writeMapTo(ObjectOutputStream objectOutputStream) {
        try { objectOutputStream.writeInt(this.delegate.size()); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
        for (Map.Entry<Object, Object> entry : this.delegate.entrySet()) {
            try { objectOutputStream.writeObject(entry.getKey()); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
            try { objectOutputStream.writeObject(entry.getValue()); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
        }
        try { objectOutputStream.writeObject(null); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
    }

    @Override // com.google.common.collect.O_0110, com.google.common.collect.O_0160
    public ConcurrentMap<Object, Object> delegate() {
        return this.delegate;
    }
}
