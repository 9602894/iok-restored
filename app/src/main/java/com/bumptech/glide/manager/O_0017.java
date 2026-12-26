package com.bumptech.glide.manager;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes.dex */
public final class O_0017 extends BroadcastReceiver {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ O_0018 f2935O_0001;

    public O_0017(O_0018 o_0018) {
        this.f2935O_0001 = o_0018;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        O_0018 o_0018 = this.f2935O_0001;
        o_0018.getClass();
        O_0018.f2938O_0008.execute(new O_0022(o_0018, 2));
    }
}
