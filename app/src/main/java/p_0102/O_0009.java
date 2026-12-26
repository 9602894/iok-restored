package p_0102;

/* JADX INFO: loaded from: classes2.dex */
public class O_0009 {

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public O_0008 f2061O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public long f2062O_0006 = 0;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public O_0009 f2060O_0002 = this;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public O_0009 f2059O_0001 = this;

    public final void O_0001() {
        O_0008 o_0008 = this.f2061O_0003;
        if (o_0008 != null) {
            synchronized (o_0008.f2064O_0001) {
                O_0003();
                this.f2062O_0006 = 0L;
            }
        }
    }

    public final void O_0003() {
        O_0009 o_0009 = this.f2059O_0001;
        o_0009.f2060O_0002 = this.f2060O_0002;
        this.f2060O_0002.f2059O_0001 = o_0009;
        this.f2060O_0002 = this;
        this.f2059O_0001 = this;
    }

    public void O_0002() {
    }
}
