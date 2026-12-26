package androidx.media3.ui;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0001 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2762O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ View f2763O_0002;

    public /* synthetic */ O_0001(View view, int i) {
        this.f2762O_0001 = i;
        this.f2763O_0002 = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2762O_0001) {
            case 0:
                ((DefaultTimeBar) this.f2763O_0002).lambda$new$0();
                break;
            case 1:
                ((PlayerControlView) this.f2763O_0002).updateProgress();
                break;
            default:
                ((PlayerView) this.f2763O_0002).invalidate();
                break;
        }
    }
}
