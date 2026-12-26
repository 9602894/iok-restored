package p_0033;

import p_0023.O_0018;
import com.github.tvbox.osc.bean.AddressItem;
import com.github.tvbox.osc.ui.dialog.O_0060;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
public final class O_0003 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public Date f895O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public Date f896O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final String f897O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public String f898O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public String f899O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final String f900O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public final Date f901O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public long f902O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public long f903O_0007;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public final SimpleDateFormat f904O_0012 = new SimpleDateFormat("yyyy-MM-dd");

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public final SimpleDateFormat f905O_0014 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss z");

    /* JADX INFO: renamed from: O_0013, reason: collision with root package name */
    public final SimpleDateFormat f906O_0013 = new SimpleDateFormat("HH:mm");

    /* JADX INFO: renamed from: O_0004, reason: collision with root package name */
    public String f907O_0004;

    /* JADX INFO: renamed from: O_0011, reason: collision with root package name */
    public String f908O_0011;

    public O_0003(Date date, String str, String str2, String str3, String str4) {
        if (str == null || date == null || str2 == null || str3 == null) {
            return;
        }
        this.f901O_0008 = date;
        this.f897O_0003 = str;
        this.f900O_0009 = str4;
        O_0001(date, str2, str3);
    }

    public final void O_0001(Date date, String str, String str2) {
        String liveUrl = ((AddressItem) O_0060.f3306O_0003.get(O_0018.O_0004().O_0015())).getLiveUrl();
        TimeZone timeZone = TimeZone.getTimeZone(liveUrl);
        SimpleDateFormat simpleDateFormat = this.f904O_0012;
        simpleDateFormat.setTimeZone(timeZone);
        TimeZone timeZone2 = TimeZone.getTimeZone(liveUrl);
        SimpleDateFormat simpleDateFormat2 = this.f905O_0014;
        simpleDateFormat2.setTimeZone(timeZone2);
        this.f907O_0004 = simpleDateFormat.format(date) + " " + str + ":00";
        StringBuilder sb = new StringBuilder();
        sb.append(simpleDateFormat.format(date));
        sb.append(" ");
        sb.append(str2);
        sb.append(str2.equals("23:59") ? ":59" : ":00");
        this.f908O_0011 = sb.toString();
        this.f907O_0004 += " " + liveUrl;
        this.f908O_0011 += " " + liveUrl;
        this.f895O_0001 = simpleDateFormat2.parse(this.f907O_0004, new ParsePosition(0));
        Date date2 = simpleDateFormat2.parse(this.f908O_0011, new ParsePosition(0));
        this.f896O_0002 = date2;
        Date date3 = this.f895O_0001;
        if (date3 == null || date2 == null) {
            return;
        }
        this.f902O_0010 = date3.getTime();
        this.f903O_0007 = this.f896O_0002.getTime();
        Date date4 = this.f895O_0001;
        SimpleDateFormat simpleDateFormat3 = this.f906O_0013;
        this.f898O_0006 = simpleDateFormat3.format(date4);
        this.f899O_0005 = simpleDateFormat3.format(this.f896O_0002);
    }
}
