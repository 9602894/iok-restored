package kotlin.text;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0001 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final Charset f4045O_0001;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        kotlin.jvm.internal.O_0007.O_0006(charsetForName, "forName(\"UTF-8\")");
        f4045O_0001 = charsetForName;
        kotlin.jvm.internal.O_0007.O_0006(Charset.forName("UTF-16"), "forName(\"UTF-16\")");
        kotlin.jvm.internal.O_0007.O_0006(Charset.forName("UTF-16BE"), "forName(\"UTF-16BE\")");
        kotlin.jvm.internal.O_0007.O_0006(Charset.forName("UTF-16LE"), "forName(\"UTF-16LE\")");
        kotlin.jvm.internal.O_0007.O_0006(Charset.forName("US-ASCII"), "forName(\"US-ASCII\")");
        kotlin.jvm.internal.O_0007.O_0006(Charset.forName("ISO-8859-1"), "forName(\"ISO-8859-1\")");
    }
}
