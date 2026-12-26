package kotlinx.coroutines.scheduling;

import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0004 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final long f4191O_0001 = kotlinx.coroutines.internal.O_0001.O_0006("kotlinx.coroutines.scheduler.resolution.ns", SilenceSkippingAudioProcessor.DEFAULT_MINIMUM_SILENCE_DURATION_US, 1, Long.MAX_VALUE);

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final int f4192O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public static final int f4193O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public static final long f4194O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public static final O_0010 f4195O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public static final O_0014 f4196O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public static final O_0014 f4197O_0008;

    static {
        int i = kotlinx.coroutines.internal.O_0015.f4155O_0001;
        if (i < 2) {
            i = 2;
        }
        f4192O_0002 = kotlinx.coroutines.internal.O_0001.O_0005("kotlinx.coroutines.scheduler.core.pool.size", i, 1, 0, 8);
        f4193O_0003 = kotlinx.coroutines.internal.O_0001.O_0005("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 0, 2097150, 4);
        f4194O_0006 = TimeUnit.SECONDS.toNanos(kotlinx.coroutines.internal.O_0001.O_0006("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 1L, Long.MAX_VALUE));
        f4195O_0005 = O_0010.f4185O_0001;
        f4196O_0009 = new O_0014(0);
        f4197O_0008 = new O_0014(1);
    }
}
