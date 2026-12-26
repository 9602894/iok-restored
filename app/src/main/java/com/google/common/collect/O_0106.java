package com.google.common.collect;

import java.util.Iterator;
import java.util.ListIterator;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0106 extends O_0027 {

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final transient O_0027 f3512O_0003;

    public O_0106(O_0027 o_0027) {
        this.f3512O_0003 = o_0027;
    }

    @Override // com.google.common.collect.O_0027, com.google.common.collect.O_0062, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@CheckForNull Object obj) {
        return this.f3512O_0003.contains(obj);
    }

    @Override // java.util.List
    public Object get(int i) {
        org.eclipse.jetty.util.O_0007.O_0008(i, size());
        return this.f3512O_0003.get((size() - 1) - i);
    }

    @Override // com.google.common.collect.O_0027, java.util.List
    public int indexOf(@CheckForNull Object obj) {
        int iLastIndexOf = this.f3512O_0003.lastIndexOf(obj);
        if (iLastIndexOf >= 0) {
            return (size() - 1) - iLastIndexOf;
        }
        return -1;
    }

    @Override // com.google.common.collect.O_0062
    public boolean isPartialView() {
        return this.f3512O_0003.isPartialView();
    }


    @Override // com.google.common.collect.O_0027, java.util.List
    public int lastIndexOf(@CheckForNull Object obj) {
        int iIndexOf = this.f3512O_0003.indexOf(obj);
        if (iIndexOf >= 0) {
            return (size() - 1) - iIndexOf;
        }
        return -1;
    }


    @Override // com.google.common.collect.O_0027
    public O_0027 reverse() {
        return this.f3512O_0003;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f3512O_0003.size();
    }

    @Override // com.google.common.collect.O_0027, com.google.common.collect.O_0062
    public Object writeReplace() {
        return super.writeReplace();
    }


    @Override // com.google.common.collect.O_0027, java.util.List
    public O_0027 subList(int i, int i2) {
        org.eclipse.jetty.util.O_0007.O_0012(i, i2, size());
        return this.f3512O_0003.subList(size() - i2, size() - i).reverse();
    }
}
