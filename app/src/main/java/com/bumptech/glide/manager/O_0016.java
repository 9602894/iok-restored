package com.bumptech.glide.manager;

import android.net.ConnectivityManager;
import android.net.Network;

/* JADX INFO: loaded from: classes.dex */
public final class O_0016 extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ p_0014.O_0003 f2934O_0001;

    public O_0016(p_0014.O_0003 o_0003) {
        this.f2934O_0001 = o_0003;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        p_0032.O_0016.O_0009().post(new O_0015(0, this, true));
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        p_0032.O_0016.O_0009().post(new O_0015(0, this, false));
    }
}
