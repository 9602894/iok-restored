package p_0037;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class O_0171 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final /* synthetic */ int[] f1304O_0001;

    static {
        int[] iArr = new int[p_0033.O_0004.values().length];
        f1304O_0001 = iArr;
        try {
            iArr[p_0033.O_0004.VIDEO.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f1304O_0001[p_0033.O_0004.AUDIO.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f1304O_0001[p_0033.O_0004.SUBTITLE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
