package org.fourthline.cling.support.messagebox.parser;

import p_0008.O_0001;
import javax.xml.xpath.XPath;
import org.seamless.xml.O_0006;
import org.seamless.xml.O_0005;
import org.seamless.xml.O_0009;
import org.w3c.dom.Element;

/* JADX INFO: loaded from: classes2.dex */
public class MessageElement extends O_0009 {
    public static final String XPATH_PREFIX = "m";

    public MessageElement(XPath xPath, Element element) {
        super(xPath, element);
    }

    @Override // org.seamless.xml.O_0009
    public O_0006 createChildBuilder(O_0009 o_0009) {
        return new O_0006(o_0009) { // from class: org.fourthline.cling.support.messagebox.parser.MessageElement.2
            @Override // org.seamless.xml.O_0005
            public MessageElement build(Element element) {
                return new MessageElement(MessageElement.this.getXpath(), element);
            }

            @Override // org.seamless.xml.O_0006
            public MessageElement[] newChildrenArray(int i) {
                return new MessageElement[i];
            }
        };
    }

    @Override // org.seamless.xml.O_0009
    public O_0005 createParentBuilder(O_0009 o_0009) {
        return new O_0005(o_0009) { // from class: org.fourthline.cling.support.messagebox.parser.MessageElement.1
            @Override // org.seamless.xml.O_0005
            public MessageElement build(Element element) {
                return new MessageElement(MessageElement.this.getXpath(), element);
            }
        };
    }

    @Override // org.seamless.xml.O_0009
    public String prefix(String str) {
        return O_0001.O_0029("m:", str);
    }
}
