package p_0026;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public final class O_0002 extends Drawable.ConstantState {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final O_0007 f661O_0001;

    public O_0002(O_0007 o_0007) {
        this.f661O_0001 = o_0007;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        return new O_0003(this);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        return new O_0003(this);
    }
}
