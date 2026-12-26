package p_0095;

import p_0004.O_0007;
import p_0065.O_0013;
import p_0087.O_0004;
import p_0087.O_0016;
import p_0087.O_0017;
import p_0087.O_0018;
import java.util.Enumeration;
import java.util.EventListener;
import java.util.HashMap;
import java.util.Properties;
import java.util.concurrent.CopyOnWriteArrayList;
import org.eclipse.jetty.http.O_0020;
import org.eclipse.jetty.util.O_0010;
import org.eclipse.jetty.util.O_0021;
import org.fourthline.cling.model.ServiceReference;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0003 extends O_0008 implements O_0018 {

    /* JADX INFO: renamed from: O_0025, reason: collision with root package name */
    public static final p_0034.O_0006 f1963O_0025;

    /* JADX INFO: renamed from: O_0031, reason: collision with root package name */
    public static final ThreadLocal f1964O_0031;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public org.eclipse.jetty.servlet.O_0008 f1965O_0007;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public final com.bumptech.glide.O_0009 f1966O_0012;

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public final com.bumptech.glide.O_0009 f1967O_0014;

    /* JADX INFO: renamed from: O_0013, reason: collision with root package name */
    public final HashMap f1968O_0013;

    /* JADX INFO: renamed from: O_0004, reason: collision with root package name */
    public String f1969O_0004 = ServiceReference.DELIMITER;

    /* JADX INFO: renamed from: O_0011, reason: collision with root package name */
    public O_0020 f1970O_0011;

    /* JADX INFO: renamed from: O_0015, reason: collision with root package name */
    public EventListener[] f1971O_0015;

    /* JADX INFO: renamed from: O_0016, reason: collision with root package name */
    public p_0034.O_0006 f1972O_0016;

    /* JADX INFO: renamed from: O_0017, reason: collision with root package name */
    public Object f1973O_0017;

    /* JADX INFO: renamed from: O_0022, reason: collision with root package name */
    public Object f1974O_0022;

    /* JADX INFO: renamed from: O_0018, reason: collision with root package name */
    public HashMap f1975O_0018;

    /* JADX INFO: renamed from: O_0021, reason: collision with root package name */
    public boolean f1976O_0021;

    /* JADX INFO: renamed from: O_0019, reason: collision with root package name */
    public final boolean f1977O_0019;

    /* JADX INFO: renamed from: O_0020, reason: collision with root package name */
    public volatile int f1978O_0020;

    static {
        Properties properties = p_0034.O_0003.f1983O_0001;
        f1963O_0025 = p_0034.O_0003.O_0001(O_0003.class.getName());
        f1964O_0031 = new ThreadLocal();
    }

    public O_0003() {
        Integer.getInteger("org.eclipse.jetty.server.Request.maxFormKeys", -1).intValue();
        Integer.getInteger("org.eclipse.jetty.server.Request.maxFormContentSize", -1).intValue();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.f1976O_0021 = false;
        this.f1977O_0019 = true;
        this.f1965O_0007 = null;
        this.f1966O_0012 = new com.bumptech.glide.O_0009(1);
        this.f1967O_0014 = new com.bumptech.glide.O_0009(1);
        this.f1968O_0013 = new HashMap();
        copyOnWriteArrayList.add(new O_0007(24));
    }

    @Override // p_0095.O_0008
    public final void O_0016(String str, O_0017 o_0017, p_0104.O_0002 o_0002, p_0104.O_0003 o_0003) {
        int size = 0;
        Object obj = null;
        p_0065.O_0006 o_0006 = o_0017.f1914O_0010;
        boolean z = o_0017.f1912O_0009;
        o_0017.f1912O_0009 = false;
        try {
            if (z) {
                Object obj2 = this.f1973O_0017;
                if (obj2 != null) {
                    int size2 = O_0010.size(obj2);
                    new O_0013(this.f1965O_0007, o_0002);
                    for (int i = 0; i < size2; i++) {
                        ((O_0016) O_0010.get(this.f1973O_0017, i)).getClass();
                    }
                }
            }
            p_0065.O_0006.REQUEST.equals(o_0006);
            O_0008 o_0008 = this.f1982O_0008;
            if (o_0008 == null || o_0008 != this.f1979O_0005) {
                O_0004 o_0004 = this.f1979O_0005;
                if (o_0004 != null) {
                    o_0004.O_0006(str, o_0017, o_0002, o_0003);
                }
            } else {
                o_0008.O_0016(str, o_0017, o_0002, o_0003);
            }
            if (!z) {
                return;
            }
            if (obj != null) {
                while (true) {
                    if (size <= 0) {
                        return;
                    }
                }
            }
        } catch (Exception e) {
            ((p_0034.O_0005) f1963O_0025).O_0005(e);
            o_0017.f1916O_0012 = true;
            o_0003.O_0003(((org.eclipse.jetty.http.O_0005) e).getStatus(), ((org.eclipse.jetty.http.O_0005) e).getReason());
            if (!z) {
                return;
            }
            if (obj != null) {
                while (true) {
                    if (size <= 0) {
                        return;
                    }
                }
            }
        } finally {
            if (z && this.f1973O_0017 != null) {
                O_0013 o_0013 = new O_0013(this.f1965O_0007, o_0002);
                size = O_0010.size(this.f1973O_0017);
                while (true) {
                    int i2 = size - 1;
                    if (size <= 0) {
                        break;
                    }
                    ((O_0016) O_0010.get(this.f1973O_0017, i2)).getClass();
                    O_0016.O_0001(o_0013);
                    size = i2;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:122:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:124:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:125:0x01f2  */
    @Override // p_0095.O_0008
    public final void O_0017(String str, O_0017 o_0017, p_0104.O_0002 o_0002, p_0104.O_0003 o_0003) throws Throwable {
        String str2;
        String str3;
        String strO_0007;
        String str4;
        boolean z;
        int i;
        boolean z2;
        String strSubstring = str;
        p_0034.O_0006 o_0006 = f1963O_0025;
        p_0034.O_0005 o_0005 = (p_0034.O_0005) o_0006;
        if (o_0005.O_0004()) {
            o_0005.O_0006("scope {}|{}|{} @ {}", o_0017.f1913O_0008, o_0017.O_0007(), o_0017.f1919O_0004, this);
        }
        p_0065.O_0006 o_00062 = o_0017.f1914O_0010;
        org.eclipse.jetty.servlet.O_0008 o_0008 = o_0017.f1911O_0005;
        if (o_0008 != this.f1965O_0007) {
            p_0065.O_0006 o_00063 = p_0065.O_0006.REQUEST;
            if (o_00063.equals(o_00062) || p_0065.O_0006.ASYNC.equals(o_00062)) {
                p_0065.O_0006 o_00064 = o_0017.f1914O_0010;
                i = this.f1978O_0020;
                if (i != 0 || i == 2) {
                    return;
                }
                if (i == 3) {
                    o_0017.f1916O_0012 = true;
                    o_0003.O_0009(503);
                    return;
                }
                if (o_00063.equals(o_00064) && o_0017.f1916O_0012) {
                    return;
                }
                if (this.f1969O_0004.length() > 1) {
                    if (!strSubstring.startsWith(this.f1969O_0004)) {
                        return;
                    }
                    if (str.length() > this.f1969O_0004.length() && strSubstring.charAt(this.f1969O_0004.length()) != '/') {
                        return;
                    }
                    if (this.f1969O_0004.length() == str.length()) {
                        o_0017.f1916O_0012 = true;
                        if (o_0017.O_0009() == null) {
                            o_0003.O_0013(O_0021.O_0017(o_0017.O_0008(), ServiceReference.DELIMITER));
                            return;
                        }
                        o_0003.O_0013(O_0021.O_0017(o_0017.O_0008(), ServiceReference.DELIMITER) + "?" + o_0017.O_0009());
                        return;
                    }
                }
                if (str.length() > this.f1969O_0004.length()) {
                    if (this.f1969O_0004.length() > 1) {
                        strSubstring = strSubstring.substring(this.f1969O_0004.length());
                    }
                } else if (this.f1969O_0004.length() == 1) {
                    strSubstring = ServiceReference.DELIMITER;
                } else {
                    strSubstring = ServiceReference.DELIMITER;
                    str2 = null;
                }
                str2 = strSubstring;
            } else {
                if (p_0065.O_0006.ERROR.equals(o_00062)) {
                    p_0087.O_0007 o_0007 = o_0017.f1907O_0001;
                    synchronized (o_0007) {
                        z2 = o_0007.f1899O_0008;
                    }
                    if (z2) {
                        p_0065.O_0006 o_00065 = o_0017.f1914O_0010;
                        i = this.f1978O_0020;
                        if (i != 0) {
                            return;
                        } else {
                            return;
                        }
                    }
                }
                str2 = strSubstring;
            }
        } else {
            str2 = strSubstring;
        }
        try {
            String str5 = o_0017.f1913O_0008;
            try {
                strO_0007 = o_0017.O_0007();
                try {
                    str3 = o_0017.f1919O_0004;
                    try {
                        org.eclipse.jetty.servlet.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 = this.f1965O_0007;
                        o_0017.f1912O_0009 = o_0017.f1911O_0005 != o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001;
                        o_0017.f1911O_0005 = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001;
                        ThreadLocal threadLocal = f1964O_0031;
                        threadLocal.set(o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001);
                        if (!p_0065.O_0006.INCLUDE.equals(o_00062)) {
                            try {
                                if (strSubstring.startsWith(ServiceReference.DELIMITER)) {
                                    if (this.f1969O_0004.length() == 1) {
                                        o_0017.f1913O_0008 = "";
                                    } else {
                                        o_0017.f1913O_0008 = this.f1969O_0004;
                                    }
                                    o_0017.f1928O_0020 = null;
                                    o_0017.f1919O_0004 = str2;
                                }
                            } catch (Throwable th) {
                                
                                str4 = str5;
                                if (o_0008 != this.f1965O_0007) {
                                    if (o_0017.f1911O_0005 != o_0008) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    o_0017.f1912O_0009 = z;
                                    o_0017.f1911O_0005 = o_0008;
                                    f1964O_0031.set(o_0008);
                                    o_0017.f1913O_0008 = str4;
                                    o_0017.f1928O_0020 = strO_0007;
                                    o_0017.f1919O_0004 = str3;
                                }
                                throw th;
                            }
                        }
                        if (((p_0034.O_0005) o_0006).O_0004()) {
                            String str6 = o_0017.f1913O_0008;
                            String strO000000ooO00OO0OoOO0OO0o00000oo000oo0oO1 = o_0017.O_0007();
                            String str7 = o_0017.f1919O_0004;
                            try {
                                Object[] objArr = new Object[4];
                                try {
                                    objArr[0] = str6;
                                    try {
                                        objArr[1] = strO000000ooO00OO0OoOO0OO0o00000oo000oo0oO1;
                                        objArr[2] = str7;
                                        objArr[3] = this;
                                        ((p_0034.O_0005) o_0006).O_0006("context={}|{}|{} @ {}", objArr);
                                    } catch (Throwable th2) {
                                        
                                        str4 = str5;
                                        if (o_0008 != this.f1965O_0007) {
                                            if (o_0017.f1911O_0005 != o_0008) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            o_0017.f1912O_0009 = z;
                                            o_0017.f1911O_0005 = o_0008;
                                            f1964O_0031.set(o_0008);
                                            o_0017.f1913O_0008 = str4;
                                            o_0017.f1928O_0020 = strO_0007;
                                            o_0017.f1919O_0004 = str3;
                                        }
                                        throw th2;
                                    }
                                } catch (Throwable th3) {
                                    
                                    str4 = str5;
                                    if (o_0008 != this.f1965O_0007) {
                                        if (o_0017.f1911O_0005 != o_0008) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        o_0017.f1912O_0009 = z;
                                        o_0017.f1911O_0005 = o_0008;
                                        f1964O_0031.set(o_0008);
                                        o_0017.f1913O_0008 = str4;
                                        o_0017.f1928O_0020 = strO_0007;
                                        o_0017.f1919O_0004 = str3;
                                    }
                                    throw th3;
                                }
                            } catch (Throwable th4) {
                            }
                        }
                        O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002 = this.f1982O_0008;
                        if (o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002 != null) {
                            o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002.O_0017(strSubstring, o_0017, o_0002, o_0003);
                        } else {
                            O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo003 = this.f1981O_0009;
                            if (o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo003 != null) {
                                o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo003.O_0016(strSubstring, o_0017, o_0002, o_0003);
                            } else {
                                O_0016(strSubstring, o_0017, o_0002, o_0003);
                            }
                        }
                        if (o_0008 != this.f1965O_0007) {
                            o_0017.f1912O_0009 = o_0017.f1911O_0005 != o_0008;
                            o_0017.f1911O_0005 = o_0008;
                            threadLocal.set(o_0008);
                            o_0017.f1913O_0008 = str5;
                            o_0017.f1928O_0020 = strO_0007;
                            o_0017.f1919O_0004 = str3;
                        }
                    } catch (Throwable th5) {
                    }
                } catch (Throwable th6) {
                    str3 = null;
                }
            } catch (Throwable th7) {
                str3 = null;
                strO_0007 = null;
            }
        } catch (Throwable th8) {
            str3 = null;
            strO_0007 = null;
            str4 = null;
        }
    }

    public final void O_0018(Object obj, String str) {
        HashMap map = this.f1975O_0018;
        if (map == null || !map.containsKey(str)) {
            return;
        }
        this.f1962O_0003.f1941O_0009.O_0005(this, this.f1975O_0018.put(str, obj), obj, str, true);
    }

    public final void O_0021(String str) {
        O_0004[] o_0004Arr;
        if (str != null && str.length() > 1 && str.endsWith(ServiceReference.DELIMITER)) {
            throw new IllegalArgumentException("ends with /");
        }
        this.f1969O_0004 = str;
        p_0087.O_0021 o_0021 = this.f1962O_0003;
        if (o_0021 != null) {
            if ((o_0021.isStarting() || this.f1962O_0003.isStarted()) && (o_0004Arr = (O_0004[]) O_0010.toArray(this.f1962O_0003.O_0011(null, O_0006.class), O_0006.class)) != null && o_0004Arr.length > 0) {
                o_0004Arr[0].getClass();
                throw new ClassCastException();
            }
        }
    }

    public void O_0019() {
        Object obj;
        com.bumptech.glide.O_0009 o_0009;
        String str = (String) this.f1968O_0013.get("org.eclipse.jetty.server.context.ManagedAttributes");
        if (str != null) {
            this.f1975O_0018 = new HashMap();
            for (String str2 : str.split(",")) {
                this.f1975O_0018.put(str2, null);
            }
            Enumeration enumerationO_0002 = this.f1965O_0007.O_0002();
            while (enumerationO_0002.hasMoreElements()) {
                String str3 = (String) enumerationO_0002.nextElement();
                org.eclipse.jetty.servlet.O_0008 o_0008 = this.f1965O_0007;
                synchronized (o_0008) {
                    obj = o_0008.f4418O_0001.f1966O_0012.f2853O_0002.get(str3);
                    if (obj == null && (o_0009 = o_0008.f4418O_0001.f1967O_0014) != null) {
                        obj = o_0009.f2853O_0002.get(str3);
                    }
                }
                O_0018(obj, str3);
            }
        }
        try { super.doStart(); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
    }

    @Override // p_0095.O_0008, p_0095.O_0009, p_0095.O_0001, org.eclipse.jetty.util.component.O_0003, org.eclipse.jetty.util.component.O_0001
    public final void doStart() throws Exception {
        try {
            doStartImpl();
        } catch (RuntimeException | Error e) {
            throw e;
        } catch (Exception e) {
            throw e;
        } catch (Throwable th) {
            throw new RuntimeException(th);
        }
    }

    private void doStartImpl() throws Throwable {
        int i;
        this.f1978O_0020 = 0;
        String str = this.f1969O_0004;
        if (str == null) {
            throw new IllegalStateException("Null contextPath");
        }
        this.f1972O_0016 = p_0034.O_0003.O_0001(str);
        org.eclipse.jetty.servlet.O_0008 o_0008 = null;
        try {
            if (this.f1970O_0011 == null) {
                this.f1970O_0011 = new O_0020();
            }
            ThreadLocal threadLocal = f1964O_0031;
            org.eclipse.jetty.servlet.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 = (org.eclipse.jetty.servlet.O_0008) threadLocal.get();
            try {
                threadLocal.set(this.f1965O_0007);
                O_0019();
                synchronized (this) {
                    if (this.f1976O_0021) {
                        i = 2;
                    } else {
                        i = this.f1977O_0019 ? 1 : 3;
                    }
                    this.f1978O_0020 = i;
                }
                threadLocal.set(o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001);
            } catch (Throwable th) {
                o_0008 = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001;
                f1964O_0031.set(o_0008);
                throw th;
            }
        } catch (Throwable th2) {
        }
    }

    @Override // p_0095.O_0009, p_0095.O_0001, org.eclipse.jetty.util.component.O_0003, org.eclipse.jetty.util.component.O_0001
    public void doStop() {
        p_0034.O_0006 o_0006 = f1963O_0025;
        this.f1978O_0020 = 0;
        ThreadLocal threadLocal = f1964O_0031;
        org.eclipse.jetty.servlet.O_0008 o_0008 = (org.eclipse.jetty.servlet.O_0008) threadLocal.get();
        threadLocal.set(this.f1965O_0007);
        try {
            super.doStop();
            EventListener[] eventListenerArr = (EventListener[]) O_0010.toArray(this.f1974O_0022, EventListener.class);
            this.f1973O_0017 = null;
            this.f1971O_0015 = eventListenerArr;
            for (int i = 0; eventListenerArr != null && i < eventListenerArr.length; i++) {
                EventListener eventListener = this.f1971O_0015[i];
                if (eventListener instanceof O_0016) {
                    this.f1973O_0017 = O_0010.add(this.f1973O_0017, eventListener);
                }
            }
            this.f1974O_0022 = null;
            Enumeration enumerationO_0002 = this.f1965O_0007.O_0002();
            while (enumerationO_0002.hasMoreElements()) {
                O_0018(null, (String) enumerationO_0002.nextElement());
            }
            ((p_0034.O_0005) o_0006).O_0013("stopped {}", this);
            f1964O_0031.set(o_0008);
            this.f1967O_0014.f2853O_0002.clear();
        } catch (Throwable th) {
            ((p_0034.O_0005) o_0006).O_0013("stopped {}", this);
            f1964O_0031.set(o_0008);
            throw th;
        }
    }

    public final String toString() {
        String name;
        StringBuilder sb = new StringBuilder();
        Package r1 = getClass().getPackage();
        if (r1 != null && (name = r1.getName()) != null && name.length() > 0) {
            for (String str : name.split("\\.")) {
                sb.append(str.charAt(0));
                sb.append('.');
            }
        }
        sb.append(getClass().getSimpleName());
        sb.append('{');
        sb.append(this.f1969O_0004);
        sb.append(",null");
        sb.append('}');
        return sb.toString();
    }
}
