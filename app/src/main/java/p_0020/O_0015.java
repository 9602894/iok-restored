package p_0020;

/* JADX INFO: loaded from: classes.dex */
public final class O_0015 {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final O_0015 f595O_0002 = new O_0015(2);

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public static final O_0015 f596O_0003 = new O_0015(0);

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public static final O_0015 f597O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public static final O_0015 f598O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public static final O_0015 f599O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public static final p_0004.O_0014 f600O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public static final boolean f601O_0010;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f602O_0001;

    static {
        O_0015 o_0015 = new O_0015(1);
        f597O_0006 = o_0015;
        f598O_0005 = new O_0015(3);
        f599O_0009 = o_0015;
        f600O_0008 = p_0004.O_0014.O_0001(o_0015, "com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy");
        f601O_0010 = true;
    }

    public /* synthetic */ O_0015(int i) {
        this.f602O_0001 = i;
    }

    public final O_0016 O_0001(int i, int i2, int i3, int i4) {
        switch (this.f602O_0001) {
            case 0:
                return O_0002(i, i2, i3, i4) == 1.0f ? O_0016.QUALITY : f595O_0002.O_0001(i, i2, i3, i4);
            case 1:
                return O_0016.QUALITY;
            case 2:
                return f601O_0010 ? O_0016.QUALITY : O_0016.MEMORY;
            default:
                return O_0016.QUALITY;
        }
    }

    public final float O_0002(int i, int i2, int i3, int i4) {
        switch (this.f602O_0001) {
            case 0:
                return Math.min(1.0f, f595O_0002.O_0002(i, i2, i3, i4));
            case 1:
                return Math.max(i3 / i, i4 / i2);
            case 2:
                if (f601O_0010) {
                    return Math.min(i3 / i, i4 / i2);
                }
                int iMax = Math.max(i2 / i4, i / i3);
                if (iMax == 0) {
                    return 1.0f;
                }
                return 1.0f / Integer.highestOneBit(iMax);
            default:
                return 1.0f;
        }
    }
}
