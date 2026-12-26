package androidx.media3.common;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class O_0028 {
    static {
        SimpleBasePlayer.PositionSupplier positionSupplier = SimpleBasePlayer.PositionSupplier.ZERO;
    }

    public static SimpleBasePlayer.PositionSupplier O_0001(long j) {
        return new O_0026(j);
    }

    public static SimpleBasePlayer.PositionSupplier O_0002(final long j, final float f) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        return new SimpleBasePlayer.PositionSupplier() { // from class: androidx.media3.common.O_0040
            @Override // androidx.media3.common.SimpleBasePlayer.PositionSupplier
            public final long get() {
                return O_0028.O_0006(j, jElapsedRealtime, f);
            }
        };
    }

    public static /* synthetic */ long O_0006(long j, long j2, float f) {
        return j + ((long) ((SystemClock.elapsedRealtime() - j2) * f));
    }

    public static /* synthetic */ long O_0003(long j) {
        return j;
    }
}
