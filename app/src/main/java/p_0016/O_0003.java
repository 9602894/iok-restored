package p_0016;

/* JADX INFO: loaded from: classes.dex */
public final class O_0003 {
    public O_0003(int arg0) {}


    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f407O_0001;

    public final int O_0001(Object obj) {
        switch (this.f407O_0001) {
            case 0:
                return ((byte[]) obj).length;
            default:
                return ((int[]) obj).length;
        }
    }

    public final int O_0002() {
        switch (this.f407O_0001) {
            case 0:
                return 1;
            default:
                return 4;
        }
    }

    public final String O_0003() {
        switch (this.f407O_0001) {
            case 0:
                return "ByteArrayPool";
            default:
                return "IntegerArrayPool";
        }
    }
}
