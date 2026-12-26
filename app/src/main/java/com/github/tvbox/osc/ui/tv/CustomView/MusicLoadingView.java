package com.github.tvbox.osc.ui.tv.CustomView;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.github.tvbox.osc.R$styleable;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class MusicLoadingView extends View {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final Paint f3339O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final RectF f3340O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public boolean f3341O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final int f3342O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final float f3343O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final int f3344O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public final int f3345O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public final int f3346O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public final int f3347O_0007;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public final int f3348O_0012;

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public final int f3349O_0014;

    /* JADX INFO: renamed from: O_0013, reason: collision with root package name */
    public final int f3350O_0013;

    /* JADX INFO: renamed from: O_0004, reason: collision with root package name */
    public final float f3351O_0004;

    /* JADX INFO: renamed from: O_0011, reason: collision with root package name */
    public int f3352O_0011;

    /* JADX INFO: renamed from: O_0015, reason: collision with root package name */
    public int f3353O_0015;

    /* JADX INFO: renamed from: O_0016, reason: collision with root package name */
    public boolean f3354O_0016;

    /* JADX INFO: renamed from: O_0017, reason: collision with root package name */
    public int f3355O_0017;

    /* JADX INFO: renamed from: O_0022, reason: collision with root package name */
    public boolean f3356O_0022;

    /* JADX INFO: renamed from: O_0018, reason: collision with root package name */
    public int f3357O_0018;

    /* JADX INFO: renamed from: O_0021, reason: collision with root package name */
    public boolean f3358O_0021;

    /* JADX INFO: renamed from: O_0019, reason: collision with root package name */
    public final ArrayList f3359O_0019;

    /* JADX INFO: renamed from: O_0020, reason: collision with root package name */
    public final ArrayList f3360O_0020;

    /* JADX INFO: renamed from: O_0025, reason: collision with root package name */
    public final ArrayList f3361O_0025;

    public MusicLoadingView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3341O_0003 = false;
        this.f3352O_0011 = 0;
        this.f3359O_0019 = new ArrayList();
        this.f3360O_0020 = new ArrayList();
        this.f3361O_0025 = new ArrayList();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.MusicLoadingView);
        this.f3344O_0009 = typedArrayObtainStyledAttributes.getInteger(3, 1);
        this.f3345O_0008 = (int) typedArrayObtainStyledAttributes.getDimension(8, O_0006(3.0f));
        this.f3342O_0006 = (int) typedArrayObtainStyledAttributes.getDimension(7, O_0006(7.0f));
        this.f3347O_0007 = typedArrayObtainStyledAttributes.getColor(2, Color.parseColor("#FFFFE105"));
        this.f3349O_0014 = (int) typedArrayObtainStyledAttributes.getDimension(4, O_0006(50.0f));
        this.f3350O_0013 = (int) typedArrayObtainStyledAttributes.getDimension(5, O_0006(10.0f));
        this.f3343O_0005 = typedArrayObtainStyledAttributes.getFloat(1, 0.1f) * this.f3349O_0014;
        this.f3346O_0010 = typedArrayObtainStyledAttributes.getInt(0, O_0006(6.0f));
        this.f3351O_0004 = typedArrayObtainStyledAttributes.getDimension(6, O_0006(3.0f));
        int i = this.f3344O_0009 * 3;
        int i2 = this.f3342O_0006;
        int i3 = this.f3345O_0008;
        this.f3348O_0012 = ((i2 + i3) * i) + i3;
        int i4 = this.f3350O_0013;
        this.f3353O_0015 = i4;
        this.f3354O_0016 = false;
        int i5 = this.f3349O_0014;
        this.f3355O_0017 = (i4 + i5) / 2;
        this.f3356O_0022 = true;
        this.f3357O_0018 = i5;
        this.f3358O_0021 = true;
        Paint paint = new Paint();
        this.f3339O_0001 = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f3339O_0001.setAntiAlias(true);
        this.f3339O_0001.setColor(this.f3347O_0007);
        RectF rectF = new RectF();
        this.f3340O_0002 = rectF;
        rectF.left = 0.0f;
        rectF.right = this.f3345O_0008;
        for (int i6 = 0; i6 <= this.f3344O_0009 * 3; i6++) {
            if (i6 % 4 == 0) {
                this.f3359O_0019.add(Integer.valueOf(i6));
            } else if (i6 % 2 != 0) {
                this.f3360O_0020.add(Integer.valueOf(i6));
            } else {
                this.f3361O_0025.add(Integer.valueOf(i6));
            }
        }
    }

    public final int O_0001(int i, boolean z) {
        int iMax = (int) (z ? Math.max(i - this.f3343O_0005, this.f3350O_0013) : Math.min(i + this.f3343O_0005, this.f3349O_0014));
        this.f3352O_0011 = iMax;
        return iMax;
    }

    public final boolean O_0002(int i, boolean z) {
        if (z) {
            if (i <= this.f3350O_0013) {
                return false;
            }
            return z;
        }
        if (i >= this.f3349O_0014) {
            return true;
        }
        return z;
    }

    public final void O_0003(Canvas canvas, int i) {
        RectF rectF = this.f3340O_0002;
        int i2 = this.f3345O_0008;
        float f = (this.f3342O_0006 + i2) * i;
        rectF.left = f;
        rectF.right = f + i2;
        int i3 = this.f3349O_0014;
        rectF.top = i3 - this.f3352O_0011;
        rectF.bottom = i3;
        float f2 = this.f3351O_0004;
        canvas.drawRoundRect(rectF, f2, f2, this.f3339O_0001);
    }

    public final int O_0006(float f) {
        return (int) ((f * getContext().getResources().getDisplayMetrics().density) + 0.5f);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int iO_0001 = O_0001(this.f3353O_0015, this.f3354O_0016);
        this.f3353O_0015 = iO_0001;
        this.f3354O_0016 = O_0002(iO_0001, this.f3354O_0016);
        Iterator it = this.f3359O_0019.iterator();
        while (it.hasNext()) {
            O_0003(canvas, ((Integer) it.next()).intValue());
        }
        int iO_00012 = O_0001(this.f3355O_0017, this.f3356O_0022);
        this.f3355O_0017 = iO_00012;
        this.f3356O_0022 = O_0002(iO_00012, this.f3356O_0022);
        Iterator it2 = this.f3360O_0020.iterator();
        while (it2.hasNext()) {
            O_0003(canvas, ((Integer) it2.next()).intValue());
        }
        int iO_00013 = O_0001(this.f3357O_0018, this.f3358O_0021);
        this.f3357O_0018 = iO_00013;
        this.f3358O_0021 = O_0002(iO_00013, this.f3358O_0021);
        Iterator it3 = this.f3361O_0025.iterator();
        while (it3.hasNext()) {
            O_0003(canvas, ((Integer) it3.next()).intValue());
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(this.f3348O_0012, this.f3349O_0014);
    }
}
