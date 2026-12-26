package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0316 extends O_0190 {
    private static final long serialVersionUID = 0;
    final /* synthetic */ O_0125 this$0;

    public O_0316(O_0125 o_0125, O_0258 o_0258) {
        this.this$0 = o_0125;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use EntrySetSerializedForm");
    }

    @Override // com.google.common.collect.O_0062, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@CheckForNull Object obj) {
        if (!(obj instanceof O_0097)) {
            return false;
        }
        O_0097 o_0097 = (O_0097) obj;
        return o_0097.getCount() > 0 && this.this$0.count(o_0097.getElement()) == o_0097.getCount();
    }

    @Override // com.google.common.collect.O_0058, java.util.Collection, java.util.Set
    public int hashCode() {
        return this.this$0.hashCode();
    }

    @Override // com.google.common.collect.O_0062
    public boolean isPartialView() {
        return this.this$0.isPartialView();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.this$0.elementSet().size();
    }

    @Override // com.google.common.collect.O_0190, com.google.common.collect.O_0058, com.google.common.collect.O_0062
    public Object writeReplace() {
        return new O_0317(this.this$0);
    }

    @Override // com.google.common.collect.O_0190
    public O_0097 get(int i) {
        return this.this$0.getEntry(i);
    }
}
