package androidx.media3.exoplayer.source;

import android.net.Uri;
import androidx.media3.common.Format;
import androidx.media3.common.util.Consumer;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.text.SubtitleParser;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0003 implements ExtractorsFactory, Consumer {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ Object f2635O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Object f2636O_0002;

    public /* synthetic */ O_0003(Object obj, Object obj2) {
        this.f2635O_0001 = obj;
        this.f2636O_0002 = obj2;
    }

    @Override // androidx.media3.common.util.Consumer
    public void accept(Object obj) {
        ((MediaSourceEventListener.EventDispatcher) this.f2635O_0001).lambda$downstreamFormatChanged$5((MediaLoadData) this.f2636O_0002, (MediaSourceEventListener) obj);
    }

    @Override // androidx.media3.extractor.ExtractorsFactory
    public Extractor[] createExtractors() {
        return ((DefaultMediaSourceFactory) this.f2635O_0001).lambda$createMediaSource$0((Format) this.f2636O_0002);
    }

    @Override // androidx.media3.extractor.ExtractorsFactory
    public /* synthetic */ ExtractorsFactory experimentalSetCodecsToParseWithinGopSampleDependencies(int i) {
        return androidx.media3.extractor.O_0003.O_0002(this, i);
    }

    @Override // androidx.media3.extractor.ExtractorsFactory
    public /* synthetic */ ExtractorsFactory experimentalSetTextTrackTranscodingEnabled(boolean z) {
        return androidx.media3.extractor.O_0003.O_0003(this, z);
    }

    @Override // androidx.media3.extractor.ExtractorsFactory
    public /* synthetic */ ExtractorsFactory setSubtitleParserFactory(SubtitleParser.Factory factory) {
        return androidx.media3.extractor.O_0003.O_0006(this, factory);
    }

    @Override // androidx.media3.extractor.ExtractorsFactory
    public /* synthetic */ Extractor[] createExtractors(Uri uri, Map map) {
        return androidx.media3.extractor.O_0003.O_0001(this, uri, map);
    }
}
