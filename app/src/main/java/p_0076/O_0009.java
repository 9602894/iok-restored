package p_0076;

import androidx.media3.exoplayer.audio.AudioRendererEventListener;
import androidx.media3.exoplayer.source.preload.PreloadMediaSource;
import xyz.doikki.videoplayer.player.AbstractPlayer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0009 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f990O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ long f991O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ Object f992O_0003;

    public /* synthetic */ O_0009(Object obj, long j, int i) {
        this.f990O_0001 = i;
        this.f992O_0003 = obj;
        this.f991O_0002 = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f990O_0001) {
            case 0:
                O_0008 o_0008 = (O_0008) this.f992O_0003;
                long j = this.f991O_0002;
                o_0008.mPlayerEventListener.onInfo(j == 100 ? 702 : 701, (int) j);
                break;
            case 1:
                AbstractPlayer abstractPlayer = (AbstractPlayer) this.f992O_0003;
                abstractPlayer.seekTo(this.f991O_0002);
                abstractPlayer.start();
                break;
            case 2:
                ((AudioRendererEventListener.EventDispatcher) this.f992O_0003).lambda$positionAdvancing$3(this.f991O_0002);
                break;
            default:
                ((PreloadMediaSource) this.f992O_0003).lambda$preload$0(this.f991O_0002);
                break;
        }
    }
}
