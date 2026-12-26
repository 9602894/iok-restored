package p_0015;

/* JADX INFO: loaded from: classes.dex */
public final class O_0017 {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final O_0017 f295O_0002 = new O_0017(0);

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public static final O_0017 f296O_0003 = new O_0017(1);

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public static final O_0017 f297O_0006 = new O_0017(2);

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f298O_0001;

    public /* synthetic */ O_0017(int i) {
        this.f298O_0001 = i;
    }

    public final boolean O_0001(p_0004.O_0001 o_0001) {
        switch (this.f298O_0001) {
            case 0:
                return false;
            case 1:
                return (o_0001 == p_0004.O_0001.DATA_DISK_CACHE || o_0001 == p_0004.O_0001.MEMORY_CACHE) ? false : true;
            default:
                return o_0001 == p_0004.O_0001.REMOTE;
        }
    }
}
