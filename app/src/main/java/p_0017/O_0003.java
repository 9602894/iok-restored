package p_0017;

import p_0004.O_0013;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class O_0003 implements O_0001 {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final File f447O_0002;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public p_0014.O_0005 f450O_0005;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final p_0007.O_0009 f449O_0006 = new p_0007.O_0009(4);

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final long f448O_0003 = 262144000;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final O_0007 f446O_0001 = new O_0007();

    public O_0003(File file) {
        this.f447O_0002 = file;
    }

    public final synchronized p_0014.O_0005 O_0001() {
        try {
            if (this.f450O_0005 == null) {
                this.f450O_0005 = p_0014.O_0005.O_0010(this.f447O_0002, this.f448O_0003);
            }
        } catch (Throwable th) {
            try { throw th; } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        }
        return this.f450O_0005;
    }

    @Override // p_0017.O_0001
    public final File O_0009(p_0004.O_0010 o_0010) {
        String strO_0002 = this.f446O_0001.O_0002(o_0010);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Log.v("DiskLruCacheWrapper", "Get: Obtained: " + strO_0002 + " for for Key: " + o_0010);
        }
        try {
            p_0042.O_0001 o_0001O_0009 = O_0001().O_0009(strO_0002);
            if (o_0001O_0009 != null) {
                return ((File[]) o_0001O_0009.f1055O_0002)[0];
            }
            return null;
        } catch (Exception e) {
            if (!Log.isLoggable("DiskLruCacheWrapper", 5)) {
                return null;
            }
            Log.w("DiskLruCacheWrapper", "Unable to get from disk cache", e);
            return null;
        }
    }

    @Override // p_0017.O_0001
    public final void O_0013(p_0004.O_0010 o_0010, p_0015.O_0008 o_0008) {
        O_0002 o_0002O_0008;
        String strO_0002 = this.f446O_0001.O_0002(o_0010);
        p_0007.O_0009 o_0009 = this.f449O_0006;
        synchronized (o_0009) {
            try {
                o_0002O_0008 = (O_0002) ((HashMap) o_0009.f82O_0002).get(strO_0002);
                if (o_0002O_0008 == null) {
                    o_0002O_0008 = ((p_0050.O_0001) o_0009.f83O_0003).O_0008();
                    ((HashMap) o_0009.f82O_0002).put(strO_0002, o_0002O_0008);
                }
                o_0002O_0008.f445O_0002++;
            } catch (Throwable th) {
                throw th;
            }
        }
        o_0002O_0008.f444O_0001.lock();
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Log.v("DiskLruCacheWrapper", "Put: Obtained: " + strO_0002 + " for for Key: " + o_0010);
            }
            try {
                p_0014.O_0005 o_0005O_0001 = O_0001();
                if (o_0005O_0001.O_0009(strO_0002) != null) {
                    this.f449O_0006.O_0025(strO_0002);
                    return;
                }
                p_0014.O_0003 o_0003O_0006 = o_0005O_0001.O_0006(strO_0002);
                if (o_0003O_0006 == null) {
                    throw new IllegalStateException("Had two simultaneous puts for: ".concat(strO_0002));
                }
                try {
                    if (((p_0004.O_0006) o_0008.f232O_0002).O_0012(o_0008.f233O_0003, o_0003O_0006.O_0006(), (O_0013) o_0008.f234O_0006)) {
                        p_0014.O_0005.O_0001((p_0014.O_0005) o_0003O_0006.f111O_0006, o_0003O_0006, true);
                        o_0003O_0006.f108O_0001 = true;
                    }
                    if (!o_0003O_0006.f108O_0001) {
                        try {
                            o_0003O_0006.O_0003();
                        } catch (Exception unused) {
                        }
                    }
                    this.f449O_0006.O_0025(strO_0002);
                } catch (Throwable th2) {
                    if (!o_0003O_0006.f108O_0001) {
                        try {
                            o_0003O_0006.O_0003();
                        } catch (Exception unused2) {
                        }
                    }
                    throw th2;
                }
            } catch (IOException e) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to put to disk cache", e);
                }
            }
        } catch (Throwable th3) {
            this.f449O_0006.O_0025(strO_0002);
            try { throw th3; } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        }
    }
}
