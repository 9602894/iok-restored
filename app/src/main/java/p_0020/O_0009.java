package p_0020;

import p_0015.O_0035;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import java.nio.ByteBuffer;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes.dex */
public final class O_0009 implements p_0004.O_0011 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f585O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final O_0022 f586O_0002;

    public /* synthetic */ O_0009(O_0022 o_0022, int i) {
        this.f585O_0001 = i;
        this.f586O_0002 = o_0022;
    }

    @Override // p_0004.O_0011
    public final boolean O_0001(Object obj, p_0004.O_0013 o_0013) {
        switch (this.f585O_0001) {
            case 0:
                this.f586O_0002.getClass();
                return true;
            default:
                ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) obj;
                String str = Build.MANUFACTURER;
                return (!("HUAWEI".equalsIgnoreCase(str) || "HONOR".equalsIgnoreCase(str)) || parcelFileDescriptor.getStatSize() <= IjkMediaMeta.AV_CH_STEREO_LEFT) && !"robolectric".equals(Build.FINGERPRINT);
        }
    }

    @Override // p_0004.O_0011
    public final O_0035 O_0002(Object obj, int i, int i2, p_0004.O_0013 o_0013) {
        switch (this.f585O_0001) {
            case 0:
                O_0022 o_0022 = this.f586O_0002;
                return o_0022.O_0001(new p_0015.O_0008((ByteBuffer) obj, 3, o_0022.f614O_0006, o_0022.f613O_0003), i, i2, o_0013, O_0022.f609O_0014);
            default:
                O_0022 o_00222 = this.f586O_0002;
                return o_00222.O_0001(new p_0015.O_0008((ParcelFileDescriptor) obj, o_00222.f614O_0006, o_00222.f613O_0003), i, i2, o_0013, O_0022.f609O_0014);
        }
    }
}
