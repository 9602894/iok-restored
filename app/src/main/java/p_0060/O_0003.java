package p_0060;

import p_0037.O_0026;
import p_0023.O_0018;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.github.tvbox.osc.ui.dialog.O_0015;
import com.orhanobut.hawk.Hawk;
import com.tencent.smtt.sdk.TbsDownloadConfig;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0003 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f1078O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ LivePlayActivity f1079O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ String f1080O_0003;

    public /* synthetic */ O_0003(int i, LivePlayActivity livePlayActivity, String str) {
        this.f1078O_0001 = i;
        this.f1079O_0002 = livePlayActivity;
        this.f1080O_0003 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.f1080O_0003;
        LivePlayActivity livePlayActivity = this.f1079O_0002;
        switch (this.f1078O_0001) {
            case 0:
                String str2 = LivePlayActivity.f2957O_0094;
                livePlayActivity.getClass();
                LivePlayActivity.f2958O_0069.getClass();
                O_0018 o_0018O_0004 = O_0018.O_0004();
                Float fValueOf = Float.valueOf(1.0f);
                o_0018O_0004.getClass();
                Hawk.put("GET_VIDEO_SPEED", fValueOf);
                livePlayActivity.f2970O_0003.setSpeed(1.0f);
                LivePlayActivity.f2957O_0094 = "直播";
                livePlayActivity.O_0050(str);
                p_0033.O_0009 o_0009 = LivePlayActivity.f2958O_0069.f3097O_0043;
                long jCurrentTimeMillis = (System.currentTimeMillis() / 1000) - TbsDownloadConfig.DEFAULT_RETRY_INTERVAL_SEC;
                long jCurrentTimeMillis2 = System.currentTimeMillis() / 1000;
                int iO_0012 = O_0018.O_0004().O_0012();
                int currentPosition = ((int) livePlayActivity.f2970O_0003.getCurrentPosition()) / 1000;
                if (O_0026.f1153O_0008) {
                    if (iO_0012 == 0) {
                        LivePlayActivity.f2959O_0064.f3255O_0007.setMin(0.0f);
                        LivePlayActivity.f2959O_0064.f3255O_0007.setMax(O_0015.f3064O_0064 - O_0015.O_0082);
                    } else {
                        livePlayActivity.f2981O_0011.setVisibility(8);
                        LivePlayActivity.f2959O_0064.f3255O_0007.setProgress(currentPosition);
                    }
                    livePlayActivity.f2981O_0011.setVisibility(0);
                } else if (o_0009 == null || !o_0009.O_0001()) {
                    livePlayActivity.f2981O_0011.setVisibility(8);
                    LivePlayActivity.f2959O_0064.f3255O_0007.setProgress(currentPosition);
                } else {
                    LivePlayActivity.f2959O_0064.f3255O_0007.setMin(0.0f);
                    long j = jCurrentTimeMillis2 - jCurrentTimeMillis;
                    LivePlayActivity.f2959O_0064.f3255O_0007.setMax(j);
                    livePlayActivity.f2981O_0011.setVisibility(0);
                    O_0015.f3065O_0092 = j;
                    O_0015.f3064O_0064 = jCurrentTimeMillis2;
                    O_0015.O_0082 = jCurrentTimeMillis;
                }
                livePlayActivity.f2981O_0011.setText(LivePlayActivity.f2957O_0094);
                livePlayActivity.f2981O_0011.setVisibility(8);
                break;
            default:
                String str3 = LivePlayActivity.f2957O_0094;
                livePlayActivity.O_0050(str);
                livePlayActivity.O_0041();
                break;
        }
    }
}
