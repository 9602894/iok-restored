package androidx.media3.exoplayer.source;

import android.net.Uri;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.SniffFailure;
import com.google.common.collect.O_0027;
import com.google.errorprone.annotations.InlineMe;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public class UnrecognizedInputFormatException extends ParserException {
    public final O_0027 sniffFailures;
    public final Uri uri;

    @InlineMe(imports = {"com.google.common.collect.ImmutableList"}, replacement = "this(message, uri, ImmutableList.of())")
    @Deprecated
    public UnrecognizedInputFormatException(String str, Uri uri) {
        this(str, uri, O_0027.of());
    }

    public UnrecognizedInputFormatException(String str, Uri uri, List<? extends SniffFailure> list) {
        super(str, null, false, 1);
        this.uri = uri;
        this.sniffFailures = O_0027.copyOf((Collection) list);
    }
}
