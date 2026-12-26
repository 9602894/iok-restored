package com.google.common.collect;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0254 implements Iterator {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public int f3598O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public int f3599O_0002 = -1;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public O_0096 f3600O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public AtomicReferenceArray f3601O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public O_0052 f3602O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public O_0218 f3603O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public O_0218 f3604O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public final /* synthetic */ O_0109 f3605O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public final /* synthetic */ int f3606O_0007;

    public O_0254(O_0109 o_0109, int i) {
        this.f3606O_0007 = i;
        this.f3605O_0010 = o_0109;
        this.f3598O_0001 = o_0109.segments.length - 1;
        O_0001();
    }

    public final void O_0001() {
        this.f3603O_0009 = null;
        if (O_0005() || O_0009()) {
            return;
        }
        while (true) {
            int i = this.f3598O_0001;
            if (i < 0) {
                return;
            }
            O_0096[] o_0096Arr = this.f3605O_0010.segments;
            this.f3598O_0001 = i - 1;
            O_0096 o_0096 = o_0096Arr[i];
            this.f3600O_0003 = o_0096;
            if (o_0096.count != 0) {
                AtomicReferenceArray<O_0052> atomicReferenceArray = this.f3600O_0003.table;
                this.f3601O_0006 = atomicReferenceArray;
                this.f3599O_0002 = atomicReferenceArray.length() - 1;
                if (O_0009()) {
                    return;
                }
            }
        }
    }

    public final boolean O_0002(O_0052 o_0052) {
        O_0096 o_0096;
        O_0109 o_0109 = this.f3605O_0010;
        try {
            Object key = o_0052.getKey();
            Object liveValue = o_0109.getLiveValue(o_0052);
            if (liveValue == null) {
                return false;
            }
            this.f3603O_0009 = new O_0218(o_0109, key, liveValue);
            return true;
        } finally {
            this.f3600O_0003.postReadCleanup();
        }
    }

    public final Object O_0003() {
        return O_0006();
    }

    public final O_0218 O_0006() {
        O_0218 o_0218 = this.f3603O_0009;
        if (o_0218 == null) {
            throw new NoSuchElementException();
        }
        this.f3604O_0008 = o_0218;
        O_0001();
        return this.f3604O_0008;
    }

    public final boolean O_0005() {
        O_0052 o_0052 = this.f3602O_0005;
        if (o_0052 == null) {
            return false;
        }
        while (true) {
            this.f3602O_0005 = o_0052.O_0001();
            O_0052 o000Oooo0oo00o0OOo0o0oOOO0o0oo0O0ooOo001 = this.f3602O_0005;
            if (o000Oooo0oo00o0OOo0o0oOOO0o0oo0O0ooOo001 == null) {
                return false;
            }
            if (O_0002(o000Oooo0oo00o0OOo0o0oOOO0o0oo0O0ooOo001)) {
                return true;
            }
            o_0052 = this.f3602O_0005;
        }
    }

    public final boolean O_0009() {
        while (true) {
            int i = this.f3599O_0002;
            if (i < 0) {
                return false;
            }
            AtomicReferenceArray atomicReferenceArray = this.f3601O_0006;
            this.f3599O_0002 = i - 1;
            O_0052 o_0052 = (O_0052) atomicReferenceArray.get(i);
            this.f3602O_0005 = o_0052;
            if (o_0052 != null && (O_0002(o_0052) || O_0005())) {
                return true;
            }
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f3603O_0009 != null;
    }

    @Override // java.util.Iterator
    public Object next() {
        switch (this.f3606O_0007) {
            case 1:
                return O_0006().f3628O_0001;
            case 2:
                return O_0006().f3629O_0002;
            default:
                return O_0003();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        O_0039.O_0010(this.f3604O_0008 != null);
        this.f3605O_0010.remove(this.f3604O_0008.f3628O_0001);
        this.f3604O_0008 = null;
    }
}
