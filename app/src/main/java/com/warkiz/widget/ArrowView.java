package com.warkiz.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import org.eclipse.jetty.util.O_0007;

/* JADX INFO: loaded from: classes2.dex */
public class ArrowView extends View {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final int f3870O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final int f3871O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final Path f3872O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final Paint f3873O_0006;

    public ArrowView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        int iO_0017 = O_0007.O_0017(context, 12.0f);
        this.f3870O_0001 = iO_0017;
        int iO_00172 = O_0007.O_0017(context, 7.0f);
        this.f3871O_0002 = iO_00172;
        Path path = new Path();
        this.f3872O_0003 = path;
        path.moveTo(0.0f, 0.0f);
        float f = iO_0017;
        path.lineTo(f, 0.0f);
        path.lineTo(f / 2.0f, iO_00172);
        path.close();
        Paint paint = new Paint();
        this.f3873O_0006 = paint;
        paint.setAntiAlias(true);
        paint.setStrokeWidth(1.0f);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.drawPath(this.f3872O_0003, this.f3873O_0006);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(this.f3870O_0001, this.f3871O_0002);
    }

    public void setColor(int i) {
        this.f3873O_0006.setColor(i);
        invalidate();
    }
}
