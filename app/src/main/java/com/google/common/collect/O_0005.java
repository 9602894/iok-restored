package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0005 implements Iterator {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final Iterator f3389O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public Object f3390O_0002 = null;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public Collection f3391O_0003 = null;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public Iterator f3392O_0006 = O_0188.INSTANCE;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final /* synthetic */ O_0019 f3393O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final /* synthetic */ int f3394O_0009;

    public O_0005(O_0019 o_0019, int i) {
        this.f3394O_0009 = i;
        this.f3393O_0005 = o_0019;
        this.f3389O_0001 = o_0019.f3421O_0009.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f3389O_0001.hasNext() || this.f3392O_0006.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.f3392O_0006.hasNext()) {
            Map.Entry entry = (Map.Entry) this.f3389O_0001.next();
            this.f3390O_0002 = entry.getKey();
            Collection collection = (Collection) entry.getValue();
            this.f3391O_0003 = collection;
            this.f3392O_0006 = collection.iterator();
        }
        Object obj = this.f3390O_0002;
        Object next = this.f3392O_0006.next();
        switch (this.f3394O_0009) {
            case 0:
                return next;
            default:
                return new O_0024(obj, next);
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f3392O_0006.remove();
        Collection collection = this.f3391O_0003;
        Objects.requireNonNull(collection);
        if (collection.isEmpty()) {
            this.f3389O_0001.remove();
        }
        O_0019.access$210(this.f3393O_0005);
    }
}
