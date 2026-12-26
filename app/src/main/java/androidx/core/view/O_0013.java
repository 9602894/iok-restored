package androidx.core.view;

import android.view.ViewConfiguration;
import androidx.core.util.Supplier;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0013 implements Supplier {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2220O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ ViewConfiguration f2221O_0002;

    public /* synthetic */ O_0013(ViewConfiguration viewConfiguration, int i) {
        this.f2220O_0001 = i;
        this.f2221O_0002 = viewConfiguration;
    }

    @Override // androidx.core.util.Supplier
    public final Object get() {
        switch (this.f2220O_0001) {
            case 0:
                return Integer.valueOf(this.f2221O_0002.getScaledMaximumFlingVelocity());
            default:
                return Integer.valueOf(this.f2221O_0002.getScaledMinimumFlingVelocity());
        }
    }
}
