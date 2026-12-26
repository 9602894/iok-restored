package p_0065;

import java.io.CharConversionException;
import java.io.IOException;
import java.io.OutputStream;
import java.text.MessageFormat;
import java.util.ResourceBundle;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0012 extends OutputStream {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final ResourceBundle f1673O_0001 = ResourceBundle.getBundle("javax.servlet.LocalStrings");

    public void O_0001(String str) throws IOException {
        if (str == null) {
            str = "null";
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if ((65280 & cCharAt) != 0) {
                throw new CharConversionException(MessageFormat.format(f1673O_0001.getString("err.not_iso8859_1"), Character.valueOf(cCharAt)));
            }
            write(cCharAt);
        }
    }
}
