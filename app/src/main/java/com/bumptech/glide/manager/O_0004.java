package com.bumptech.glide.manager;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class O_0004 implements O_0002 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ O_0021 f2930O_0001;

    public O_0004(O_0021 o_0021) {
        this.f2930O_0001 = o_0021;
    }

    @Override // com.bumptech.glide.manager.O_0002
    public final void O_0001(boolean z) {
        ArrayList arrayList;
        p_0032.O_0016.O_0001();
        synchronized (this.f2930O_0001) {
            arrayList = new ArrayList((HashSet) this.f2930O_0001.f2949O_0006);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((O_0002) it.next()).O_0001(z);
        }
    }
}
