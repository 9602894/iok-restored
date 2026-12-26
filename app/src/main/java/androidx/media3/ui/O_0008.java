package androidx.media3.ui;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0008 implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2776O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Object f2777O_0002;

    public /* synthetic */ O_0008(Object obj, int i) {
        this.f2776O_0001 = i;
        this.f2777O_0002 = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f2776O_0001) {
            case 0:
                ((PlayerControlViewLayoutManager) this.f2777O_0002).lambda$new$0(valueAnimator);
                break;
            case 1:
                ((PlayerControlViewLayoutManager) this.f2777O_0002).lambda$new$1(valueAnimator);
                break;
            case 2:
                ((PlayerControlViewLayoutManager) this.f2777O_0002).lambda$new$2(valueAnimator);
                break;
            case 3:
                ((PlayerControlViewLayoutManager) this.f2777O_0002).lambda$new$3(valueAnimator);
                break;
            default:
                ((DefaultTimeBar) this.f2777O_0002).lambda$new$1(valueAnimator);
                break;
        }
    }
}
