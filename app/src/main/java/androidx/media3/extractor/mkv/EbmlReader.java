package androidx.media3.extractor.mkv;
import java.io.IOException;

import androidx.media3.extractor.ExtractorInput;
import androidx.media3.common.ParserException;

/* JADX INFO: loaded from: classes.dex */
interface EbmlReader {
    void init(EbmlProcessor ebmlProcessor);

    boolean read(ExtractorInput extractorInput) throws IOException;

    void reset();
}
