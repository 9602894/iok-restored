package org.eclipse.jetty.client;

import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0014 extends org.eclipse.jetty.util.component.O_0003 implements org.eclipse.jetty.http.O_0003 {

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final int f4225O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final boolean f4226O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final boolean f4227O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final int f4228O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public final int f4229O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public final ConcurrentHashMap f4230O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public p_0102.O_0005 f4231O_0007;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public O_0007 f4232O_0012;

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public final long f4233O_0014;

    /* JADX INFO: renamed from: O_0013, reason: collision with root package name */
    public long f4234O_0013;

    /* JADX INFO: renamed from: O_0004, reason: collision with root package name */
    public int f4235O_0004;

    /* JADX INFO: renamed from: O_0011, reason: collision with root package name */
    public final p_0102.O_0008 f4236O_0011;

    /* JADX INFO: renamed from: O_0015, reason: collision with root package name */
    public final p_0102.O_0008 f4237O_0015;

    /* JADX INFO: renamed from: O_0016, reason: collision with root package name */
    public final p_0139.O_0001 f4238O_0016;

    /* JADX INFO: renamed from: O_0017, reason: collision with root package name */
    public final org.eclipse.jetty.http.O_0006 f4239O_0017;

    public O_0014() {
        p_0139.O_0001 o_0001 = new p_0139.O_0001();
        this.f4225O_0003 = 2;
        this.f4226O_0006 = true;
        this.f4227O_0005 = true;
        this.f4228O_0009 = Integer.MAX_VALUE;
        this.f4229O_0008 = Integer.MAX_VALUE;
        this.f4230O_0010 = new ConcurrentHashMap();
        this.f4233O_0014 = 20000L;
        this.f4234O_0013 = 320000L;
        this.f4235O_0004 = 75000;
        this.f4236O_0011 = new p_0102.O_0008();
        this.f4237O_0015 = new p_0102.O_0008();
        new com.bumptech.glide.O_0009(1);
        org.eclipse.jetty.http.O_0006 o_0006 = new org.eclipse.jetty.http.O_0006();
        this.f4239O_0017 = o_0006;
        this.f4238O_0016 = o_0001;
        O_0014(o_0001);
        O_0014(o_0006);
    }

    @Override // org.eclipse.jetty.http.O_0003
    public final p_0024.O_0003 O_0003() {
        return this.f4239O_0017.f4298O_0014;
    }

    @Override // org.eclipse.jetty.http.O_0003
    public final p_0024.O_0003 O_0005() {
        return this.f4239O_0017.f4297O_0012;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [p_0102.O_0005, org.eclipse.jetty.util.component.O_0001] */
    @Override // org.eclipse.jetty.util.component.O_0003, org.eclipse.jetty.util.component.O_0001
    public final void doStart() {
        int i = this.f4225O_0003;
        org.eclipse.jetty.http.O_0006 o_0006 = this.f4239O_0017;
        if (i == 0) {
            p_0024.O_0014 o_0014 = p_0024.O_0014.BYTE_ARRAY;
            o_0006.f4293O_0009 = o_0014;
            o_0006.f4294O_0008 = o_0014;
            o_0006.f4295O_0010 = o_0014;
            o_0006.f4296O_0007 = o_0014;
        } else {
            p_0024.O_0014 o_00142 = p_0024.O_0014.DIRECT;
            o_0006.f4293O_0009 = o_00142;
            boolean z = this.f4226O_0006;
            o_0006.f4294O_0008 = z ? o_00142 : p_0024.O_0014.INDIRECT;
            o_0006.f4295O_0010 = o_00142;
            if (!z) {
                o_00142 = p_0024.O_0014.INDIRECT;
            }
            o_0006.f4296O_0007 = o_00142;
        }
        long j = this.f4234O_0013;
        p_0102.O_0008 o_0008 = this.f4236O_0011;
        o_0008.f2065O_0002 = j;
        o_0008.f2066O_0003 = System.currentTimeMillis();
        p_0102.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 = this.f4237O_0015;
        o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001.f2065O_0002 = this.f4233O_0014;
        o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001.f2066O_0003 = System.currentTimeMillis();
        if (this.f4231O_0007 == null) {
            O_0012 o_0012 = new O_0012();
            o_0012.f2049O_0007 = 16;
            if (o_0012.f2050O_0012 > 16) {
                o_0012.f2050O_0012 = 16;
            }
            o_0012.f2053O_0004 = true;
            if (o_0012.isRunning()) {
                throw new IllegalStateException("started");
            }
            o_0012.f2047O_0008 = "HttpClient";
            this.f4231O_0007 = o_0012;
            O_0013(o_0012, true);
        }
        O_0007 o_0021 = i == 2 ? new O_0021(this) : new O_0019(this);
        this.f4232O_0012 = o_0021;
        O_0013(o_0021, true);
        try { super.doStart(); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        this.f4231O_0007.dispatch(new O_0010(this));
    }

    @Override // org.eclipse.jetty.util.component.O_0003, org.eclipse.jetty.util.component.O_0001
    public final void doStop() {
        for (O_0013 o_0013 : (Iterable<O_0013>) (Iterable) (this.f4230O_0010.values())) {
            synchronized (o_0013) {
                try {
                    Iterator it = o_0013.f4242O_0002.iterator();
                    while (it.hasNext()) {
                        ((O_0002) it.next()).O_0009();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.f4236O_0011.O_0001();
        this.f4237O_0015.O_0001();
        try { super.doStop(); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        p_0102.O_0005 o_0001 = this.f4231O_0007;
        if (o_0001 instanceof O_0012) {
            O_0004(o_0001);
            this.f4231O_0007 = null;
        }
        O_0004(this.f4232O_0012);
    }
}
