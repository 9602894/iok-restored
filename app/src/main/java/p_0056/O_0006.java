package p_0056;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public final class O_0006 extends p_0041.O_0003 {

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final /* synthetic */ String f1600O_0006;

    public O_0006(String str) {
        this.f1600O_0006 = str;
    }

    @Override // p_0041.O_0010
    public final void O_0003(Object obj) {
        p_0047.O_0001.O_0014(new O_0002((Bitmap) obj, this.f1600O_0006, 1));
    }

    @Override // p_0041.O_0003, p_0041.O_0010
    public final void O_0005(Drawable drawable) {
        p_0047.O_0001.O_0014(new p_0076.O_0005(this.f1600O_0006, 1));
    }

    @Override // p_0041.O_0010
    public final void O_0010(Drawable drawable) {
    }
}
