package androidx.media3.extractor;

import android.net.Uri;
import androidx.media3.extractor.text.SubtitleParser;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class O_0003 {
    public static Extractor[] O_0001(ExtractorsFactory extractorsFactory, Uri uri, Map map) {
        return extractorsFactory.createExtractors();
    }

    public static /* synthetic */ Extractor[] O_0005() {
        return new Extractor[0];
    }

    public static ExtractorsFactory O_0002(ExtractorsFactory extractorsFactory, int i) {
        return extractorsFactory;
    }

    public static ExtractorsFactory O_0003(ExtractorsFactory extractorsFactory, boolean z) {
        return extractorsFactory;
    }

    public static ExtractorsFactory O_0006(ExtractorsFactory extractorsFactory, SubtitleParser.Factory factory) {
        return extractorsFactory;
    }
}
