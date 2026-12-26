package p_0060;

import p_0048.O_0013;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0006 implements Function2 {
    public O_0006(LivePlayActivity arg0) {}


    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ LivePlayActivity f1081O_0001;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str = LivePlayActivity.f2957O_0094;
        LivePlayActivity livePlayActivity = this.f1081O_0001;
        livePlayActivity.getClass();
        livePlayActivity.runOnUiThread(new p_0007.O_0012(livePlayActivity, 4, (String) obj, (String) obj2));
        return O_0013.f1681O_0001;
    }
}
