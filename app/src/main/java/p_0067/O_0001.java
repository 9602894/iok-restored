package p_0067;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0001 extends View {
    public O_0001(Context arg0, Object arg1, int arg2) { super(arg0, (android.util.AttributeSet) arg1, arg2); }


    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public int f1641O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public int f1642O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public Path f1643O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public Paint f1644O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public float f1645O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public float f1646O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public float f1647O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public String f1648O_0010;

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        this.f1644O_0006.setColor(this.f1642O_0002);
        canvas.drawPath(this.f1643O_0003, this.f1644O_0006);
        this.f1644O_0006.setColor(this.f1641O_0001);
        canvas.drawText(this.f1648O_0010, this.f1645O_0005 / 2.0f, (this.f1647O_0008 / 4.0f) + (this.f1646O_0009 / 2.0f), this.f1644O_0006);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension((int) this.f1645O_0005, (int) this.f1646O_0009);
    }

    public void setProgress(String str) {
        this.f1648O_0010 = str;
        invalidate();
    }
}
