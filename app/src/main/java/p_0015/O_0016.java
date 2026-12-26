package p_0015;

import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class O_0016 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final Class f290O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final List f291O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final p_0028.O_0002 f292O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final p_0035.O_0006 f293O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final String f294O_0005;

    public O_0016(Class cls, Class cls2, Class cls3, List list, p_0028.O_0002 o_0002, p_0035.O_0006 o_0006) {
        this.f290O_0001 = cls;
        this.f291O_0002 = list;
        this.f292O_0003 = o_0002;
        this.f293O_0006 = o_0006;
        this.f294O_0005 = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    public final O_0035 O_0001(int i, int i2, p_0007.O_0009 o_0009, p_0004.O_0013 o_0013, com.bumptech.glide.load.data.O_0008 o_0008) {
        O_0035 o_0035O_0002;
        p_0004.O_0016 o_0016;
        p_0004.O_0003 o_0003O_0001;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        Object o_00092;
        p_0035.O_0006 o_0006 = this.f293O_0006;
        List list = (List) o_0006.acquire();
        try {
            O_0035 o_0035O_00022 = O_0002(o_0008, i, i2, o_0013, list);
            o_0006.release(list);
            O_0015 o_0015 = (O_0015) o_0009.f83O_0003;
            o_0015.getClass();
            Class<?> cls = o_0035O_00022.get().getClass();
            p_0004.O_0001 o_0001 = p_0004.O_0001.RESOURCE_DISK_CACHE;
            p_0004.O_0001 o_00012 = (p_0004.O_0001) o_0009.f82O_0002;
            O_0012 o_0012 = o_0015.f261O_0001;
            p_0004.O_0015 o_0015O_0001 = null;
            if (o_00012 != o_0001) {
                p_0004.O_0016 o_0016O_0005 = o_0012.O_0005(cls);
                o_0035O_0002 = o_0016O_0005.O_0002(o_0015.f268O_0010, o_0035O_00022, o_0015.f272O_0013, o_0015.f273O_0004);
                o_0016 = o_0016O_0005;
            } else {
                o_0035O_0002 = o_0035O_00022;
                o_0016 = null;
            }
            if (!o_0035O_00022.equals(o_0035O_0002)) {
                o_0035O_00022.recycle();
            }
            if (o_0012.f237O_0003.O_0002().f2858O_0006.O_0001(o_0035O_0002.O_0001()) != null) {
                com.bumptech.glide.O_0004 o_0004O_0002 = o_0012.f237O_0003.O_0002();
                o_0004O_0002.getClass();
                o_0015O_0001 = o_0004O_0002.f2858O_0006.O_0001(o_0035O_0002.O_0001());
                if (o_0015O_0001 == null) {
                    throw new com.bumptech.glide.O_0014(o_0035O_0002.O_0001());
                }
                o_0003O_0001 = o_0015O_0001.O_0001(o_0015.f275O_0015);
            } else {
                o_0003O_0001 = p_0004.O_0003.NONE;
            }
            p_0004.O_0010 o_0010 = o_0015.f283O_0025;
            ArrayList arrayListO_0002 = o_0012.O_0002();
            int size = arrayListO_0002.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    z = false;
                    break;
                }
                if (((p_0018.O_0018) arrayListO_0002.get(i3)).f512O_0001.equals(o_0010)) {
                    z = true;
                    break;
                }
                i3++;
            }
            switch (o_0015.f274O_0011.f298O_0001) {
                default:
                    if (((!z && o_00012 == p_0004.O_0001.DATA_DISK_CACHE) || o_00012 == p_0004.O_0001.LOCAL) && o_0003O_0001 == p_0004.O_0003.TRANSFORMED) {
                        z2 = true;
                        break;
                    }
                case 0:
                case 1:
                    z2 = false;
                    break;
            }
            if (z2) {
                if (o_0015O_0001 == null) {
                    throw new com.bumptech.glide.O_0014(o_0035O_0002.get().getClass());
                }
                int i4 = O_0014.f255O_0003[o_0003O_0001.ordinal()];
                if (i4 == 1) {
                    z3 = true;
                    z4 = false;
                    o_00092 = new O_0009(o_0015.f283O_0025, o_0015.f269O_0007);
                } else {
                    if (i4 != 2) {
                        throw new IllegalArgumentException("Unknown strategy: " + o_0003O_0001);
                    }
                    z3 = true;
                    o_00092 = new O_0050(o_0012.f237O_0003.f2842O_0001, o_0015.f283O_0025, o_0015.f269O_0007, o_0015.f272O_0013, o_0015.f273O_0004, o_0016, cls, o_0015.f275O_0015);
                    z4 = false;
                }
                O_0032 o_0032 = (O_0032) O_0032.f373O_0005.acquire();
                o_0032.f377O_0006 = z4;
                o_0032.f376O_0003 = z3;
                o_0032.f375O_0002 = o_0035O_0002;
                O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 = o_0015.f266O_0009;
                o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001.f232O_0002 = o_00092;
                o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001.f233O_0003 = o_0015O_0001;
                o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001.f234O_0006 = o_0032;
                o_0035O_0002 = o_0032;
            }
            return this.f292O_0003.O_0007(o_0035O_0002, o_0013);
        } catch (Throwable th) {
            o_0006.release(list);
            try { throw th; } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        }
    }

    public final O_0035 O_0002(com.bumptech.glide.load.data.O_0008 o_0008, int i, int i2, p_0004.O_0013 o_0013, List list) throws O_0041 {
        List list2 = this.f291O_0002;
        int size = list2.size();
        O_0035 o_0035O_0002 = null;
        for (int i3 = 0; i3 < size; i3++) {
            p_0004.O_0011 o_0011 = (p_0004.O_0011) list2.get(i3);
            try {
                if (o_0011.O_0001(o_0008.O_0006(), o_0013)) {
                    o_0035O_0002 = o_0011.O_0002(o_0008.O_0006(), i, i2, o_0013);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Log.v("DecodePath", "Failed to decode data for " + o_0011, e);
                }
                list.add(e);
            }
            if (o_0035O_0002 != null) {
                break;
            }
        }
        if (o_0035O_0002 != null) {
            return o_0035O_0002;
        }
        throw new O_0041(this.f294O_0005, new ArrayList(list));
    }

    public final String toString() {
        return "DecodePath{ dataClass=" + this.f290O_0001 + ", decoders=" + this.f291O_0002 + ", transcoder=" + this.f292O_0003 + '}';
    }
}
