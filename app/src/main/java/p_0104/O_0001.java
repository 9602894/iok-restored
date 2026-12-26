package p_0104;

import p_0065.O_0014;
import p_0065.O_0004;
import p_0024.O_0012;
import p_0087.O_0017;
import androidx.media3.exoplayer.rtsp.RtspHeaders;
import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;
import java.lang.reflect.Method;
import java.text.MessageFormat;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Date;
import java.util.Enumeration;
import java.util.Locale;
import java.util.ResourceBundle;
import org.eclipse.jetty.http.O_0010;
import org.eclipse.jetty.http.O_0007;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0001 extends p_0065.O_0005 {
    private static final String HEADER_IFMODSINCE = "If-Modified-Since";
    private static final String HEADER_LASTMOD = "Last-Modified";
    private static final String METHOD_DELETE = "DELETE";
    private static final String METHOD_GET = "GET";
    private static final String METHOD_HEAD = "HEAD";
    private static final String METHOD_OPTIONS = "OPTIONS";
    private static final String METHOD_POST = "POST";
    private static final String METHOD_PUT = "PUT";
    private static final String METHOD_TRACE = "TRACE";
    private static final String LSTRING_FILE = "javax.servlet.http.LocalStrings";
    private static ResourceBundle lStrings = ResourceBundle.getBundle(LSTRING_FILE);

    public void doDelete(O_0002 o_0002, O_0003 o_0003) {
        String str = ((O_0017) o_0002).f1921O_0015;
        String string = lStrings.getString("http.method_delete_not_supported");
        if (str.endsWith("1.1")) {
            o_0003.O_0003(TbsListener.ErrorCode.INFO_CAN_NOT_LOAD_TBS, string);
        } else {
            o_0003.O_0003(TbsListener.ErrorCode.INFO_CODE_BASE, string);
        }
    }

    public void doGet(O_0002 o_0002, O_0003 o_0003) {
        String str = ((O_0017) o_0002).f1921O_0015;
        String string = lStrings.getString("http.method_get_not_supported");
        if (str.endsWith("1.1")) {
            o_0003.O_0003(TbsListener.ErrorCode.INFO_CAN_NOT_LOAD_TBS, string);
        } else {
            o_0003.O_0003(TbsListener.ErrorCode.INFO_CODE_BASE, string);
        }
    }

    public void doHead(O_0002 o_0002, O_0003 o_0003) {
        O_0009 o_0009 = new O_0009();
        if (o_0003 == null) {
            throw new IllegalArgumentException("Response cannot be null");
        }
        o_0009.f1675O_0001 = o_0003;
        O_0005 o_0005 = new O_0005();
        o_0005.f1677O_0002 = 0;
        o_0009.f1678O_0002 = o_0005;
        doGet(o_0002, o_0009);
        if (o_0009.f1679O_0003) {
            return;
        }
        o_0009.O_0010(o_0005.f1677O_0002);
    }

    public void doOptions(O_0002 o_0002, O_0003 o_0003) {
        int i;
        Class<?> superclass = getClass();
        Method[] methodArr = null;
        while (true) {
            if (superclass.equals(O_0001.class)) {
                break;
            }
            Method[] declaredMethods = superclass.getDeclaredMethods();
            if (methodArr == null || methodArr.length <= 0) {
                methodArr = declaredMethods;
            } else {
                Method[] methodArr2 = new Method[declaredMethods.length + methodArr.length];
                System.arraycopy(declaredMethods, 0, methodArr2, 0, declaredMethods.length);
                System.arraycopy(methodArr, 0, methodArr2, declaredMethods.length, methodArr.length);
                methodArr = methodArr2;
            }
            superclass = superclass.getSuperclass();
        }
        if (methodArr == null) {
            methodArr = new Method[0];
        }
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        for (Method method : methodArr) {
            String name = method.getName();
            if (name.equals("doGet")) {
                z = true;
                z2 = true;
            } else if (name.equals("doPost")) {
                z3 = true;
            } else if (name.equals("doPut")) {
                z4 = true;
            } else if (name.equals("doDelete")) {
                z5 = true;
            }
        }
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append(METHOD_GET);
        }
        if (z2) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(METHOD_HEAD);
        }
        if (z3) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append("POST");
        }
        if (z4) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(METHOD_PUT);
        }
        if (z5) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(METHOD_DELETE);
        }
        if (sb.length() > 0) {
            sb.append(", ");
        }
        sb.append(METHOD_TRACE);
        if (sb.length() > 0) {
            sb.append(", ");
        }
        sb.append(METHOD_OPTIONS);
        o_0003.O_0007(RtspHeaders.ALLOW, sb.toString());
    }

    public void doPost(O_0002 o_0002, O_0003 o_0003) {
        String str = ((O_0017) o_0002).f1921O_0015;
        String string = lStrings.getString("http.method_post_not_supported");
        if (str.endsWith("1.1")) {
            o_0003.O_0003(TbsListener.ErrorCode.INFO_CAN_NOT_LOAD_TBS, string);
        } else {
            o_0003.O_0003(TbsListener.ErrorCode.INFO_CODE_BASE, string);
        }
    }

    public void doPut(O_0002 o_0002, O_0003 o_0003) {
        String str = ((O_0017) o_0002).f1921O_0015;
        String string = lStrings.getString("http.method_put_not_supported");
        if (str.endsWith("1.1")) {
            o_0003.O_0003(TbsListener.ErrorCode.INFO_CAN_NOT_LOAD_TBS, string);
        } else {
            o_0003.O_0003(TbsListener.ErrorCode.INFO_CODE_BASE, string);
        }
    }

    public void doTrace(O_0002 o_0002, O_0003 o_0003) throws IOException {
        StringBuilder sb = new StringBuilder("TRACE ");
        O_0017 o_0017 = (O_0017) o_0002;
        sb.append(o_0017.O_0008());
        sb.append(" ");
        sb.append(o_0017.f1921O_0015);
        Enumeration enumeration = Collections.enumeration(o_0017.f1910O_0006.f1872O_0007.f4316O_0002.keySet());
        while (enumeration.hasMoreElements()) {
            String string = enumeration.nextElement().toString();
            sb.append("\r\n");
            sb.append(string);
            sb.append(": ");
            O_0007 o_0007O_0005 = o_0017.f1910O_0006.f1872O_0007.O_0005(string);
            sb.append(o_0007O_0005 == null ? null : O_0012.O_0003(o_0007O_0005.f4304O_0002));
        }
        sb.append("\r\n");
        int length = sb.length();
        o_0003.O_0002("message/http");
        o_0003.O_0010(length);
        o_0003.O_0006().O_0001(sb.toString());
    }

    public long getLastModified(O_0002 o_0002) {
        return -1L;
    }

    public void service(O_0002 o_0002, O_0003 o_0003) throws IOException {
        long time;
        int i = 1;
        int i2 = 0;
        O_0017 o_0017 = (O_0017) o_0002;
        String str = o_0017.f1918O_0013;
        if (!str.equals(METHOD_GET)) {
            if (str.equals(METHOD_HEAD)) {
                long lastModified = getLastModified(o_0002);
                if (!o_0003.O_0008() && lastModified >= 0) {
                    o_0003.O_0001("Last-Modified", lastModified);
                }
                doHead(o_0002, o_0003);
                return;
            }
            if (str.equals("POST")) {
                doPost(o_0002, o_0003);
                return;
            }
            if (str.equals(METHOD_PUT)) {
                doPut(o_0002, o_0003);
                return;
            }
            if (str.equals(METHOD_DELETE)) {
                doDelete(o_0002, o_0003);
                return;
            }
            if (str.equals(METHOD_OPTIONS)) {
                doOptions(o_0002, o_0003);
                return;
            } else if (str.equals(METHOD_TRACE)) {
                doTrace(o_0002, o_0003);
                return;
            } else {
                o_0003.O_0003(501, MessageFormat.format(lStrings.getString("http.method_not_implemented"), str));
                return;
            }
        }
        long lastModified2 = getLastModified(o_0002);
        long j = -1;
        if (lastModified2 == -1) {
            doGet(o_0002, o_0003);
            return;
        }
        O_0007 o_0007O_0005 = o_0017.f1910O_0006.f1872O_0007.O_0005("If-Modified-Since");
        if (o_0007O_0005 != null) {
            String strO_0003 = O_0012.O_0003(o_0007O_0005.f4304O_0002);
            if (strO_0003 == null) {
                strO_0003 = null;
            } else {
                int iIndexOf = strO_0003.indexOf(59);
                if (iIndexOf >= 0) {
                    strO_0003 = strO_0003.substring(0, iIndexOf).trim();
                }
            }
            if (strO_0003 != null) {
                O_0010 o_0010 = (O_0010) org.eclipse.jetty.http.O_0012.f4312O_0007.get();
                int i3 = 0;
                while (true) {
                    SimpleDateFormat[] simpleDateFormatArr = o_0010.f4302O_0001;
                    if (i3 >= simpleDateFormatArr.length) {
                        if (!strO_0003.endsWith(" GMT")) {
                            time = -1;
                            break;
                        }
                        String strO_0006 = p_0008.O_0001.O_0006(4, 0, strO_0003);
                        while (true) {
                            if (i2 >= simpleDateFormatArr.length) {
                                time = -1;
                                break;
                            } else {
                                try {
                                    time = ((Date) simpleDateFormatArr[i2].parseObject(strO_0006)).getTime();
                                    break;
                                } catch (Exception unused) {
                                    i2 += i;
                                }
                            }
                        }
                    } else {
                        if (simpleDateFormatArr[i3] == null) {
                            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(org.eclipse.jetty.http.O_0012.f4311O_0010[i3], Locale.US);
                            simpleDateFormatArr[i3] = simpleDateFormat;
                            simpleDateFormat.setTimeZone(org.eclipse.jetty.http.O_0012.f4307O_0006);
                        }
                        try {
                            continue;
                            time = ((Date) simpleDateFormatArr[i3].parseObject(strO_0003)).getTime();
                            break;
                        } catch (Exception unused2) {
                            i3 += i;
                        }
                    }
                }
                if (time == -1) {
                    throw new IllegalArgumentException("Cannot convert date: ".concat(strO_0003));
                }
                j = time;
            }
        }
        if (j >= lastModified2) {
            o_0003.O_0014(304);
            return;
        }
        if (!o_0003.O_0008() && lastModified2 >= 0) {
            o_0003.O_0001("Last-Modified", lastModified2);
        }
        doGet(o_0002, o_0003);
    }

    @Override // p_0065.O_0005, p_0065.O_0009
    public void service(O_0014 o_0014, O_0004 o_0004) {
        try {
            serviceImpl(o_0014, o_0004);
        } catch (RuntimeException | Error e) {
            throw e;
        } catch (Throwable th) {
            throw new RuntimeException(th);
        }
    }

    private void serviceImpl(O_0014 o_0014, O_0004 o_0004) throws IOException, p_0065.O_0007 {
        if ((o_0014 instanceof O_0002) && (o_0004 instanceof O_0003)) {
            service((O_0002) o_0014, (O_0003) o_0004);
            return;
        }
        throw new p_0065.O_0007("non-HTTP request or response");
    }
}
