package androidx.media3.exoplayer.rtsp;

import com.google.common.collect.O_0027;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class RtspPlayResponse {
    public final RtspSessionTiming sessionTiming;
    public final int status;
    public final O_0027 trackTimingList;

    public RtspPlayResponse(int i, RtspSessionTiming rtspSessionTiming, List<RtspTrackTiming> list) {
        this.status = i;
        this.sessionTiming = rtspSessionTiming;
        this.trackTimingList = O_0027.copyOf((Collection) list);
    }
}
