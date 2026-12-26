package androidx.media3.extractor.text;

import p_0023.O_0019;
import androidx.media3.common.util.Consumer;
import com.google.common.collect.O_0066;
import com.google.common.collect.O_0027;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class O_0002 {
    public static void O_0001(SubtitleParser subtitleParser, byte[] bArr, SubtitleParser.OutputOptions outputOptions, Consumer consumer) {
        subtitleParser.parse(bArr, 0, bArr.length, outputOptions, consumer);
    }

    public static Subtitle O_0002(SubtitleParser subtitleParser, byte[] bArr, int i, int i2) {
        O_0066 o_0066Builder = O_0027.builder();
        SubtitleParser.OutputOptions outputOptions = SubtitleParser.OutputOptions.allCues();
        Objects.requireNonNull(o_0066Builder);
        subtitleParser.parse(bArr, i, i2, outputOptions, new O_0019(o_0066Builder, 11));
        return new CuesWithTimingSubtitle(o_0066Builder.O_0002());
    }

    public static void O_0003(SubtitleParser subtitleParser) {
    }
}
