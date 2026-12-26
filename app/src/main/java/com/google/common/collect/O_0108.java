package com.google.common.collect;

import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class O_0108 extends O_0230 {
    public O_0108(int arg0) { super(arg0); }


    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public Object[] f3556O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public int f3557O_0005;

    @Override // com.google.common.collect.O_0128
    /* JADX INFO: renamed from: O_0007, reason: merged with bridge method [inline-methods] */
    public O_0108 O_0001(Object obj) {
        obj.getClass();
        if (this.f3556O_0006 != null) {
            int iChooseTableSize = O_0058.chooseTableSize(this.f3509O_0002);
            Object[] objArr = this.f3556O_0006;
            if (iChooseTableSize <= objArr.length) {
                int length = objArr.length - 1;
                int iHashCode = obj.hashCode();
                int iO_0032 = O_0039.O_0032(iHashCode);
                while (true) {
                    int i = iO_0032 & length;
                    Object[] objArr2 = this.f3556O_0006;
                    Object obj2 = objArr2[i];
                    if (obj2 == null) {
                        objArr2[i] = obj;
                        this.f3557O_0005 += iHashCode;
                        O_0006(obj);
                        break;
                    }
                    if (obj2.equals(obj)) {
                        break;
                    }
                    iO_0032 = i + 1;
                }
                return this;
            }
        }
        this.f3556O_0006 = null;
        O_0006(obj);
        return this;
    }

    public O_0108 O_0012(Object... objArr) {
        if (this.f3556O_0006 != null) {
            for (Object obj : objArr) {
                O_0001(obj);
            }
        } else {
            O_0009(objArr.length, objArr);
        }
        return this;
    }

    public O_0108 O_0014(Iterable iterable) {
        iterable.getClass();
        if (this.f3556O_0006 != null) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                O_0001(it.next());
            }
        } else {
            O_0008(iterable);
        }
        return this;
    }

    @Override // com.google.common.collect.O_0128
    /* JADX INFO: renamed from: O_0013, reason: merged with bridge method [inline-methods] */
    public O_0058 O_0002() {
        O_0058 o_0058O_0001;
        int i = this.f3509O_0002;
        if (i == 0) {
            return O_0058.of();
        }
        if (i == 1) {
            Object obj = this.f3508O_0001[0];
            Objects.requireNonNull(obj);
            return O_0058.of(obj);
        }
        if (this.f3556O_0006 == null || O_0058.chooseTableSize(i) != this.f3556O_0006.length) {
            o_0058O_0001 = O_0058.O_0001(this.f3509O_0002, this.f3508O_0001);
            this.f3509O_0002 = o_0058O_0001.size();
        } else {
            Object[] objArrCopyOf = O_0058.access$000(this.f3509O_0002, this.f3508O_0001.length) ? Arrays.copyOf(this.f3508O_0001, this.f3509O_0002) : this.f3508O_0001;
            int i2 = this.f3557O_0005;
            Object[] objArr = this.f3556O_0006;
            o_0058O_0001 = new O_0239(objArrCopyOf, i2, objArr, objArr.length - 1, this.f3509O_0002);
        }
        this.f3510O_0003 = true;
        this.f3556O_0006 = null;
        return o_0058O_0001;
    }

    public O_0108 O_0004(O_0108 o_0108) {
        if (this.f3556O_0006 != null) {
            for (int i = 0; i < o_0108.f3509O_0002; i++) {
                Object obj = o_0108.f3508O_0001[i];
                Objects.requireNonNull(obj);
                O_0001(obj);
            }
        } else {
            O_0009(o_0108.f3509O_0002, o_0108.f3508O_0001);
        }
        return this;
    }
}
