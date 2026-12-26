package p_0067;

import android.animation.ValueAnimator;
import com.warkiz.widget.IndicatorSeekBar;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0006 implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ float f1664O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ int f1665O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ IndicatorSeekBar f1666O_0003;

    public O_0006(IndicatorSeekBar indicatorSeekBar, float f, int i) {
        this.f1666O_0003 = indicatorSeekBar;
        this.f1664O_0001 = f;
        this.f1665O_0002 = i;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        IndicatorSeekBar indicatorSeekBar = this.f1666O_0003;
        indicatorSeekBar.f3880O_0008 = indicatorSeekBar.f3894O_0019;
        float f = indicatorSeekBar.f3899O_0028[this.f1665O_0002];
        float f2 = this.f1664O_0001;
        if (f2 - f > 0.0f) {
            indicatorSeekBar.f3894O_0019 = f2 - ((Float) valueAnimator.getAnimatedValue()).floatValue();
        } else {
            indicatorSeekBar.f3894O_0019 = ((Float) valueAnimator.getAnimatedValue()).floatValue() + f2;
        }
        indicatorSeekBar.O_0018(indicatorSeekBar.f3894O_0019);
        indicatorSeekBar.setSeekListener(false);
        O_0003 o_0003 = indicatorSeekBar.f3912O_0086;
        if (o_0003 != null && indicatorSeekBar.f3915O_0084) {
            o_0003.O_0003();
            indicatorSeekBar.O_0021();
        }
        indicatorSeekBar.invalidate();
    }
}
