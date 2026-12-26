package p_0015;

/* JADX INFO: loaded from: classes.dex */
public final class O_0032 implements O_0035, p_0035.O_0005 {

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public static final p_0035.O_0006 f373O_0005 = p_0035.O_0008.O_0001(20, new p_0004.O_0007(4));

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final p_0035.O_0010 f374O_0001 = new p_0035.O_0010();

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public O_0035 f375O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public boolean f376O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public boolean f377O_0006;

    @Override // p_0015.O_0035
    public final Class O_0001() {
        return this.f375O_0002.O_0001();
    }

    @Override // p_0035.O_0005
    public final p_0035.O_0010 O_0002() {
        return this.f374O_0001;
    }

    public final synchronized void O_0003() {
        this.f374O_0001.O_0001();
        if (!this.f376O_0003) {
            throw new IllegalStateException("Already unlocked");
        }
        this.f376O_0003 = false;
        if (this.f377O_0006) {
            recycle();
        }
    }

    @Override // p_0015.O_0035
    public final Object get() {
        return this.f375O_0002.get();
    }

    @Override // p_0015.O_0035
    public final int getSize() {
        return this.f375O_0002.getSize();
    }

    @Override // p_0015.O_0035
    public final synchronized void recycle() {
        this.f374O_0001.O_0001();
        this.f377O_0006 = true;
        if (!this.f376O_0003) {
            this.f375O_0002.recycle();
            this.f375O_0002 = null;
            f373O_0005.release(this);
        }
    }
}
