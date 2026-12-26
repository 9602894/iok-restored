package org.seamless.xml;

import org.fourthline.cling.support.messagebox.parser.MessageElement;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0006 extends O_0005 {
    public O_0006(O_0009 arg0) {
        super(arg0);
        this.this$0 = null;
    }

    final /* synthetic */ O_0009 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O_0006(MessageElement messageElement, O_0009 o_0009) {
        super(messageElement, o_0009);
        this.this$0 = messageElement;
    }

    public O_0009[] buildArray(O_0009[] o_0009Arr) {
        O_0009[] o_0009ArrNewChildrenArray = newChildrenArray(o_0009Arr.length);
        for (int i = 0; i < o_0009ArrNewChildrenArray.length; i++) {
            o_0009ArrNewChildrenArray[i] = build(o_0009Arr[i].getW3CElement());
        }
        return o_0009ArrNewChildrenArray;
    }

    public O_0009[] getChildElements() {
        return buildArray(this.element.getChildren());
    }

    public abstract O_0009[] newChildrenArray(int i);

    public O_0009[] getChildElements(String str) {
        return buildArray(this.element.getChildren(str));
    }
}
