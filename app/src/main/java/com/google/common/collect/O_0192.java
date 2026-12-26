package com.google.common.collect;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0192 extends O_0035 {
    private static final long serialVersionUID = 0;
    transient com.google.common.base.O_0026 factory;

    public O_0192(Map<Object, Collection<Object>> map, com.google.common.base.O_0026 o_0026) {
        super(map);
        o_0026.getClass();
        this.factory = o_0026;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        Object object = objectInputStream.readObject();
        Objects.requireNonNull(object);
        this.factory = (com.google.common.base.O_0026) object;
        Object object2 = objectInputStream.readObject();
        Objects.requireNonNull(object2);
        setMap((Map) object2);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.factory);
        objectOutputStream.writeObject(backingMap());
    }

    @Override // com.google.common.collect.O_0019, com.google.common.collect.O_0029
    public Map<Object, Collection<Object>> createAsMap() {
        return createMaybeNavigableAsMap();
    }

    @Override // com.google.common.collect.O_0019, com.google.common.collect.O_0029
    public Set<Object> createKeySet() {
        return createMaybeNavigableKeySet();
    }

    @Override // com.google.common.collect.O_0035, com.google.common.collect.O_0019
    public <E> Collection<E> unmodifiableCollectionSubclass(Collection<E> collection) {
        if (collection instanceof NavigableSet) {
            return O_0039.O_0057((NavigableSet) collection);
        }
        return collection instanceof SortedSet ? Collections.unmodifiableSortedSet((SortedSet) collection) : Collections.unmodifiableSet((Set) collection);
    }

    @Override // com.google.common.collect.O_0035, com.google.common.collect.O_0019
    public Collection<Object> wrapCollection(Object obj, Collection<Object> collection) {
        if (collection instanceof NavigableSet) {
            return new O_0022(this, obj, (NavigableSet) collection, null);
        }
        return collection instanceof SortedSet ? new O_0021(this, obj, (SortedSet) collection, null) : new O_0018(this, obj, (Set) collection);
    }

    @Override // com.google.common.collect.O_0035, com.google.common.collect.O_0019
    public Set<Object> createCollection() {
        return (Set) this.factory.get();
    }
}
