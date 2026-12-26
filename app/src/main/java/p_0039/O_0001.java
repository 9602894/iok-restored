package p_0039;

import p_0023.O_0018;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.orhanobut.hawk.Hawk;
import com.player.ku9pz.R;
import xyz.doikki.videoplayer.player.AbstractPlayer;
import xyz.doikki.videoplayer.render.IRenderView;
import xyz.doikki.videoplayer.render.MeasureHelper;

/* JADX INFO: loaded from: classes.dex */
public final class O_0001 extends AppCompatImageView implements IRenderView {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final MeasureHelper f1045O_0001;

    public O_0001(Context context) {
        super(context);
        this.f1045O_0001 = new MeasureHelper();
        setBackgroundColor(-16777216);
        setImageResource(R.drawable.back_icon);
        setScaleType(((Integer) Hawk.get("画面比例", Integer.valueOf(O_0018.O_0004().f1441O_0001))).intValue());
        setVisibility(8);
    }

    @Override // xyz.doikki.videoplayer.render.IRenderView
    public final Bitmap doScreenShot() {
        setDrawingCacheEnabled(true);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getDrawingCache());
        setDrawingCacheEnabled(false);
        return bitmapCreateBitmap;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i, int i2) {
        int[] iArrDoMeasure = this.f1045O_0001.doMeasure(i, i2);
        setMeasuredDimension(iArrDoMeasure[0], iArrDoMeasure[1]);
    }

    @Override // xyz.doikki.videoplayer.render.IRenderView
    public final void release() {
        setImageDrawable(null);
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
        this.f1045O_0001.setScreenScale(i);
        if (i == 3) {
            setScaleType(ImageView.ScaleType.FIT_XY);
            return;
        }
        if (i == 4) {
            setScaleType(ImageView.ScaleType.CENTER);
        } else if (i != 5) {
            setScaleType(ImageView.ScaleType.FIT_CENTER);
        } else {
            setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
    }

    @Override // xyz.doikki.videoplayer.render.IRenderView
    public void setVideoRotation(int i) {
        this.f1045O_0001.setVideoRotation(i);
        setRotation(i);
    }

    @Override // xyz.doikki.videoplayer.render.IRenderView
    public View getView() {
        return this;
    }

    @Override // xyz.doikki.videoplayer.render.IRenderView
    public final void attachToPlayer(AbstractPlayer abstractPlayer) {
    }

    @Override // xyz.doikki.videoplayer.render.IRenderView
    public final void setVideoSize(int i, int i2) {
    }
}
