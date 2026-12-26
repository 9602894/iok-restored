package com.google.common.collect;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0330 extends O_0329 {
    private static final long serialVersionUID = 3;

    public O_0330(O_0090 o_0090, O_0090 o_00902, com.google.common.base.O_0013 o_0013, com.google.common.base.O_0013 o_00132, int i, ConcurrentMap<Object, Object> concurrentMap) {
        super(o_0090, o_00902, o_0013, o_00132, i, concurrentMap);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        ConcurrentMap<Object, Object> concurrentMapCreate;
        objectInputStream.defaultReadObject();
        O_0114 mapMaker = readMapMaker(objectInputStream);
        if (mapMaker.f3589O_0001) {
            concurrentMapCreate = O_0109.create(mapMaker);
        } else {
            int i = mapMaker.f3590O_0002;
            if (i == -1) {
                i = 16;
            }
            int i2 = mapMaker.f3591O_0003;
            if (i2 == -1) {
                i2 = 4;
            }
            concurrentMapCreate = new ConcurrentHashMap<>(i, 0.75f, i2);
        }
        this.delegate = concurrentMapCreate;
        readEntries(objectInputStream);
    }

    private Object readResolve() {
        return this.delegate;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        writeMapTo(objectOutputStream);
    }
}
