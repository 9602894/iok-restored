package androidx.media3.exoplayer.source;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0002 implements Handler.Callback {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2633O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ CompositeMediaSource f2634O_0002;

    public /* synthetic */ O_0002(CompositeMediaSource compositeMediaSource, int i) {
        this.f2633O_0001 = i;
        this.f2634O_0002 = compositeMediaSource;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        switch (this.f2633O_0001) {
            case 0:
                return ((ConcatenatingMediaSource) this.f2634O_0002).handleMessage(message);
            default:
                return ((ConcatenatingMediaSource2) this.f2634O_0002).handleMessage(message);
        }
    }
}
