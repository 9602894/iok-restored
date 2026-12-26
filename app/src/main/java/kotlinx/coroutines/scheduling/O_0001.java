package kotlinx.coroutines.scheduling;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class O_0001 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final /* synthetic */ int[] f4162O_0001;

    static {
        int[] iArr = new int[O_0003.values().length];
        iArr[O_0003.PARKING.ordinal()] = 1;
        iArr[O_0003.BLOCKING.ordinal()] = 2;
        iArr[O_0003.CPU_ACQUIRED.ordinal()] = 3;
        iArr[O_0003.DORMANT.ordinal()] = 4;
        iArr[O_0003.TERMINATED.ordinal()] = 5;
        f4162O_0001 = iArr;
    }
}
