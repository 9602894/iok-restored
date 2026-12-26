package p_0060;

import p_0037.O_0026;
import p_0023.O_0018;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.orhanobut.hawk.Hawk;
import java.util.HashMap;
import xyz.doikki.videoplayer.player.ProgressManager;

/* JADX INFO: loaded from: classes.dex */
public final class O_0007 extends ProgressManager {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ LivePlayActivity f1093O_0001;

    public O_0007(LivePlayActivity livePlayActivity) {
        this.f1093O_0001 = livePlayActivity;
    }

    @Override // xyz.doikki.videoplayer.player.ProgressManager
    public final long getSavedProgress(String str) {
        if (!O_0018.O_0004().O_0038()) {
            return 0L;
        }
        O_0018 o_0018O_0004 = O_0018.O_0004();
        HashMap map = new HashMap();
        o_0018O_0004.getClass();
        Long l = (Long) ((HashMap) Hawk.get("VODPosition", map)).get(str);
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    @Override // xyz.doikki.videoplayer.player.ProgressManager
    public final void saveProgress(String str, long j) {
        if (!O_0018.O_0004().O_0038() || O_0026.f1153O_0008 || this.f1093O_0001.f2970O_0003.getDuration() <= 0) {
            return;
        }
        O_0018 o_0018O_0004 = O_0018.O_0004();
        HashMap map = new HashMap();
        o_0018O_0004.getClass();
        HashMap map2 = (HashMap) Hawk.get("VODPosition", map);
        map2.put(str, Long.valueOf(j));
        O_0018.O_0004().getClass();
        Hawk.put("VODPosition", map2);
    }
}
