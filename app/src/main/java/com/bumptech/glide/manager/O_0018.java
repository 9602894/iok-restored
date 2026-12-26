package com.bumptech.glide.manager;

import p_0015.O_0020;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.AsyncTask;
import android.util.Log;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class O_0018 implements O_0011 {

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public static final Executor f2938O_0008 = AsyncTask.SERIAL_EXECUTOR;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final Context f2939O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final O_0004 f2940O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final O_0020 f2941O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public volatile boolean f2942O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public volatile boolean f2943O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final O_0017 f2944O_0009 = new O_0017(this);

    public O_0018(Context context, O_0020 o_0020, O_0004 o_0004) {
        this.f2939O_0001 = context.getApplicationContext();
        this.f2941O_0003 = o_0020;
        this.f2940O_0002 = o_0004;
    }

    @Override // com.bumptech.glide.manager.O_0011
    public final boolean O_0001() {
        f2938O_0008.execute(new O_0022(this, 0));
        return true;
    }

    @Override // com.bumptech.glide.manager.O_0011
    public final void O_0002() {
        f2938O_0008.execute(new O_0022(this, 1));
    }

    public final boolean O_0003() {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f2941O_0003.get()).getActiveNetworkInfo();
            return activeNetworkInfo != null && activeNetworkInfo.isConnected();
        } catch (RuntimeException e) {
            if (Log.isLoggable("ConnectivityMonitor", 5)) {
                Log.w("ConnectivityMonitor", "Failed to determine connectivity status when connectivity changed", e);
            }
            return true;
        }
    }
}
