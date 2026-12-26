package com.google.common.base;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class O_0017 extends O_0003 {

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final Iterator f3370O_0003;

    public O_0017(p_0015.O_0026 o_0026) {
        Iterator it = o_0026.f327O_0002.iterator();
        it.getClass();
        this.f3370O_0003 = it;
    }

    @Override // com.google.common.base.O_0003
    public final Object O_0001() {
        O_0022 o_0022;
        do {
            Iterator it = this.f3370O_0003;
            if (!it.hasNext()) {
                this.f3365O_0001 = O_0002.DONE;
                return null;
            }
            o_0022 = (O_0022) it.next();
        } while (!o_0022.isPresent());
        return o_0022.get();
    }
}
