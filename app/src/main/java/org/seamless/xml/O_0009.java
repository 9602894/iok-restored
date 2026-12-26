package org.seamless.xml;

import java.util.ArrayList;
import java.util.Collection;
import javax.xml.namespace.QName;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0009 {
    private Element element;
    private final XPath xpath;
    public final O_0005 PARENT_BUILDER = createParentBuilder(this);
    public final O_0006 CHILD_BUILDER = createChildBuilder(this);

    public O_0009(XPath xPath, Element element) {
        this.xpath = xPath;
        this.element = element;
    }

    public O_0009 adoptOrImport(Document document, O_0009 o_0009, boolean z) {
        if (document != null) {
            return z ? this.CHILD_BUILDER.build((Element) document.importNode(o_0009.getW3CElement(), true)) : this.CHILD_BUILDER.build((Element) document.adoptNode(o_0009.getW3CElement()));
        }
        return o_0009;
    }

    public O_0009 appendChild(O_0009 o_0009, boolean z) {
        O_0009 o_0009AdoptOrImport = adoptOrImport(getW3CElement().getOwnerDocument(), o_0009, z);
        getW3CElement().appendChild(o_0009AdoptOrImport.getW3CElement());
        return o_0009AdoptOrImport;
    }

    public O_0009 createChild(String str) {
        return createChild(str, null);
    }

    public abstract O_0006 createChildBuilder(O_0009 o_0009);

    public abstract O_0005 createParentBuilder(O_0009 o_0009);

    public O_0009 findChildWithIdentifier(String str) {
        Collection<O_0009> xPathChildElements = getXPathChildElements(this.CHILD_BUILDER, "descendant::" + prefix("*") + "[@id=\"" + str + "\"]");
        if (xPathChildElements.size() == 1) {
            return xPathChildElements.iterator().next();
        }
        return null;
    }

    public O_0009[] findChildren(String str) {
        Collection<O_0009> xPathChildElements = getXPathChildElements(this.CHILD_BUILDER, "descendant::" + prefix(str));
        return (O_0009[]) xPathChildElements.toArray(this.CHILD_BUILDER.newChildrenArray(xPathChildElements.size()));
    }

    public String getAttribute(String str) {
        String attribute = getW3CElement().getAttribute(str);
        if (attribute.length() > 0) {
            return attribute;
        }
        return null;
    }

    public O_0009[] getChildren() {
        NodeList childNodes = getW3CElement().getChildNodes();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < childNodes.getLength(); i++) {
            Node nodeItem = childNodes.item(i);
            if (nodeItem.getNodeType() == 1) {
                arrayList.add(this.CHILD_BUILDER.build((Element) nodeItem));
            }
        }
        return (O_0009[]) arrayList.toArray(this.CHILD_BUILDER.newChildrenArray(arrayList.size()));
    }

    public String getContent() {
        return getW3CElement().getTextContent();
    }

    public String getElementName() {
        return getW3CElement().getNodeName();
    }

    public O_0009 getFirstChild(String str) {
        return getXPathChildElement(this.CHILD_BUILDER, prefix(str) + "[1]");
    }

    public O_0009 getParent() {
        return this.PARENT_BUILDER.build((Element) getW3CElement().getParentNode());
    }

    public O_0009 getRequiredChild(String str) throws O_0013 {
        O_0009[] children = getChildren(str);
        if (children.length == 1) {
            return children[0];
        }
        throw new O_0013("Required single child element of '" + getElementName() + "' not found: " + str);
    }

    public Element getW3CElement() {
        return this.element;
    }

    public O_0009 getXPathChildElement(O_0005 o_0005, String str) {
        Node node = (Node) getXPathResult(getW3CElement(), str, XPathConstants.NODE);
        if (node == null || node.getNodeType() != 1) {
            return null;
        }
        return o_0005.build((Element) node);
    }

    public Collection<O_0009> getXPathChildElements(O_0005 o_0005, String str) {
        return getXPathElements(o_0005, str);
    }

    public Collection getXPathElements(O_0005 o_0005, String str) {
        ArrayList arrayList = new ArrayList();
        NodeList nodeList = (NodeList) getXPathResult(getW3CElement(), str, XPathConstants.NODESET);
        for (int i = 0; i < nodeList.getLength(); i++) {
            arrayList.add(o_0005.build((Element) nodeList.item(i)));
        }
        return arrayList;
    }

    public O_0009 getXPathParentElement(O_0005 o_0005, String str) {
        Node node = (Node) getXPathResult(getW3CElement(), str, XPathConstants.NODE);
        if (node == null || node.getNodeType() != 1) {
            return null;
        }
        return o_0005.build((Element) node);
    }

    public Collection<O_0009> getXPathParentElements(O_0005 o_0005, String str) {
        return getXPathElements(o_0005, str);
    }

    public Object getXPathResult(String str, QName qName) {
        return getXPathResult(getW3CElement(), str, qName);
    }

    public String getXPathString(XPath xPath, String str) {
        return getXPathResult(getW3CElement(), str, null).toString();
    }

    public XPath getXpath() {
        return this.xpath;
    }

    public abstract String prefix(String str);

    public void removeChild(O_0009 o_0009) {
        getW3CElement().removeChild(o_0009.getW3CElement());
    }

    public void removeChildren() {
        NodeList childNodes = getW3CElement().getChildNodes();
        for (int i = 0; i < childNodes.getLength(); i++) {
            getW3CElement().removeChild(childNodes.item(i));
        }
    }

    public O_0009 replaceChild(O_0009 o_0009, O_0009 o_00092, boolean z) {
        O_0009 o_0009AdoptOrImport = adoptOrImport(getW3CElement().getOwnerDocument(), o_00092, z);
        getW3CElement().replaceChild(o_0009AdoptOrImport.getW3CElement(), o_0009.getW3CElement());
        return o_0009AdoptOrImport;
    }

    public void replaceEqualChild(O_0009 o_0009, String str) {
        O_0009 o_0009FindChildWithIdentifier = findChildWithIdentifier(str);
        o_0009FindChildWithIdentifier.getParent().replaceChild(o_0009FindChildWithIdentifier, o_0009.findChildWithIdentifier(str), true);
    }

    public O_0009 setAttribute(String str, String str2) {
        getW3CElement().setAttribute(str, str2);
        return this;
    }

    public O_0009 setContent(String str) {
        getW3CElement().setTextContent(str);
        return this;
    }

    public String toSimpleXMLString() {
        StringBuilder sb = new StringBuilder("<");
        sb.append(getElementName());
        NamedNodeMap attributes = getW3CElement().getAttributes();
        for (int i = 0; i < attributes.getLength(); i++) {
            Node nodeItem = attributes.item(i);
            sb.append(" ");
            sb.append(nodeItem.getNodeName());
            sb.append("=\"");
            sb.append(nodeItem.getTextContent());
            sb.append("\"");
        }
        if (getContent().length() > 0) {
            sb.append(">");
            sb.append(getContent());
            sb.append("</");
            sb.append(getElementName());
            sb.append(">");
        } else {
            sb.append("/>");
        }
        return sb.toString();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("(");
        sb.append(getClass().getSimpleName());
        sb.append(") ");
        sb.append(getW3CElement() == null ? "UNBOUND" : getElementName());
        return sb.toString();
    }

    public O_0009 createChild(String str, String str2) {
        O_0009 o_0009Build = this.CHILD_BUILDER.build(str2 == null ? getW3CElement().getOwnerDocument().createElement(str) : getW3CElement().getOwnerDocument().createElementNS(str2, str));
        getW3CElement().appendChild(o_0009Build.getW3CElement());
        return o_0009Build;
    }

    public Object getXPathResult(Node node, String str, QName qName) {
        try {
            return qName == null ? this.xpath.evaluate(str, node) : this.xpath.evaluate(str, node, qName);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public O_0009[] getChildren(String str) {
        Collection<O_0009> xPathChildElements = getXPathChildElements(this.CHILD_BUILDER, prefix(str));
        return (O_0009[]) xPathChildElements.toArray(this.CHILD_BUILDER.newChildrenArray(xPathChildElements.size()));
    }
}
