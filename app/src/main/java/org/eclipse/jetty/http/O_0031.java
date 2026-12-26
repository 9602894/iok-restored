package org.eclipse.jetty.http;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;
import org.fourthline.cling.model.ServiceReference;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0031 extends HashMap implements Externalizable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static String f4405O_0001 = ":,";
    O_0025 _default;
    List _defaultSingletonList;
    final Set _entrySet;
    final org.eclipse.jetty.util.O_0017 _exactMap;
    boolean _nodefault;
    O_0025 _prefixDefault;
    final org.eclipse.jetty.util.O_0017 _prefixMap;
    final org.eclipse.jetty.util.O_0017 _suffixMap;

    public O_0031() {
        super(11);
        this._prefixMap = new org.eclipse.jetty.util.O_0017();
        this._suffixMap = new org.eclipse.jetty.util.O_0017();
        this._exactMap = new org.eclipse.jetty.util.O_0017();
        this._defaultSingletonList = null;
        this._prefixDefault = null;
        this._default = null;
        this._nodefault = false;
        this._entrySet = entrySet();
    }

    public static boolean O_0017(String str, String str2) {
        int length = str.length() - 2;
        return str.endsWith("/*") && str2.regionMatches(0, str, 0, length) && (str2.length() == length || '/' == str2.charAt(length));
    }

    public static String pathInfo(String str, String str2) {
        if ("".equals(str)) {
            return str2;
        }
        if (str.charAt(0) != '/' || str.length() == 1) {
            return null;
        }
        boolean zO_0017 = O_0017(str, str2);
        if ((!str.equals(str2) || zO_0017) && zO_0017 && str2.length() != str.length() - 2) {
            return str2.substring(str.length() - 2);
        }
        return null;
    }

    public static String pathMatch(String str, String str2) {
        char cCharAt = str.charAt(0);
        if (cCharAt != '/') {
            if (cCharAt == '*' && str2.regionMatches(str2.length() - (str.length() - 1), str, 1, str.length() - 1)) {
                return str2;
            }
            return null;
        }
        if (str.length() == 1 || str.equals(str2)) {
            return str2;
        }
        if (O_0017(str, str2)) {
            return str2.substring(0, str.length() - 2);
        }
        return null;
    }

    public static String relativePath(String str, String str2, String str3) {
        String strPathInfo = pathInfo(str2, str3);
        if (strPathInfo != null) {
            str3 = strPathInfo;
        }
        if (str3.startsWith("./")) {
            str3 = str3.substring(2);
        }
        if (!str.endsWith(ServiceReference.DELIMITER)) {
            return str3.startsWith(ServiceReference.DELIMITER) ? str.concat(str3) : p_0008.O_0001.O_0030(str, ServiceReference.DELIMITER, str3);
        }
        if (!str3.startsWith(ServiceReference.DELIMITER)) {
            return str.concat(str3);
        }
        StringBuilder sbO_0020 = p_0008.O_0001.O_0020(str);
        sbO_0020.append(str3.substring(1));
        return sbO_0020.toString();
    }

    public static void setPathSpecSeparators(String str) {
        f4405O_0001 = str;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void clear() {
        this._exactMap.clear();
        this._prefixMap.clear();
        this._suffixMap.clear();
        this._default = null;
        this._defaultSingletonList = null;
        super.clear();
    }

    public boolean containsMatch(String str) {
        O_0025 match = getMatch(str);
        return (match == null || match.equals(this._default)) ? false : true;
    }

    public Object getLazyMatches(String str) {
        if (str == null) {
            return org.eclipse.jetty.util.O_0010.getList(null);
        }
        int length = str.length();
        int iIndexOf = 0;
        Map.Entry entry = this._exactMap.getEntry(str, 0, length);
        Object objAdd = entry != null ? org.eclipse.jetty.util.O_0010.add(null, entry.getValue()) : null;
        int iLastIndexOf = length - 1;
        while (true) {
            iLastIndexOf = str.lastIndexOf(47, iLastIndexOf - 1);
            if (iLastIndexOf < 0) {
                break;
            }
            Map.Entry entry2 = this._prefixMap.getEntry(str, 0, iLastIndexOf);
            if (entry2 != null) {
                objAdd = org.eclipse.jetty.util.O_0010.add(objAdd, entry2.getValue());
            }
        }
        O_0025 o_0025 = this._prefixDefault;
        if (o_0025 != null) {
            objAdd = org.eclipse.jetty.util.O_0010.add(objAdd, o_0025);
        }
        while (true) {
            iIndexOf = str.indexOf(46, iIndexOf + 1);
            if (iIndexOf <= 0) {
                break;
            }
            Map.Entry entry3 = this._suffixMap.getEntry(str, iIndexOf + 1, (length - iIndexOf) - 1);
            if (entry3 != null) {
                objAdd = org.eclipse.jetty.util.O_0010.add(objAdd, entry3.getValue());
            }
        }
        O_0025 o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001 = this._default;
        if (o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001 != null) {
            return objAdd == null ? this._defaultSingletonList : org.eclipse.jetty.util.O_0010.add(objAdd, o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001);
        }
        return objAdd;
    }

    public O_0025 getMatch(String str) {
        Map.Entry entry;
        Map.Entry entry2;
        Map.Entry entry3;
        if (str == null) {
            return null;
        }
        int length = str.length();
        int iIndexOf = 0;
        if (length == 1 && str.charAt(0) == '/' && (entry3 = (Map.Entry) this._exactMap.get("")) != null) {
            return (O_0025) entry3;
        }
        Map.Entry entry4 = this._exactMap.getEntry(str, 0, length);
        if (entry4 != null) {
            return (O_0025) entry4.getValue();
        }
        int iLastIndexOf = length;
        do {
            iLastIndexOf = str.lastIndexOf(47, iLastIndexOf - 1);
            if (iLastIndexOf < 0) {
                O_0025 o_0025 = this._prefixDefault;
                if (o_0025 != null) {
                    return o_0025;
                }
                do {
                    iIndexOf = str.indexOf(46, iIndexOf + 1);
                    if (iIndexOf <= 0) {
                        return this._default;
                    }
                    entry = this._suffixMap.getEntry(str, iIndexOf + 1, (length - iIndexOf) - 1);
                } while (entry == null);
                return (O_0025) entry.getValue();
            }
            entry2 = this._prefixMap.getEntry(str, 0, iLastIndexOf);
        } while (entry2 == null);
        return (O_0025) entry2.getValue();
    }

    public List getMatches(String str) {
        return org.eclipse.jetty.util.O_0010.getList(getLazyMatches(str));
    }

    public Object match(String str) {
        O_0025 match = getMatch(str);
        if (match != null) {
            return match.getValue();
        }
        return null;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        String string = obj.toString();
        if ("".equals(string.trim())) {
            O_0025 o_0025 = new O_0025("", obj2);
            o_0025.f4403O_0003 = "";
            this._exactMap.put("", (Object) o_0025);
            return super.put("", obj2);
        }
        StringTokenizer stringTokenizer = new StringTokenizer(string, f4405O_0001);
        Object obj3 = null;
        while (stringTokenizer.hasMoreTokens()) {
            String strNextToken = stringTokenizer.nextToken();
            if (!strNextToken.startsWith(ServiceReference.DELIMITER) && !strNextToken.startsWith("*.")) {
                throw new IllegalArgumentException(p_0008.O_0001.O_0014("PathSpec ", strNextToken, ". must start with '/' or '*.'"));
            }
            Object objPut = super.put(strNextToken, obj2);
            O_0025 o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001 = new O_0025(strNextToken, obj2);
            if (strNextToken.equals(strNextToken)) {
                if (strNextToken.equals("/*")) {
                    this._prefixDefault = o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001;
                } else if (strNextToken.endsWith("/*")) {
                    String strO_0006 = p_0008.O_0001.O_0006(2, 0, strNextToken);
                    o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001.f4403O_0003 = strO_0006;
                    this._prefixMap.put(strO_0006, (Object) o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001);
                    this._exactMap.put(strO_0006, (Object) o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001);
                    this._exactMap.put(strNextToken.substring(0, strNextToken.length() - 1), (Object) o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001);
                } else if (strNextToken.startsWith("*.")) {
                    this._suffixMap.put(strNextToken.substring(2), (Object) o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001);
                } else if (!strNextToken.equals(ServiceReference.DELIMITER)) {
                    o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001.f4403O_0003 = strNextToken;
                    this._exactMap.put(strNextToken, (Object) o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001);
                } else if (this._nodefault) {
                    this._exactMap.put(strNextToken, (Object) o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001);
                } else {
                    this._default = o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001;
                    this._defaultSingletonList = Collections.singletonList(o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001);
                }
            }
            obj3 = objPut;
        }
        return obj3;
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) {
        try { putAll((HashMap) objectInput.readObject()); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        if (obj != null) {
            String str = (String) obj;
            if (str.equals("/*")) {
                this._prefixDefault = null;
            } else if (str.endsWith("/*")) {
                this._prefixMap.remove(str.substring(0, str.length() - 2));
                this._exactMap.remove(str.substring(0, str.length() - 1));
                this._exactMap.remove(str.substring(0, str.length() - 2));
            } else if (str.startsWith("*.")) {
                this._suffixMap.remove(str.substring(2));
            } else if (str.equals(ServiceReference.DELIMITER)) {
                this._default = null;
                this._defaultSingletonList = null;
            } else {
                this._exactMap.remove(str);
            }
        }
        return super.remove(obj);
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.writeObject(new HashMap(this));
    }

    public static boolean match(String str, String str2) {
        return match(str, str2, false);
    }

    public static boolean match(String str, String str2, boolean z) {
        if (str.length() == 0) {
            return ServiceReference.DELIMITER.equals(str2);
        }
        char cCharAt = str.charAt(0);
        if (cCharAt == '/') {
            if ((!z && str.length() == 1) || str.equals(str2) || O_0017(str, str2)) {
                return true;
            }
        } else if (cCharAt == '*') {
            return str2.regionMatches((str2.length() - str.length()) + 1, str, 1, str.length() - 1);
        }
        return false;
    }

    public O_0031(boolean z) {
        super(11);
        this._prefixMap = new org.eclipse.jetty.util.O_0017();
        this._suffixMap = new org.eclipse.jetty.util.O_0017();
        this._exactMap = new org.eclipse.jetty.util.O_0017();
        this._defaultSingletonList = null;
        this._prefixDefault = null;
        this._default = null;
        this._nodefault = false;
        this._entrySet = entrySet();
        this._nodefault = z;
    }

    public O_0031(int i) {
        super(i);
        this._prefixMap = new org.eclipse.jetty.util.O_0017();
        this._suffixMap = new org.eclipse.jetty.util.O_0017();
        this._exactMap = new org.eclipse.jetty.util.O_0017();
        this._defaultSingletonList = null;
        this._prefixDefault = null;
        this._default = null;
        this._nodefault = false;
        this._entrySet = entrySet();
    }

    public O_0031(Map map) {
        this._prefixMap = new org.eclipse.jetty.util.O_0017();
        this._suffixMap = new org.eclipse.jetty.util.O_0017();
        this._exactMap = new org.eclipse.jetty.util.O_0017();
        this._defaultSingletonList = null;
        this._prefixDefault = null;
        this._default = null;
        this._nodefault = false;
        putAll(map);
        this._entrySet = entrySet();
    }
}
