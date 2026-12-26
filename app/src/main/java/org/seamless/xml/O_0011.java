package org.seamless.xml;

import org.xml.sax.Attributes;
import org.xml.sax.helpers.AttributesImpl;
import org.xml.sax.helpers.DefaultHandler;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0011 extends DefaultHandler {
    protected Attributes attributes;
    protected StringBuilder characters;
    protected Object instance;
    protected O_0011 parent;
    protected O_0016 parser;

    public O_0011(Object obj, O_0011 o_0011) {
        this(obj, o_0011.getParser(), o_0011);
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void characters(char[] cArr, int i, int i2) {
        this.characters.append(cArr, i, i2);
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void endElement(String str, String str2, String str3) {
        if (!isLastElement(str, str2, str3)) {
            O_0016.log.finer(getClass().getSimpleName() + " ending: " + str2);
            return;
        }
        O_0016.log.finer(getClass().getSimpleName() + ": last element, switching to parent: " + str2);
        switchToParent();
    }

    public Attributes getAttributes() {
        return this.attributes;
    }

    public String getCharacters() {
        return this.characters.toString();
    }

    public Object getInstance() {
        return this.instance;
    }

    public O_0011 getParent() {
        return this.parent;
    }

    public O_0016 getParser() {
        return this.parser;
    }

    public boolean isLastElement(String str, String str2, String str3) {
        return false;
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startElement(String str, String str2, String str3, Attributes attributes) {
        this.characters = new StringBuilder();
        this.attributes = new AttributesImpl(attributes);
        O_0016.log.finer(getClass().getSimpleName() + " starting: " + str2);
    }

    public void switchToParent() {
        O_0011 o_0011;
        O_0016 o_0016 = this.parser;
        if (o_0016 == null || (o_0011 = this.parent) == null) {
            return;
        }
        o_0016.setContentHandler(o_0011);
        this.attributes = null;
    }

    public O_0011(Object obj, O_0016 o_0016, O_0011 o_0011) {
        this.characters = new StringBuilder();
        this.instance = obj;
        this.parser = o_0016;
        this.parent = o_0011;
        if (o_0016 != null) {
            o_0016.setContentHandler(this);
        }
    }
}
