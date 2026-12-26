package androidx.media3.exoplayer.video;

import androidx.media3.common.VideoSize;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0005 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2726O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Object f2727O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ Object f2728O_0003;

    public /* synthetic */ O_0005(Object obj, Object obj2, int i) {
        this.f2726O_0001 = i;
        this.f2728O_0003 = obj;
        this.f2727O_0002 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2726O_0001) {
            case 0:
                ((DefaultVideoSink.FrameRendererImpl) this.f2728O_0003).lambda$onVideoSizeChanged$0((VideoSize) this.f2727O_0002);
                break;
            case 1:
                ((VideoSink.Listener) this.f2728O_0003).onVideoSizeChanged((VideoSize) this.f2727O_0002);
                break;
            case 2:
                ((VideoRendererEventListener.EventDispatcher) this.f2728O_0003).lambda$videoSizeChanged$5((VideoSize) this.f2727O_0002);
                break;
            case 3:
                ((VideoRendererEventListener.EventDispatcher) this.f2728O_0003).lambda$videoCodecError$9((Exception) this.f2727O_0002);
                break;
            default:
                ((VideoRendererEventListener.EventDispatcher) this.f2728O_0003).lambda$decoderReleased$7((String) this.f2727O_0002);
                break;
        }
    }
}
