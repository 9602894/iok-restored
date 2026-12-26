package p_0017;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class O_0009 {

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public static final int f454O_0005;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final Context f455O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final ActivityManager f456O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final p_0050.O_0001 f457O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final float f458O_0006;

    static {
        f454O_0005 = Build.VERSION.SDK_INT < 26 ? 4 : 1;
    }

    public O_0009(Context context) {
        this.f458O_0006 = f454O_0005;
        this.f455O_0001 = context;
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        this.f456O_0002 = activityManager;
        this.f457O_0003 = new p_0050.O_0001(context.getResources().getDisplayMetrics(), 2);
        if (Build.VERSION.SDK_INT < 26 || !activityManager.isLowRamDevice()) {
            return;
        }
        this.f458O_0006 = 0.0f;
    }
}
