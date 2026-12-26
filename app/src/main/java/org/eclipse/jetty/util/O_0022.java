package org.eclipse.jetty.util;

import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.Properties;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0022 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final p_0034.O_0006 f4491O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final Charset f4492O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public static final char[] f4493O_0003;

    static {
        Properties properties = p_0034.O_0003.f1983O_0001;
        f4491O_0001 = p_0034.O_0003.O_0001(O_0022.class.getName());
        System.getProperty("line.separator", "\n");
        Charset.forName("UTF-8");
        f4492O_0002 = Charset.forName("ISO-8859-1");
        f4493O_0003 = new char[]{0, 1, 2, 3, 4, 5, 6, 7, '\b', '\t', '\n', 11, '\f', '\r', 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, ' ', '!', '\"', '#', '$', '%', '&', '\'', '(', ')', '*', '+', ',', '-', '.', '/', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', ':', ';', '<', '=', '>', '?', '@', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '[', '\\', ']', '^', '_', '`', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '{', '|', '}', '~', 127};
    }

    public static void O_0001(StringBuilder sb, int i) {
        if (i < 100) {
            sb.append((char) ((i / 10) + 48));
            sb.append((char) ((i % 10) + 48));
        }
    }

    public static String O_0002(String str) {
        int i;
        char[] cArr;
        char[] charArray;
        char c;
        int length = str.length();
        while (true) {
            i = length - 1;
            cArr = f4493O_0003;
            if (length <= 0) {
                charArray = null;
                break;
            }
            char cCharAt = str.charAt(i);
            if (cCharAt <= 127 && cCharAt != (c = cArr[cCharAt])) {
                charArray = str.toCharArray();
                charArray[i] = c;
                break;
            }
            length = i;
        }
        while (true) {
            int i2 = i - 1;
            if (i <= 0) {
                break;
            }
            char c2 = charArray[i2];
            if (c2 <= 127) {
                charArray[i2] = cArr[c2];
            }
            i = i2;
        }
        return charArray == null ? str : new String(charArray);
    }

    public static byte[] O_0003(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (Exception e) {
            ((p_0034.O_0005) f4491O_0001).O_0016(e);
            return str.getBytes();
        }
    }

    public static String O_0006(String str, String str2, String str3) {
        int length = 0;
        int iIndexOf = str.indexOf(str2, 0);
        if (iIndexOf == -1) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str3.length() + str.length());
        do {
            sb.append(str.substring(length, iIndexOf));
            sb.append(str3);
            length = str2.length() + iIndexOf;
            iIndexOf = str.indexOf(str2, length);
        } while (iIndexOf != -1);
        if (length < str.length()) {
            sb.append(str.substring(length, str.length()));
        }
        return sb.toString();
    }

    public static String O_0005(String str, byte[] bArr, int i, int i2) {
        try {
            return new String(bArr, i, i2, str);
        } catch (UnsupportedEncodingException e) {
            throw new IllegalArgumentException(e);
        }
    }
}
