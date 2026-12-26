package com.google.common.collect;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0035 extends O_0019 implements O_0269 {
    private static final long serialVersionUID = 7431625294878419160L;

    public O_0035(Map<Object, Collection<Object>> map) {
        super(map);
    }

    @Override // com.google.common.collect.O_0029, com.google.common.collect.O_0088
    public Map<Object, Collection<Object>> asMap() {
        return super.asMap();
    }

    @Override // com.google.common.collect.O_0019
    public abstract Set<Object> createCollection();

    @Override // com.google.common.collect.O_0029
    public boolean equals(@CheckForNull Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.common.collect.O_0019, com.google.common.collect.O_0088
    @CanIgnoreReturnValue
    public boolean put(Object obj, Object obj2) {
        return super.put(obj, obj2);
    }


    @Override // com.google.common.collect.O_0019
    public <E> Collection<E> unmodifiableCollectionSubclass(Collection<E> collection) {
        return Collections.unmodifiableSet((Set) collection);
    }

    @Override // com.google.common.collect.O_0019
    public Collection<Object> wrapCollection(Object obj, Collection<Object> collection) {
        return new O_0018(this, obj, (Set) collection);
    }

    @Override // com.google.common.collect.O_0019
    public Set<Object> createUnmodifiableEmptyCollection() {
        return Collections.emptySet();
    }

    @Override // com.google.common.collect.O_0019, com.google.common.collect.O_0088
    public Set<Map.Entry<Object, Object>> entries() {
        return (Set) super.entries();
    }

    @Override // com.google.common.collect.O_0019, com.google.common.collect.O_0088
    public Set<Object> get(Object obj) {
        return (Set) super.get(obj);
    }

    @Override // com.google.common.collect.O_0019
    @CanIgnoreReturnValue
    public Set<Object> removeAll(@CheckForNull Object obj) {
        return (Set) super.removeAll(obj);
    }

    @Override // com.google.common.collect.O_0019
    @CanIgnoreReturnValue
    public Set<Object> replaceValues(Object obj, Iterable<Object> iterable) {
        return (Set) super.replaceValues(obj, iterable);
    }
}
