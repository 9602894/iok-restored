package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Collection;
import java.util.Map;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0313 extends O_0125 {
    final /* synthetic */ O_0112 this$0;

    public O_0313(O_0112 o_0112) {
        this.this$0 = o_0112;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use KeysSerializedForm");
    }

    @Override // com.google.common.collect.O_0125, com.google.common.collect.O_0062, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@CheckForNull Object obj) {
        return this.this$0.containsKey(obj);
    }

    @Override // com.google.common.collect.O_0125, com.google.common.collect.O_0098
    public int count(@CheckForNull Object obj) {
        Collection collection = (Collection) this.this$0.map.get(obj);
        if (collection == null) {
            return 0;
        }
        return collection.size();
    }

    @Override // com.google.common.collect.O_0125
    public O_0097 getEntry(int i) {
        Map.Entry entry = (Map.Entry) this.this$0.map.entrySet().asList().get(i);
        return new O_0276(entry.getKey(), ((Collection) entry.getValue()).size());
    }

    @Override // com.google.common.collect.O_0062
    public boolean isPartialView() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return this.this$0.size();
    }

    @Override // com.google.common.collect.O_0125, com.google.common.collect.O_0062
    public Object writeReplace() {
        return new O_0314(this.this$0);
    }

    @Override // com.google.common.collect.O_0125, com.google.common.collect.O_0098
    public O_0058 elementSet() {
        return this.this$0.keySet();
    }
}
