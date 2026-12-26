package com.google.common.collect;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0230 extends O_0128 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public Object[] f3508O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public int f3509O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public boolean f3510O_0003;

    public O_0230(int i) {
        O_0039.O_0009(i, "initialCapacity");
        this.f3508O_0001 = new Object[i];
        this.f3509O_0002 = 0;
    }

    public final void O_0006(Object obj) {
        obj.getClass();
        O_0010(1);
        Object[] objArr = this.f3508O_0001;
        int i = this.f3509O_0002;
        this.f3509O_0002 = i + 1;
        objArr[i] = obj;
    }

    public void O_0005(Object obj) {
        O_0006(obj);
    }

    public final void O_0009(int i, Object[] objArr) {
        O_0039.O_0006(i, objArr);
        O_0010(i);
        System.arraycopy(objArr, 0, this.f3508O_0001, this.f3509O_0002, i);
        this.f3509O_0002 += i;
    }

    public final void O_0008(Iterable iterable) {
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            O_0010(collection.size());
            if (collection instanceof O_0062) {
                this.f3509O_0002 = ((O_0062) collection).copyIntoArray(this.f3508O_0001, this.f3509O_0002);
                return;
            }
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            O_0001(it.next());
        }
    }

    public final void O_0010(int i) {
        Object[] objArr = this.f3508O_0001;
        int iO_0003 = O_0128.O_0003(objArr.length, this.f3509O_0002 + i);
        if (iO_0003 > objArr.length || this.f3510O_0003) {
            this.f3508O_0001 = Arrays.copyOf(this.f3508O_0001, iO_0003);
            this.f3510O_0003 = false;
        }
    }
}
