package org.seamless.xml;

import org.fourthline.cling.support.messagebox.parser.MessageElement;
import org.w3c.dom.Element;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0005 {
    public O_0005(O_0009 arg0) {
        this.this$0 = null;
        this.element = arg0;
    }

    public O_0009 element;
    final /* synthetic */ O_0009 this$0;

    public O_0005(MessageElement messageElement, O_0009 o_0009) {
        this.this$0 = messageElement;
        this.element = o_0009;
    }

    public abstract O_0009 build(Element element);

    public O_0009 firstChildOrNull(String str) {
        O_0009 firstChild = this.element.getFirstChild(str);
        if (firstChild != null) {
            return build(firstChild.getW3CElement());
        }
        return null;
    }
}
