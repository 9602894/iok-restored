package org.seamless.xml;

import org.xml.sax.SAXParseException;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0013 extends Exception {
    public O_0013() {
    }

    public O_0013(String str) {
        super(str);
    }

    public O_0013(String str, Throwable th) {
        super(str, th);
    }

    public O_0013(Throwable th) {
        super(th);
    }

    public O_0013(SAXParseException sAXParseException) {
        super("(Line/Column: " + sAXParseException.getLineNumber() + ":" + sAXParseException.getColumnNumber() + ") " + sAXParseException.getMessage());
    }
}
