package androidx.media3.exoplayer.drm;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class O_0005 {
    public static boolean O_0001(DrmSession drmSession) {
        return false;
    }

    public static void O_0002(DrmSession drmSession, DrmSession drmSession2) {
        if (drmSession == drmSession2) {
            return;
        }
        if (drmSession2 != null) {
            drmSession2.acquire(null);
        }
        if (drmSession != null) {
            drmSession.release(null);
        }
    }
}
