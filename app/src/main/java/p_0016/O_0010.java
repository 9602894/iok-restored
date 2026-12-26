package p_0016;

import p_0032.O_0016;
import android.graphics.Bitmap;
import android.os.Build;
import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class O_0010 implements O_0002 {

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public static final Bitmap.Config f422O_0012 = Bitmap.Config.ARGB_8888;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final O_0013 f423O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final Set f424O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final p_0004.O_0007 f425O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final long f426O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public long f427O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public int f428O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public int f429O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public int f430O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public int f431O_0007;

    public O_0010(long j) {
        O_0013 o_0013 = new O_0013();
        HashSet hashSet = new HashSet(Arrays.asList(Bitmap.Config.values()));
        int i = Build.VERSION.SDK_INT;
        hashSet.add(null);
        if (i >= 26) {
            hashSet.remove(Bitmap.Config.HARDWARE);
        }
        Set setUnmodifiableSet = Collections.unmodifiableSet(hashSet);
        this.f426O_0006 = j;
        this.f423O_0001 = o_0013;
        this.f424O_0002 = setUnmodifiableSet;
        this.f425O_0003 = new p_0004.O_0007(6);
    }

    public final void O_0001() {
        Log.v("LruBitmapPool", "Hits=" + this.f428O_0009 + ", misses=" + this.f429O_0008 + ", puts=" + this.f430O_0010 + ", evictions=" + this.f431O_0007 + ", currentSize=" + this.f427O_0005 + ", maxSize=" + this.f426O_0006 + "\nStrategy=" + this.f423O_0001);
    }

    public final synchronized Bitmap O_0002(int i, int i2, Bitmap.Config config) {
        Bitmap bitmapO_0002;
        try {
            if (Build.VERSION.SDK_INT >= 26 && config == Bitmap.Config.HARDWARE) {
                throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
            }
            bitmapO_0002 = this.f423O_0001.O_0002(i, i2, config != null ? config : f422O_0012);
            if (bitmapO_0002 == null) {
                if (Log.isLoggable("LruBitmapPool", 3)) {
                    StringBuilder sb = new StringBuilder("Missing bitmap=");
                    this.f423O_0001.getClass();
                    sb.append(O_0013.O_0003(O_0016.O_0006(config) * i * i2, config));
                    Log.d("LruBitmapPool", sb.toString());
                }
                this.f429O_0008++;
            } else {
                this.f428O_0009++;
                long j = this.f427O_0005;
                this.f423O_0001.getClass();
                this.f427O_0005 = j - ((long) O_0016.O_0003(bitmapO_0002));
                this.f425O_0003.getClass();
                bitmapO_0002.setHasAlpha(true);
                bitmapO_0002.setPremultiplied(true);
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                StringBuilder sb2 = new StringBuilder("Get bitmap=");
                this.f423O_0001.getClass();
                sb2.append(O_0013.O_0003(O_0016.O_0006(config) * i * i2, config));
                Log.v("LruBitmapPool", sb2.toString());
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                O_0001();
            }
        } catch (Throwable th) {
            throw th;
        }
        return bitmapO_0002;
    }

    @Override // p_0016.O_0002
    public final Bitmap O_0003(int i, int i2, Bitmap.Config config) {
        Bitmap bitmapO_0002 = O_0002(i, i2, config);
        if (bitmapO_0002 != null) {
            return bitmapO_0002;
        }
        if (config == null) {
            config = f422O_0012;
        }
        return Bitmap.createBitmap(i, i2, config);
    }

    @Override // p_0016.O_0002
    public final synchronized void O_0006(Bitmap bitmap) {
        try {
            if (bitmap == null) {
                throw new NullPointerException("Bitmap must not be null");
            }
            if (bitmap.isRecycled()) {
                throw new IllegalStateException("Cannot pool recycled bitmap");
            }
            if (bitmap.isMutable()) {
                this.f423O_0001.getClass();
                if (O_0016.O_0003(bitmap) <= this.f426O_0006 && this.f424O_0002.contains(bitmap.getConfig())) {
                    this.f423O_0001.getClass();
                    int iO_0003 = O_0016.O_0003(bitmap);
                    this.f423O_0001.O_0005(bitmap);
                    this.f425O_0003.getClass();
                    this.f430O_0010++;
                    this.f427O_0005 += (long) iO_0003;
                    if (Log.isLoggable("LruBitmapPool", 2)) {
                        StringBuilder sb = new StringBuilder("Put bitmap in pool=");
                        this.f423O_0001.getClass();
                        sb.append(O_0013.O_0003(O_0016.O_0003(bitmap), bitmap.getConfig()));
                        Log.v("LruBitmapPool", sb.toString());
                    }
                    if (Log.isLoggable("LruBitmapPool", 2)) {
                        O_0001();
                    }
                    O_0005(this.f426O_0006);
                    return;
                }
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                StringBuilder sb2 = new StringBuilder("Reject bitmap from pool, bitmap: ");
                this.f423O_0001.getClass();
                sb2.append(O_0013.O_0003(O_0016.O_0003(bitmap), bitmap.getConfig()));
                sb2.append(", is mutable: ");
                sb2.append(bitmap.isMutable());
                sb2.append(", is allowed config: ");
                sb2.append(this.f424O_0002.contains(bitmap.getConfig()));
                Log.v("LruBitmapPool", sb2.toString());
            }
            bitmap.recycle();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void O_0005(long j) {
        while (this.f427O_0005 > j) {
            try {
                O_0013 o_0013 = this.f423O_0001;
                Bitmap bitmap = (Bitmap) o_0013.f442O_0002.O_0031();
                if (bitmap != null) {
                    o_0013.O_0001(Integer.valueOf(O_0016.O_0003(bitmap)), bitmap);
                }
                if (bitmap == null) {
                    if (Log.isLoggable("LruBitmapPool", 5)) {
                        Log.w("LruBitmapPool", "Size mismatch, resetting");
                        O_0001();
                    }
                    this.f427O_0005 = 0L;
                    return;
                }
                this.f425O_0003.getClass();
                long j2 = this.f427O_0005;
                this.f423O_0001.getClass();
                this.f427O_0005 = j2 - ((long) O_0016.O_0003(bitmap));
                this.f431O_0007++;
                if (Log.isLoggable("LruBitmapPool", 3)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Evicting bitmap=");
                    this.f423O_0001.getClass();
                    sb.append(O_0013.O_0003(O_0016.O_0003(bitmap), bitmap.getConfig()));
                    Log.d("LruBitmapPool", sb.toString());
                }
                if (Log.isLoggable("LruBitmapPool", 2)) {
                    O_0001();
                }
                bitmap.recycle();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p_0016.O_0002
    public final Bitmap O_0007(int i, int i2, Bitmap.Config config) {
        Bitmap bitmapO_0002 = O_0002(i, i2, config);
        if (bitmapO_0002 != null) {
            bitmapO_0002.eraseColor(0);
            return bitmapO_0002;
        }
        if (config == null) {
            config = f422O_0012;
        }
        return Bitmap.createBitmap(i, i2, config);
    }

    @Override // p_0016.O_0002
    public final void O_0004() {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "clearMemory");
        }
        O_0005(0L);
    }

    @Override // p_0016.O_0002
    public final void trimMemory(int i) {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "trimMemory, level=" + i);
        }
        if (i >= 40 || (Build.VERSION.SDK_INT >= 23 && i >= 20)) {
            O_0004();
        } else if (i >= 20 || i == 15) {
            O_0005(this.f426O_0006 / 2);
        }
    }
}
