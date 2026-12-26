package androidx.media3.exoplayer.analytics;

import androidx.media3.common.Format;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.DecoderReuseEvaluation;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0018 implements ListenerSet.Event {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2499O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f2500O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ Format f2501O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final /* synthetic */ DecoderReuseEvaluation f2502O_0006;

    public /* synthetic */ O_0018(AnalyticsListener.EventTime eventTime, Format format, DecoderReuseEvaluation decoderReuseEvaluation, int i) {
        this.f2499O_0001 = i;
        this.f2500O_0002 = eventTime;
        this.f2501O_0003 = format;
        this.f2502O_0006 = decoderReuseEvaluation;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f2499O_0001) {
            case 0:
                ((AnalyticsListener) obj).onVideoInputFormatChanged(this.f2500O_0002, this.f2501O_0003, this.f2502O_0006);
                break;
            default:
                ((AnalyticsListener) obj).onAudioInputFormatChanged(this.f2500O_0002, this.f2501O_0003, this.f2502O_0006);
                break;
        }
    }
}
