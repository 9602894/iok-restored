package com.google.common.collect;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Iterator;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0031 extends O_0038 implements Serializable {
    private static final long serialVersionUID = 0;
    transient O_0079 backingMap;
    transient long size;

    public O_0031(int i) {
        this.backingMap = newBackingMap(i);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i = objectInputStream.readInt();
        this.backingMap = newBackingMap(3);
        for (int i2 = 0; i2 < i; i2++) {
            add(objectInputStream.readObject(), objectInputStream.readInt());
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(entrySet().size());
        for (O_0097 o_0097 : entrySet()) {
            objectOutputStream.writeObject(o_0097.getElement());
            objectOutputStream.writeInt(o_0097.getCount());
        }
    }

    @Override // com.google.common.collect.O_0038, com.google.common.collect.O_0098
    @CanIgnoreReturnValue
    public final int add(Object obj, int i) {
        if (i == 0) {
            return count(obj);
        }
        org.eclipse.jetty.util.O_0007.O_0002(i, "occurrences cannot be negative: %s", i > 0);
        int iO_0009 = this.backingMap.O_0009(obj);
        if (iO_0009 == -1) {
            this.backingMap.O_0013(i, obj);
            this.size += (long) i;
            return 0;
        }
        int iO_0005 = this.backingMap.O_0005(iO_0009);
        long j = i;
        long j2 = ((long) iO_0005) + j;
        org.eclipse.jetty.util.O_0007.O_0003("too many occurrences: %s", j2, j2 <= 2147483647L);
        O_0079 o_0079 = this.backingMap;
        org.eclipse.jetty.util.O_0007.O_0008(iO_0009, o_0079.f3650O_0003);
        o_0079.f3649O_0002[iO_0009] = (int) j2;
        this.size += j;
        return iO_0005;
    }

    public void addTo(O_0098 o_0098) {
        o_0098.getClass();
        int iO_0003 = this.backingMap.O_0003();
        while (iO_0003 >= 0) {
            O_0079 o_0079 = this.backingMap;
            org.eclipse.jetty.util.O_0007.O_0008(iO_0003, o_0079.f3650O_0003);
            o_0098.add(o_0079.f3648O_0001[iO_0003], this.backingMap.O_0005(iO_0003));
            iO_0003 = this.backingMap.O_0012(iO_0003);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.backingMap.O_0001();
        this.size = 0L;
    }

    @Override // com.google.common.collect.O_0098
    public final int count(@CheckForNull Object obj) {
        return this.backingMap.O_0006(obj);
    }

    @Override // com.google.common.collect.O_0038
    public final int distinctElements() {
        return this.backingMap.f3650O_0003;
    }

    @Override // com.google.common.collect.O_0038
    public final Iterator<Object> elementIterator() {
        return new O_0020(this, 0);
    }

    @Override // com.google.common.collect.O_0038
    public final Iterator<O_0097> entryIterator() {
        return new O_0020(this, 1);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<Object> iterator() {
        return new O_0301(this, entrySet().iterator());
    }

    public abstract O_0079 newBackingMap(int i);

    @Override // com.google.common.collect.O_0098
    @CanIgnoreReturnValue
    public final int remove(@CheckForNull Object obj, int i) {
        if (i == 0) {
            return count(obj);
        }
        org.eclipse.jetty.util.O_0007.O_0002(i, "occurrences cannot be negative: %s", i > 0);
        int iO_0009 = this.backingMap.O_0009(obj);
        if (iO_0009 == -1) {
            return 0;
        }
        int iO_0005 = this.backingMap.O_0005(iO_0009);
        if (iO_0005 > i) {
            O_0079 o_0079 = this.backingMap;
            org.eclipse.jetty.util.O_0007.O_0008(iO_0009, o_0079.f3650O_0003);
            o_0079.f3649O_0002[iO_0009] = iO_0005 - i;
        } else {
            this.backingMap.O_0011(iO_0009);
            i = iO_0005;
        }
        this.size -= (long) i;
        return iO_0005;
    }

    @Override // com.google.common.collect.O_0038, com.google.common.collect.O_0098
    @CanIgnoreReturnValue
    public final int setCount(Object obj, int i) {
        int iO_0013;
        O_0039.O_0009(i, "count");
        O_0079 o_0079 = this.backingMap;
        if (i == 0) {
            o_0079.getClass();
            iO_0013 = o_0079.O_0004(obj, O_0039.O_0035(obj));
        } else {
            iO_0013 = o_0079.O_0013(i, obj);
        }
        this.size += (long) (i - iO_0013);
        return iO_0013;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return com.bumptech.glide.O_0003.O_0016(this.size);
    }

    @Override // com.google.common.collect.O_0038, com.google.common.collect.O_0098
    public final boolean setCount(Object obj, int i, int i2) {
        O_0039.O_0009(i, "oldCount");
        O_0039.O_0009(i2, "newCount");
        int iO_0009 = this.backingMap.O_0009(obj);
        if (iO_0009 == -1) {
            if (i != 0) {
                return false;
            }
            if (i2 > 0) {
                this.backingMap.O_0013(i2, obj);
                this.size += (long) i2;
            }
            return true;
        }
        if (this.backingMap.O_0005(iO_0009) != i) {
            return false;
        }
        if (i2 == 0) {
            this.backingMap.O_0011(iO_0009);
            this.size -= (long) i;
        } else {
            O_0079 o_0079 = this.backingMap;
            org.eclipse.jetty.util.O_0007.O_0008(iO_0009, o_0079.f3650O_0003);
            o_0079.f3649O_0002[iO_0009] = i2;
            this.size += (long) (i2 - i);
        }
        return true;
    }
}
