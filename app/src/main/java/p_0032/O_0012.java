package p_0032;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public abstract class O_0012 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final double f819O_0001 = 1.0d / Math.pow(10.0d, 6.0d);

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final /* synthetic */ int f820O_0002 = 0;

    public static double O_0001(long j) {
        return (SystemClock.elapsedRealtimeNanos() - j) * f819O_0001;
    }
}
