package androidx.media3.exoplayer.video;

import androidx.media3.common.Format;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.exoplayer.DecoderReuseEvaluation;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0008 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2730O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Object f2731O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ Object f2732O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final /* synthetic */ Object f2733O_0006;

    public /* synthetic */ O_0008(Object obj, int i, Object obj2, Object obj3) {
        this.f2730O_0001 = i;
        this.f2731O_0002 = obj;
        this.f2732O_0003 = obj2;
        this.f2733O_0006 = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2730O_0001) {
            case 0:
                ((PlaybackVideoGraphWrapper.InputVideoSink) this.f2731O_0002).lambda$onError$1((VideoSink.Listener) this.f2732O_0003, (VideoFrameProcessingException) this.f2733O_0006);
                break;
            default:
                ((VideoRendererEventListener.EventDispatcher) this.f2731O_0002).lambda$inputFormatChanged$2((Format) this.f2732O_0003, (DecoderReuseEvaluation) this.f2733O_0006);
                break;
        }
    }
}
