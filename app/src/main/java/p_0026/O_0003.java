package p_0026;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class O_0003 extends Drawable implements O_0009, Animatable, Animatable2Compat {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final O_0002 f662O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public boolean f663O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public boolean f664O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public boolean f665O_0006;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public int f667O_0009;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public boolean f669O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public Paint f670O_0007;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public Rect f671O_0012;

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public ArrayList f672O_0014;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public boolean f666O_0005 = true;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public final int f668O_0008 = -1;

    public O_0003(O_0002 o_0002) {
        p_0032.O_0010.O_0003(o_0002, "Argument must not be null");
        this.f662O_0001 = o_0002;
    }

    public final void O_0001() {
        p_0032.O_0010.O_0001("You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.", !this.f665O_0006);
        O_0007 o_0007 = this.f662O_0001.f661O_0001;
        if (o_0007.f680O_0001.f176O_0013.f152O_0003 == 1) {
            invalidateSelf();
            return;
        }
        if (this.f663O_0002) {
            return;
        }
        this.f663O_0002 = true;
        if (o_0007.f689O_0012) {
            throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
        }
        ArrayList arrayList = o_0007.f682O_0003;
        if (arrayList.contains(this)) {
            throw new IllegalStateException("Cannot subscribe twice in a row");
        }
        boolean zIsEmpty = arrayList.isEmpty();
        arrayList.add(this);
        if (zIsEmpty && !o_0007.f685O_0009) {
            o_0007.f685O_0009 = true;
            o_0007.f689O_0012 = false;
            o_0007.O_0001();
        }
        invalidateSelf();
    }

    @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat
    public final void clearAnimationCallbacks() {
        ArrayList arrayList = this.f672O_0014;
        if (arrayList != null) {
            arrayList.clear();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (this.f665O_0006) {
            return;
        }
        if (this.f669O_0010) {
            int intrinsicWidth = getIntrinsicWidth();
            int intrinsicHeight = getIntrinsicHeight();
            Rect bounds = getBounds();
            if (this.f671O_0012 == null) {
                this.f671O_0012 = new Rect();
            }
            Gravity.apply(119, intrinsicWidth, intrinsicHeight, bounds, this.f671O_0012);
            this.f669O_0010 = false;
        }
        O_0007 o_0007 = this.f662O_0001.f661O_0001;
        O_0005 o_0005 = o_0007.f688O_0007;
        Bitmap bitmap = o_0005 != null ? o_0005.f677O_0008 : o_0007.f691O_0013;
        if (this.f671O_0012 == null) {
            this.f671O_0012 = new Rect();
        }
        Rect rect = this.f671O_0012;
        if (this.f670O_0007 == null) {
            this.f670O_0007 = new Paint(2);
        }
        canvas.drawBitmap(bitmap, (Rect) null, rect, this.f670O_0007);
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f662O_0001;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f662O_0001.f661O_0001.f695O_0016;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f662O_0001.f661O_0001.f694O_0015;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.f663O_0002;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f669O_0010 = true;
    }

    @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat
    public final void registerAnimationCallback(Animatable2Compat.AnimationCallback animationCallback) {
        if (animationCallback == null) {
            return;
        }
        if (this.f672O_0014 == null) {
            this.f672O_0014 = new ArrayList();
        }
        this.f672O_0014.add(animationCallback);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        if (this.f670O_0007 == null) {
            this.f670O_0007 = new Paint(2);
        }
        this.f670O_0007.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.f670O_0007 == null) {
            this.f670O_0007 = new Paint(2);
        }
        this.f670O_0007.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        p_0032.O_0010.O_0001("Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.", !this.f665O_0006);
        this.f666O_0005 = z;
        if (!z) {
            this.f663O_0002 = false;
            O_0007 o_0007 = this.f662O_0001.f661O_0001;
            ArrayList arrayList = o_0007.f682O_0003;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                o_0007.f685O_0009 = false;
            }
        } else if (this.f664O_0003) {
            O_0001();
        }
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        this.f664O_0003 = true;
        this.f667O_0009 = 0;
        if (this.f666O_0005) {
            O_0001();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.f664O_0003 = false;
        this.f663O_0002 = false;
        O_0007 o_0007 = this.f662O_0001.f661O_0001;
        ArrayList arrayList = o_0007.f682O_0003;
        arrayList.remove(this);
        if (arrayList.isEmpty()) {
            o_0007.f685O_0009 = false;
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat
    public final boolean unregisterAnimationCallback(Animatable2Compat.AnimationCallback animationCallback) {
        ArrayList arrayList = this.f672O_0014;
        if (arrayList == null || animationCallback == null) {
            return false;
        }
        return arrayList.remove(animationCallback);
    }
}
