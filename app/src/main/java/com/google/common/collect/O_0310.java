package com.google.common.collect;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0310 extends O_0078 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final O_0078 f3529O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public Object f3530O_0002 = null;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public O_0078 f3531O_0003 = O_0179.f3574O_0006;

    public O_0310(O_0112 o_0112) {
        this.f3529O_0001 = o_0112.map.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f3531O_0003.hasNext() || this.f3529O_0001.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.f3531O_0003.hasNext()) {
            Map.Entry entry = (Map.Entry) this.f3529O_0001.next();
            this.f3530O_0002 = entry.getKey();
            this.f3531O_0003 = ((O_0062) entry.getValue()).iterator();
        }
        Object obj = this.f3530O_0002;
        Objects.requireNonNull(obj);
        return new O_0024(obj, this.f3531O_0003.next());
    }
}
