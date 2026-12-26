package org.eclipse.jetty.http;

import java.util.Enumeration;
import java.util.HashMap;
import java.util.MissingResourceException;
import java.util.Properties;
import java.util.ResourceBundle;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0020 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final p_0034.O_0006 f4384O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static int f4385O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public static final p_0015.O_0008 f4386O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public static final p_0024.O_0010 f4387O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public static final p_0024.O_0010 f4388O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public static final p_0024.O_0010 f4389O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public static final p_0024.O_0010 f4390O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public static final p_0024.O_0010 f4391O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public static final p_0024.O_0010 f4392O_0007;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public static final p_0024.O_0010 f4393O_0012;

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public static final p_0024.O_0010 f4394O_0014;

    /* JADX INFO: renamed from: O_0013, reason: collision with root package name */
    public static final p_0024.O_0010 f4395O_0013;

    /* JADX INFO: renamed from: O_0004, reason: collision with root package name */
    public static final p_0024.O_0010 f4396O_0004;

    /* JADX INFO: renamed from: O_0011, reason: collision with root package name */
    public static final p_0024.O_0010 f4397O_0011;

    /* JADX INFO: renamed from: O_0015, reason: collision with root package name */
    public static final p_0024.O_0010 f4398O_0015;

    /* JADX INFO: renamed from: O_0016, reason: collision with root package name */
    public static final HashMap f4399O_0016;

    /* JADX INFO: renamed from: O_0017, reason: collision with root package name */
    public static final HashMap f4400O_0017;

    static {
        Properties properties = p_0034.O_0003.f1983O_0001;
        f4384O_0001 = p_0034.O_0003.O_0001(O_0020.class.getName());
        f4385O_0002 = 15;
        p_0015.O_0008 o_0008 = new p_0015.O_0008(10);
        f4386O_0003 = o_0008;
        o_0008.O_0013(1, "application/x-www-form-urlencoded");
        o_0008.O_0013(2, "message/http");
        f4387O_0006 = o_0008.O_0013(3, "multipart/byteranges");
        f4388O_0005 = o_0008.O_0013(4, "text/html");
        f4389O_0009 = o_0008.O_0013(5, "text/plain");
        f4390O_0008 = o_0008.O_0013(6, "text/xml");
        f4391O_0010 = o_0008.O_0013(7, "text/json");
        f4392O_0007 = o_0008.O_0013(8, "text/html;charset=ISO-8859-1");
        f4393O_0012 = o_0008.O_0013(9, "text/plain;charset=ISO-8859-1");
        f4394O_0014 = o_0008.O_0013(10, "text/xml;charset=ISO-8859-1");
        f4395O_0013 = o_0008.O_0013(11, "text/html;charset=UTF-8");
        f4396O_0004 = o_0008.O_0013(12, "text/plain;charset=UTF-8");
        f4397O_0011 = o_0008.O_0013(13, "text/xml;charset=UTF-8");
        f4398O_0015 = o_0008.O_0013(14, "text/json;charset=UTF-8");
        o_0008.O_0013(8, "text/html; charset=ISO-8859-1");
        o_0008.O_0013(9, "text/plain; charset=ISO-8859-1");
        o_0008.O_0013(10, "text/xml; charset=ISO-8859-1");
        o_0008.O_0013(11, "text/html; charset=UTF-8");
        o_0008.O_0013(12, "text/plain; charset=UTF-8");
        o_0008.O_0013(13, "text/xml; charset=UTF-8");
        o_0008.O_0013(14, "text/json; charset=UTF-8");
        f4399O_0016 = new HashMap();
        f4400O_0017 = new HashMap();
        try {
            ResourceBundle bundle = ResourceBundle.getBundle("org/eclipse/jetty/http/mime");
            Enumeration<String> keys = bundle.getKeys();
            while (keys.hasMoreElements()) {
                String strNextElement = keys.nextElement();
                f4399O_0016.put(org.eclipse.jetty.util.O_0022.O_0002(strNextElement), O_0001(bundle.getString(strNextElement)));
            }
        } catch (MissingResourceException e) {
            p_0034.O_0005 o_0005 = (p_0034.O_0005) f4384O_0001;
            o_0005.O_0015(e.toString(), new Object[0]);
            o_0005.O_0005(e);
        }
        try {
            ResourceBundle bundle2 = ResourceBundle.getBundle("org/eclipse/jetty/http/encoding");
            Enumeration<String> keys2 = bundle2.getKeys();
            while (keys2.hasMoreElements()) {
                p_0024.O_0010 o_0010O_0001 = O_0001(keys2.nextElement());
                f4400O_0017.put(o_0010O_0001, bundle2.getString(o_0010O_0001.toString()));
            }
        } catch (MissingResourceException e2) {
            p_0034.O_0005 o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = (p_0034.O_0005) f4384O_0001;
            o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1.O_0015(e2.toString(), new Object[0]);
            o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1.O_0005(e2);
        }
        p_0024.O_0010 o_0010 = f4388O_0005;
        p_0024.O_0010 o_00102 = f4392O_0007;
        o_0010.O_0035(o_00102, "ISO-8859-1");
        o_0010.O_0035(o_00102, "ISO_8859_1");
        o_0010.O_0035(o_00102, "iso-8859-1");
        p_0024.O_0010 o_00103 = f4389O_0009;
        p_0024.O_0010 o_00104 = f4393O_0012;
        o_00103.O_0035(o_00104, "ISO-8859-1");
        o_00103.O_0035(o_00104, "ISO_8859_1");
        o_00103.O_0035(o_00104, "iso-8859-1");
        p_0024.O_0010 o_00105 = f4390O_0008;
        p_0024.O_0010 o_00106 = f4394O_0014;
        o_00105.O_0035(o_00106, "ISO-8859-1");
        o_00105.O_0035(o_00106, "ISO_8859_1");
        o_00105.O_0035(o_00106, "iso-8859-1");
        p_0024.O_0010 o_00107 = f4395O_0013;
        o_0010.O_0035(o_00107, "UTF-8");
        o_0010.O_0035(o_00107, "UTF8");
        o_0010.O_0035(o_00107, "utf8");
        o_0010.O_0035(o_00107, "utf-8");
        p_0024.O_0010 o_00108 = f4396O_0004;
        o_00103.O_0035(o_00108, "UTF-8");
        o_00103.O_0035(o_00108, "UTF8");
        o_00103.O_0035(o_00108, "utf8");
        o_00103.O_0035(o_00108, "utf-8");
        p_0024.O_0010 o_00109 = f4397O_0011;
        o_00105.O_0035(o_00109, "UTF-8");
        o_00105.O_0035(o_00109, "UTF8");
        o_00105.O_0035(o_00109, "utf8");
        o_00105.O_0035(o_00109, "utf-8");
        p_0024.O_0010 o_001010 = f4391O_0010;
        p_0024.O_0010 o_001011 = f4398O_0015;
        o_001010.O_0035(o_001011, "UTF-8");
        o_001010.O_0035(o_001011, "UTF8");
        o_001010.O_0035(o_001011, "utf8");
        o_001010.O_0035(o_001011, "utf-8");
    }

    public static synchronized p_0024.O_0010 O_0001(String str) {
        p_0024.O_0010 o_0010O_0011;
        p_0015.O_0008 o_0008 = f4386O_0003;
        o_0010O_0011 = o_0008.O_0011(str);
        if (o_0010O_0011 == null) {
            int i = f4385O_0002;
            f4385O_0002 = i + 1;
            o_0010O_0011 = o_0008.O_0013(i, str);
        }
        return o_0010O_0011;
    }
}
