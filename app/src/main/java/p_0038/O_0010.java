package p_0038;

import p_0015.O_0025;
import p_0015.O_0028;
import p_0015.O_0030;
import p_0015.O_0041;
import p_0032.O_0012;
import p_0032.O_0016;
import p_0023.O_0018;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class O_0010 implements O_0003, p_0041.O_0008 {

    /* JADX INFO: renamed from: O_0030, reason: collision with root package name */
    public static final boolean f746O_0030 = Log.isLoggable("GlideRequest", 2);

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final String f747O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final p_0035.O_0010 f748O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final Object f749O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final O_0005 f750O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final Context f751O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final com.bumptech.glide.O_0005 f752O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public final Object f753O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public final Class f754O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public final O_0001 f755O_0007;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public final int f756O_0012;

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public final int f757O_0014;

    /* JADX INFO: renamed from: O_0013, reason: collision with root package name */
    public final com.bumptech.glide.O_0008 f758O_0013;

    /* JADX INFO: renamed from: O_0004, reason: collision with root package name */
    public final p_0041.O_0010 f759O_0004;

    /* JADX INFO: renamed from: O_0011, reason: collision with root package name */
    public final ArrayList f760O_0011;

    /* JADX INFO: renamed from: O_0015, reason: collision with root package name */
    public final p_0055.O_0001 f761O_0015;

    /* JADX INFO: renamed from: O_0016, reason: collision with root package name */
    public final p_0032.O_0008 f762O_0016;

    /* JADX INFO: renamed from: O_0017, reason: collision with root package name */
    public O_0030 f763O_0017;

    /* JADX INFO: renamed from: O_0022, reason: collision with root package name */
    public p_0015.O_0008 f764O_0022;

    /* JADX INFO: renamed from: O_0018, reason: collision with root package name */
    public long f765O_0018;

    /* JADX INFO: renamed from: O_0021, reason: collision with root package name */
    public volatile O_0025 f766O_0021;

    /* JADX INFO: renamed from: O_0019, reason: collision with root package name */
    public O_0008 f767O_0019;

    /* JADX INFO: renamed from: O_0020, reason: collision with root package name */
    public Drawable f768O_0020;

    /* JADX INFO: renamed from: O_0025, reason: collision with root package name */
    public Drawable f769O_0025;

    /* JADX INFO: renamed from: O_0031, reason: collision with root package name */
    public Drawable f770O_0031;
    public int O_0040;

    /* JADX INFO: renamed from: O_0026, reason: collision with root package name */
    public int f771O_0026;

    /* JADX INFO: renamed from: O_0028, reason: collision with root package name */
    public boolean f772O_0028;
    public final RuntimeException O_0029;

    public O_0010(Context context, com.bumptech.glide.O_0005 o_0005, Object obj, Object obj2, Class cls, O_0001 o_0001, int i, int i2, com.bumptech.glide.O_0008 o_0008, p_0041.O_0010 o_0010, ArrayList arrayList, O_0005 o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1, O_0025 o_0025, p_0055.O_0001 o_00012) {
        p_0032.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 = p_0032.O_0010.f817O_0001;
        this.f747O_0001 = f746O_0030 ? String.valueOf(hashCode()) : null;
        this.f748O_0002 = new p_0035.O_0010();
        this.f749O_0003 = obj;
        this.f751O_0005 = context;
        this.f752O_0009 = o_0005;
        this.f753O_0008 = obj2;
        this.f754O_0010 = cls;
        this.f755O_0007 = o_0001;
        this.f756O_0012 = i;
        this.f757O_0014 = i2;
        this.f758O_0013 = o_0008;
        this.f759O_0004 = o_0010;
        this.f760O_0011 = arrayList;
        this.f750O_0006 = o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1;
        this.f766O_0021 = o_0025;
        this.f761O_0015 = o_00012;
        this.f762O_0016 = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001;
        this.f767O_0019 = O_0008.PENDING;
        if (this.O_0029 == null && ((Map) o_0005.f2849O_0010.f2103O_0002).containsKey(com.bumptech.glide.O_0006.class)) {
            this.O_0029 = new RuntimeException("Glide request origin trace");
        }
    }

    @Override // p_0038.O_0003
    public final boolean O_0001() {
        boolean z;
        synchronized (this.f749O_0003) {
            z = this.f767O_0019 == O_0008.COMPLETE;
        }
        return z;
    }

    public final void O_0002() {
        if (this.f772O_0028) {
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
        this.f748O_0002.O_0001();
        this.f759O_0004.O_0002(this);
        p_0015.O_0008 o_0008 = this.f764O_0022;
        if (o_0008 != null) {
            synchronized (((O_0025) o_0008.f234O_0006)) {
                ((O_0028) o_0008.f232O_0002).O_0012((O_0010) o_0008.f233O_0003);
            }
            this.f764O_0022 = null;
        }
    }

    @Override // p_0038.O_0003
    public final boolean O_0003(O_0003 o_0003) {
        int i;
        int i2;
        Object obj;
        Class cls;
        O_0001 o_0001;
        com.bumptech.glide.O_0008 o_0008;
        int size;
        int i3;
        int i4;
        Object obj2;
        Class cls2;
        O_0001 o_00012;
        com.bumptech.glide.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001;
        int size2;
        boolean zEquals;
        boolean zO_0040;
        if (!(o_0003 instanceof O_0010)) {
            return false;
        }
        synchronized (this.f749O_0003) {
            try {
                i = this.f756O_0012;
                i2 = this.f757O_0014;
                obj = this.f753O_0008;
                cls = this.f754O_0010;
                o_0001 = this.f755O_0007;
                o_0008 = this.f758O_0013;
                ArrayList arrayList = this.f760O_0011;
                size = arrayList != null ? arrayList.size() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        O_0010 o_0010 = (O_0010) o_0003;
        synchronized (o_0010.f749O_0003) {
            try {
                i3 = o_0010.f756O_0012;
                i4 = o_0010.f757O_0014;
                obj2 = o_0010.f753O_0008;
                cls2 = o_0010.f754O_0010;
                o_00012 = o_0010.f755O_0007;
                o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 = o_0010.f758O_0013;
                ArrayList arrayList2 = o_0010.f760O_0011;
                size2 = arrayList2 != null ? arrayList2.size() : 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (i == i3 && i2 == i4) {
            char[] cArr = O_0016.f831O_0001;
            if (obj == null) {
                zEquals = obj2 == null;
            } else {
                zEquals = obj.equals(obj2);
            }
            if (zEquals && cls.equals(cls2)) {
                if (o_0001 == null) {
                    zO_0040 = o_00012 == null;
                } else {
                    zO_0040 = o_0001.O_0040(o_00012);
                }
                if (zO_0040 && o_0008 == o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 && size == size2) {
                    return true;
                }
            }
        }
        return false;
    }

    public final Drawable O_0006() {
        int i;
        if (this.f769O_0025 == null) {
            O_0001 o_0001 = this.f755O_0007;
            Drawable drawable = o_0001.f724O_0009;
            this.f769O_0025 = drawable;
            if (drawable == null && (i = o_0001.f725O_0008) > 0) {
                o_0001.getClass();
                Context context = this.f751O_0005;
                this.f769O_0025 = com.bumptech.glide.O_0003.O_0008(context, context, i, context.getTheme());
            }
        }
        return this.f769O_0025;
    }

    public final boolean O_0005() {
        O_0005 o_0005 = this.f750O_0006;
        return o_0005 == null || !o_0005.getRoot().O_0001();
    }

    @Override // p_0038.O_0003
    public final boolean O_0009() {
        boolean z;
        synchronized (this.f749O_0003) {
            z = this.f767O_0019 == O_0008.CLEARED;
        }
        return z;
    }

    public final void O_0008(String str) {
        StringBuilder sbO_0025 = p_0008.O_0001.O_0025(str, " this: ");
        sbO_0025.append(this.f747O_0001);
        Log.v("GlideRequest", sbO_0025.toString());
    }

    public final void O_0010(O_0041 o_0041, int i) {
        int i2;
        this.f748O_0002.O_0001();
        synchronized (this.f749O_0003) {
            try {
                o_0041.setOrigin(this.O_0029);
                int i3 = this.f752O_0009.f2850O_0007;
                if (i3 <= i) {
                    Log.w("Glide", "Load failed for [" + this.f753O_0008 + "] with dimensions [" + this.O_0040 + "x" + this.f771O_0026 + "]", o_0041);
                    if (i3 <= 4) {
                        o_0041.logRootCauses("Glide");
                    }
                }
                Drawable drawableO_0006 = null;
                this.f764O_0022 = null;
                this.f767O_0019 = O_0008.FAILED;
                O_0005 o_0005 = this.f750O_0006;
                if (o_0005 != null) {
                    o_0005.O_0002(this);
                }
                boolean z = true;
                this.f772O_0028 = true;
                try {
                    ArrayList<p_0056.O_0003> arrayList = this.f760O_0011;
                    if (arrayList != null) {
                        for (p_0056.O_0003 o_0003 : arrayList) {
                            O_0005();
                            o_0003.getClass();
                        }
                    }
                    O_0005 o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = this.f750O_0006;
                    if (o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 != null && !o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1.O_0006(this)) {
                        z = false;
                    }
                    if (z) {
                        if (this.f753O_0008 == null) {
                            if (this.f770O_0031 == null) {
                                this.f755O_0007.getClass();
                                this.f770O_0031 = null;
                            }
                            drawableO_0006 = this.f770O_0031;
                        }
                        if (drawableO_0006 == null) {
                            if (this.f768O_0020 == null) {
                                O_0001 o_0001 = this.f755O_0007;
                                Drawable drawable = o_0001.f722O_0006;
                                this.f768O_0020 = drawable;
                                if (drawable == null && (i2 = o_0001.f723O_0005) > 0) {
                                    o_0001.getClass();
                                    Context context = this.f751O_0005;
                                    this.f768O_0020 = com.bumptech.glide.O_0003.O_0008(context, context, i2, context.getTheme());
                                }
                            }
                            drawableO_0006 = this.f768O_0020;
                        }
                        if (drawableO_0006 == null) {
                            drawableO_0006 = O_0006();
                        }
                        this.f759O_0004.O_0005(drawableO_0006);
                    }
                    this.f772O_0028 = false;
                } catch (Throwable th) {
                    this.f772O_0028 = false;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p_0038.O_0003
    public final void O_0007() {
        synchronized (this.f749O_0003) {
            try {
                if (this.f772O_0028) {
                    throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
                }
                this.f748O_0002.O_0001();
                int i = O_0012.f820O_0002;
                this.f765O_0018 = SystemClock.elapsedRealtimeNanos();
                if (this.f753O_0008 == null) {
                    if (O_0016.O_0007(this.f756O_0012, this.f757O_0014)) {
                        this.O_0040 = this.f756O_0012;
                        this.f771O_0026 = this.f757O_0014;
                    }
                    if (this.f770O_0031 == null) {
                        this.f755O_0007.getClass();
                        this.f770O_0031 = null;
                    }
                    O_0010(new O_0041("Received null model"), this.f770O_0031 == null ? 5 : 3);
                    return;
                }
                O_0008 o_0008 = this.f767O_0019;
                if (o_0008 == O_0008.RUNNING) {
                    throw new IllegalArgumentException("Cannot restart a running request");
                }
                if (o_0008 == O_0008.COMPLETE) {
                    O_0014(this.f763O_0017, p_0004.O_0001.MEMORY_CACHE, false);
                    return;
                }
                ArrayList<p_0056.O_0003> arrayList = this.f760O_0011;
                if (arrayList != null) {
                    for (p_0056.O_0003 o_0003 : arrayList) {
                    }
                }
                O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 = O_0008.WAITING_FOR_SIZE;
                this.f767O_0019 = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001;
                if (O_0016.O_0007(this.f756O_0012, this.f757O_0014)) {
                    O_0004(this.f756O_0012, this.f757O_0014);
                } else {
                    this.f759O_0004.O_0006(this);
                }
                O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002 = this.f767O_0019;
                if (o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002 == O_0008.RUNNING || o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002 == o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001) {
                    O_0005 o_0005 = this.f750O_0006;
                    if (o_0005 == null || o_0005.O_0006(this)) {
                        this.f759O_0004.O_0009(O_0006());
                    }
                }
                if (f746O_0030) {
                    O_0008("finished run method in " + O_0012.O_0001(this.f765O_0018));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p_0038.O_0003
    public final boolean O_0012() {
        boolean z;
        synchronized (this.f749O_0003) {
            z = this.f767O_0019 == O_0008.COMPLETE;
        }
        return z;
    }

    public final void O_0014(O_0030 o_0030, p_0004.O_0001 o_0001, boolean z) {
        this.f748O_0002.O_0001();
        O_0030 o_00302 = null;
        try {
            synchronized (this.f749O_0003) {
                try {
                    this.f764O_0022 = null;
                    if (o_0030 == null) {
                        O_0010(new O_0041("Expected to receive a Resource<R> with an object of " + this.f754O_0010 + " inside, but instead got null."), 5);
                        return;
                    }
                    Object obj = o_0030.f362O_0003.get();
                    try {
                        if (obj != null && this.f754O_0010.isAssignableFrom(obj.getClass())) {
                            O_0005 o_0005 = this.f750O_0006;
                            if (o_0005 == null || o_0005.O_0010(this)) {
                                O_0013(o_0030, obj, o_0001);
                                return;
                            }
                            this.f763O_0017 = null;
                            this.f767O_0019 = O_0008.COMPLETE;
                            this.f766O_0021.getClass();
                            O_0025.O_0008(o_0030);
                            return;
                        }
                        this.f763O_0017 = null;
                        StringBuilder sb = new StringBuilder("Expected to receive an object of ");
                        sb.append(this.f754O_0010);
                        sb.append(" but instead got ");
                        sb.append(obj != null ? obj.getClass() : "");
                        sb.append("{");
                        sb.append(obj);
                        sb.append("} inside Resource{");
                        sb.append(o_0030);
                        sb.append("}.");
                        sb.append(obj != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
                        O_0010(new O_0041(sb.toString()), 5);
                        this.f766O_0021.getClass();
                        O_0025.O_0008(o_0030);
                    } catch (Throwable th) {
                        o_00302 = o_0030;
                        th = th;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        } catch (Throwable th3) {
            if (o_00302 != null) {
                this.f766O_0021.getClass();
                O_0025.O_0008(o_00302);
            }
            throw th3;
        }
    }

    public final void O_0013(O_0030 o_0030, Object obj, p_0004.O_0001 o_0001) {
        O_0005();
        this.f767O_0019 = O_0008.COMPLETE;
        this.f763O_0017 = o_0030;
        if (this.f752O_0009.f2850O_0007 <= 3) {
            Log.d("Glide", "Finished loading " + obj.getClass().getSimpleName() + " from " + o_0001 + " for " + this.f753O_0008 + " with size [" + this.O_0040 + "x" + this.f771O_0026 + "] in " + O_0012.O_0001(this.f765O_0018) + " ms");
        }
        O_0005 o_0005 = this.f750O_0006;
        if (o_0005 != null) {
            o_0005.O_0008(this);
        }
        this.f772O_0028 = true;
        try {
            ArrayList<p_0056.O_0003> arrayList = this.f760O_0011;
            if (arrayList != null) {
                for (p_0056.O_0003 o_0003 : arrayList) {
                    o_0003.getClass();
                    Bitmap bitmap = (Bitmap) obj;
                    if (O_0018.O_0004().O_0026()) {
                        HashMap map = p_0023.O_0016.f1429O_0002;
                        String str = o_0003.f1599O_0001;
                        if (!map.containsKey(str)) {
                            p_0047.O_0001.O_0007(new p_0056.O_0002(Bitmap.createBitmap(bitmap), str, 0));
                        }
                    }
                }
            }
            this.f761O_0015.getClass();
            this.f759O_0004.O_0003(obj);
        } finally {
            this.f772O_0028 = false;
        }
    }

    public final void O_0004(int i, int i2) throws Throwable {
        Object obj;
        int iRound = i;
        this.f748O_0002.O_0001();
        Object obj2 = this.f749O_0003;
        synchronized (obj2) {
            try {
                try {
                    boolean z = f746O_0030;
                    if (z) {
                        O_0008("Got onSizeReady in " + O_0012.O_0001(this.f765O_0018));
                    }
                    if (this.f767O_0019 == O_0008.WAITING_FOR_SIZE) {
                        O_0008 o_0008 = O_0008.RUNNING;
                        this.f767O_0019 = o_0008;
                        this.f755O_0007.getClass();
                        if (iRound != Integer.MIN_VALUE) {
                            iRound = Math.round(iRound * 1.0f);
                        }
                        this.O_0040 = iRound;
                        this.f771O_0026 = i2 == Integer.MIN_VALUE ? i2 : Math.round(1.0f * i2);
                        if (z) {
                            O_0008("finished setup for calling load in " + O_0012.O_0001(this.f765O_0018));
                        }
                        O_0025 o_0025 = this.f766O_0021;
                        com.bumptech.glide.O_0005 o_0005 = this.f752O_0009;
                        Object obj3 = this.f753O_0008;
                        O_0001 o_0001 = this.f755O_0007;
                        try {
                            obj = obj2;
                            try {
                                this.f764O_0022 = o_0025.O_0001(o_0005, obj3, o_0001.f729O_0014, this.O_0040, this.f771O_0026, o_0001.f733O_0015, this.f754O_0010, this.f758O_0013, o_0001.f720O_0002, o_0001.f732O_0011, o_0001.f730O_0013, o_0001.f736O_0022, o_0001.f731O_0004, o_0001.f726O_0010, o_0001.f737O_0018, this, this.f762O_0016);
                                if (this.f767O_0019 != o_0008) {
                                    this.f764O_0022 = null;
                                }
                                if (z) {
                                    O_0008("finished onSizeReady in " + O_0012.O_0001(this.f765O_0018));
                                }
                            } catch (Throwable th) {
                                th = th;
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            obj = obj2;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    obj = obj2;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }

    @Override // p_0038.O_0003
    public final void clear() {
        synchronized (this.f749O_0003) {
            try {
                if (this.f772O_0028) {
                    throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
                }
                this.f748O_0002.O_0001();
                O_0008 o_0008 = this.f767O_0019;
                O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 = O_0008.CLEARED;
                if (o_0008 == o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001) {
                    return;
                }
                O_0002();
                O_0030 o_0030 = this.f763O_0017;
                if (o_0030 != null) {
                    this.f763O_0017 = null;
                } else {
                    o_0030 = null;
                }
                O_0005 o_0005 = this.f750O_0006;
                if (o_0005 == null || o_0005.O_0005(this)) {
                    this.f759O_0004.O_0010(O_0006());
                }
                this.f767O_0019 = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001;
                if (o_0030 != null) {
                    this.f766O_0021.getClass();
                    O_0025.O_0008(o_0030);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p_0038.O_0003
    public final boolean isRunning() {
        boolean z;
        synchronized (this.f749O_0003) {
            try {
                O_0008 o_0008 = this.f767O_0019;
                z = o_0008 == O_0008.RUNNING || o_0008 == O_0008.WAITING_FOR_SIZE;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // p_0038.O_0003
    public final void pause() {
        synchronized (this.f749O_0003) {
            try {
                if (isRunning()) {
                    clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String toString() {
        Object obj;
        Class cls;
        synchronized (this.f749O_0003) {
            obj = this.f753O_0008;
            cls = this.f754O_0010;
        }
        return super.toString() + "[model=" + obj + ", transcodeClass=" + cls + "]";
    }
}
