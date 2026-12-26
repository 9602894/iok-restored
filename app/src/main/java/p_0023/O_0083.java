package p_0023;

import androidx.media3.extractor.text.ttml.TtmlNode;
import com.github.tvbox.osc.bean.XmlTv;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import org.xml.sax.Attributes;
import org.xml.sax.helpers.DefaultHandler;

/* JADX INFO: loaded from: classes.dex */
public final class O_0083 extends DefaultHandler {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final SimpleDateFormat f1581O_0001 = new SimpleDateFormat("yyyyMMddHHmmss Z", Locale.getDefault());

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final SimpleDateFormat f1582O_0002 = new SimpleDateFormat("HH:mm", Locale.getDefault());

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final SimpleDateFormat f1583O_0003 = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final HashMap f1584O_0006 = new HashMap();

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final HashMap f1585O_0005 = new HashMap();

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final StringBuilder f1586O_0009 = new StringBuilder();

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public boolean f1587O_0008 = false;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public boolean f1588O_0010 = false;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public boolean f1589O_0007 = false;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public boolean f1590O_0012 = false;

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public boolean f1591O_0014 = false;

    /* JADX INFO: renamed from: O_0013, reason: collision with root package name */
    public String f1592O_0013;

    /* JADX INFO: renamed from: O_0004, reason: collision with root package name */
    public XmlTv f1593O_0004;

    /* JADX INFO: renamed from: O_0011, reason: collision with root package name */
    public String f1594O_0011;

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public final void characters(char[] cArr, int i, int i2) {
        if (this.f1590O_0012 || this.f1591O_0014 || this.f1589O_0007) {
            this.f1586O_0009.append(cArr, i, i2);
        }
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public final void endElement(String str, String str2, String str3) {
        XmlTv xmlTv;
        XmlTv xmlTv2;
        XmlTv xmlTv3;
        Set set;
        StringBuilder sb = this.f1586O_0009;
        String strTrim = sb.toString().trim();
        str3.getClass();
        switch (str3) {
            case "programme":
                if (this.f1588O_0010 && (xmlTv = this.f1593O_0004) != null && this.f1594O_0011 != null) {
                    if (xmlTv.getTitle() == null || this.f1593O_0004.getTitle().isEmpty()) {
                        this.f1593O_0004.setTitle("未知节目");
                    }
                    ArrayList arrayList = (ArrayList) this.f1585O_0005.get(this.f1594O_0011);
                    if (arrayList != null) {
                        arrayList.add(this.f1593O_0004);
                    }
                }
                this.f1588O_0010 = false;
                this.f1593O_0004 = null;
                this.f1594O_0011 = null;
                break;
            case "desc":
                if (this.f1591O_0014 && (xmlTv2 = this.f1593O_0004) != null) {
                    if (strTrim.isEmpty()) {
                        strTrim = "暂无描述信息";
                    }
                    xmlTv2.setDesc(strTrim);
                }
                this.f1591O_0014 = false;
                break;
            case "title":
                if (this.f1590O_0012 && (xmlTv3 = this.f1593O_0004) != null) {
                    xmlTv3.setTitle(strTrim);
                }
                this.f1590O_0012 = false;
                break;
            case "channel":
                this.f1587O_0008 = false;
                this.f1592O_0013 = null;
                break;
            case "display-name":
                if (this.f1589O_0007 && this.f1592O_0013 != null && !strTrim.isEmpty() && (set = (Set) this.f1584O_0006.get(this.f1592O_0013)) != null) {
                    set.add(strTrim);
                }
                this.f1589O_0007 = false;
                break;
        }
        sb.setLength(0);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:4:0x0014  */
    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public final void startElement(String str, String str2, String str3, Attributes attributes) {
        Date date;
        Date date2;
        byte b = 0;
        this.f1586O_0009.setLength(0);
        str3.getClass();
        switch (str3.hashCode()) {
            case -968778980:
                if (!str3.equals("programme")) {
                    b = -1;
                }
                break;
            case 3079825:
                if (!str3.equals("desc")) {
                    b = -1;
                } else {
                    b = 1;
                }
                break;
            case 110371416:
                if (!str3.equals("title")) {
                    b = -1;
                } else {
                    b = 2;
                }
                break;
            case 738950403:
                if (!str3.equals("channel")) {
                    b = -1;
                } else {
                    b = 3;
                }
                break;
            case 1568910518:
                if (!str3.equals("display-name")) {
                    b = -1;
                } else {
                    b = 4;
                }
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                this.f1588O_0010 = true;
                String value = attributes.getValue("channel");
                String value2 = attributes.getValue(TtmlNode.START);
                String value3 = attributes.getValue("stop");
                try {
                    if (value == null || value2 == null || value3 == null) {
                        this.f1593O_0004 = null;
                    } else {
                        SimpleDateFormat simpleDateFormat = this.f1581O_0001;
                        try {
                            date = simpleDateFormat.parse(value2);
                        } catch (Exception unused) {
                            date = new Date();
                            date.setTime(0L);
                        }
                        try {
                            date2 = simpleDateFormat.parse(value3);
                        } catch (Exception unused2) {
                            date2 = new Date();
                            date2.setTime(0L);
                        }
                        if ((new Date().getTime() - date.getTime()) / 86400000 <= 6) {
                            XmlTv xmlTv = new XmlTv();
                            this.f1593O_0004 = xmlTv;
                            SimpleDateFormat simpleDateFormat2 = this.f1582O_0002;
                            xmlTv.setStartTime(simpleDateFormat2.format(date));
                            this.f1593O_0004.setEndTime(simpleDateFormat2.format(date2));
                            this.f1593O_0004.setDesc("暂无描述信息");
                            String str4 = value + "_" + this.f1583O_0003.format(date);
                            this.f1594O_0011 = str4;
                            HashMap map = this.f1585O_0005;
                            if (!map.containsKey(str4)) {
                                map.put(this.f1594O_0011, new ArrayList());
                            }
                        } else {
                            this.f1593O_0004 = null;
                        }
                    }
                } catch (Exception unused3) {
                    this.f1593O_0004 = null;
                }
                break;
            case 1:
                if (this.f1588O_0010 && this.f1593O_0004 != null) {
                    this.f1591O_0014 = true;
                    break;
                }
                break;
            case 2:
                if (this.f1588O_0010 && this.f1593O_0004 != null) {
                    this.f1590O_0012 = true;
                    break;
                }
                break;
            case 3:
                this.f1587O_0008 = true;
                String value4 = attributes.getValue(TtmlNode.ATTR_ID);
                this.f1592O_0013 = value4;
                if (value4 != null && !value4.isEmpty()) {
                    HashMap map2 = this.f1584O_0006;
                    if (!map2.containsKey(this.f1592O_0013)) {
                        map2.put(this.f1592O_0013, new HashSet());
                    }
                    break;
                }
                break;
            case 4:
                if (this.f1587O_0008) {
                    this.f1589O_0007 = true;
                }
                break;
        }
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public final void endDocument() {
    }
}
