package p_0009;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;

/* JADX INFO: loaded from: classes.dex */
public final class O_0002 extends ShapeDrawable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final Paint f45O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final String f46O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final int f47O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final int f48O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final int f49O_0005;

    public O_0002(O_0001 o_0001) {
        super(o_0001.f42O_0009);
        this.f47O_0003 = o_0001.f40O_0006;
        this.f48O_0006 = o_0001.f39O_0003;
        this.f46O_0002 = o_0001.f37O_0001;
        int i = o_0001.f38O_0002;
        this.f49O_0005 = o_0001.f44O_0010;
        Paint paint = new Paint();
        this.f45O_0001 = paint;
        paint.setColor(o_0001.f43O_0008);
        paint.setAntiAlias(true);
        paint.setFakeBoldText(false);
        paint.setStyle(Paint.Style.FILL);
        paint.setTypeface(o_0001.f41O_0005);
        paint.setTextAlign(Paint.Align.CENTER);
        float f = 0;
        paint.setStrokeWidth(f);
        Paint paint2 = new Paint();
        paint2.setColor(Color.rgb((int) (Color.red(i) * 0.9f), (int) (Color.green(i) * 0.9f), (int) (Color.blue(i) * 0.9f)));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(f);
        getPaint().setColor(i);
    }

    public static O_0001 O_0001() {
        O_0001 o_0001 = new O_0001();
        o_0001.f37O_0001 = "";
        o_0001.f38O_0002 = -7829368;
        o_0001.f43O_0008 = -1;
        o_0001.f39O_0003 = -1;
        o_0001.f40O_0006 = -1;
        o_0001.f42O_0009 = new RectShape();
        o_0001.f41O_0005 = Typeface.create("sans-serif-light", 0);
        o_0001.f44O_0010 = -1;
        return o_0001;
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        Rect bounds = getBounds();
        int iSave = canvas.save();
        canvas.translate(bounds.left, bounds.top);
        int iWidth = this.f48O_0006;
        if (iWidth < 0) {
            iWidth = bounds.width();
        }
        int iHeight = this.f47O_0003;
        if (iHeight < 0) {
            iHeight = bounds.height();
        }
        int iMin = this.f49O_0005;
        if (iMin < 0) {
            iMin = Math.min(iWidth, iHeight) / 2;
        }
        Paint paint = this.f45O_0001;
        paint.setTextSize(iMin);
        canvas.drawText(this.f46O_0002, iWidth / 2, (iHeight / 2) - ((paint.ascent() + paint.descent()) / 2.0f), paint);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f47O_0003;
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f48O_0006;
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.f45O_0001.setAlpha(i);
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f45O_0001.setColorFilter(colorFilter);
    }
}
