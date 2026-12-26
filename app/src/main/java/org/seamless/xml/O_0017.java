package org.seamless.xml;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.logging.Logger;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0017 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final Logger f4539O_0001 = Logger.getLogger(O_0017.class.getName());

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final XmlPullParserFactory f4540O_0002;

    static {
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            f4540O_0002 = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e) {
            f4539O_0001.severe("cannot create XmlPullParserFactory instance: " + e);
        }
    }

    public static XmlPullParser O_0001(String str) throws XmlPullParserException {
        XmlPullParserFactory xmlPullParserFactory = f4540O_0002;
        if (xmlPullParserFactory == null) {
            throw new XmlPullParserException("no XML Pull parser factory");
        }
        XmlPullParser xmlPullParserNewPullParser = xmlPullParserFactory.newPullParser();
        try {
            xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(str.getBytes("UTF-8")), "UTF-8");
            return xmlPullParserNewPullParser;
        } catch (UnsupportedEncodingException unused) {
            throw new XmlPullParserException("UTF-8: unsupported encoding");
        }
    }

    public static String O_0002(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        boolean z = false;
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '&') {
                String strSubstring = str.substring(i, Math.min(i + 10, str.length()));
                if (strSubstring.startsWith("&#") || strSubstring.startsWith("&lt;") || strSubstring.startsWith("&gt;") || strSubstring.startsWith("&amp;") || strSubstring.startsWith("&apos;") || strSubstring.startsWith("&quot;")) {
                    sb.append(cCharAt);
                } else {
                    sb.append("&amp;");
                    z = true;
                }
            } else {
                sb.append(cCharAt);
            }
        }
        if (z) {
            f4539O_0001.warning("fixed badly encoded entities in XML");
        }
        return sb.toString();
    }

    public static void O_0003(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1) {
                throw new IOException(p_0008.O_0001.O_0014("tag '", str, "' not found"));
            }
            if (next == 2 && xmlPullParser.getName().equals(str)) {
                return;
            }
        }
    }
}
