package p_0060;

import android.net.TrafficStats;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class O_0009 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f1086O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public long f1087O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ Object f1088O_0003;

    public /* synthetic */ O_0009(Object obj, long j, int i) {
        this.f1086O_0001 = i;
        this.f1088O_0003 = obj;
        this.f1087O_0002 = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = true;
        boolean z2 = true;
        switch (this.f1086O_0001) {
            case 0:
                long totalRxBytes = TrafficStats.getTotalRxBytes();
                long j = totalRxBytes - this.f1087O_0002;
                this.f1087O_0002 = totalRxBytes;
                double d = j;
                String strConcat = d < 1024.0d ? "0.00MB/s" : String.format(Locale.CHINESE, "%.2f", Double.valueOf((d / 1024.0d) / 1024.0d)).concat("MB/s");
                LivePlayActivity livePlayActivity = (LivePlayActivity) this.f1088O_0003;
                livePlayActivity.O_0029.setText(strConcat);
                livePlayActivity.f3007O_0057.postDelayed(this, 1000L);
                return;
            case 1:
                p_0106.O_0009 o_0009 = (p_0106.O_0009) this.f1088O_0003;
                try {
                    o_0009.O_0025(this.f1087O_0002);
                    return;
                } finally {
                    o_0009.O_0040(true);
                }
            default:
                for (p_0106.O_0009 o_00092 : (Iterable<p_0106.O_0009>) (Iterable) (((p_0106.O_0012) this.f1088O_0003).f1802O_0012.keySet())) {
                    long j2 = this.f1087O_0002;
                    if (o_00092.f1786O_0031 && o_00092.f1762O_0009 > 0) {
                        long j3 = j2 - o_00092.f1785O_0025;
                        if (j3 > o_00092.f1762O_0009) {
                            o_00092.f1786O_0031 = false;
                            o_00092.f1774O_0013.dispatch(new O_0009(o_00092, j3, z2 ? 1 : 0));
                        }
                    }
                }
                return;
        }
    }

    public String toString() {
        switch (this.f1086O_0001) {
            case 2:
                return "Idle-" + super.toString();
            default:
                return super.toString();
        }
    }

    public O_0009(LivePlayActivity livePlayActivity) {
        this.f1086O_0001 = 0;
        this.f1088O_0003 = livePlayActivity;
        this.f1087O_0002 = TrafficStats.getTotalRxBytes();
    }
}
