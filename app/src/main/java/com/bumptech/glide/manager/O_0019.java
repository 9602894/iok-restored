package com.bumptech.glide.manager;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class O_0019 implements O_0007 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final Set f2950O_0001 = Collections.newSetFromMap(new WeakHashMap());

    @Override // com.bumptech.glide.manager.O_0007
    public final void onDestroy() {
        Iterator it = p_0032.O_0016.O_0005(this.f2950O_0001).iterator();
        while (it.hasNext()) {
            ((p_0041.O_0010) it.next()).onDestroy();
        }
    }

    @Override // com.bumptech.glide.manager.O_0007
    public final void onStart() {
        Iterator it = p_0032.O_0016.O_0005(this.f2950O_0001).iterator();
        while (it.hasNext()) {
            ((p_0041.O_0010) it.next()).onStart();
        }
    }

    @Override // com.bumptech.glide.manager.O_0007
    public final void onStop() {
        Iterator it = p_0032.O_0016.O_0005(this.f2950O_0001).iterator();
        while (it.hasNext()) {
            ((p_0041.O_0010) it.next()).onStop();
        }
    }
}
