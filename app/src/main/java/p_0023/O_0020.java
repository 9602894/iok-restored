package p_0023;

import android.os.Handler;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.DeviceInfo;
import androidx.media3.common.FlagSet;
import androidx.media3.common.Metadata;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.Tracks;
import androidx.media3.common.VideoSize;
import androidx.media3.common.text.Cue;
import androidx.media3.common.text.CueGroup;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector;
import com.quickjs.JSArray;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import okhttp3.WebSocket;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0020 implements com.quickjs.O_0020, ListenerSet.Event, ListenerSet.IterationFinishedEvent, p_0044.O_0002 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f1519O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Object f1520O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ Object f1521O_0003;

    public /* synthetic */ O_0020(Object obj, Object obj2, int i) {
        this.f1519O_0001 = i;
        this.f1520O_0002 = obj;
        this.f1521O_0003 = obj2;
    }

    @Override // p_0044.O_0002
    public void O_0001(int i) {
        com.github.tvbox.osc.ui.dialog.O_0019 o_0019 = (com.github.tvbox.osc.ui.dialog.O_0019) this.f1520O_0002;
        p_0037.O_0014 o_0014 = (p_0037.O_0014) this.f1521O_0003;
        o_0014.notifyItemChanged(0);
        if (i != -1) {
            o_0014.notifyItemChanged(i);
        }
        o_0019.dismiss();
    }

    @Override // com.quickjs.O_0020
    public void O_0002(JSArray jSArray) {
        switch (this.f1519O_0001) {
            case 0:
                O_0030 o_0030 = (O_0030) this.f1520O_0002;
                o_0030.getClass();
                int iO_0014 = jSArray.O_0014(0);
                String strO_0004 = jSArray.O_0004(1);
                ConcurrentHashMap concurrentHashMap = o_0030.f1541O_0001;
                WebSocket webSocket = (WebSocket) this.f1521O_0003;
                concurrentHashMap.remove(webSocket.request().url().toString());
                webSocket.close(iO_0014, strO_0004);
                break;
            default:
                O_0030 o_00302 = (O_0030) this.f1520O_0002;
                o_00302.getClass();
                String str = ((O_0029) this.f1521O_0003).f1539O_0006 + "-" + jSArray.O_0004(0);
                p_0007.O_0009 o_0009 = o_00302.f1543O_0003;
                Runnable runnable = (Runnable) ((HashMap) o_0009.f83O_0003).remove(str);
                if (runnable != null) {
                    ((Handler) o_0009.f82O_0002).removeCallbacks(runnable);
                }
                break;
        }
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        switch (this.f1519O_0001) {
            case 2:
                ((AnalyticsListener) obj).onPlaybackParametersChanged((AnalyticsListener.EventTime) this.f1520O_0002, (PlaybackParameters) this.f1521O_0003);
                break;
            case 3:
                ((AnalyticsListener) obj).onTrackSelectionParametersChanged((AnalyticsListener.EventTime) this.f1520O_0002, (TrackSelectionParameters) this.f1521O_0003);
                break;
            case 4:
                ((AnalyticsListener) obj).onAvailableCommandsChanged((AnalyticsListener.EventTime) this.f1520O_0002, (Player.Commands) this.f1521O_0003);
                break;
            case 5:
            default:
                ((AnalyticsListener) obj).onCues((AnalyticsListener.EventTime) this.f1520O_0002, (CueGroup) this.f1521O_0003);
                break;
            case 6:
                ((AnalyticsListener) obj).onAudioAttributesChanged((AnalyticsListener.EventTime) this.f1520O_0002, (AudioAttributes) this.f1521O_0003);
                break;
            case 7:
                ((AnalyticsListener) obj).onMetadata((AnalyticsListener.EventTime) this.f1520O_0002, (Metadata) this.f1521O_0003);
                break;
            case 8:
                ((AnalyticsListener) obj).onTracksChanged((AnalyticsListener.EventTime) this.f1520O_0002, (Tracks) this.f1521O_0003);
                break;
            case 9:
                ((AnalyticsListener) obj).onCues((AnalyticsListener.EventTime) this.f1520O_0002, (List<Cue>) this.f1521O_0003);
                break;
            case 10:
                ((AnalyticsListener) obj).onDeviceInfoChanged((AnalyticsListener.EventTime) this.f1520O_0002, (DeviceInfo) this.f1521O_0003);
                break;
            case 11:
                DefaultAnalyticsCollector.lambda$onVideoSizeChanged$59((AnalyticsListener.EventTime) this.f1520O_0002, (VideoSize) this.f1521O_0003, (AnalyticsListener) obj);
                break;
        }
    }

    @Override // androidx.media3.common.util.ListenerSet.IterationFinishedEvent
    public void invoke(Object obj, FlagSet flagSet) {
        ((DefaultAnalyticsCollector) this.f1520O_0002).lambda$setPlayer$1((Player) this.f1521O_0003, (AnalyticsListener) obj, flagSet);
    }
}
