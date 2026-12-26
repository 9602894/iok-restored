package androidx.media3.exoplayer.mediacodec;

import androidx.media3.common.Format;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0014 implements MediaCodecUtil.ScoreProvider {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2609O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Format f2610O_0002;

    public /* synthetic */ O_0014(Format format, int i) {
        this.f2609O_0001 = i;
        this.f2610O_0002 = format;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.ScoreProvider
    public final int getScore(Object obj) {
        switch (this.f2609O_0001) {
            case 0:
                return MediaCodecUtil.lambda$getDecoderInfosSortedByFullFormatSupport$1(this.f2610O_0002, (MediaCodecInfo) obj);
            default:
                return MediaCodecUtil.lambda$getDecoderInfosSortedByFormatSupport$0(this.f2610O_0002, (MediaCodecInfo) obj);
        }
    }
}
