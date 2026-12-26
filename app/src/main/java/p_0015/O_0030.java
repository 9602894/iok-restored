package p_0015;

/* JADX INFO: loaded from: classes.dex */
public final class O_0030 implements O_0035 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final boolean f360O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final boolean f361O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final O_0035 f362O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final O_0025 f363O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final O_0029 f364O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public int f365O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public boolean f366O_0008;

    public O_0030(O_0035 o_0035, boolean z, boolean z2, O_0029 o_0029, O_0025 o_0025) {
        p_0032.O_0010.O_0003(o_0035, "Argument must not be null");
        this.f362O_0003 = o_0035;
        this.f360O_0001 = z;
        this.f361O_0002 = z2;
        this.f364O_0005 = o_0029;
        p_0032.O_0010.O_0003(o_0025, "Argument must not be null");
        this.f363O_0006 = o_0025;
    }

    @Override // p_0015.O_0035
    public final Class O_0001() {
        return this.f362O_0003.O_0001();
    }

    public final synchronized void O_0002() {
        if (this.f366O_0008) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        this.f365O_0009++;
    }

    public final void O_0003() {
        boolean z;
        synchronized (this) {
            int i = this.f365O_0009;
            if (i <= 0) {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
            z = true;
            int i2 = i - 1;
            this.f365O_0009 = i2;
            if (i2 != 0) {
                z = false;
            }
        }
        if (z) {
            this.f363O_0006.O_0009(this.f364O_0005, this);
        }
    }

    @Override // p_0015.O_0035
    public final Object get() {
        return this.f362O_0003.get();
    }

    @Override // p_0015.O_0035
    public final int getSize() {
        return this.f362O_0003.getSize();
    }

    @Override // p_0015.O_0035
    public final synchronized void recycle() {
        if (this.f365O_0009 > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.f366O_0008) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.f366O_0008 = true;
        if (this.f361O_0002) {
            this.f362O_0003.recycle();
        }
    }

    public final synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.f360O_0001 + ", listener=" + this.f363O_0006 + ", key=" + this.f364O_0005 + ", acquired=" + this.f365O_0009 + ", isRecycled=" + this.f366O_0008 + ", resource=" + this.f362O_0003 + '}';
    }
}
