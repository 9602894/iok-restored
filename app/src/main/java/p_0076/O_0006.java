package p_0076;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0006 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f986O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ O_0008 f987O_0002;

    public /* synthetic */ O_0006(O_0008 o_0008, int i) {
        this.f986O_0001 = i;
        this.f987O_0002 = o_0008;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f986O_0001) {
            case 0:
                this.f987O_0002.mPlayerEventListener.onPrepared();
                break;
            case 1:
                O_0008.O_0006(this.f987O_0002);
                break;
            case 2:
                this.f987O_0002.mPlayerEventListener.onInfo(3, 0);
                break;
            default:
                this.f987O_0002.mPlayerEventListener.onCompletion();
                break;
        }
    }
}
