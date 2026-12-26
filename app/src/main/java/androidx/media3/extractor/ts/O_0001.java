package androidx.media3.extractor.ts;

import android.net.Uri;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.O_0003;
import androidx.media3.extractor.text.SubtitleParser;
import androidx.media3.extractor.wav.WavExtractor;
import com.google.androidx.media3.exoplayer.extractor.ts.MyTsExtractor;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0001 implements ExtractorsFactory {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2759O_0001;

    public /* synthetic */ O_0001(int i) {
        this.f2759O_0001 = i;
    }

    @Override // androidx.media3.extractor.ExtractorsFactory
    public final Extractor[] createExtractors() {
        switch (this.f2759O_0001) {
            case 0:
                return Ac4Extractor.lambda$static$0();
            case 1:
                return AdtsExtractor.lambda$static$0();
            case 2:
                return PsExtractor.lambda$static$0();
            case 3:
                return TsExtractor.lambda$static$1();
            case 4:
                return WavExtractor.lambda$static$0();
            default:
                return MyTsExtractor.lambda$static$0();
        }
    }

    @Override // androidx.media3.extractor.ExtractorsFactory
    public final /* synthetic */ ExtractorsFactory experimentalSetCodecsToParseWithinGopSampleDependencies(int i) {
        int i2 = this.f2759O_0001;
        return O_0003.O_0002(this, i);
    }

    @Override // androidx.media3.extractor.ExtractorsFactory
    public final /* synthetic */ ExtractorsFactory experimentalSetTextTrackTranscodingEnabled(boolean z) {
        int i = this.f2759O_0001;
        return O_0003.O_0003(this, z);
    }

    @Override // androidx.media3.extractor.ExtractorsFactory
    public final /* synthetic */ ExtractorsFactory setSubtitleParserFactory(SubtitleParser.Factory factory) {
        int i = this.f2759O_0001;
        return O_0003.O_0006(this, factory);
    }

    @Override // androidx.media3.extractor.ExtractorsFactory
    public final /* synthetic */ Extractor[] createExtractors(Uri uri, Map map) {
        int i = this.f2759O_0001;
        return O_0003.O_0001(this, uri, map);
    }
}
