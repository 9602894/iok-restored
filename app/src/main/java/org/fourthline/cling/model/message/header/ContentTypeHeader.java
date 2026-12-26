package org.fourthline.cling.model.message.header;

import org.seamless.util.O_0002;

/* JADX INFO: loaded from: classes2.dex */
public class ContentTypeHeader extends UpnpHeader<O_0002> {
    public static final O_0002 DEFAULT_CONTENT_TYPE = O_0002.O_0001("text/xml");
    public static final O_0002 DEFAULT_CONTENT_TYPE_UTF8 = O_0002.O_0001("text/xml;charset=\"utf-8\"");

    public ContentTypeHeader() {
        setValue(DEFAULT_CONTENT_TYPE);
    }

    @Override // org.fourthline.cling.model.message.header.UpnpHeader
    public String getString() {
        return getValue().toString();
    }

    public boolean isText() {
        return getValue() != null && getValue().f4530O_0001.equals(DEFAULT_CONTENT_TYPE.f4530O_0001);
    }

    public boolean isUDACompliantXML() {
        return isText() && getValue().f4531O_0002.equals(DEFAULT_CONTENT_TYPE.f4531O_0002);
    }

    @Override // org.fourthline.cling.model.message.header.UpnpHeader
    public void setString(String str) {
        setValue(O_0002.O_0001(str));
    }

    public ContentTypeHeader(O_0002 o_0002) {
        setValue(o_0002);
    }

    public ContentTypeHeader(String str) {
        setString(str);
    }
}
