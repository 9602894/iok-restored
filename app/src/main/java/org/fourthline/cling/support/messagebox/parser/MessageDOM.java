package org.fourthline.cling.support.messagebox.parser;

import javax.xml.xpath.XPath;
import org.seamless.xml.O_0003;
import org.w3c.dom.Document;

/* JADX INFO: loaded from: classes2.dex */
public class MessageDOM extends O_0003 {
    public static final String NAMESPACE_URI = "urn:samsung-com:messagebox-1-0";

    public MessageDOM(Document document) {
        super(document);
    }

    public MessageElement createRoot(XPath xPath, String str) {
        super.createRoot(str);
        return m749getRoot(xPath);
    }

    @Override // org.seamless.xml.O_0003
    public String getRootElementNamespace() {
        return NAMESPACE_URI;
    }

    /* JADX INFO: renamed from: copy, reason: merged with bridge method [inline-methods] */
    public MessageDOM m748copy() {
        return new MessageDOM((Document) getW3CDocument().cloneNode(true));
    }

    /* JADX INFO: renamed from: getRoot, reason: merged with bridge method [inline-methods] */
    public MessageElement m749getRoot(XPath xPath) {
        return new MessageElement(xPath, getW3CDocument().getDocumentElement());
    }
}
