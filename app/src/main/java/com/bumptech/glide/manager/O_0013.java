package com.bumptech.glide.manager;

import p_0020.O_0031;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.collection.ArrayMap;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class O_0013 implements Handler.Callback {

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public static final O_0001 f2925O_0005 = new O_0001();

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public volatile com.bumptech.glide.O_0022 f2926O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final O_0001 f2927O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final O_0008 f2928O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final p_0007.O_0009 f2929O_0006;

    public O_0013() {
        new ArrayMap();
        O_0001 o_0001 = f2925O_0005;
        this.f2927O_0002 = o_0001;
        this.f2929O_0006 = new p_0007.O_0009(o_0001);
        this.f2928O_0003 = (O_0031.f621O_0009 && O_0031.f620O_0005) ? new O_0009() : new O_0001();
    }

    public static Activity O_0001(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return O_0001(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public final com.bumptech.glide.O_0022 O_0002(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("You cannot start a load on a null Context");
        }
        char[] cArr = p_0032.O_0016.f831O_0001;
        if (Looper.myLooper() == Looper.getMainLooper() && !(context instanceof Application)) {
            if (context instanceof FragmentActivity) {
                return O_0003((FragmentActivity) context);
            }
            if (context instanceof ContextWrapper) {
                ContextWrapper contextWrapper = (ContextWrapper) context;
                if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                    return O_0002(contextWrapper.getBaseContext());
                }
            }
        }
        if (this.f2926O_0001 == null) {
            synchronized (this) {
                try {
                    if (this.f2926O_0001 == null) {
                        com.bumptech.glide.O_0002 O_00022 = com.bumptech.glide.O_0002.O_0002(context.getApplicationContext());
                        O_0001 o_0001 = this.f2927O_0002;
                        O_0001 o_00012 = new O_0001();
                        O_0001 o_00013 = new O_0001();
                        Context applicationContext = context.getApplicationContext();
                        o_0001.getClass();
                        this.f2926O_0001 = new com.bumptech.glide.O_0022(O_00022, o_00012, o_00013, applicationContext);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f2926O_0001;
    }

    public final com.bumptech.glide.O_0022 O_0003(FragmentActivity fragmentActivity) {
        char[] cArr = p_0032.O_0016.f831O_0001;
        if (!(Looper.myLooper() == Looper.getMainLooper())) {
            return O_0002(fragmentActivity.getApplicationContext());
        }
        if (fragmentActivity.isDestroyed()) {
            throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
        }
        this.f2928O_0003.O_0002(fragmentActivity);
        Activity activityO_0001 = O_0001(fragmentActivity);
        boolean z = activityO_0001 == null || !activityO_0001.isFinishing();
        com.bumptech.glide.O_0002 O_00022 = com.bumptech.glide.O_0002.O_0002(fragmentActivity.getApplicationContext());
        Lifecycle lifecycle = fragmentActivity.getLifecycle();
        fragmentActivity.getSupportFragmentManager();
        p_0007.O_0009 o_0009 = this.f2929O_0006;
        o_0009.getClass();
        p_0032.O_0016.O_0001();
        p_0032.O_0016.O_0001();
        HashMap map = (HashMap) o_0009.f82O_0002;
        com.bumptech.glide.O_0022 o_0022 = (com.bumptech.glide.O_0022) map.get(lifecycle);
        if (o_0022 != null) {
            return o_0022;
        }
        LifecycleLifecycle lifecycleLifecycle = new LifecycleLifecycle(lifecycle);
        O_0001 o_0001 = new O_0001();
        ((O_0001) o_0009.f83O_0003).getClass();
        com.bumptech.glide.O_0022 o_00222 = new com.bumptech.glide.O_0022(O_00022, lifecycleLifecycle, o_0001, fragmentActivity);
        map.put(lifecycle, o_00222);
        lifecycleLifecycle.O_0001(new O_0012(o_0009, lifecycle));
        if (z) {
            o_00222.onStart();
        }
        return o_00222;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        return false;
    }
}
