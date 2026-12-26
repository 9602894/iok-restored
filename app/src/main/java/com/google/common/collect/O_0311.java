package com.google.common.collect;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0311 extends O_0078 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final O_0078 f3532O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public O_0078 f3533O_0002 = O_0179.f3574O_0006;

    public O_0311(O_0112 o_0112) {
        this.f3532O_0001 = o_0112.map.values().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f3533O_0002.hasNext() || this.f3532O_0001.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.f3533O_0002.hasNext()) {
            this.f3533O_0002 = ((O_0062) this.f3532O_0001.next()).iterator();
        }
        return this.f3533O_0002.next();
    }
}
