package p_0015;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class O_0014 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final /* synthetic */ int[] f253O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final /* synthetic */ int[] f254O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public static final /* synthetic */ int[] f255O_0003;

    static {
        int[] iArr = new int[p_0004.O_0003.values().length];
        f255O_0003 = iArr;
        try {
            iArr[p_0004.O_0003.SOURCE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f255O_0003[p_0004.O_0003.TRANSFORMED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        int[] iArr2 = new int[O_0011.values().length];
        f254O_0002 = iArr2;
        try {
            iArr2[O_0011.RESOURCE_CACHE.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f254O_0002[O_0011.DATA_CACHE.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f254O_0002[O_0011.SOURCE.ordinal()] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f254O_0002[O_0011.FINISHED.ordinal()] = 4;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            f254O_0002[O_0011.INITIALIZE.ordinal()] = 5;
        } catch (NoSuchFieldError unused7) {
        }
        int[] iArr3 = new int[O_0004.values().length];
        f253O_0001 = iArr3;
        try {
            iArr3[O_0004.INITIALIZE.ordinal()] = 1;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            f253O_0001[O_0004.SWITCH_TO_SOURCE_SERVICE.ordinal()] = 2;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            f253O_0001[O_0004.DECODE_DATA.ordinal()] = 3;
        } catch (NoSuchFieldError unused10) {
        }
    }
}
