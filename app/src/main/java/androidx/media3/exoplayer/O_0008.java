package androidx.media3.exoplayer;

import androidx.media3.common.util.BackgroundThreadStateHandler;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0008 implements BackgroundThreadStateHandler.StateChangeListener {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2337O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ SuitableOutputChecker.Callback f2338O_0002;

    public /* synthetic */ O_0008(SuitableOutputChecker.Callback callback, int i) {
        this.f2337O_0001 = i;
        this.f2338O_0002 = callback;
    }

    @Override // androidx.media3.common.util.BackgroundThreadStateHandler.StateChangeListener
    public final void onStateChanged(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        Boolean bool2 = (Boolean) obj2;
        switch (this.f2337O_0001) {
            case 0:
                DefaultSuitableOutputChecker.ImplApi23.lambda$enable$0(this.f2338O_0002, bool, bool2);
                break;
            default:
                DefaultSuitableOutputChecker.ImplApi35.lambda$enable$0(this.f2338O_0002, bool, bool2);
                break;
        }
    }
}
