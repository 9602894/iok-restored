package com.google.common.collect;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0258 extends O_0078 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public int f3538O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public Object f3539O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ O_0078 f3540O_0003;

    public O_0258(O_0078 o_0078) {
        this.f3540O_0003 = o_0078;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f3538O_0001 > 0 || this.f3540O_0003.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f3538O_0001 <= 0) {
            O_0097 o_0097 = (O_0097) this.f3540O_0003.next();
            this.f3539O_0002 = o_0097.getElement();
            this.f3538O_0001 = o_0097.getCount();
        }
        this.f3538O_0001--;
        Object obj = this.f3539O_0002;
        Objects.requireNonNull(obj);
        return obj;
    }
}
