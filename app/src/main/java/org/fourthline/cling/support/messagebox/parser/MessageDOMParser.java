package org.fourthline.cling.support.messagebox.parser;

import javax.xml.xpath.XPath;
import org.seamless.xml.O_0012;
import org.seamless.xml.O_0014;
import org.w3c.dom.Document;

/* JADX INFO: loaded from: classes2.dex */
public class MessageDOMParser extends O_0012 {
    public O_0014 createDefaultNamespaceContext(String... strArr) {
        O_0014 o_0014 = new O_0014() { // from class: org.fourthline.cling.support.messagebox.parser.MessageDOMParser.1
            @Override // org.seamless.xml.O_0014
            public String getDefaultNamespaceURI() {
                return MessageDOM.NAMESPACE_URI;
            }
        };
        for (String str : strArr) {
            o_0014.put(str, MessageDOM.NAMESPACE_URI);
        }
        return o_0014;
    }

    public XPath createXPath() {
        return super.createXPath(createDefaultNamespaceContext("m"));
    }

    @Override // org.seamless.xml.O_0012
    public MessageDOM createDOM(Document document) {
        return new MessageDOM(document);
    }
}
