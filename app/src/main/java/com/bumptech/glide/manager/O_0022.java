package com.bumptech.glide.manager;

import android.content.IntentFilter;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class O_0022 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2936O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ O_0018 f2937O_0002;

    public /* synthetic */ O_0022(O_0018 o_0018, int i) {
        this.f2936O_0001 = i;
        this.f2937O_0002 = o_0018;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2936O_0001) {
            case 0:
                O_0018 o_0018 = this.f2937O_0002;
                o_0018.f2942O_0006 = o_0018.O_0003();
                try {
                    O_0018 o_00182 = this.f2937O_0002;
                    o_00182.f2939O_0001.registerReceiver(o_00182.f2944O_0009, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                    this.f2937O_0002.f2943O_0005 = true;
                } catch (SecurityException e) {
                    if (Log.isLoggable("ConnectivityMonitor", 5)) {
                        Log.w("ConnectivityMonitor", "Failed to register", e);
                    }
                    this.f2937O_0002.f2943O_0005 = false;
                    return;
                }
                break;
            case 1:
                if (this.f2937O_0002.f2943O_0005) {
                    this.f2937O_0002.f2943O_0005 = false;
                    O_0018 o_00183 = this.f2937O_0002;
                    o_00183.f2939O_0001.unregisterReceiver(o_00183.f2944O_0009);
                    break;
                }
                break;
            default:
                boolean z = this.f2937O_0002.f2942O_0006;
                O_0018 o_00184 = this.f2937O_0002;
                o_00184.f2942O_0006 = o_00184.O_0003();
                if (z != this.f2937O_0002.f2942O_0006) {
                    if (Log.isLoggable("ConnectivityMonitor", 3)) {
                        Log.d("ConnectivityMonitor", "connectivity changed, isConnected: " + this.f2937O_0002.f2942O_0006);
                    }
                    O_0018 o_00185 = this.f2937O_0002;
                    p_0032.O_0016.O_0009().post(new O_0015(1, o_00185, o_00185.f2942O_0006));
                }
                break;
        }
    }
}
