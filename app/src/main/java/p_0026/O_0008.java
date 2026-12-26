package p_0026;

import android.os.Handler;
import android.os.Message;
import com.tencent.smtt.sdk.TbsListener;

/* JADX INFO: loaded from: classes.dex */
public final class O_0008 implements Handler.Callback {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f678O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Object f679O_0002;

    public /* synthetic */ O_0008(Object obj, int i) {
        this.f678O_0001 = i;
        this.f679O_0002 = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        switch (this.f678O_0001) {
            case 0:
                int i = message.what;
                O_0007 o_0007 = (O_0007) this.f679O_0002;
                if (i == 1) {
                    o_0007.O_0002((O_0005) message.obj);
                    return true;
                }
                if (i == 2) {
                    o_0007.f683O_0006.O_0007((O_0005) message.obj);
                }
                return false;
            default:
                int i2 = message.what;
                p_0063.O_0001 o_0001 = (p_0063.O_0001) this.f679O_0002;
                switch (i2) {
                    case TbsListener.ErrorCode.EXCEED_UNZIP_RETRY_NUM /* 201 */:
                        o_0001.f1037O_0016.setVisibility(0);
                        return false;
                    case TbsListener.ErrorCode.APK_PATH_ERROR /* 202 */:
                        o_0001.f1037O_0016.setVisibility(8);
                        return false;
                    case TbsListener.ErrorCode.APK_VERSION_ERROR /* 203 */:
                        o_0001.f1038O_0017.setVisibility(0);
                        return false;
                    case TbsListener.ErrorCode.APK_INVALID /* 204 */:
                        o_0001.f1038O_0017.setVisibility(8);
                        return false;
                    default:
                        o_0001.getClass();
                        return false;
                }
        }
    }
}
