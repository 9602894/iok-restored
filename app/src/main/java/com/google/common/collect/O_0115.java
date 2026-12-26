package com.google.common.collect;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0115 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final int f3693O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final O_0059 f3694O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final Object[] f3695O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public int f3696O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public Object f3697O_0005;

    public O_0115(O_0059 o_0059, int i) {
        this.f3694O_0002 = o_0059;
        this.f3693O_0001 = i;
        org.eclipse.jetty.util.O_0007.O_0002(i, "k (%s) must be >= 0", i >= 0);
        org.eclipse.jetty.util.O_0007.O_0002(i, "k (%s) must be <= Integer.MAX_VALUE / 2", i <= 1073741823);
        long j = ((long) i) * ((long) 2);
        int i2 = (int) j;
        p_0050.O_0003.O_0005(i, 2, "checkedMultiply", j == ((long) i2));
        this.f3695O_0003 = new Object[i2];
        this.f3696O_0006 = 0;
        this.f3697O_0005 = null;
    }
}
