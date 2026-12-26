package p_0039;

import p_0076.O_0015;
import p_0023.O_0043;
import p_0056.O_0012;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import xyz.doikki.videoplayer.player.AbstractPlayer;
import xyz.doikki.videoplayer.render.IRenderView;
import xyz.doikki.videoplayer.render.RenderViewFactory;

/* JADX INFO: loaded from: classes.dex */
public final class O_0006 extends RenderViewFactory implements IRenderView {

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public static O_0006 f1049O_0003;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public O_0043 f1050O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public O_0015 f1051O_0002;

    @Override // xyz.doikki.videoplayer.render.IRenderView
    public final void attachToPlayer(AbstractPlayer abstractPlayer) {
        if (abstractPlayer instanceof O_0015) {
            this.f1051O_0002 = (O_0015) abstractPlayer;
        }
    }

    @Override // xyz.doikki.videoplayer.render.RenderViewFactory
    public final IRenderView createRenderView(Context context) {
        O_0012 o_0012 = O_0012.f1605O_0003;
        if (o_0012.f1607O_0002 == null) {
            o_0012.f1607O_0002 = new O_0043(o_0012.f1606O_0001);
        }
        this.f1050O_0001 = o_0012.f1607O_0002;
        return this;
    }

    @Override // xyz.doikki.videoplayer.render.IRenderView
    public final Bitmap doScreenShot() {
        return null;
    }

    @Override // xyz.doikki.videoplayer.render.IRenderView
    public final View getView() {
        return this.f1050O_0001;
    }

    @Override // xyz.doikki.videoplayer.render.IRenderView
    public final void release() {
        this.f1051O_0002 = null;
    }

    @Override // xyz.doikki.videoplayer.render.IRenderView
    public final void setScaleType(int i) {
        O_0015 o_0015 = this.f1051O_0002;
        if (o_0015 != null) {
            o_0015.setScaleType(i);
        }
    }

    @Override // xyz.doikki.videoplayer.render.IRenderView
    public final void setVideoRotation(int i) {
    }

    @Override // xyz.doikki.videoplayer.render.IRenderView
    public final void setVideoSize(int i, int i2) {
    }
}
