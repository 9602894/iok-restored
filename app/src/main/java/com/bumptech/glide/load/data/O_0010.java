package com.bumptech.glide.load.data;

import p_0020.O_0026;
import android.os.ParcelFileDescriptor;
import java.io.InputStream;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class O_0010 implements O_0008 {

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public static final p_0025.O_0001 f2899O_0003 = new p_0025.O_0001(1);

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2900O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final Object f2901O_0002;

    public O_0010() {
        this.f2900O_0001 = 0;
        this.f2901O_0002 = new HashMap();
    }

    @Override // com.bumptech.glide.load.data.O_0008
    public void O_0002() {
        switch (this.f2900O_0001) {
            case 1:
            case 2:
                break;
            default:
                ((O_0026) this.f2901O_0002).O_0002();
                break;
        }
    }

    @Override // com.bumptech.glide.load.data.O_0008
    public Object O_0006() {
        switch (this.f2900O_0001) {
            case 1:
                try { return ((ParcelFileDescriptorRewinder$InternalRewinder) this.f2901O_0002).rewind(); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
            case 2:
                return this.f2901O_0002;
            default:
                O_0026 o_0026 = (O_0026) this.f2901O_0002;
                o_0026.reset();
                return o_0026;
        }
    }

    public ParcelFileDescriptor O_0005() {
        try { return ((ParcelFileDescriptorRewinder$InternalRewinder) this.f2901O_0002).rewind(); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
    }

    public O_0010(InputStream inputStream, p_0016.O_0008 o_0008) {
        this.f2900O_0001 = 3;
        O_0026 o_0026 = new O_0026(inputStream, o_0008);
        this.f2901O_0002 = o_0026;
        o_0026.mark(5242880);
    }

    public O_0010(ParcelFileDescriptor parcelFileDescriptor) {
        this.f2900O_0001 = 1;
        this.f2901O_0002 = new ParcelFileDescriptorRewinder$InternalRewinder(parcelFileDescriptor);
    }

    public O_0010(Object obj) {
        this.f2900O_0001 = 2;
        this.f2901O_0002 = obj;
    }

    private final void O_0001() {
    }

    private final void O_0003() {
    }
}
