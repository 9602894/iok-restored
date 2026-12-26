package p_0042;

import p_0018.O_0021;
import p_0018.O_0019;
import p_0018.O_0029;
import p_0018.O_0043;
import p_0018.O_0032;
import p_0032.O_0016;
import p_0037.O_0026;
import p_0023.O_0018;
import p_0080.O_0010;
import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.net.Uri;
import com.bumptech.glide.load.data.O_0012;
import com.github.tvbox.osc.base.App;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import java.util.ArrayDeque;
import java.util.ArrayList;
import xyz.doikki.videoplayer.util.PlayerUtils;

/* JADX INFO: loaded from: classes.dex */
public final class O_0001 implements O_0019, p_0018.O_0001, O_0043, p_0063.O_0002, p_0074.O_0009 {

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public static O_0001 f1052O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public static App f1053O_0006;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f1054O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public Object f1055O_0002;

    public /* synthetic */ O_0001(Object obj, int i) {
        this.f1054O_0001 = i;
        this.f1055O_0002 = obj;
    }

    public static O_0001 O_0003() {
        if (f1052O_0003 == null) {
            synchronized (O_0001.class) {
                try {
                    if (f1052O_0003 == null) {
                        O_0001 o_0001 = new O_0001(0);
                        o_0001.f1055O_0002 = null;
                        f1052O_0003 = o_0001;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f1052O_0003;
    }

    @Override // p_0018.O_0001
    public com.bumptech.glide.load.data.O_0005 O_0001(AssetManager assetManager, String str) {
        return new O_0012(assetManager, str, 0);
    }

    public void O_0002(int i) {
        p_0033.O_0009 o_0009;
        p_0033.O_0009 o_00092;
        LivePlayActivity livePlayActivity = (LivePlayActivity) this.f1055O_0002;
        int duration = ((int) livePlayActivity.f2970O_0003.getDuration()) / 1000;
        if (i == 0) {
            if (O_0026.f1153O_0008 || ((o_0009 = LivePlayActivity.f2958O_0069.f3097O_0043) != null && o_0009.O_0001() && O_0018.O_0004().O_0043())) {
                LivePlayActivity.f2959O_0064.O_0009();
                LivePlayActivity.O_0013();
                return;
            }
            if (duration <= 0 || "时移".equals(LivePlayActivity.f2957O_0094)) {
                livePlayActivity.O_0025();
                if (LivePlayActivity.f2959O_0064.f3252O_0009.isShowing()) {
                    LivePlayActivity.f2959O_0064.f3252O_0009.dismiss();
                    return;
                }
                return;
            }
            LivePlayActivity.O_0013();
            LivePlayActivity.f2959O_0064.f3255O_0007.setMin(0.0f);
            LivePlayActivity.f2959O_0064.f3255O_0007.setMax(duration);
            LivePlayActivity.f2959O_0064.f3254O_0010.setText(PlayerUtils.stringForTimeVod(duration * 1000));
            LivePlayActivity.f2959O_0064.O_0009();
            LivePlayActivity.O_0013();
            return;
        }
        if (i != 1) {
            if (i == 2) {
                if (O_0018.O_0004().O_0028()) {
                    livePlayActivity.O_0031();
                    return;
                } else {
                    livePlayActivity.O_0019();
                    return;
                }
            }
            if (i != 3) {
                return;
            }
            if (O_0018.O_0004().O_0028()) {
                livePlayActivity.O_0019();
                return;
            } else {
                livePlayActivity.O_0031();
                return;
            }
        }
        if (O_0026.f1153O_0008 || ((o_00092 = LivePlayActivity.f2958O_0069.f3097O_0043) != null && o_00092.O_0001() && O_0018.O_0004().O_0043())) {
            LivePlayActivity.f2959O_0064.O_0009();
            LivePlayActivity.O_0013();
            return;
        }
        if (duration <= 0 || "时移".equals(LivePlayActivity.f2957O_0094)) {
            livePlayActivity.O_0020();
            if (LivePlayActivity.f2959O_0064.f3252O_0009.isShowing()) {
                LivePlayActivity.f2959O_0064.f3252O_0009.dismiss();
                return;
            }
            return;
        }
        LivePlayActivity.O_0013();
        LivePlayActivity.f2959O_0064.f3255O_0007.setMin(0.0f);
        LivePlayActivity.f2959O_0064.f3255O_0007.setMax(duration);
        LivePlayActivity.f2959O_0064.f3254O_0010.setText(PlayerUtils.stringForTimeVod(duration * 1000));
        LivePlayActivity.f2959O_0064.O_0009();
        LivePlayActivity.O_0013();
    }

    public synchronized void O_0006(p_0013.O_0003 o_0003) {
        o_0003.f162O_0002 = null;
        o_0003.f163O_0003 = null;
        ((ArrayDeque) this.f1055O_0002).offer(o_0003);
    }

    @Override // p_0018.O_0043
    public com.bumptech.glide.load.data.O_0005 O_0005(Uri uri) {
        return new com.bumptech.glide.load.data.O_0001((ContentResolver) this.f1055O_0002, uri, 0);
    }

    @Override // p_0018.O_0019
    public O_0021 O_0011(O_0029 o_0029) {
        switch (this.f1054O_0001) {
            case 2:
                return new p_0018.O_0002((AssetManager) this.f1055O_0002, this);
            case 3:
                return new p_0018.O_0002((Resources) this.f1055O_0002, o_0029.O_0002(Uri.class, AssetFileDescriptor.class));
            case 4:
                return new O_0032(this);
            default:
                return new p_0021.O_0001((O_0010) this.f1055O_0002);
        }
    }

    public O_0001(int i) {
        this.f1054O_0001 = i;
        switch (i) {
            case 5:
                this.f1055O_0002 = new O_0010(4);
                break;
            case 6:
                char[] cArr = O_0016.f831O_0001;
                this.f1055O_0002 = new ArrayDeque(0);
                break;
            case 7:
                this.f1055O_0002 = new ArrayList();
                break;
        }
    }
}
