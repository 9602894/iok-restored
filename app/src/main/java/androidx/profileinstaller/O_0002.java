package androidx.profileinstaller;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0002 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2796O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Context f2797O_0002;

    public /* synthetic */ O_0002(Context context, int i) {
        this.f2796O_0001 = i;
        this.f2797O_0002 = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2796O_0001) {
            case 0:
                ProfileInstallerInitializer.writeInBackground(this.f2797O_0002);
                break;
            default:
                ProfileInstaller.writeProfile(this.f2797O_0002);
                break;
        }
    }
}
