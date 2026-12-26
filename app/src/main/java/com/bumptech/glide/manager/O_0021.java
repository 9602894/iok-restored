package com.bumptech.glide.manager;

import p_0015.O_0020;
import android.content.Context;
import android.os.Build;
import androidx.tracing.Trace;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class O_0021 implements p_0032.O_0007 {

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public static volatile O_0021 f2945O_0005;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2946O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public boolean f2947O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final Object f2948O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final AbstractCollection f2949O_0006;

    public O_0021() {
        this.f2946O_0001 = 2;
        this.f2948O_0003 = Collections.newSetFromMap(new WeakHashMap());
        this.f2949O_0006 = new HashSet();
    }

    public static O_0021 O_0002(Context context) {
        if (f2945O_0005 == null) {
            synchronized (O_0021.class) {
                try {
                    if (f2945O_0005 == null) {
                        f2945O_0005 = new O_0021(context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f2945O_0005;
    }

    public boolean O_0001(p_0038.O_0003 o_0003) {
        boolean z = true;
        if (o_0003 == null) {
            return true;
        }
        boolean zRemove = ((Set) this.f2948O_0003).remove(o_0003);
        if (!((HashSet) this.f2949O_0006).remove(o_0003) && !zRemove) {
            z = false;
        }
        if (z) {
            o_0003.clear();
        }
        return z;
    }

    public void O_0003() {
        for (p_0038.O_0003 o_0003 : (Iterable<p_0038.O_0003>) (Iterable) (p_0032.O_0016.O_0005((Set) this.f2948O_0003))) {
            if (!o_0003.O_0012() && !o_0003.O_0009()) {
                o_0003.clear();
                if (this.f2947O_0002) {
                    ((HashSet) this.f2949O_0006).add(o_0003);
                } else {
                    o_0003.O_0007();
                }
            }
        }
    }

    @Override // p_0032.O_0007
    public Object get() {
        if (this.f2947O_0002) {
            throw new IllegalStateException("Recursive Registry initialization! In your AppGlideModule and LibraryGlideModules, Make sure you're using the provided Registry rather calling glide.getRegistry()!");
        }
        Trace.beginSection("Glide registry");
        this.f2947O_0002 = true;
        try {
            return p_0050.O_0003.O_0007((com.bumptech.glide.O_0002) this.f2948O_0003, (ArrayList) this.f2949O_0006);
        } finally {
            this.f2947O_0002 = false;
            Trace.endSection();
        }
    }

    public String toString() {
        switch (this.f2946O_0001) {
            case 2:
                return super.toString() + "{numRequests=" + ((Set) this.f2948O_0003).size() + ", isPaused=" + this.f2947O_0002 + "}";
            default:
                return super.toString();
        }
    }

    public O_0021(Context context) {
        Object o_0018;
        this.f2946O_0001 = 0;
        this.f2949O_0006 = new HashSet();
        O_0020 o_0020 = new O_0020(new p_0018.O_0009(context, 2));
        O_0004 o_0004 = new O_0004(this);
        if (Build.VERSION.SDK_INT >= 24) {
            o_0018 = new p_0014.O_0003(o_0020, o_0004);
        } else {
            o_0018 = new O_0018(context, o_0020, o_0004);
        }
        this.f2948O_0003 = o_0018;
    }

    public O_0021(com.bumptech.glide.O_0002 o_0002, ArrayList arrayList, com.bumptech.glide.O_0006 o_0006) {
        this.f2946O_0001 = 1;
        this.f2948O_0003 = o_0002;
        this.f2949O_0006 = arrayList;
    }
}
