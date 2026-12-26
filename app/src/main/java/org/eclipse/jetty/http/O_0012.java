package org.eclipse.jetty.http;

import androidx.media3.exoplayer.rtsp.SessionDescription;
import androidx.media3.extractor.metadata.icy.IcyHeaders;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Properties;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0012 {

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public static final p_0034.O_0006 f4306O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public static final TimeZone f4307O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public static final String[] f4308O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public static final String[] f4309O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public static final p_0110.O_0002 f4310O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public static final String[] f4311O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public static final p_0110.O_0002 f4312O_0007;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public static final ConcurrentHashMap f4313O_0012;

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public static final int f4314O_0014;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final ArrayList f4315O_0001 = new ArrayList(20);

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final HashMap f4316O_0002 = new HashMap(32);

    static {
        Properties properties = p_0034.O_0003.f1983O_0001;
        f4306O_0003 = p_0034.O_0003.O_0001(O_0012.class.getName());
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        f4307O_0006 = timeZone;
        Locale locale = Locale.US;
        p_0024.O_0007 o_0007 = new p_0024.O_0007();
        o_0007.f4474O_0007 = -1L;
        o_0007.f4475O_0012 = -1L;
        o_0007.f4476O_0014 = -1;
        o_0007.f4477O_0013 = null;
        o_0007.f4466O_0001 = "EEE, dd MMM yyyy HH:mm:ss 'GMT'";
        o_0007.f4478O_0004 = locale;
        o_0007.O_0002(TimeZone.getDefault());
        timeZone.setID("GMT");
        o_0007.O_0002(timeZone);
        f4308O_0005 = new String[]{"Sat", "Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat"};
        f4309O_0009 = new String[]{"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec", "Jan"};
        f4310O_0008 = new p_0110.O_0002(3);
        f4311O_0010 = new String[]{"EEE, dd MMM yyyy HH:mm:ss zzz", "EEE, dd-MMM-yy HH:mm:ss", "EEE MMM dd HH:mm:ss yyyy", "EEE, dd MMM yyyy HH:mm:ss", "EEE dd MMM yyyy HH:mm:ss zzz", "EEE dd MMM yyyy HH:mm:ss", "EEE MMM dd yyyy HH:mm:ss zzz", "EEE MMM dd yyyy HH:mm:ss", "EEE MMM-dd-yyyy HH:mm:ss zzz", "EEE MMM-dd-yyyy HH:mm:ss", "dd MMM yyyy HH:mm:ss zzz", "dd MMM yyyy HH:mm:ss", "dd-MMM-yy HH:mm:ss zzz", "dd-MMM-yy HH:mm:ss", "MMM dd HH:mm:ss yyyy zzz", "MMM dd HH:mm:ss yyyy", "EEE MMM dd HH:mm:ss yyyy zzz", "EEE, MMM dd HH:mm:ss yyyy zzz", "EEE, MMM dd HH:mm:ss yyyy", "EEE, dd-MMM-yy HH:mm:ss zzz", "EEE dd-MMM-yy HH:mm:ss zzz", "EEE dd-MMM-yy HH:mm:ss"};
        f4312O_0007 = new p_0110.O_0002(4);
        new p_0024.O_0004(O_0003(0L));
        StringBuilder sb = new StringBuilder(28);
        GregorianCalendar gregorianCalendar = ((O_0008) f4310O_0008.get()).f4301O_0002;
        gregorianCalendar.setTimeInMillis(0L);
        int i = gregorianCalendar.get(7);
        int i2 = gregorianCalendar.get(5);
        int i3 = gregorianCalendar.get(2);
        int i4 = gregorianCalendar.get(1) % 10000;
        int i5 = (int) ((0 / 1000) % TbsDownloadConfig.DEFAULT_RETRY_INTERVAL_SEC);
        int i6 = i5 % 60;
        int i7 = i5 / 60;
        sb.append(f4308O_0005[i]);
        sb.append(',');
        sb.append(' ');
        org.eclipse.jetty.util.O_0022.O_0001(sb, i2);
        sb.append('-');
        sb.append(f4309O_0009[i3]);
        sb.append('-');
        org.eclipse.jetty.util.O_0022.O_0001(sb, i4 / 100);
        org.eclipse.jetty.util.O_0022.O_0001(sb, i4 % 100);
        sb.append(' ');
        org.eclipse.jetty.util.O_0022.O_0001(sb, i7 / 60);
        sb.append(':');
        org.eclipse.jetty.util.O_0022.O_0001(sb, i7 % 60);
        sb.append(':');
        org.eclipse.jetty.util.O_0022.O_0001(sb, i6);
        sb.append(" GMT");
        sb.toString().getClass();
        f4313O_0012 = new ConcurrentHashMap();
        f4314O_0014 = Integer.getInteger("org.eclipse.jetty.http.HttpFields.CACHE", 2000).intValue();
        Float f = new Float("1.0");
        Float f2 = new Float("0.0");
        org.eclipse.jetty.util.O_0017 o_0017 = new org.eclipse.jetty.util.O_0017();
        o_0017.put((String) null, (Object) f);
        o_0017.put("1.0", (Object) f);
        o_0017.put(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, (Object) f);
        o_0017.put("0.9", (Object) new Float("0.9"));
        o_0017.put("0.8", (Object) new Float("0.8"));
        o_0017.put("0.7", (Object) new Float("0.7"));
        o_0017.put("0.66", (Object) new Float("0.66"));
        o_0017.put("0.6", (Object) new Float("0.6"));
        o_0017.put("0.5", (Object) new Float("0.5"));
        o_0017.put("0.4", (Object) new Float("0.4"));
        o_0017.put("0.33", (Object) new Float("0.33"));
        o_0017.put("0.3", (Object) new Float("0.3"));
        o_0017.put("0.2", (Object) new Float("0.2"));
        o_0017.put("0.1", (Object) new Float("0.1"));
        o_0017.put(SessionDescription.SUPPORTED_SDP_VERSION, (Object) f2);
        o_0017.put("0.0", (Object) f2);
    }

    public static p_0024.O_0008 O_0002(String str) {
        ConcurrentHashMap concurrentHashMap = f4313O_0012;
        p_0024.O_0008 o_0008 = (p_0024.O_0008) concurrentHashMap.get(str);
        if (o_0008 != null) {
            return o_0008;
        }
        try {
            p_0024.O_0004 o_0004 = new p_0024.O_0004(str, "ISO-8859-1");
            int i = f4314O_0014;
            if (i <= 0) {
                return o_0004;
            }
            if (concurrentHashMap.size() > i) {
                concurrentHashMap.clear();
            }
            p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 = (p_0024.O_0008) concurrentHashMap.putIfAbsent(str, o_0004);
            return o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 != null ? o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 : o_0004;
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }

    public static String O_0003(long j) {
        O_0008 o_0008 = (O_0008) f4310O_0008.get();
        StringBuilder sb = o_0008.f4300O_0001;
        sb.setLength(0);
        GregorianCalendar gregorianCalendar = o_0008.f4301O_0002;
        gregorianCalendar.setTimeInMillis(j);
        int i = gregorianCalendar.get(7);
        int i2 = gregorianCalendar.get(5);
        int i3 = gregorianCalendar.get(2);
        int i4 = gregorianCalendar.get(1);
        int i5 = gregorianCalendar.get(11);
        int i6 = gregorianCalendar.get(12);
        int i7 = gregorianCalendar.get(13);
        sb.append(f4308O_0005[i]);
        sb.append(',');
        sb.append(' ');
        org.eclipse.jetty.util.O_0022.O_0001(sb, i2);
        sb.append(' ');
        sb.append(f4309O_0009[i3]);
        sb.append(' ');
        org.eclipse.jetty.util.O_0022.O_0001(sb, i4 / 100);
        org.eclipse.jetty.util.O_0022.O_0001(sb, i4 % 100);
        sb.append(' ');
        org.eclipse.jetty.util.O_0022.O_0001(sb, i5);
        sb.append(':');
        org.eclipse.jetty.util.O_0022.O_0001(sb, i6);
        sb.append(':');
        org.eclipse.jetty.util.O_0022.O_0001(sb, i7);
        sb.append(" GMT");
        return sb.toString();
    }

    public final void O_0001(p_0024.O_0008 o_0008, p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001) {
        if (o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 == null) {
            throw new IllegalArgumentException("null value");
        }
        if (!(o_0008 instanceof p_0024.O_0010)) {
            o_0008 = O_0004.f4332O_0005.O_0018(o_0008);
        }
        p_0024.O_0001 o_0001O_0022 = ((p_0024.O_0001) o_0008).O_0022();
        if (!(o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 instanceof p_0024.O_0010)) {
            int iO_0017 = O_0004.f4332O_0005.O_0017(o_0001O_0022);
            O_0013 o_0013 = O_0013.f4329O_0005;
            if (iO_0017 == 1 || iO_0017 == 5 || iO_0017 == 10) {
                o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 = O_0013.f4329O_0005.O_0018(o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001);
            }
        }
        p_0024.O_0001 o_0001O_00222 = ((p_0024.O_0001) o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001).O_0022();
        HashMap map = this.f4316O_0002;
        O_0007 o_0007 = null;
        for (O_0007 o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1 = (O_0007) map.get(o_0001O_0022); o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1 != null; o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1 = o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1.f4305O_0003) {
            o_0007 = o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1;
        }
        O_0007 o000000ooO00OO0OoOO0OO0o00000oo000oo0oO2 = new O_0007(o_0001O_0022, o_0001O_00222);
        this.f4315O_0001.add(o000000ooO00OO0OoOO0OO0o00000oo000oo0oO2);
        if (o_0007 != null) {
            o_0007.f4305O_0003 = o000000ooO00OO0OoOO0OO0o00000oo000oo0oO2;
        } else {
            map.put(o_0001O_0022, o000000ooO00OO0OoOO0OO0o00000oo000oo0oO2);
        }
    }

    public final O_0007 O_0006(p_0024.O_0010 o_0010) {
        return (O_0007) this.f4316O_0002.get(O_0004.f4332O_0005.O_0018(o_0010));
    }

    public final O_0007 O_0005(String str) {
        return (O_0007) this.f4316O_0002.get(O_0004.f4332O_0005.O_0021(str));
    }

    public final void O_0009(p_0024.O_0008 o_0008, p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001) {
        O_0010(o_0008);
        if (o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 == null) {
            return;
        }
        if (!(o_0008 instanceof p_0024.O_0010)) {
            o_0008 = O_0004.f4332O_0005.O_0018(o_0008);
        }
        if (!(o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 instanceof p_0024.O_0010)) {
            o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 = ((p_0024.O_0001) O_0013.f4329O_0005.O_0018(o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001)).O_0022();
        }
        O_0007 o_0007 = new O_0007(o_0008, o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001);
        this.f4315O_0001.add(o_0007);
        this.f4316O_0002.put(o_0008, o_0007);
    }

    public final void O_0008(p_0024.O_0010 o_0010, String str) {
        O_0009(O_0004.f4332O_0005.O_0018(o_0010), O_0002(str));
    }

    public final void O_0010(p_0024.O_0008 o_0008) {
        if (!(o_0008 instanceof p_0024.O_0010)) {
            o_0008 = O_0004.f4332O_0005.O_0018(o_0008);
        }
        for (O_0007 o_0007 = (O_0007) this.f4316O_0002.remove(o_0008); o_0007 != null; o_0007 = o_0007.f4305O_0003) {
            this.f4315O_0001.remove(o_0007);
        }
    }

    public final String toString() {
        try {
            StringBuffer stringBuffer = new StringBuffer();
            int i = 0;
            while (true) {
                ArrayList arrayList = this.f4315O_0001;
                if (i >= arrayList.size()) {
                    stringBuffer.append("\r\n");
                    return stringBuffer.toString();
                }
                O_0007 o_0007 = (O_0007) arrayList.get(i);
                if (o_0007 != null) {
                    String strO_0003 = p_0024.O_0012.O_0003(o_0007.f4303O_0001);
                    if (strO_0003 != null) {
                        stringBuffer.append(strO_0003);
                    }
                    stringBuffer.append(": ");
                    String strO_00032 = p_0024.O_0012.O_0003(o_0007.f4304O_0002);
                    if (strO_00032 != null) {
                        stringBuffer.append(strO_00032);
                    }
                    stringBuffer.append("\r\n");
                }
                i++;
            }
        } catch (Exception e) {
            ((p_0034.O_0005) f4306O_0003).O_0016(e);
            return e.toString();
        }
    }
}
