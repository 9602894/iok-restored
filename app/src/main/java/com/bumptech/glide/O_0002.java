package com.bumptech.glide;

import p_0015.O_0025;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.util.Log;
import androidx.collection.ArrayMap;
import com.bumptech.glide.manager.O_0021;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class O_0002 implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public static volatile O_0002 f2830O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public static volatile boolean f2831O_0007;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final p_0016.O_0002 f2832O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final p_0017.O_0005 f2833O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final O_0005 f2834O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final p_0016.O_0008 f2835O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final com.bumptech.glide.manager.O_0013 f2836O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final com.bumptech.glide.manager.O_0001 f2837O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public final ArrayList f2838O_0008 = new ArrayList();

    public O_0002(Context context, O_0025 o_0025, p_0017.O_0005 o_0005, p_0016.O_0002 o_0002, p_0016.O_0008 o_0008, com.bumptech.glide.manager.O_0013 o_0013, com.bumptech.glide.manager.O_0001 o_0001, p_0004.O_0007 o_0007, ArrayMap arrayMap, List list, ArrayList arrayList, O_0006 o_0006, p_0080.O_0010 o_0010) {
        this.f2832O_0001 = o_0002;
        this.f2835O_0006 = o_0008;
        this.f2833O_0002 = o_0005;
        this.f2836O_0005 = o_0013;
        this.f2837O_0009 = o_0001;
        this.f2834O_0003 = new O_0005(context, o_0008, new O_0021(this, arrayList, o_0006), new p_0004.O_0007(17), o_0007, arrayMap, list, o_0025, o_0010);
    }

    public static O_0002 O_0002(Context context) {
        GeneratedAppGlideModule generatedAppGlideModule;
        if (f2830O_0010 == null) {
            try {
                generatedAppGlideModule = (GeneratedAppGlideModule) Class.forName("com.bumptech.glide.GeneratedAppGlideModuleImpl").getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext().getApplicationContext());
            } catch (ClassNotFoundException unused) {
                if (Log.isLoggable("Glide", 5)) {
                    Log.w("Glide", "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
                }
                generatedAppGlideModule = null;
            } catch (IllegalAccessException e) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e);
            } catch (InstantiationException e2) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e2);
            } catch (NoSuchMethodException e3) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e3);
            } catch (InvocationTargetException e4) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e4);
            }
            synchronized (O_0002.class) {
                if (f2830O_0010 == null) {
                    if (f2831O_0007) {
                        throw new IllegalStateException("Glide has been called recursively, this is probably an internal library error!");
                    }
                    f2831O_0007 = true;
                    try {
                        O_0003(context, generatedAppGlideModule);
                        f2831O_0007 = false;
                    } catch (Throwable th) {
                        f2831O_0007 = false;
                        throw th;
                    }
                }
            }
        }
        return f2830O_0010;
    }

    public static void O_0003(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        ArrayMap arrayMap = new ArrayMap();
        O_0009 o_0009 = new O_0009(0);
        p_0004.O_0007 o_0007 = new p_0004.O_0007(28);
        Context applicationContext = context.getApplicationContext();
        Collections.emptyList();
        if (Log.isLoggable("ManifestParser", 3)) {
            Log.d("ManifestParser", "Loading Glide modules");
        }
        ArrayList arrayList = new ArrayList();
        try {
            ApplicationInfo applicationInfo = applicationContext.getPackageManager().getApplicationInfo(applicationContext.getPackageName(), 128);
            if (applicationInfo != null && applicationInfo.metaData != null) {
                if (Log.isLoggable("ManifestParser", 2)) {
                    Log.v("ManifestParser", "Got app info metadata: " + applicationInfo.metaData);
                }
                for (String str : applicationInfo.metaData.keySet()) {
                    if ("GlideModule".equals(applicationInfo.metaData.get(str))) {
                        org.eclipse.jetty.util.O_0007.O_0029(str);
                        throw null;
                    }
                }
                if (Log.isLoggable("ManifestParser", 3)) {
                    Log.d("ManifestParser", "Finished loading Glide modules");
                }
            } else if (Log.isLoggable("ManifestParser", 3)) {
                Log.d("ManifestParser", "Got null app info metadata");
            }
        } catch (PackageManager.NameNotFoundException e) {
            if (Log.isLoggable("ManifestParser", 6)) {
                Log.e("ManifestParser", "Failed to parse glide modules", e);
            }
        }
        if (generatedAppGlideModule != null && !new HashSet().isEmpty()) {
            new HashSet();
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                throw new ClassCastException();
            }
        }
        if (Log.isLoggable("Glide", 3)) {
            Iterator it2 = arrayList.iterator();
            if (it2.hasNext()) {
                it2.next().getClass();
                throw new ClassCastException();
            }
        }
        Iterator it3 = arrayList.iterator();
        if (it3.hasNext()) {
            it3.next().getClass();
            throw new ClassCastException();
        }
        p_0022.O_0002 o_0002 = new p_0022.O_0002();
        if (p_0022.O_0005.f473O_0003 == 0) {
            p_0022.O_0005.f473O_0003 = Math.min(4, Runtime.getRuntime().availableProcessors());
        }
        int i = p_0022.O_0005.f473O_0003;
        if (TextUtils.isEmpty("source")) {
            throw new IllegalArgumentException("Name must be non-null and non-empty, but given: source");
        }
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        p_0022.O_0005 o_0005 = new p_0022.O_0005(new ThreadPoolExecutor(i, i, 0L, timeUnit, new PriorityBlockingQueue(), new p_0022.O_0003(o_0002, "source", false)));
        p_0022.O_0002 o_00022 = new p_0022.O_0002();
        if (TextUtils.isEmpty("disk-cache")) {
            throw new IllegalArgumentException("Name must be non-null and non-empty, but given: disk-cache");
        }
        p_0022.O_0005 o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = new p_0022.O_0005(new ThreadPoolExecutor(1, 1, 0L, timeUnit, new PriorityBlockingQueue(), new p_0022.O_0003(o_00022, "disk-cache", true)));
        if (p_0022.O_0005.f473O_0003 == 0) {
            p_0022.O_0005.f473O_0003 = Math.min(4, Runtime.getRuntime().availableProcessors());
        }
        int i2 = p_0022.O_0005.f473O_0003 >= 4 ? 2 : 1;
        p_0022.O_0002 o_00023 = new p_0022.O_0002();
        if (TextUtils.isEmpty("animation")) {
            throw new IllegalArgumentException("Name must be non-null and non-empty, but given: animation");
        }
        p_0022.O_0005 o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo2 = new p_0022.O_0005(new ThreadPoolExecutor(i2, i2, 0L, timeUnit, new PriorityBlockingQueue(), new p_0022.O_0003(o_00023, "animation", true)));
        p_0017.O_0008 o_0008 = new p_0017.O_0008(new p_0017.O_0009(applicationContext));
        com.bumptech.glide.manager.O_0001 o_0001 = new com.bumptech.glide.manager.O_0001();
        int i3 = o_0008.f459O_0001;
        p_0016.O_0002 o_0010 = i3 > 0 ? new p_0016.O_0010(i3) : new p_0004.O_0007(5);
        p_0016.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 = new p_0016.O_0008(o_0008.f461O_0003);
        p_0017.O_0005 o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo3 = new p_0017.O_0005(o_0008.f460O_0002);
        O_0002 o_00024 = new O_0002(applicationContext, new O_0025(o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo3, new p_0080.O_0010(applicationContext), o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1, o_0005, new p_0022.O_0005(new ThreadPoolExecutor(0, Integer.MAX_VALUE, p_0022.O_0005.f472O_0002, timeUnit, new SynchronousQueue(), new p_0022.O_0003(new p_0022.O_0002(), "source-unlimited", false))), o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo2), o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo3, o_0010, o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001, new com.bumptech.glide.manager.O_0013(), o_0001, o_0007, arrayMap, Collections.emptyList(), arrayList, generatedAppGlideModule, new p_0080.O_0010(o_0009));
        applicationContext.registerComponentCallbacks(o_00024);
        f2830O_0010 = o_00024;
    }

    public static O_0022 O_0005(Context context) {
        p_0032.O_0010.O_0003(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return O_0002(context).f2836O_0005.O_0002(context);
    }

    public final void O_0001() {
        p_0032.O_0016.O_0001();
        this.f2833O_0002.O_0005(0L);
        this.f2832O_0001.O_0004();
        this.f2835O_0006.O_0001();
    }

    public final void O_0006(O_0022 o_0022) {
        synchronized (this.f2838O_0008) {
            try {
                if (!this.f2838O_0008.contains(o_0022)) {
                    throw new IllegalStateException("Cannot unregister not yet registered manager");
                }
                this.f2838O_0008.remove(o_0022);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        O_0001();
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        p_0032.O_0016.O_0001();
        synchronized (this.f2838O_0008) {
            try {
                Iterator it = this.f2838O_0008.iterator();
                while (it.hasNext()) {
                    ((O_0022) it.next()).getClass();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f2833O_0002.O_0009(i);
        this.f2832O_0001.trimMemory(i);
        this.f2835O_0006.O_0007(i);
    }
}
