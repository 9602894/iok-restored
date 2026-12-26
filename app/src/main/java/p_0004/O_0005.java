package p_0004;

import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class O_0005 extends IOException {
    public static final int UNKNOWN = -1;
    private static final long serialVersionUID = 1;
    private final int statusCode;

    public O_0005(int i) {
        this("Http request failed", i);
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    @Deprecated
    public O_0005(String str) {
        this(str, -1);
    }

    public O_0005(String str, int i) {
        this(str, i, null);
    }

    public O_0005(String str, int i, @Nullable Throwable th) {
        super(str + ", status code: " + i, th);
        this.statusCode = i;
    }
}
