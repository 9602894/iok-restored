package p_0023;

import p_0037.O_0064;
import android.os.Handler;
import androidx.media3.common.AdViewProvider;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Consumer;
import androidx.media3.exoplayer.hls.HlsInterstitialsAdsLoader;
import androidx.media3.exoplayer.source.MediaLoadData;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.MediaSourceEventListener;
import androidx.media3.exoplayer.source.ads.AdsMediaSource;
import androidx.media3.exoplayer.trackselection.DefaultTrackSelector;
import com.quickjs.JSArray;
import java.util.HashMap;
import java.util.List;
import okhttp3.WebSocket;
import okio.ByteString;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0025 implements com.quickjs.O_0020, Consumer, DefaultTrackSelector.TrackInfo.Factory, O_0064 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f1522O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Object f1523O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ Object f1524O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final /* synthetic */ Object f1525O_0006;

    public /* synthetic */ O_0025(Object obj, int i, Object obj2, Object obj3) {
        this.f1522O_0001 = i;
        this.f1523O_0002 = obj;
        this.f1524O_0003 = obj2;
        this.f1525O_0006 = obj3;
    }

    @Override // com.quickjs.O_0020
    public void O_0002(JSArray jSArray) {
        O_0030 o_0030 = (O_0030) this.f1523O_0002;
        o_0030.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append(((O_0029) this.f1524O_0003).f1539O_0006);
        sb.append("-");
        boolean z = false;
        sb.append(jSArray.O_0004(0));
        String string = sb.toString();
        final String strO_0004 = jSArray.O_0004(1);
        int iO_0014 = jSArray.O_0014(2);
        if (jSArray.O_0011() > 3 && jSArray.O_0007(3)) {
            z = true;
        }
        p_0007.O_0009 o_0009 = o_0030.f1543O_0003;
        if (((HashMap) o_0009.f83O_0003).containsKey(string)) {
            throw new RuntimeException("Error: The task name is existed");
        }
        Handler handler = (Handler) o_0009.f82O_0002;
        HashMap map = (HashMap) o_0009.f83O_0003;
        final WebSocket webSocket = (WebSocket) this.f1525O_0006;
        if (z) {
            final int i = 0;
            O_0026 o_0026 = new O_0026(o_0009, new Runnable() { // from class: O_0023.O_0040
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i) {
                        case 0:
                            webSocket.send(ByteString.decodeHex(strO_0004.toLowerCase()));
                            break;
                        default:
                            webSocket.send(strO_0004);
                            break;
                    }
                }
            }, iO_0014);
            map.put(string, o_0026);
            handler.post(o_0026);
            return;
        }
        final int i2 = 1;
        O_0026 o_00262 = new O_0026(o_0009, new Runnable() { // from class: O_0023.O_0040
            @Override // java.lang.Runnable
            public final void run() {
                switch (i2) {
                    case 0:
                        webSocket.send(ByteString.decodeHex(strO_0004.toLowerCase()));
                        break;
                    default:
                        webSocket.send(strO_0004);
                        break;
                }
            }
        }, iO_0014);
        map.put(string, o_00262);
        handler.post(o_00262);
    }

    @Override // androidx.media3.common.util.Consumer
    public void accept(Object obj) {
        switch (this.f1522O_0001) {
            case 1:
                HlsInterstitialsAdsLoader.lambda$handleContentTimelineChanged$1((AdsMediaSource) this.f1523O_0002, this.f1524O_0003, (Timeline) this.f1525O_0006, (HlsInterstitialsAdsLoader.Listener) obj);
                break;
            case 2:
                ((HlsInterstitialsAdsLoader.Listener) obj).onStart((MediaItem) this.f1523O_0002, this.f1524O_0003, (AdViewProvider) this.f1525O_0006);
                break;
            default:
                ((MediaSourceEventListener.EventDispatcher) this.f1523O_0002).lambda$upstreamDiscarded$4((MediaSource.MediaPeriodId) this.f1524O_0003, (MediaLoadData) this.f1525O_0006, (MediaSourceEventListener) obj);
                break;
        }
    }

    @Override // androidx.media3.exoplayer.trackselection.DefaultTrackSelector.TrackInfo.Factory
    public List create(int i, TrackGroup trackGroup, int[] iArr) {
        return DefaultTrackSelector.lambda$selectTextTrack$4((DefaultTrackSelector.Parameters) this.f1523O_0002, (String) this.f1524O_0003, (String) this.f1525O_0006, i, trackGroup, iArr);
    }
}
