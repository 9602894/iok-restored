package p_0017;

import android.app.ActivityManager;
import android.content.Context;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class O_0008 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final int f459O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final int f460O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final int f461O_0003;

    public O_0008(O_0009 o_0009) {
        Context context = o_0009.f455O_0001;
        ActivityManager activityManager = o_0009.f456O_0002;
        int i = activityManager.isLowRamDevice() ? 2097152 : 4194304;
        this.f461O_0003 = i;
        int iRound = Math.round(activityManager.getMemoryClass() * 1048576 * (activityManager.isLowRamDevice() ? 0.33f : 0.4f));
        DisplayMetrics displayMetrics = (DisplayMetrics) o_0009.f457O_0003.f841O_0002;
        float f = displayMetrics.widthPixels * displayMetrics.heightPixels * 4;
        float f2 = o_0009.f458O_0006;
        int iRound2 = Math.round(f * f2);
        int iRound3 = Math.round(f * 2.0f);
        int i2 = iRound - i;
        int i3 = iRound3 + iRound2;
        if (i3 <= i2) {
            this.f460O_0002 = iRound3;
            this.f459O_0001 = iRound2;
        } else {
            float f3 = i2 / (f2 + 2.0f);
            this.f460O_0002 = Math.round(2.0f * f3);
            this.f459O_0001 = Math.round(f3 * f2);
        }
        if (Log.isLoggable("MemorySizeCalculator", 3)) {
            StringBuilder sb = new StringBuilder("Calculation complete, Calculated memory cache size: ");
            sb.append(Formatter.formatFileSize(context, this.f460O_0002));
            sb.append(", pool size: ");
            sb.append(Formatter.formatFileSize(context, this.f459O_0001));
            sb.append(", byte array size: ");
            sb.append(Formatter.formatFileSize(context, i));
            sb.append(", memory class limited? ");
            sb.append(i3 > iRound);
            sb.append(", max size: ");
            sb.append(Formatter.formatFileSize(context, iRound));
            sb.append(", memoryClass: ");
            sb.append(activityManager.getMemoryClass());
            sb.append(", isLowMemoryDevice: ");
            sb.append(activityManager.isLowRamDevice());
            Log.d("MemorySizeCalculator", sb.toString());
        }
    }
}
