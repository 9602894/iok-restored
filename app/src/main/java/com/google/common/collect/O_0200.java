package com.google.common.collect;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0200 extends O_0078 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f3523O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final Iterator f3524O_0002;

    public /* synthetic */ O_0200(Iterator it, int i) {
        this.f3523O_0001 = i;
        this.f3524O_0002 = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f3523O_0001) {
            case 0:
                return ((O_0078) this.f3524O_0002).hasNext();
            case 1:
                return ((O_0078) this.f3524O_0002).hasNext();
            default:
                return this.f3524O_0002.hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f3523O_0001) {
            case 0:
                return new O_0305((Map.Entry) ((O_0078) this.f3524O_0002).next());
            case 1:
                return ((Map.Entry) ((O_0078) this.f3524O_0002).next()).getValue();
            default:
                return this.f3524O_0002.next();
        }
    }

    public O_0200(O_0216 o_0216) {
        this.f3523O_0001 = 1;
        this.f3524O_0002 = o_0216.map.entrySet().iterator();
    }
}
