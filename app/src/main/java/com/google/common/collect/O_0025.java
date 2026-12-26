package com.google.common.collect;

import java.io.Serializable;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0025 implements Iterator {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f3425O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public int f3426O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public int f3427O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public int f3428O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final /* synthetic */ Serializable f3429O_0005;

    public O_0025(O_0031 o_0031) {
        this.f3425O_0001 = 0;
        this.f3429O_0005 = o_0031;
        this.f3426O_0002 = o_0031.backingMap.O_0003();
        this.f3427O_0003 = -1;
        this.f3428O_0006 = o_0031.backingMap.f3651O_0006;
    }

    public abstract Object O_0001(int i);

    public abstract Object O_0002(int i);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f3425O_0001) {
            case 0:
                if (((O_0031) this.f3429O_0005).backingMap.f3651O_0006 == this.f3428O_0006) {
                    return this.f3426O_0002 >= 0;
                }
                throw new ConcurrentModificationException();
            default:
                return this.f3427O_0003 >= 0;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f3425O_0001) {
            case 0:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                Object objO_0002 = O_0002(this.f3426O_0002);
                int i = this.f3426O_0002;
                this.f3427O_0003 = i;
                this.f3426O_0002 = ((O_0031) this.f3429O_0005).backingMap.O_0012(i);
                return objO_0002;
            default:
                O_0044 o_0044 = (O_0044) this.f3429O_0005;
                if (o_0044.f3472O_0002 != this.f3426O_0002) {
                    throw new ConcurrentModificationException();
                }
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                int i2 = this.f3427O_0003;
                this.f3428O_0006 = i2;
                Object objO_0001 = O_0001(i2);
                this.f3427O_0003 = o_0044.getSuccessor(this.f3427O_0003);
                return objO_0001;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f3425O_0001) {
            case 0:
                O_0031 o_0031 = (O_0031) this.f3429O_0005;
                if (o_0031.backingMap.f3651O_0006 != this.f3428O_0006) {
                    throw new ConcurrentModificationException();
                }
                O_0039.O_0010(this.f3427O_0003 != -1);
                o_0031.size -= (long) o_0031.backingMap.O_0011(this.f3427O_0003);
                this.f3426O_0002 = o_0031.backingMap.O_0014(this.f3426O_0002, this.f3427O_0003);
                this.f3427O_0003 = -1;
                this.f3428O_0006 = o_0031.backingMap.f3651O_0006;
                return;
            default:
                O_0044 o_0044 = (O_0044) this.f3429O_0005;
                if (o_0044.f3472O_0002 != this.f3426O_0002) {
                    throw new ConcurrentModificationException();
                }
                O_0039.O_0010(this.f3428O_0006 >= 0);
                this.f3426O_0002 += 32;
                o_0044.remove(O_0044.access$100(o_0044, this.f3428O_0006));
                this.f3427O_0003 = o_0044.adjustAfterRemove(this.f3427O_0003, this.f3428O_0006);
                this.f3428O_0006 = -1;
                return;
        }
    }

    public O_0025(O_0044 o_0044) {
        this.f3425O_0001 = 1;
        this.f3429O_0005 = o_0044;
        this.f3426O_0002 = o_0044.f3472O_0002;
        this.f3427O_0003 = o_0044.firstEntryIndex();
        this.f3428O_0006 = -1;
    }
}
