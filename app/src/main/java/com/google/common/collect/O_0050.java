package com.google.common.collect;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0050 extends O_0061 {
    private static final long serialVersionUID = 0;
    transient int expectedValuesPerKey;

    public O_0050(int i, int i2) {
        super(O_0044.createWithExpectedSize(i));
        O_0039.O_0009(i2, "expectedValuesPerKey");
        this.expectedValuesPerKey = i2;
    }

    public static <K, V> O_0050 create() {
        return new O_0050(12, 3);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.expectedValuesPerKey = 3;
        int i = objectInputStream.readInt();
        setMap(O_0044.create());
        for (int i2 = 0; i2 < i; i2++) {
            Collection collection = get(objectInputStream.readObject());
            int i3 = objectInputStream.readInt();
            for (int i4 = 0; i4 < i3; i4++) {
                collection.add(objectInputStream.readObject());
            }
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        O_0039.O_0070(this, objectOutputStream);
    }




















    @Deprecated
    public void trimToSize() {
        Iterator<Collection<Object>> it = backingMap().values().iterator();
        while (it.hasNext()) {
            ((ArrayList) it.next()).trimToSize();
        }
    }


    @Override // com.google.common.collect.O_0006, com.google.common.collect.O_0019
    public List<Object> createCollection() {
        return new ArrayList(this.expectedValuesPerKey);
    }


    public static <K, V> O_0050 create(int i, int i2) {
        return new O_0050(i, i2);
    }

    public static <K, V> O_0050 create(O_0088 o_0088) {
        O_0050 o_0050 = new O_0050(o_0088.keySet().size(), o_0088 instanceof O_0050 ? ((O_0050) o_0088).expectedValuesPerKey : 3);
        o_0050.putAll(o_0088);
        return o_0050;
    }
}
