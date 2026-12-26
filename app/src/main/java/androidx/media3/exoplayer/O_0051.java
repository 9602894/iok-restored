package androidx.media3.exoplayer;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class O_0051 {
    public static long O_0002(Renderer renderer, long j, long j2) {
        if (renderer.getState() == 1 && (renderer.isReady() || renderer.isEnded())) {
            return 1000000L;
        }
        return Renderer.DEFAULT_DURATION_TO_PROGRESS_US;
    }

    public static void O_0001(Renderer renderer) {
    }

    public static void O_0003(Renderer renderer) {
    }

    public static void O_0006(Renderer renderer, float f, float f2) {
    }
}
