package androidx.media3.exoplayer.offline;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0006 implements Handler.Callback {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2613O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Object f2614O_0002;

    public /* synthetic */ O_0006(Object obj, int i) {
        this.f2613O_0001 = i;
        this.f2614O_0002 = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        switch (this.f2613O_0001) {
            case 0:
                return ((DownloadHelper.MediaPreparer) this.f2614O_0002).handleDownloadHelperCallbackMessage(message);
            default:
                return ((DownloadManager) this.f2614O_0002).handleMainMessage(message);
        }
    }
}
