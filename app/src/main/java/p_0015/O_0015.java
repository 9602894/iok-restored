package p_0015;

import android.os.Build;
import android.os.SystemClock;
import android.util.Log;
import androidx.collection.SimpleArrayMap;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class O_0015 implements O_0010, Runnable, Comparable, p_0035.O_0005 {

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final O_0020 f264O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final p_0035.O_0006 f265O_0005;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public com.bumptech.glide.O_0005 f268O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public p_0004.O_0010 f269O_0007;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public com.bumptech.glide.O_0008 f270O_0012;

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public O_0029 f271O_0014;

    /* JADX INFO: renamed from: O_0013, reason: collision with root package name */
    public int f272O_0013;

    /* JADX INFO: renamed from: O_0004, reason: collision with root package name */
    public int f273O_0004;

    /* JADX INFO: renamed from: O_0011, reason: collision with root package name */
    public O_0017 f274O_0011;

    /* JADX INFO: renamed from: O_0015, reason: collision with root package name */
    public p_0004.O_0013 f275O_0015;

    /* JADX INFO: renamed from: O_0016, reason: collision with root package name */
    public O_0028 f276O_0016;

    /* JADX INFO: renamed from: O_0017, reason: collision with root package name */
    public int f277O_0017;

    /* JADX INFO: renamed from: O_0022, reason: collision with root package name */
    public O_0011 f278O_0022;

    /* JADX INFO: renamed from: O_0018, reason: collision with root package name */
    public O_0004 f279O_0018;

    /* JADX INFO: renamed from: O_0021, reason: collision with root package name */
    public long f280O_0021;

    /* JADX INFO: renamed from: O_0019, reason: collision with root package name */
    public Object f281O_0019;

    /* JADX INFO: renamed from: O_0020, reason: collision with root package name */
    public Thread f282O_0020;

    /* JADX INFO: renamed from: O_0025, reason: collision with root package name */
    public p_0004.O_0010 f283O_0025;

    /* JADX INFO: renamed from: O_0031, reason: collision with root package name */
    public p_0004.O_0010 f284O_0031;
    public Object O_0040;

    /* JADX INFO: renamed from: O_0026, reason: collision with root package name */
    public p_0004.O_0001 f285O_0026;

    /* JADX INFO: renamed from: O_0028, reason: collision with root package name */
    public com.bumptech.glide.load.data.O_0005 f286O_0028;
    public volatile O_0007 O_0029;

    /* JADX INFO: renamed from: O_0030, reason: collision with root package name */
    public volatile boolean f287O_0030;

    /* JADX INFO: renamed from: O_0038, reason: collision with root package name */
    public volatile boolean f288O_0038;

    /* JADX INFO: renamed from: O_0041, reason: collision with root package name */
    public boolean f289O_0041;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final O_0012 f261O_0001 = new O_0012();

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final ArrayList f262O_0002 = new ArrayList();

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final p_0035.O_0010 f263O_0003 = new p_0035.O_0010();

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final O_0008 f266O_0009 = new O_0008(1, false);

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public final O_0013 f267O_0008 = new O_0013();

    public O_0015(O_0020 o_0020, p_0035.O_0006 o_0006) {
        this.f264O_0006 = o_0020;
        this.f265O_0005 = o_0006;
    }

    @Override // p_0015.O_0010
    public final void O_0001(p_0004.O_0010 o_0010, Exception exc, com.bumptech.glide.load.data.O_0005 o_0005, p_0004.O_0001 o_0001) {
        o_0005.O_0002();
        O_0041 o_0041 = new O_0041("Fetching data failed", exc);
        o_0041.setLoggingDetails(o_0010, o_0001, o_0005.O_0001());
        this.f262O_0002.add(o_0041);
        if (Thread.currentThread() != this.f282O_0020) {
            O_0015(O_0004.SWITCH_TO_SOURCE_SERVICE);
        } else {
            O_0016();
        }
    }

    @Override // p_0035.O_0005
    public final p_0035.O_0010 O_0002() {
        return this.f263O_0003;
    }

    @Override // p_0015.O_0010
    public final void O_0003(p_0004.O_0010 o_0010, Object obj, com.bumptech.glide.load.data.O_0005 o_0005, p_0004.O_0001 o_0001, p_0004.O_0010 o_00102) {
        this.f283O_0025 = o_0010;
        this.O_0040 = obj;
        this.f286O_0028 = o_0005;
        this.f285O_0026 = o_0001;
        this.f284O_0031 = o_00102;
        this.f289O_0041 = o_0010 != this.f261O_0001.O_0001().get(0);
        if (Thread.currentThread() != this.f282O_0020) {
            O_0015(O_0004.DECODE_DATA);
        } else {
            O_0009();
        }
    }

    public final O_0035 O_0006(com.bumptech.glide.load.data.O_0005 o_0005, Object obj, p_0004.O_0001 o_0001) {
        if (obj == null) {
            o_0005.O_0002();
            return null;
        }
        try {
            int i = p_0032.O_0012.f820O_0002;
            long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            O_0035 o_0035O_0005 = O_0005(obj, o_0001);
            if (Log.isLoggable("DecodeJob", 2)) {
                O_0007(jElapsedRealtimeNanos, "Decoded result " + o_0035O_0005, null);
            }
            return o_0035O_0005;
        } finally {
            o_0005.O_0002();
        }
    }

    public final O_0035 O_0005(Object obj, p_0004.O_0001 o_0001) {
        Class<?> cls = obj.getClass();
        O_0012 o_0012 = this.f261O_0001;
        O_0043 o_0043O_0003 = o_0012.O_0003(cls);
        p_0004.O_0013 o_0013 = this.f275O_0015;
        if (Build.VERSION.SDK_INT >= 26) {
            boolean z = o_0001 == p_0004.O_0001.RESOURCE_DISK_CACHE || o_0012.f252O_0022;
            p_0004.O_0014 o_0014 = p_0020.O_0022.f607O_0007;
            Boolean bool = (Boolean) o_0013.O_0003(o_0014);
            if (bool == null || (bool.booleanValue() && !z)) {
                o_0013 = new p_0004.O_0013();
                p_0032.O_0006 o_0006 = this.f275O_0015.f201O_0002;
                p_0032.O_0006 o_00062 = o_0013.f201O_0002;
                o_00062.putAll((SimpleArrayMap) o_0006);
                o_00062.put(o_0014, Boolean.valueOf(z));
            }
        }
        p_0004.O_0013 o_00132 = o_0013;
        com.bumptech.glide.load.data.O_0008 o_0008O_0010 = this.f268O_0010.O_0002().O_0010(obj);
        try {
            return o_0043O_0003.O_0001(this.f272O_0013, this.f273O_0004, new p_0007.O_0009((O_0010) this, (Object) o_0001, 1), o_00132, o_0008O_0010);
        } finally {
            o_0008O_0010.O_0002();
        }
    }

    public final void O_0009() {
        O_0035 o_0035O_0006;
        if (Log.isLoggable("DecodeJob", 2)) {
            O_0007(this.f280O_0021, "Retrieved data", "data: " + this.O_0040 + ", cache key: " + this.f283O_0025 + ", fetcher: " + this.f286O_0028);
        }
        O_0032 o_0032 = null;
        try {
            o_0035O_0006 = O_0006(this.f286O_0028, this.O_0040, this.f285O_0026);
        } catch (Exception e) {
            ((O_0041) e).setLoggingDetails(this.f284O_0031, this.f285O_0026);
            this.f262O_0002.add(e);
            o_0035O_0006 = null;
        }
        if (o_0035O_0006 == null) {
            O_0016();
            return;
        }
        p_0004.O_0001 o_0001 = this.f285O_0026;
        boolean z = this.f289O_0041;
        if (o_0035O_0006 instanceof O_0055) {
            ((O_0055) o_0035O_0006).initialize();
        }
        boolean z2 = true;
        if (((O_0032) this.f266O_0009.f234O_0006) != null) {
            o_0032 = (O_0032) O_0032.f373O_0005.acquire();
            o_0032.f377O_0006 = false;
            o_0032.f376O_0003 = true;
            o_0032.f375O_0002 = o_0035O_0006;
            o_0035O_0006 = o_0032;
        }
        O_0022();
        O_0028 o_0028 = this.f276O_0016;
        synchronized (o_0028) {
            o_0028.f342O_0011 = o_0035O_0006;
            o_0028.f343O_0015 = o_0001;
            o_0028.f350O_0020 = z;
        }
        o_0028.O_0010();
        this.f278O_0022 = O_0011.ENCODE;
        try {
            O_0008 o_0008 = this.f266O_0009;
            if (((O_0032) o_0008.f234O_0006) == null) {
                z2 = false;
            }
            if (z2) {
                O_0020 o_0020 = this.f264O_0006;
                p_0004.O_0013 o_0013 = this.f275O_0015;
                o_0008.getClass();
                try {
                    o_0020.O_0001().O_0013((p_0004.O_0010) o_0008.f232O_0002, new O_0008((p_0004.O_0015) o_0008.f233O_0003, 0, (O_0032) o_0008.f234O_0006, o_0013));
                    ((O_0032) o_0008.f234O_0006).O_0003();
                } catch (Throwable th) {
                    ((O_0032) o_0008.f234O_0006).O_0003();
                    throw th;
                }
            }
            if (o_0032 != null) {
                o_0032.O_0003();
            }
            O_0014();
        } catch (Throwable th2) {
            if (o_0032 != null) {
                o_0032.O_0003();
            }
            throw th2;
        }
    }

    public final O_0007 O_0008() {
        int i = O_0014.f254O_0002[this.f278O_0022.ordinal()];
        O_0012 o_0012 = this.f261O_0001;
        if (i == 1) {
            return new O_0053(o_0012, this);
        }
        if (i == 2) {
            return new O_0005(o_0012.O_0001(), o_0012, this);
        }
        if (i == 3) {
            return new O_0045(o_0012, this);
        }
        if (i == 4) {
            return null;
        }
        throw new IllegalStateException("Unrecognized stage: " + this.f278O_0022);
    }

    public final O_0011 O_0010(O_0011 o_0011) {
        boolean z;
        boolean z2;
        int i = O_0014.f254O_0002[o_0011.ordinal()];
        if (i == 1) {
            switch (this.f274O_0011.f298O_0001) {
                case 0:
                    z = false;
                    break;
                case 1:
                default:
                    z = true;
                    break;
            }
            return z ? O_0011.DATA_CACHE : O_0010(O_0011.DATA_CACHE);
        }
        if (i == 2) {
            return O_0011.SOURCE;
        }
        if (i == 3 || i == 4) {
            return O_0011.FINISHED;
        }
        if (i != 5) {
            throw new IllegalArgumentException("Unrecognized stage: " + o_0011);
        }
        switch (this.f274O_0011.f298O_0001) {
            case 0:
            case 1:
                z2 = false;
                break;
            default:
                z2 = true;
                break;
        }
        return z2 ? O_0011.RESOURCE_CACHE : O_0010(O_0011.RESOURCE_CACHE);
    }

    public final void O_0007(long j, String str, String str2) {
        StringBuilder sbO_0025 = p_0008.O_0001.O_0025(str, " in ");
        sbO_0025.append(p_0032.O_0012.O_0001(j));
        sbO_0025.append(", load key: ");
        sbO_0025.append(this.f271O_0014);
        sbO_0025.append(str2 != null ? ", ".concat(str2) : "");
        sbO_0025.append(", thread: ");
        sbO_0025.append(Thread.currentThread().getName());
        Log.v("DecodeJob", sbO_0025.toString());
    }

    public final void O_0012() {
        O_0022();
        O_0041 o_0041 = new O_0041("Failed to load resource", new ArrayList(this.f262O_0002));
        O_0028 o_0028 = this.f276O_0016;
        synchronized (o_0028) {
            o_0028.f345O_0017 = o_0041;
        }
        o_0028.O_0008();
        O_0013();
    }

    public final void O_0014() {
        boolean zO_0001;
        O_0013 o_0013 = this.f267O_0008;
        synchronized (o_0013) {
            o_0013.f257O_0002 = true;
            zO_0001 = o_0013.O_0001();
        }
        if (zO_0001) {
            O_0011();
        }
    }

    public final void O_0013() {
        boolean zO_0001;
        O_0013 o_0013 = this.f267O_0008;
        synchronized (o_0013) {
            o_0013.f258O_0003 = true;
            zO_0001 = o_0013.O_0001();
        }
        if (zO_0001) {
            O_0011();
        }
    }

    public final void O_0004() {
        boolean zO_0001;
        O_0013 o_0013 = this.f267O_0008;
        synchronized (o_0013) {
            o_0013.f256O_0001 = true;
            zO_0001 = o_0013.O_0001();
        }
        if (zO_0001) {
            O_0011();
        }
    }

    public final void O_0011() {
        O_0013 o_0013 = this.f267O_0008;
        synchronized (o_0013) {
            o_0013.f257O_0002 = false;
            o_0013.f256O_0001 = false;
            o_0013.f258O_0003 = false;
        }
        O_0008 o_0008 = this.f266O_0009;
        o_0008.f232O_0002 = null;
        o_0008.f233O_0003 = null;
        o_0008.f234O_0006 = null;
        O_0012 o_0012 = this.f261O_0001;
        o_0012.f237O_0003 = null;
        o_0012.f238O_0006 = null;
        o_0012.f248O_0011 = null;
        o_0012.f241O_0008 = null;
        o_0012.f245O_0014 = null;
        o_0012.f243O_0007 = null;
        o_0012.f249O_0015 = null;
        o_0012.f244O_0012 = null;
        o_0012.f250O_0016 = null;
        o_0012.f235O_0001.clear();
        o_0012.f246O_0013 = false;
        o_0012.f236O_0002.clear();
        o_0012.f247O_0004 = false;
        this.f287O_0030 = false;
        this.f268O_0010 = null;
        this.f269O_0007 = null;
        this.f275O_0015 = null;
        this.f270O_0012 = null;
        this.f271O_0014 = null;
        this.f276O_0016 = null;
        this.f278O_0022 = null;
        this.O_0029 = null;
        this.f282O_0020 = null;
        this.f283O_0025 = null;
        this.O_0040 = null;
        this.f285O_0026 = null;
        this.f286O_0028 = null;
        this.f280O_0021 = 0L;
        this.f288O_0038 = false;
        this.f262O_0002.clear();
        this.f265O_0005.release(this);
    }

    public final void O_0015(O_0004 o_0004) {
        this.f279O_0018 = o_0004;
        O_0028 o_0028 = this.f276O_0016;
        (o_0028.f341O_0004 ? o_0028.f337O_0007 : o_0028.f336O_0010).execute(this);
    }

    public final void O_0016() {
        this.f282O_0020 = Thread.currentThread();
        int i = p_0032.O_0012.f820O_0002;
        this.f280O_0021 = SystemClock.elapsedRealtimeNanos();
        boolean zO_0002 = false;
        while (!this.f288O_0038 && this.O_0029 != null && !(zO_0002 = this.O_0029.O_0002())) {
            this.f278O_0022 = O_0010(this.f278O_0022);
            this.O_0029 = O_0008();
            if (this.f278O_0022 == O_0011.SOURCE) {
                O_0015(O_0004.SWITCH_TO_SOURCE_SERVICE);
                return;
            }
        }
        if ((this.f278O_0022 == O_0011.FINISHED || this.f288O_0038) && !zO_0002) {
            O_0012();
        }
    }

    public final void O_0017() {
        int i = O_0014.f253O_0001[this.f279O_0018.ordinal()];
        if (i == 1) {
            this.f278O_0022 = O_0010(O_0011.INITIALIZE);
            this.O_0029 = O_0008();
            O_0016();
        } else if (i == 2) {
            O_0016();
        } else if (i == 3) {
            O_0009();
        } else {
            throw new IllegalStateException("Unrecognized run reason: " + this.f279O_0018);
        }
    }

    public final void O_0022() {
        Throwable th;
        this.f263O_0003.O_0001();
        if (!this.f287O_0030) {
            this.f287O_0030 = true;
            return;
        }
        if (this.f262O_0002.isEmpty()) {
            th = null;
        } else {
            ArrayList arrayList = this.f262O_0002;
            th = (Throwable) arrayList.get(arrayList.size() - 1);
        }
        throw new IllegalStateException("Already notified", th);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        O_0015 o_0015 = (O_0015) obj;
        int iOrdinal = this.f270O_0012.ordinal() - o_0015.f270O_0012.ordinal();
        return iOrdinal == 0 ? this.f277O_0017 - o_0015.f277O_0017 : iOrdinal;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.bumptech.glide.load.data.O_0005 o_0005 = this.f286O_0028;
        try {
            try {
                try {
                    if (this.f288O_0038) {
                        O_0012();
                        if (o_0005 != null) {
                            o_0005.O_0002();
                            return;
                        }
                        return;
                    }
                    O_0017();
                    if (o_0005 != null) {
                        o_0005.O_0002();
                    }
                } catch (O_0006 e) {
                    throw e;
                }
            } catch (Throwable th) {
                if (Log.isLoggable("DecodeJob", 3)) {
                    Log.d("DecodeJob", "DecodeJob threw unexpectedly, isCancelled: " + this.f288O_0038 + ", stage: " + this.f278O_0022, th);
                }
                if (this.f278O_0022 != O_0011.ENCODE) {
                    this.f262O_0002.add(th);
                    O_0012();
                }
                if (!this.f288O_0038) {
                    throw th;
                }
                throw th;
            }
        } catch (Throwable th2) {
            if (o_0005 != null) {
                o_0005.O_0002();
            }
            throw th2;
        }
    }
}
