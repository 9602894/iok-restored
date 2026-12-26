package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.os.Looper;
import android.util.Log;
import androidx.core.content.ContextCompat;
import com.bumptech.glide.manager.O_0021;
import com.bumptech.glide.manager.O_0019;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class O_0022 implements ComponentCallbacks2, com.bumptech.glide.manager.O_0007 {

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public static final p_0038.O_0009 f2879O_0014;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final O_0002 f2880O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final Context f2881O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final com.bumptech.glide.manager.O_0010 f2882O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final O_0021 f2883O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final com.bumptech.glide.manager.O_0001 f2884O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final O_0019 f2885O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public final p_0015.O_0001 f2886O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public final com.bumptech.glide.manager.O_0003 f2887O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public final CopyOnWriteArrayList f2888O_0007;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public p_0038.O_0009 f2889O_0012;

    static {
        p_0038.O_0009 o_0009 = (p_0038.O_0009) new p_0038.O_0009().O_0018(Bitmap.class);
        o_0009.f734O_0016 = true;
        f2879O_0014 = o_0009;
        ((p_0038.O_0009) new p_0038.O_0009().O_0018(p_0026.O_0003.class)).f734O_0016 = true;
    }

    public O_0022(O_0002 o_0002, com.bumptech.glide.manager.O_0010 o_0010, com.bumptech.glide.manager.O_0001 o_0001, Context context) {
        O_0021 o_0021 = new O_0021();
        com.bumptech.glide.manager.O_0001 o_00012 = o_0002.f2837O_0009;
        this.f2885O_0009 = new O_0019();
        p_0015.O_0001 o_00013 = new p_0015.O_0001(this, 14);
        this.f2886O_0008 = o_00013;
        this.f2880O_0001 = o_0002;
        this.f2882O_0003 = o_0010;
        this.f2884O_0005 = o_0001;
        this.f2883O_0006 = o_0021;
        this.f2881O_0002 = context;
        Context applicationContext = context.getApplicationContext();
        O_0017 o_0017 = new O_0017(this, o_0021);
        o_00012.getClass();
        boolean z = ContextCompat.checkSelfPermission(applicationContext, "android.permission.ACCESS_NETWORK_STATE") == 0;
        if (Log.isLoggable("ConnectivityMonitor", 3)) {
            Log.d("ConnectivityMonitor", z ? "ACCESS_NETWORK_STATE permission granted, registering connectivity monitor" : "ACCESS_NETWORK_STATE permission missing, cannot register connectivity monitor");
        }
        com.bumptech.glide.manager.O_0003 o_0006 = z ? new com.bumptech.glide.manager.O_0006(applicationContext, o_0017) : new com.bumptech.glide.manager.O_0014();
        this.f2887O_0010 = o_0006;
        synchronized (o_0002.f2838O_0008) {
            if (o_0002.f2838O_0008.contains(this)) {
                throw new IllegalStateException("Cannot register already registered manager");
            }
            o_0002.f2838O_0008.add(this);
        }
        char[] cArr = p_0032.O_0016.f831O_0001;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            o_0010.O_0001(this);
        } else {
            p_0032.O_0016.O_0009().post(o_00013);
        }
        o_0010.O_0001(o_0006);
        this.f2888O_0007 = new CopyOnWriteArrayList(o_0002.f2834O_0003.f2846O_0005);
        O_0004(o_0002.f2834O_0003.O_0001());
    }

    public final void O_0007(p_0041.O_0010 o_0010) {
        if (o_0010 == null) {
            return;
        }
        boolean zO_0011 = O_0011(o_0010);
        p_0038.O_0003 o_0003O_0008 = o_0010.O_0008();
        if (zO_0011) {
            return;
        }
        O_0002 o_0002 = this.f2880O_0001;
        synchronized (o_0002.f2838O_0008) {
            try {
                Iterator it = o_0002.f2838O_0008.iterator();
                while (it.hasNext()) {
                    if (((O_0022) it.next()).O_0011(o_0010)) {
                    }
                }
                if (o_0003O_0008 != null) {
                    o_0010.O_0001(null);
                    o_0003O_0008.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized void O_0012() {
        try {
            Iterator it = p_0032.O_0016.O_0005(this.f2885O_0009.f2950O_0001).iterator();
            while (it.hasNext()) {
                O_0007((p_0041.O_0010) it.next());
            }
            this.f2885O_0009.f2950O_0001.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void O_0014() {
        O_0021 o_0021 = this.f2883O_0006;
        o_0021.f2947O_0002 = true;
        for (p_0038.O_0003 o_0003 : (Iterable<p_0038.O_0003>) (Iterable) (p_0032.O_0016.O_0005((Set) o_0021.f2948O_0003))) {
            if (o_0003.isRunning()) {
                o_0003.pause();
                ((HashSet) o_0021.f2949O_0006).add(o_0003);
            }
        }
    }

    public final synchronized void O_0013() {
        O_0021 o_0021 = this.f2883O_0006;
        o_0021.f2947O_0002 = false;
        for (p_0038.O_0003 o_0003 : (Iterable<p_0038.O_0003>) (Iterable) (p_0032.O_0016.O_0005((Set) o_0021.f2948O_0003))) {
            if (!o_0003.O_0012() && !o_0003.isRunning()) {
                o_0003.O_0007();
            }
        }
        ((HashSet) o_0021.f2949O_0006).clear();
    }

    public final synchronized void O_0004(p_0038.O_0009 o_0009) {
        p_0038.O_0009 o_00092 = (p_0038.O_0009) o_0009.clone();
        if (o_00092.f734O_0016 && !o_00092.f735O_0017) {
            throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
        }
        o_00092.f735O_0017 = true;
        o_00092.f734O_0016 = true;
        this.f2889O_0012 = o_00092;
    }

    public final synchronized boolean O_0011(p_0041.O_0010 o_0010) {
        p_0038.O_0003 o_0003O_0008 = o_0010.O_0008();
        if (o_0003O_0008 == null) {
            return true;
        }
        if (!this.f2883O_0006.O_0001(o_0003O_0008)) {
            return false;
        }
        this.f2885O_0009.f2950O_0001.remove(o_0010);
        o_0010.O_0001(null);
        return true;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // com.bumptech.glide.manager.O_0007
    public final synchronized void onDestroy() {
        this.f2885O_0009.onDestroy();
        O_0012();
        O_0021 o_0021 = this.f2883O_0006;
        Iterator it = p_0032.O_0016.O_0005((Set) o_0021.f2948O_0003).iterator();
        while (it.hasNext()) {
            o_0021.O_0001((p_0038.O_0003) it.next());
        }
        ((HashSet) o_0021.f2949O_0006).clear();
        this.f2882O_0003.O_0003(this);
        this.f2882O_0003.O_0003(this.f2887O_0010);
        p_0032.O_0016.O_0009().removeCallbacks(this.f2886O_0008);
        this.f2880O_0001.O_0006(this);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // com.bumptech.glide.manager.O_0007
    public final synchronized void onStart() {
        O_0013();
        this.f2885O_0009.onStart();
    }

    @Override // com.bumptech.glide.manager.O_0007
    public final synchronized void onStop() {
        this.f2885O_0009.onStop();
        O_0014();
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
    }

    public final synchronized String toString() {
        return super.toString() + "{tracker=" + this.f2883O_0006 + ", treeNode=" + this.f2884O_0005 + "}";
    }
}
