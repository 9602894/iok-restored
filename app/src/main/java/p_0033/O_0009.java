package p_0033;

import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class O_0009 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public int f939O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public int f940O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public int f941O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public String f942O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public ArrayList f943O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public ArrayList f944O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public int f945O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public int f946O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public boolean f947O_0007;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public ArrayList f948O_0012;

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public String f949O_0014;

    /* JADX INFO: renamed from: O_0013, reason: collision with root package name */
    public HashMap f950O_0013;

    /* JADX INFO: renamed from: O_0004, reason: collision with root package name */
    public boolean f951O_0004;

    /* JADX INFO: renamed from: O_0011, reason: collision with root package name */
    public String f952O_0011;

    /* JADX INFO: renamed from: O_0015, reason: collision with root package name */
    public String f953O_0015;

    /* JADX INFO: renamed from: O_0016, reason: collision with root package name */
    public O_0005 f954O_0016;

    /* JADX INFO: renamed from: O_0017, reason: collision with root package name */
    public String f955O_0017;

    public final boolean O_0001() {
        String strO_0002 = O_0002();
        return strO_0002.contains("/PLTV") || strO_0002.contains("/TVOD") || strO_0002.contains("/gitv_live") || strO_0002.contains("/gitv/") || strO_0002.contains("ysten-businessmobile") || strO_0002.contains("ysten-business") || strO_0002.contains("itv.cmvideo.cn") || strO_0002.contains("/live/program/") || strO_0002.contains("userid=gf001") || strO_0002.contains("channel-id=") || strO_0002.contains("aishang.ctlcdn") || (strO_0002.contains("rtsp") && strO_0002.contains("AuthInfo=")) || strO_0002.contains("/cms001/") || this.f952O_0011 != null || this.f954O_0016.f923O_0004 != null;
    }

    public final String O_0002() {
        while (this.f945O_0008 > this.f944O_0009.size() - 1) {
            this.f945O_0008--;
        }
        return (String) this.f944O_0009.get(this.f945O_0008);
    }
}
