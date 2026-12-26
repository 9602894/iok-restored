package androidx.media3.extractor.mkv;

import androidx.media3.extractor.ExtractorInput;
import androidx.media3.common.ParserException;

/* JADX INFO: loaded from: classes.dex */
interface EbmlReader {
    void init(EbmlProcessor ebmlProcessor);

    boolean read(ExtractorInput extractorInput) throws ParserException;

    void reset();
}
