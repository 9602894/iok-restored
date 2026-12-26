package com.google.common.collect;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0185 implements Iterable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f3505O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final Serializable f3506O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final Object f3507O_0003;

    public O_0185(Iterable[] iterableArr) {
        this.f3505O_0001 = 0;
        this.f3507O_0003 = iterableArr;
        this.f3506O_0002 = com.google.common.base.O_0022.absent();
    }

    public void O_0001() {
        Iterator it = ((ArrayList) this.f3507O_0003).iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f3505O_0001) {
            case 0:
                O_0186 o_0186 = new O_0186(this, ((Iterable[]) this.f3507O_0003).length);
                O_0180 o_0180 = new O_0180();
                o_0180.f3577O_0002 = O_0179.f3574O_0006;
                o_0180.f3578O_0003 = o_0186;
                return o_0180;
            default:
                return ((HashMap) this.f3506O_0002).keySet().iterator();
        }
    }

    public String toString() {
        switch (this.f3505O_0001) {
            case 0:
                return O_0039.O_0083((Iterable) ((com.google.common.base.O_0022) this.f3506O_0002).or(this));
            default:
                return super.toString();
        }
    }

    public O_0185(HashMap map) {
        this.f3505O_0001 = 1;
        this.f3506O_0002 = new HashMap();
        this.f3507O_0003 = new ArrayList();
        String str = (String) map.get("cookie");
        if (str != null) {
            for (String str2 : str.split(";")) {
                String[] strArrSplit = str2.trim().split("=");
                if (strArrSplit.length == 2) {
                    ((HashMap) this.f3506O_0002).put(strArrSplit[0], strArrSplit[1]);
                }
            }
        }
    }
}
