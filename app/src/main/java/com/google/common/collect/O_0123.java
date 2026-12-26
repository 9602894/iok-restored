package com.google.common.collect;

import java.util.Collection;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0123 extends O_0208 implements Set {
    @Override // com.google.common.collect.O_0208, com.google.common.collect.O_0160
    public abstract Set delegate();

    @Override // java.util.Collection, java.util.Set
    public boolean equals(@CheckForNull Object obj) {
        return obj == this || delegate().equals(obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return delegate().hashCode();
    }

    public boolean standardEquals(@CheckForNull Object obj) {
        return O_0039.O_0011(this, obj);
    }

    public int standardHashCode() {
        return O_0039.O_0020(this);
    }

    public boolean standardRemoveAll(Collection<?> collection) {
        collection.getClass();
        return O_0039.O_0041(this, collection);
    }
}
