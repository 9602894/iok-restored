package com.bumptech.glide.manager;

/* JADX INFO: loaded from: classes.dex */
public final class O_0015 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2931O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ boolean f2932O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ Object f2933O_0003;

    public /* synthetic */ O_0015(int i, Object obj, boolean z) {
        this.f2931O_0001 = i;
        this.f2933O_0003 = obj;
        this.f2932O_0002 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2931O_0001) {
            case 0:
                O_0016 o_0016 = (O_0016) this.f2933O_0003;
                o_0016.getClass();
                p_0032.O_0016.O_0001();
                p_0014.O_0003 o_0003 = o_0016.f2934O_0001;
                boolean z = o_0003.f108O_0001;
                boolean z2 = this.f2932O_0002;
                o_0003.f108O_0001 = z2;
                if (z != z2) {
                    ((O_0004) o_0003.f109O_0002).O_0001(z2);
                }
                break;
            default:
                ((O_0018) this.f2933O_0003).f2940O_0002.O_0001(this.f2932O_0002);
                break;
        }
    }
}
