package p_0104;

import p_0065.O_0012;
import androidx.media3.exoplayer.rtsp.RtspHeaders;
import java.util.ResourceBundle;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0009 extends O_0006 {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public O_0005 f1678O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public boolean f1679O_0003;

    static {
        ResourceBundle.getBundle("javax.servlet.http.LocalStrings");
    }

    @Override // p_0065.O_0004
    public final O_0012 O_0006() {
        return this.f1678O_0002;
    }

    @Override // p_0104.O_0006, p_0104.O_0003
    public final void O_0005(String str, String str2) {
        super.O_0005(str, str2);
        if ("content-length".equalsIgnoreCase(str)) {
            this.f1679O_0003 = true;
        }
    }

    @Override // p_0104.O_0006, p_0065.O_0004
    public final void O_0010(int i) {
        super.O_0010(i);
        this.f1679O_0003 = true;
    }

    @Override // p_0104.O_0003
    public final void O_0007(String str, String str2) {
        this.f1675O_0001.O_0007(RtspHeaders.ALLOW, str2);
    }
}
