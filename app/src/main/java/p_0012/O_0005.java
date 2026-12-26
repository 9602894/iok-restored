package p_0012;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class O_0005 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final /* synthetic */ int[] f103O_0001;

    static {
        int[] iArr = new int[O_0009.values().length];
        try {
            iArr[O_0009.PLAYING.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[O_0009.PREPARING.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[O_0009.PAUSED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[O_0009.STOPPED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[O_0009.ERROR.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        f103O_0001 = iArr;
    }
}
