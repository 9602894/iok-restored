package p_0015;

import android.os.SystemClock;
import android.util.Log;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class O_0025 {

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public static final boolean f313O_0010 = Log.isLoggable("Engine", 2);

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final p_0080.O_0010 f314O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final p_0004.O_0007 f315O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final p_0017.O_0005 f316O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final O_0019 f317O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final O_0083 f318O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final O_0018 f319O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public final p_0007.O_0005 f320O_0008;

    public O_0025(p_0017.O_0005 o_0005, p_0080.O_0010 o_0010, p_0022.O_0005 o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1, p_0022.O_0005 o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo2, p_0022.O_0005 o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo3, p_0022.O_0005 o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo4) {
        this.f316O_0003 = o_0005;
        O_0020 o_0020 = new O_0020(o_0010);
        p_0007.O_0005 o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo5 = new p_0007.O_0005(1);
        this.f320O_0008 = o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo5;
        synchronized (this) {
            synchronized (o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo5) {
                o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo5.f80O_0006 = this;
            }
        }
        this.f315O_0002 = new p_0004.O_0007(3);
        this.f314O_0001 = new p_0080.O_0010(1);
        this.f317O_0006 = new O_0019(o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1, o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo2, o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo3, o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo4, this, this);
        this.f319O_0009 = new O_0018(o_0020);
        this.f318O_0005 = new O_0083();
        o_0005.f453O_0006 = this;
    }

    public static void O_0006(String str, long j, O_0029 o_0029) {
        StringBuilder sbO_0025 = p_0008.O_0001.O_0025(str, " in ");
        sbO_0025.append(p_0032.O_0012.O_0001(j));
        sbO_0025.append("ms, key: ");
        sbO_0025.append(o_0029);
        Log.v("Engine", sbO_0025.toString());
    }

    public static void O_0008(O_0035 o_0035) {
        if (!(o_0035 instanceof O_0030)) {
            throw new IllegalArgumentException("Cannot release anything but an EngineResource");
        }
        ((O_0030) o_0035).O_0003();
    }

    public final O_0008 O_0001(com.bumptech.glide.O_0005 o_0005, Object obj, p_0004.O_0010 o_0010, int i, int i2, Class cls, Class cls2, com.bumptech.glide.O_0008 o_0008, O_0017 o_0017, p_0032.O_0006 o_0006, boolean z, boolean z2, p_0004.O_0013 o_0013, boolean z3, boolean z4, p_0038.O_0010 o_00102, p_0032.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001) {
        long jElapsedRealtimeNanos;
        if (f313O_0010) {
            int i3 = p_0032.O_0012.f820O_0002;
            jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        } else {
            jElapsedRealtimeNanos = 0;
        }
        long j = jElapsedRealtimeNanos;
        this.f315O_0002.getClass();
        O_0029 o_0029 = new O_0029(obj, o_0010, i, i2, o_0006, cls, cls2, o_0013);
        synchronized (this) {
            try {
                O_0030 o_0030O_0003 = O_0003(o_0029, z3, j);
                if (o_0030O_0003 == null) {
                    return O_0010(o_0005, obj, o_0010, i, i2, cls, cls2, o_0008, o_0017, o_0006, z, z2, o_0013, z3, z4, o_00102, o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001, o_0029, j);
                }
                o_00102.O_0014(o_0030O_0003, p_0004.O_0001.MEMORY_CACHE, false);
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final O_0030 O_0002(O_0029 o_0029) {
        O_0030 o_0030;
        Object obj;
        p_0017.O_0005 o_0005 = this.f316O_0003;
        synchronized (o_0005) {
            p_0032.O_0014 o_0014 = (p_0032.O_0014) o_0005.f823O_0001.remove(o_0029);
            o_0030 = null;
            if (o_0014 == null) {
                obj = null;
            } else {
                o_0005.f825O_0003 -= (long) o_0014.f822O_0002;
                obj = o_0014.f821O_0001;
            }
        }
        O_0035 o_0035 = (O_0035) obj;
        if (o_0035 != null) {
            o_0030 = o_0035 instanceof O_0030 ? (O_0030) o_0035 : new O_0030(o_0035, true, true, o_0029, this);
        }
        if (o_0030 != null) {
            o_0030.O_0002();
            this.f320O_0008.O_0002(o_0029, o_0030);
        }
        return o_0030;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final O_0030 O_0003(O_0029 o_0029, boolean z, long j) {
        O_0030 o_0030;
        if (!z) {
            return null;
        }
        p_0007.O_0005 o_0005 = this.f320O_0008;
        synchronized (o_0005) {
            O_0003 o_0003 = (O_0003) ((HashMap) o_0005.f78O_0002).get(o_0029);
            if (o_0003 == null) {
                o_0030 = null;
            } else {
                o_0030 = (O_0030) o_0003.get();
                if (o_0030 == null) {
                    o_0005.O_0003(o_0003);
                }
            }
        }
        if (o_0030 != null) {
            o_0030.O_0002();
        }
        if (o_0030 != null) {
            if (f313O_0010) {
                O_0006("Loaded resource from active resources", j, o_0029);
            }
            return o_0030;
        }
        O_0030 o_0030O_0002 = O_0002(o_0029);
        if (o_0030O_0002 == null) {
            return null;
        }
        if (f313O_0010) {
            O_0006("Loaded resource from cache", j, o_0029);
        }
        return o_0030O_0002;
    }

    public final synchronized void O_0005(O_0028 o_0028, O_0029 o_0029, O_0030 o_0030) {
        if (o_0030 != null) {
            try {
                if (o_0030.f360O_0001) {
                    this.f320O_0008.O_0002(o_0029, o_0030);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        p_0080.O_0010 o_0010 = this.f314O_0001;
        o_0010.getClass();
        o_0028.getClass();
        HashMap map = (HashMap) o_0010.f2103O_0002;
        if (o_0028.equals(map.get(o_0029))) {
            map.remove(o_0029);
        }
    }

    public final void O_0009(O_0029 o_0029, O_0030 o_0030) {
        p_0007.O_0005 o_0005 = this.f320O_0008;
        synchronized (o_0005) {
            O_0003 o_0003 = (O_0003) ((HashMap) o_0005.f78O_0002).remove(o_0029);
            if (o_0003 != null) {
                o_0003.f219O_0003 = null;
                o_0003.clear();
            }
        }
        if (o_0030.f360O_0001) {
        } else {
            this.f318O_0005.O_0001(o_0030, false);
        }
    }

    public final O_0008 O_0010(com.bumptech.glide.O_0005 o_0005, Object obj, p_0004.O_0010 o_0010, int i, int i2, Class cls, Class cls2, com.bumptech.glide.O_0008 o_0008, O_0017 o_0017, p_0032.O_0006 o_0006, boolean z, boolean z2, p_0004.O_0013 o_0013, boolean z3, boolean z4, p_0038.O_0010 o_00102, p_0032.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001, O_0029 o_0029, long j) {
        O_0028 o_0028 = (O_0028) ((HashMap) this.f314O_0001.f2103O_0002).get(o_0029);
        if (o_0028 != null) {
            o_0028.O_0001(o_00102, o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001);
            if (f313O_0010) {
                O_0006("Added to existing load", j, o_0029);
            }
            return new O_0008(this, o_00102, o_0028);
        }
        O_0028 o00000oo000ooOo0oO0ooOo000oo0Oo0o00000O1 = (O_0028) this.f317O_0006.f310O_0008.acquire();
        synchronized (o00000oo000ooOo0oO0ooOo000oo0Oo0o00000O1) {
            o00000oo000ooOo0oO0ooOo000oo0Oo0o00000O1.f339O_0014 = o_0029;
            o00000oo000ooOo0oO0ooOo000oo0Oo0o00000O1.f340O_0013 = z3;
            o00000oo000ooOo0oO0ooOo000oo0Oo0o00000O1.f341O_0004 = z4;
        }
        O_0018 o_0018 = this.f319O_0009;
        O_0015 o_0015 = (O_0015) o_0018.f301O_0002.acquire();
        int i3 = o_0018.f302O_0003;
        o_0018.f302O_0003 = i3 + 1;
        O_0012 o_0012 = o_0015.f261O_0001;
        o_0012.f237O_0003 = o_0005;
        o_0012.f238O_0006 = obj;
        o_0012.f248O_0011 = o_0010;
        o_0012.f239O_0005 = i;
        o_0012.f240O_0009 = i2;
        o_0012.f250O_0016 = o_0017;
        o_0012.f241O_0008 = cls;
        o_0012.f242O_0010 = o_0015.f264O_0006;
        o_0012.f245O_0014 = cls2;
        o_0012.f249O_0015 = o_0008;
        o_0012.f243O_0007 = o_0013;
        o_0012.f244O_0012 = o_0006;
        o_0012.f251O_0017 = z;
        o_0012.f252O_0022 = z2;
        o_0015.f268O_0010 = o_0005;
        o_0015.f269O_0007 = o_0010;
        o_0015.f270O_0012 = o_0008;
        o_0015.f271O_0014 = o_0029;
        o_0015.f272O_0013 = i;
        o_0015.f273O_0004 = i2;
        o_0015.f274O_0011 = o_0017;
        o_0015.f275O_0015 = o_0013;
        o_0015.f276O_0016 = o00000oo000ooOo0oO0ooOo000oo0Oo0o00000O1;
        o_0015.f277O_0017 = i3;
        o_0015.f279O_0018 = O_0004.INITIALIZE;
        o_0015.f281O_0019 = obj;
        p_0080.O_0010 o_00103 = this.f314O_0001;
        o_00103.getClass();
        ((HashMap) o_00103.f2103O_0002).put(o_0029, o00000oo000ooOo0oO0ooOo000oo0Oo0o00000O1);
        o00000oo000ooOo0oO0ooOo000oo0Oo0o00000O1.O_0001(o_00102, o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001);
        o00000oo000ooOo0oO0ooOo000oo0Oo0o00000O1.O_0014(o_0015);
        if (f313O_0010) {
            O_0006("Started new load", j, o_0029);
        }
        return new O_0008(this, o_00102, o00000oo000ooOo0oO0ooOo000oo0Oo0o00000O1);
    }
}
