package p_0039;

import p_0076.O_0008;
import android.graphics.Bitmap;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import is.xyz.mpv.MPVLib;
import xyz.doikki.videoplayer.player.AbstractPlayer;
import xyz.doikki.videoplayer.render.IRenderView;
import xyz.doikki.videoplayer.render.MeasureHelper;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class O_0002 extends SurfaceView implements IRenderView, SurfaceHolder.Callback {
    public O_0002(Context arg0) { super(arg0); }


    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public MeasureHelper f1046O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public AbstractPlayer f1047O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public SurfaceHolder f1048O_0003;

    @Override // xyz.doikki.videoplayer.render.IRenderView
    public final void attachToPlayer(AbstractPlayer abstractPlayer) {
        this.f1047O_0002 = abstractPlayer;
    }

    @Override // xyz.doikki.videoplayer.render.IRenderView
    public final Bitmap doScreenShot() {
        return null;
    }

    @Override // android.view.SurfaceView, android.view.View
    public final void onMeasure(int i, int i2) {
        int[] iArrDoMeasure = this.f1046O_0001.doMeasure(i, i2);
        setMeasuredDimension(iArrDoMeasure[0], iArrDoMeasure[1]);
    }

    @Override // android.view.View
    public void setRotation(float f) {
        if (f != getRotation()) {
            super.setRotation(f);
            requestLayout();
        }
    }

    @Override // xyz.doikki.videoplayer.render.IRenderView
    public void setScaleType(int i) {
        AbstractPlayer abstractPlayer = this.f1047O_0002;
        if (abstractPlayer != null && abstractPlayer.setScaleType(i)) {
            i = -1;
        }
        this.f1046O_0001.setScreenScale(i);
        requestLayout();
    }

    @Override // xyz.doikki.videoplayer.render.IRenderView
    public void setVideoRotation(int i) {
        this.f1046O_0001.setVideoRotation(i);
        setRotation(i);
    }

    @Override // xyz.doikki.videoplayer.render.IRenderView
    public final void setVideoSize(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            return;
        }
        this.f1046O_0001.setVideoSize(i, i2);
        requestLayout();
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        if (this.f1047O_0002 instanceof O_0008) {
            MPVLib.setPropertyString("android-surface-size", i2 + "x" + i3);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        AbstractPlayer abstractPlayer = this.f1047O_0002;
        if (abstractPlayer != null) {
            abstractPlayer.setDisplay(surfaceHolder);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        AbstractPlayer abstractPlayer = this.f1047O_0002;
        if (abstractPlayer != null) {
            abstractPlayer.setDisplay(null);
        }
    }

    @Override // xyz.doikki.videoplayer.render.IRenderView
    public View getView() {
        return this;
    }

    @Override // xyz.doikki.videoplayer.render.IRenderView
    public final void release() {
    }
}
