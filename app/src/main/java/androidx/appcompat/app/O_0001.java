package androidx.appcompat.app;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0001 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2146O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Context f2147O_0002;

    public /* synthetic */ O_0001(Context context, int i) {
        this.f2146O_0001 = i;
        this.f2147O_0002 = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2146O_0001) {
            case 0:
                AppCompatDelegate.lambda$syncRequestedAndStoredLocales$1(this.f2147O_0002);
                break;
            default:
                AppCompatDelegate.syncRequestedAndStoredLocales(this.f2147O_0002);
                break;
        }
    }
}
