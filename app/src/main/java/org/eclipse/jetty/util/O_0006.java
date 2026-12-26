package org.eclipse.jetty.util;

import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes2.dex */
public class O_0006 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public String f4466O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public String f4467O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public SimpleDateFormat f4468O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public String f4469O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public SimpleDateFormat f4470O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public String f4471O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public String f4472O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public String f4473O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public long f4474O_0007;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public long f4475O_0012;

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public int f4476O_0014;

    /* JADX INFO: renamed from: O_0013, reason: collision with root package name */
    public String f4477O_0013;

    /* JADX INFO: renamed from: O_0004, reason: collision with root package name */
    public Locale f4478O_0004;

    public final void O_0001() {
        if (this.f4467O_0002.indexOf("ss.SSS") >= 0) {
            throw new IllegalStateException("ms not supported");
        }
        int iIndexOf = this.f4467O_0002.indexOf("ss");
        this.f4469O_0006 = p_0008.O_0001.O_0030(this.f4467O_0002.substring(0, iIndexOf), "'ss'", this.f4467O_0002.substring(iIndexOf + 2));
    }

    public final synchronized void O_0002(TimeZone timeZone) {
        try {
            O_0003(timeZone);
            if (this.f4478O_0004 != null) {
                this.f4468O_0003 = new SimpleDateFormat(this.f4467O_0002, this.f4478O_0004);
                this.f4470O_0005 = new SimpleDateFormat(this.f4469O_0006, this.f4478O_0004);
            } else {
                this.f4468O_0003 = new SimpleDateFormat(this.f4467O_0002);
                this.f4470O_0005 = new SimpleDateFormat(this.f4469O_0006);
            }
            this.f4468O_0003.setTimeZone(timeZone);
            this.f4470O_0005.setTimeZone(timeZone);
            this.f4475O_0012 = -1L;
            this.f4474O_0007 = -1L;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void O_0003(TimeZone timeZone) {
        try {
            int iIndexOf = this.f4466O_0001.indexOf("ZZZ");
            if (iIndexOf >= 0) {
                String strSubstring = this.f4466O_0001.substring(0, iIndexOf);
                String strSubstring2 = this.f4466O_0001.substring(iIndexOf + 3);
                int rawOffset = timeZone.getRawOffset();
                StringBuilder sb = new StringBuilder(this.f4466O_0001.length() + 10);
                sb.append(strSubstring);
                sb.append("'");
                if (rawOffset >= 0) {
                    sb.append('+');
                } else {
                    rawOffset = -rawOffset;
                    sb.append('-');
                }
                int i = rawOffset / 60000;
                int i2 = i / 60;
                int i3 = i % 60;
                if (i2 < 10) {
                    sb.append('0');
                }
                sb.append(i2);
                if (i3 < 10) {
                    sb.append('0');
                }
                sb.append(i3);
                sb.append('\'');
                sb.append(strSubstring2);
                this.f4467O_0002 = sb.toString();
            } else {
                this.f4467O_0002 = this.f4466O_0001;
            }
            O_0001();
        } catch (Throwable th) {
            throw th;
        }
    }
}
