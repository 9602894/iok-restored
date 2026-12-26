package androidx.media3.common.util;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0010 implements ThreadFactory {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2320O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ String f2321O_0002;

    public /* synthetic */ O_0010(String str, int i) {
        this.f2320O_0001 = i;
        this.f2321O_0002 = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f2320O_0001) {
            case 0:
                return Util.lambda$newSingleThreadExecutor$3(this.f2321O_0002, runnable);
            default:
                return Util.lambda$newSingleThreadScheduledExecutor$4(this.f2321O_0002, runnable);
        }
    }
}
