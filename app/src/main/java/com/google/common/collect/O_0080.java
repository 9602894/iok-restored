package com.google.common.collect;

import java.util.Collection;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0080 extends O_0049 {
    @Override // com.google.common.collect.O_0049
    public O_0058 createEntrySet() {
        return new O_0102(this);
    }

    @Override // com.google.common.collect.O_0049
    public O_0058 createKeySet() {
        return new O_0304(this);
    }

    @Override // com.google.common.collect.O_0049
    public O_0062 createValues() {
        return new O_0216(this);
    }

    public abstract O_0078 entryIterator();




    @Override // com.google.common.collect.O_0049
    public Object writeReplace() {
        return super.writeReplace();
    }
}
