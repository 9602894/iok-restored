package com.google.common.collect;

import java.util.Iterator;
import java.util.ListIterator;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0087 extends O_0027 {
    final transient int length;
    final transient int offset;
    final /* synthetic */ O_0027 this$0;

    public O_0087(O_0027 o_0027, int i, int i2) {
        this.this$0 = o_0027;
        this.offset = i;
        this.length = i2;
    }

    @Override // java.util.List
    public Object get(int i) {
        org.eclipse.jetty.util.O_0007.O_0008(i, this.length);
        return this.this$0.get(i + this.offset);
    }

    @Override // com.google.common.collect.O_0062
    @CheckForNull
    public Object[] internalArray() {
        return this.this$0.internalArray();
    }

    @Override // com.google.common.collect.O_0062
    public int internalArrayEnd() {
        return this.this$0.internalArrayStart() + this.offset + this.length;
    }

    @Override // com.google.common.collect.O_0062
    public int internalArrayStart() {
        return this.this$0.internalArrayStart() + this.offset;
    }

    @Override // com.google.common.collect.O_0062
    public boolean isPartialView() {
        return true;
    }



    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.length;
    }

    @Override // com.google.common.collect.O_0027, com.google.common.collect.O_0062
    public Object writeReplace() {
        return super.writeReplace();
    }


    @Override // com.google.common.collect.O_0027, java.util.List
    public O_0027 subList(int i, int i2) {
        org.eclipse.jetty.util.O_0007.O_0012(i, i2, this.length);
        O_0027 o_0027 = this.this$0;
        int i3 = this.offset;
        return o_0027.subList(i + i3, i2 + i3);
    }
}
