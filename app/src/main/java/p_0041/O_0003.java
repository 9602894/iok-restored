package p_0041;

import p_0032.O_0016;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public abstract class O_0003 implements O_0010 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final int f785O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final int f786O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public p_0038.O_0003 f787O_0003;

    public O_0003() {
        if (!O_0016.O_0007(Integer.MIN_VALUE, Integer.MIN_VALUE)) {
            throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: -2147483648 and height: -2147483648");
        }
        this.f785O_0001 = Integer.MIN_VALUE;
        this.f786O_0002 = Integer.MIN_VALUE;
    }

    @Override // p_0041.O_0010
    public final void O_0001(p_0038.O_0003 o_0003) {
        this.f787O_0003 = o_0003;
    }

    @Override // p_0041.O_0010
    public final void O_0006(p_0038.O_0010 o_0010) throws Throwable {
        o_0010.O_0004(this.f785O_0001, this.f786O_0002);
    }

    @Override // p_0041.O_0010
    public final p_0038.O_0003 O_0008() {
        return this.f787O_0003;
    }

    @Override // com.bumptech.glide.manager.O_0007
    public final void onDestroy() {
    }

    @Override // com.bumptech.glide.manager.O_0007
    public final void onStart() {
    }

    @Override // com.bumptech.glide.manager.O_0007
    public final void onStop() {
    }

    @Override // p_0041.O_0010
    public final void O_0002(p_0038.O_0010 o_0010) {
    }

    @Override // p_0041.O_0010
    public void O_0005(Drawable drawable) {
    }

    @Override // p_0041.O_0010
    public final void O_0009(Drawable drawable) {
    }
}
