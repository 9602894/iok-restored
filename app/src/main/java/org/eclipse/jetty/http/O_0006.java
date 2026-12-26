package org.eclipse.jetty.http;

import org.fourthline.cling.model.ServiceReference;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0006 extends org.eclipse.jetty.util.component.O_0001 implements O_0003 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final int f4288O_0001 = 16384;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final int f4289O_0002 = 6144;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final int f4290O_0003 = 32768;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final int f4291O_0006 = 6144;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final int f4292O_0005 = 1024;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public p_0024.O_0014 f4293O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public p_0024.O_0014 f4294O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public p_0024.O_0014 f4295O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public p_0024.O_0014 f4296O_0007;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public p_0024.O_0003 f4297O_0012;

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public p_0024.O_0003 f4298O_0014;

    public O_0006() {
        p_0024.O_0014 o_0014 = p_0024.O_0014.BYTE_ARRAY;
        this.f4293O_0009 = o_0014;
        this.f4294O_0008 = o_0014;
        this.f4295O_0010 = o_0014;
        this.f4296O_0007 = o_0014;
    }

    @Override // org.eclipse.jetty.http.O_0003
    public final p_0024.O_0003 O_0003() {
        return this.f4298O_0014;
    }

    @Override // org.eclipse.jetty.http.O_0003
    public final p_0024.O_0003 O_0005() {
        return this.f4297O_0012;
    }

    @Override // org.eclipse.jetty.util.component.O_0001
    public final void doStart() {
        p_0024.O_0014 o_0014 = this.f4294O_0008;
        p_0024.O_0014 o_00142 = this.f4293O_0009;
        int i = this.f4289O_0002;
        int i2 = this.f4288O_0001;
        int i3 = this.f4292O_0005;
        this.f4297O_0012 = i3 >= 0 ? new p_0024.O_0022(o_0014, i, o_00142, i2, o_00142, i3) : new p_0024.O_0019(o_0014, i, o_00142, i2, o_00142);
        p_0024.O_0014 o_00143 = this.f4296O_0007;
        p_0024.O_0014 o_00144 = this.f4295O_0010;
        int i4 = this.f4291O_0006;
        int i5 = this.f4290O_0003;
        int i6 = this.f4292O_0005;
        this.f4298O_0014 = i6 >= 0 ? new p_0024.O_0022(o_00143, i4, o_00144, i5, o_00144, i6) : new p_0024.O_0019(o_00143, i4, o_00144, i5, o_00144);
        try { super.doStart(); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
    }

    @Override // org.eclipse.jetty.util.component.O_0001
    public final void doStop() {
        this.f4297O_0012 = null;
        this.f4298O_0014 = null;
    }

    public final String toString() {
        return this.f4297O_0012 + ServiceReference.DELIMITER + this.f4298O_0014;
    }
}
