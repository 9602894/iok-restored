package androidx.media3.extractor.mkv;

import android.net.Uri;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.O_0003;
import androidx.media3.extractor.mp4.FragmentedMp4Extractor;
import androidx.media3.extractor.mp4.Mp4Extractor;
import androidx.media3.extractor.text.SubtitleParser;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0001 implements ExtractorsFactory {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2750O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ SubtitleParser.Factory f2751O_0002;

    public /* synthetic */ O_0001(SubtitleParser.Factory factory, int i) {
        this.f2750O_0001 = i;
        this.f2751O_0002 = factory;
    }

    @Override // androidx.media3.extractor.ExtractorsFactory
    public final Extractor[] createExtractors() {
        switch (this.f2750O_0001) {
            case 0:
                return MatroskaExtractor.lambda$newFactory$0(this.f2751O_0002);
            case 1:
                return FragmentedMp4Extractor.lambda$newFactory$0(this.f2751O_0002);
            default:
                return Mp4Extractor.lambda$newFactory$0(this.f2751O_0002);
        }
    }

    @Override // androidx.media3.extractor.ExtractorsFactory
    public final /* synthetic */ ExtractorsFactory experimentalSetCodecsToParseWithinGopSampleDependencies(int i) {
        int i2 = this.f2750O_0001;
        return O_0003.O_0002(this, i);
    }

    @Override // androidx.media3.extractor.ExtractorsFactory
    public final /* synthetic */ ExtractorsFactory experimentalSetTextTrackTranscodingEnabled(boolean z) {
        int i = this.f2750O_0001;
        return O_0003.O_0003(this, z);
    }

    @Override // androidx.media3.extractor.ExtractorsFactory
    public final /* synthetic */ ExtractorsFactory setSubtitleParserFactory(SubtitleParser.Factory factory) {
        int i = this.f2750O_0001;
        return O_0003.O_0006(this, factory);
    }

    @Override // androidx.media3.extractor.ExtractorsFactory
    public final /* synthetic */ Extractor[] createExtractors(Uri uri, Map map) {
        int i = this.f2750O_0001;
        return O_0003.O_0001(this, uri, map);
    }
}
