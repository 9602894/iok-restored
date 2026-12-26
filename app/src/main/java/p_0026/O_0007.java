package p_0026;

import p_0004.O_0016;
import p_0015.O_0017;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import com.bumptech.glide.O_0015;
import com.bumptech.glide.O_0022;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class O_0007 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final p_0013.O_0006 f680O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final Handler f681O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final ArrayList f682O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final O_0022 f683O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final p_0016.O_0002 f684O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public boolean f685O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public boolean f686O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public O_0015 f687O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public O_0005 f688O_0007;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public boolean f689O_0012;

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public O_0005 f690O_0014;

    /* JADX INFO: renamed from: O_0013, reason: collision with root package name */
    public Bitmap f691O_0013;

    /* JADX INFO: renamed from: O_0004, reason: collision with root package name */
    public O_0005 f692O_0004;

    /* JADX INFO: renamed from: O_0011, reason: collision with root package name */
    public int f693O_0011;

    /* JADX INFO: renamed from: O_0015, reason: collision with root package name */
    public int f694O_0015;

    /* JADX INFO: renamed from: O_0016, reason: collision with root package name */
    public int f695O_0016;

    public O_0007(com.bumptech.glide.O_0002 o_0002, p_0013.O_0006 o_0006, int i, int i2, Bitmap bitmap) {
        p_0019.O_0006 o_00062 = p_0019.O_0006.f573O_0002;
        p_0016.O_0002 o_00022 = o_0002.f2832O_0001;
        com.bumptech.glide.O_0005 o_0005 = o_0002.f2834O_0003;
        O_0022 o_0022O_0005 = com.bumptech.glide.O_0002.O_0005(o_0005.getBaseContext());
        O_0022 o_0022O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = com.bumptech.glide.O_0002.O_0005(o_0005.getBaseContext());
        o_0022O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1.getClass();
        O_0015 o_0015O_0045 = new O_0015(o_0022O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1.f2880O_0001, o_0022O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1, Bitmap.class, o_0022O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1.f2881O_0002).O_0017(O_0022.f2879O_0014).O_0017(((p_0038.O_0009) ((p_0038.O_0009) ((p_0038.O_0009) new p_0038.O_0009().O_0021(O_0017.f295O_0002)).O_0061()).O_0035(true)).O_0029(i, i2));
        this.f682O_0003 = new ArrayList();
        this.f683O_0006 = o_0022O_0005;
        Handler handler = new Handler(Looper.getMainLooper(), new O_0008(this, 0));
        this.f684O_0005 = o_00022;
        this.f681O_0002 = handler;
        this.f687O_0010 = o_0015O_0045;
        this.f680O_0001 = o_0006;
        O_0003(o_00062, bitmap);
    }

    public final void O_0001() {
        int i;
        int i2;
        if (!this.f685O_0009 || this.f686O_0008) {
            return;
        }
        O_0005 o_0005 = this.f692O_0004;
        if (o_0005 != null) {
            this.f692O_0004 = null;
            O_0002(o_0005);
            return;
        }
        this.f686O_0008 = true;
        p_0013.O_0006 o_0006 = this.f680O_0001;
        p_0013.O_0002 o_0002 = o_0006.f176O_0013;
        int i3 = o_0002.f152O_0003;
        if (i3 <= 0 || (i2 = o_0006.f175O_0014) < 0) {
            i = 0;
        } else {
            i = (i2 < 0 || i2 >= i3) ? -1 : ((p_0013.O_0001) o_0002.f154O_0005.get(i2)).f147O_0007;
        }
        long jUptimeMillis = SystemClock.uptimeMillis() + ((long) i);
        int i4 = (o_0006.f175O_0014 + 1) % o_0006.f176O_0013.f152O_0003;
        o_0006.f175O_0014 = i4;
        this.f690O_0014 = new O_0005(this.f681O_0002, i4, jUptimeMillis);
        O_0015 o_0015O_0051 = this.f687O_0010.O_0017((p_0038.O_0009) new p_0038.O_0009().O_0032(new p_0043.O_0002(Double.valueOf(Math.random())))).O_0051(o_0006);
        o_0015O_0051.O_0070(this.f690O_0014, o_0015O_0051);
    }

    public final void O_0002(O_0005 o_0005) {
        this.f686O_0008 = false;
        boolean z = this.f689O_0012;
        Handler handler = this.f681O_0002;
        if (z) {
            handler.obtainMessage(2, o_0005).sendToTarget();
            return;
        }
        if (!this.f685O_0009) {
            this.f692O_0004 = o_0005;
            return;
        }
        if (o_0005.f677O_0008 != null) {
            Bitmap bitmap = this.f691O_0013;
            if (bitmap != null) {
                this.f684O_0005.O_0006(bitmap);
                this.f691O_0013 = null;
            }
            O_0005 o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = this.f688O_0007;
            this.f688O_0007 = o_0005;
            ArrayList arrayList = this.f682O_0003;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                O_0003 o_0003 = (O_0003) ((O_0009) arrayList.get(size));
                Object callback = o_0003.getCallback();
                while (callback instanceof Drawable) {
                    callback = ((Drawable) callback).getCallback();
                }
                if (callback == null) {
                    o_0003.stop();
                    o_0003.invalidateSelf();
                } else {
                    o_0003.invalidateSelf();
                    O_0007 o_0007 = o_0003.f662O_0001.f661O_0001;
                    O_0005 o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo2 = o_0007.f688O_0007;
                    if ((o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo2 != null ? o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo2.f675O_0005 : -1) == o_0007.f680O_0001.f176O_0013.f152O_0003 - 1) {
                        o_0003.f667O_0009++;
                    }
                    int i = o_0003.f668O_0008;
                    if (i != -1 && o_0003.f667O_0009 >= i) {
                        ArrayList arrayList2 = o_0003.f672O_0014;
                        if (arrayList2 != null) {
                            int size2 = arrayList2.size();
                            for (int i2 = 0; i2 < size2; i2++) {
                                ((Animatable2Compat.AnimationCallback) o_0003.f672O_0014.get(i2)).onAnimationEnd(o_0003);
                            }
                        }
                        o_0003.stop();
                    }
                }
            }
            if (o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 != null) {
                handler.obtainMessage(2, o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1).sendToTarget();
            }
        }
        O_0001();
    }

    public final void O_0003(O_0016 o_0016, Bitmap bitmap) {
        p_0032.O_0010.O_0003(o_0016, "Argument must not be null");
        p_0032.O_0010.O_0003(bitmap, "Argument must not be null");
        this.f691O_0013 = bitmap;
        this.f687O_0010 = this.f687O_0010.O_0017(new p_0038.O_0009().O_0053(o_0016, true));
        this.f693O_0011 = p_0032.O_0016.O_0003(bitmap);
        this.f694O_0015 = bitmap.getWidth();
        this.f695O_0016 = bitmap.getHeight();
    }

    @VisibleForTesting
    public void setOnEveryFrameReadyListener(@Nullable O_0010 o_0010) {
    }
}
