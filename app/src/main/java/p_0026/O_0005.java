package p_0026;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final class O_0005 extends p_0041.O_0003 {

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final Handler f674O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final int f675O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final long f676O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public Bitmap f677O_0008;

    public O_0005(Handler handler, int i, long j) {
        this.f674O_0006 = handler;
        this.f675O_0005 = i;
        this.f676O_0009 = j;
    }

    @Override // p_0041.O_0010
    public final void O_0003(Object obj) {
        this.f677O_0008 = (Bitmap) obj;
        Handler handler = this.f674O_0006;
        handler.sendMessageAtTime(handler.obtainMessage(1, this), this.f676O_0009);
    }

    @Override // p_0041.O_0010
    public final void O_0010(Drawable drawable) {
        this.f677O_0008 = null;
    }
}
