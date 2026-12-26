package androidx.media3.exoplayer.hls;

import android.net.Uri;
import androidx.media3.common.Format;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.text.SubtitleParser;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0004 implements HlsExtractorFactory {
    @Override // androidx.media3.exoplayer.hls.HlsExtractorFactory
    public final HlsMediaChunkExtractor createExtractor(Uri uri, Format format, List list, TimestampAdjuster timestampAdjuster, Map map, ExtractorInput extractorInput, PlayerId playerId) {
        try { return MediaParserHlsMediaChunkExtractor.lambda$static$0(uri, format, list, timestampAdjuster, map, extractorInput, playerId); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
    }

    @Override // androidx.media3.exoplayer.hls.HlsExtractorFactory
    public final /* synthetic */ HlsExtractorFactory experimentalParseSubtitlesDuringExtraction(boolean z) {
        return O_0001.O_0001(this, z);
    }

    @Override // androidx.media3.exoplayer.hls.HlsExtractorFactory
    public final /* synthetic */ HlsExtractorFactory experimentalSetCodecsToParseWithinGopSampleDependencies(int i) {
        return O_0001.O_0002(this, i);
    }

    @Override // androidx.media3.exoplayer.hls.HlsExtractorFactory
    public final /* synthetic */ Format getOutputTextFormat(Format format) {
        return O_0001.O_0003(this, format);
    }

    @Override // androidx.media3.exoplayer.hls.HlsExtractorFactory
    public final /* synthetic */ HlsExtractorFactory setSubtitleParserFactory(SubtitleParser.Factory factory) {
        return O_0001.O_0006(this, factory);
    }
}
