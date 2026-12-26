package androidx.media3.exoplayer;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class O_0071 {
    public static int O_0003(int i) {
        return O_0005(i, 0, 0, 0);
    }

    public static int O_0006(int i, int i2, int i3) {
        return O_0008(i, i2, i3, 0, 128, 0);
    }

    public static int O_0005(int i, int i2, int i3, int i4) {
        return O_0008(i, i2, i3, 0, 128, i4);
    }

    public static int O_0009(int i, int i2, int i3, int i4, int i5) {
        return O_0008(i, i2, i3, i4, i5, 0);
    }

    public static int O_0008(int i, int i2, int i3, int i4, int i5, int i6) {
        return i | i2 | i3 | i4 | i5 | i6;
    }

    public static int O_0010(int i) {
        return i & 24;
    }

    public static int O_0007(int i) {
        return i & RendererCapabilities.AUDIO_OFFLOAD_SUPPORT_MASK;
    }

    public static int O_0012(int i) {
        return i & 384;
    }

    public static int O_0014(int i) {
        return i & 7;
    }

    public static int O_0013(int i) {
        return i & 64;
    }

    public static int O_0004(int i) {
        return i & 32;
    }

    public static boolean O_0011(int i, boolean z) {
        int iO_0014 = O_0014(i);
        return iO_0014 == 4 || (z && iO_0014 == 3);
    }

    public static void O_0001(RendererCapabilities rendererCapabilities) {
    }

    public static void O_0002(RendererCapabilities rendererCapabilities, RendererCapabilities.Listener listener) {
    }
}
