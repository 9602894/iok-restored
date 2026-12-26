package p_0034;

import java.security.AccessControlException;
import java.util.Date;
import java.util.Properties;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0005 extends O_0001 {

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public static final String f1989O_0008 = System.getProperty("line.separator");

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public static final org.eclipse.jetty.util.O_0006 f1990O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public static final Properties f1991O_0007;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public static final boolean f1992O_0012;

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public static final boolean f1993O_0014;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public int f1994O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final int f1995O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public boolean f1996O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public boolean f1997O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final String f1998O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final String f1999O_0009;

    static {
        Properties properties = new Properties();
        f1991O_0007 = properties;
        Properties properties2 = O_0003.f1983O_0001;
        f1992O_0012 = Boolean.parseBoolean(properties2.getProperty("org.eclipse.jetty.util.log.SOURCE", properties2.getProperty("org.eclipse.jetty.util.log.stderr.SOURCE", "false")));
        f1993O_0014 = Boolean.parseBoolean(properties2.getProperty("org.eclipse.jetty.util.log.stderr.LONG", "false"));
        properties.putAll(properties2);
        String[] strArr = {"DEBUG", "org.eclipse.jetty.util.log.DEBUG", "org.eclipse.jetty.util.log.stderr.DEBUG"};
        for (int i = 0; i < 3; i++) {
            String str = strArr[i];
            if (System.getProperty(str) != null) {
                System.err.printf("System Property [%s] has been deprecated! (Use org.eclipse.jetty.LEVEL=DEBUG instead)%n", str);
            }
        }
        try {
            org.eclipse.jetty.util.O_0006 o_0006 = new org.eclipse.jetty.util.O_0006();
            o_0006.f4474O_0007 = -1L;
            o_0006.f4475O_0012 = -1L;
            o_0006.f4476O_0014 = -1;
            o_0006.f4477O_0013 = null;
            o_0006.f4478O_0004 = null;
            o_0006.f4466O_0001 = "yyyy-MM-dd HH:mm:ss";
            o_0006.O_0002(TimeZone.getDefault());
            f1990O_0010 = o_0006;
        } catch (Exception e) {
            e.printStackTrace(System.err);
        }
    }

    public O_0005(String str) {
        int iO_0012;
        Properties properties = f1991O_0007;
        this.f1994O_0001 = 2;
        boolean z = f1992O_0012;
        this.f1996O_0003 = z;
        this.f1997O_0006 = f1993O_0014;
        str = str == null ? "" : str;
        this.f1998O_0005 = str;
        this.f1999O_0009 = O_0002(str);
        while (true) {
            if (str == null || str.length() <= 0) {
                iO_0012 = O_0012("log.LEVEL", properties.getProperty("log.LEVEL", "INFO"));
                break;
            }
            iO_0012 = O_0012(str.concat(".LEVEL"), properties.getProperty(str.concat(".LEVEL")));
            if (iO_0012 != -1) {
                break;
            }
            int iLastIndexOf = str.lastIndexOf(46);
            str = iLastIndexOf >= 0 ? str.substring(0, iLastIndexOf) : null;
        }
        this.f1994O_0001 = iO_0012;
        this.f1995O_0002 = iO_0012;
        try {
            this.f1996O_0003 = Boolean.parseBoolean(properties.getProperty(this.f1998O_0005 + ".SOURCE", Boolean.toString(this.f1996O_0003)));
        } catch (AccessControlException unused) {
            this.f1996O_0003 = z;
        }
    }

    public static String O_0002(String str) {
        String[] strArrSplit = str.split("\\.");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < strArrSplit.length - 1; i++) {
            sb.append(strArrSplit[i].charAt(0));
        }
        if (sb.length() > 0) {
            sb.append('.');
        }
        sb.append(strArrSplit[strArrSplit.length - 1]);
        return sb.toString();
    }

    public static void O_0009(StringBuilder sb, String str) {
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (!Character.isISOControl(cCharAt)) {
                sb.append(cCharAt);
            } else if (cCharAt == '\n') {
                sb.append('|');
            } else if (cCharAt == '\r') {
                sb.append('<');
            } else {
                sb.append('?');
            }
        }
    }

    public static void O_0010(StringBuilder sb, String str, Object... objArr) {
        if (str == null) {
            str = "";
            for (int i = 0; i < objArr.length; i++) {
                str = p_0008.O_0001.O_0012(str, "{} ");
            }
        }
        int length = 0;
        for (Object obj : objArr) {
            int iIndexOf = str.indexOf("{}", length);
            if (iIndexOf < 0) {
                O_0009(sb, str.substring(length));
                sb.append(" ");
                sb.append(obj);
                length = str.length();
            } else {
                O_0009(sb, str.substring(length, iIndexOf));
                sb.append(String.valueOf(obj));
                length = iIndexOf + 2;
            }
        }
        O_0009(sb, str.substring(length));
    }

    public static void O_0007(StringBuilder sb, Throwable th) {
        if (th == null) {
            sb.append("null");
            return;
        }
        String str = f1989O_0008;
        sb.append(str);
        O_0010(sb, th.toString(), new Object[0]);
        StackTraceElement[] stackTrace = th.getStackTrace();
        for (int i = 0; stackTrace != null && i < stackTrace.length; i++) {
            sb.append(str);
            sb.append("\tat ");
            O_0010(sb, stackTrace[i].toString(), new Object[0]);
        }
        Throwable cause = th.getCause();
        if (cause == null || cause == th) {
            return;
        }
        sb.append(str);
        sb.append("Caused by: ");
        O_0007(sb, cause);
    }

    public static int O_0012(String str, String str2) {
        if (str2 == null) {
            return -1;
        }
        String strTrim = str2.trim();
        if ("ALL".equalsIgnoreCase(strTrim)) {
            return 0;
        }
        if ("DEBUG".equalsIgnoreCase(strTrim)) {
            return 1;
        }
        if ("INFO".equalsIgnoreCase(strTrim)) {
            return 2;
        }
        if ("WARN".equalsIgnoreCase(strTrim)) {
            return 3;
        }
        System.err.println("Unknown StdErrLog level [" + str + "]=[" + strTrim + "], expecting only [ALL, DEBUG, INFO, WARN] as values.");
        return -1;
    }

    public final void O_0003(String str, Throwable th) {
        if (this.f1994O_0001 <= 1) {
            StringBuilder sb = new StringBuilder(64);
            O_0008(sb, ":DBUG:", str, new Object[0]);
            O_0007(sb, th);
            System.err.println(sb);
        }
    }

    public final void O_0006(String str, Object... objArr) {
        if (this.f1994O_0001 <= 1) {
            StringBuilder sb = new StringBuilder(64);
            O_0008(sb, ":DBUG:", str, objArr);
            System.err.println(sb);
        }
    }

    public final void O_0005(Throwable th) {
        O_0003("", th);
    }

    public final void O_0008(StringBuilder sb, String str, String str2, Object... objArr) {
        int i;
        String string;
        org.eclipse.jetty.util.O_0006 o_0006 = f1990O_0010;
        o_0006.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        o_0006.f4476O_0014 = (int) (jCurrentTimeMillis % 1000);
        synchronized (o_0006) {
            long j = jCurrentTimeMillis / 1000;
            long j2 = o_0006.f4475O_0012;
            if (j < j2 || (j2 > 0 && j > 3600 + j2)) {
                string = o_0006.f4468O_0003.format(new Date(jCurrentTimeMillis));
            } else if (j2 == j) {
                string = o_0006.f4477O_0013;
            } else {
                Date date = new Date(jCurrentTimeMillis);
                long j3 = j / 60;
                if (o_0006.f4474O_0007 != j3) {
                    o_0006.f4474O_0007 = j3;
                    String str3 = o_0006.f4470O_0005.format(date);
                    o_0006.f4471O_0009 = str3;
                    int iIndexOf = str3.indexOf("ss");
                    o_0006.f4472O_0008 = o_0006.f4471O_0009.substring(0, iIndexOf);
                    o_0006.f4473O_0010 = o_0006.f4471O_0009.substring(iIndexOf + 2);
                }
                o_0006.f4475O_0012 = j;
                StringBuilder sb2 = new StringBuilder(o_0006.f4471O_0009.length());
                sb2.append(o_0006.f4472O_0008);
                int i2 = (int) (j % 60);
                if (i2 < 10) {
                    sb2.append('0');
                }
                sb2.append(i2);
                sb2.append(o_0006.f4473O_0010);
                string = sb2.toString();
                o_0006.f4477O_0013 = string;
            }
        }
        int i3 = o_0006.f4476O_0014;
        sb.setLength(0);
        sb.append(string);
        if (i3 > 99) {
            sb.append('.');
        } else if (i3 > 9) {
            sb.append(".0");
        } else {
            sb.append(".00");
        }
        sb.append(i3);
        sb.append(str);
        if (this.f1997O_0006) {
            sb.append(this.f1998O_0005);
        } else {
            sb.append(this.f1999O_0009);
        }
        sb.append(':');
        if (this.f1996O_0003) {
            for (StackTraceElement stackTraceElement : new Throwable().getStackTrace()) {
                String className = stackTraceElement.getClassName();
                if (!className.equals(O_0005.class.getName()) && !className.equals(O_0003.class.getName())) {
                    if (this.f1997O_0006 || !className.startsWith("org.eclipse.jetty.")) {
                        sb.append(className);
                    } else {
                        sb.append(O_0002(className));
                    }
                    sb.append('#');
                    sb.append(stackTraceElement.getMethodName());
                    if (stackTraceElement.getFileName() != null) {
                        sb.append('(');
                        sb.append(stackTraceElement.getFileName());
                        sb.append(':');
                        sb.append(stackTraceElement.getLineNumber());
                        sb.append(')');
                    }
                    sb.append(':');
                    break;
                }
            }
        }
        O_0010(sb, str2, objArr);
    }

    public final void O_0014(Throwable th) {
        if (this.f1994O_0001 <= 0) {
            StringBuilder sb = new StringBuilder(64);
            O_0008(sb, ":IGNORED:", "", new Object[0]);
            O_0007(sb, th);
            System.err.println(sb);
        }
    }

    public final void O_0013(String str, Object... objArr) {
        if (this.f1994O_0001 <= 2) {
            StringBuilder sb = new StringBuilder(64);
            O_0008(sb, ":INFO:", str, objArr);
            System.err.println(sb);
        }
    }

    public final boolean O_0004() {
        return this.f1994O_0001 <= 1;
    }

    public final void O_0011(String str, Throwable th) {
        if (this.f1994O_0001 <= 3) {
            StringBuilder sb = new StringBuilder(64);
            O_0008(sb, ":WARN:", str, new Object[0]);
            O_0007(sb, th);
            System.err.println(sb);
        }
    }

    public final void O_0015(String str, Object... objArr) {
        if (this.f1994O_0001 <= 3) {
            StringBuilder sb = new StringBuilder(64);
            O_0008(sb, ":WARN:", str, objArr);
            System.err.println(sb);
        }
    }

    public final void O_0016(Throwable th) {
        O_0011("", th);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StdErrLog:");
        sb.append(this.f1998O_0005);
        sb.append(":LEVEL=");
        int i = this.f1994O_0001;
        if (i == 0) {
            sb.append("ALL");
        } else if (i == 1) {
            sb.append("DEBUG");
        } else if (i == 2) {
            sb.append("INFO");
        } else if (i != 3) {
            sb.append("?");
        } else {
            sb.append("WARN");
        }
        return sb.toString();
    }
}
