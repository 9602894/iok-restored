package androidx.media3.datasource;

import android.net.Uri;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0005 implements Callable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2323O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ DataSourceBitmapLoader f2324O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ Object f2325O_0003;

    public /* synthetic */ O_0005(DataSourceBitmapLoader dataSourceBitmapLoader, Object obj, int i) {
        this.f2323O_0001 = i;
        this.f2324O_0002 = dataSourceBitmapLoader;
        this.f2325O_0003 = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f2323O_0001) {
            case 0:
                return this.f2324O_0002.lambda$decodeBitmap$1((byte[]) this.f2325O_0003);
            default:
                return this.f2324O_0002.lambda$loadBitmap$2((Uri) this.f2325O_0003);
        }
    }
}
