package com.bumptech.glide.manager;

import android.content.Context;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class O_0006 implements O_0003 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final Context f2917O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final com.bumptech.glide.O_0017 f2918O_0002;

    public O_0006(Context context, com.bumptech.glide.O_0017 o_0017) {
        this.f2917O_0001 = context.getApplicationContext();
        this.f2918O_0002 = o_0017;
    }

    @Override // com.bumptech.glide.manager.O_0007
    public final void onDestroy() {
    }

    @Override // com.bumptech.glide.manager.O_0007
    public final void onStart() {
        O_0021 o_0021O_0002 = O_0021.O_0002(this.f2917O_0001);
        com.bumptech.glide.O_0017 o_0017 = this.f2918O_0002;
        synchronized (o_0021O_0002) {
            ((HashSet) o_0021O_0002.f2949O_0006).add(o_0017);
            if (!o_0021O_0002.f2947O_0002 && !((HashSet) o_0021O_0002.f2949O_0006).isEmpty()) {
                o_0021O_0002.f2947O_0002 = ((O_0011) o_0021O_0002.f2948O_0003).O_0001();
            }
        }
    }

    @Override // com.bumptech.glide.manager.O_0007
    public final void onStop() {
        O_0021 o_0021O_0002 = O_0021.O_0002(this.f2917O_0001);
        com.bumptech.glide.O_0017 o_0017 = this.f2918O_0002;
        synchronized (o_0021O_0002) {
            ((HashSet) o_0021O_0002.f2949O_0006).remove(o_0017);
            if (o_0021O_0002.f2947O_0002 && ((HashSet) o_0021O_0002.f2949O_0006).isEmpty()) {
                ((O_0011) o_0021O_0002.f2948O_0003).O_0002();
                o_0021O_0002.f2947O_0002 = false;
            }
        }
    }
}
