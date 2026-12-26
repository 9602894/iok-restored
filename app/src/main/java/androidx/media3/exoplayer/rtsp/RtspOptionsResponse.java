package androidx.media3.exoplayer.rtsp;

import com.google.common.collect.O_0027;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class RtspOptionsResponse {
    public final int status;
    public final O_0027 supportedMethods;

    public RtspOptionsResponse(int i, List<Integer> list) {
        this.status = i;
        this.supportedMethods = O_0027.copyOf((Collection) list);
    }
}
