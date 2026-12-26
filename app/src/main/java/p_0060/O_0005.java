package p_0060;

import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import androidx.profileinstaller.DeviceProfileWriter;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0005 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f1082O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ int f1083O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ Object f1084O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final /* synthetic */ Object f1085O_0006;

    public /* synthetic */ O_0005(Object obj, int i, Object obj2, int i2) {
        this.f1082O_0001 = i2;
        this.f1084O_0003 = obj;
        this.f1083O_0002 = i;
        this.f1085O_0006 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f1084O_0003;
        Object obj2 = this.f1085O_0006;
        int i = this.f1083O_0002;
        switch (this.f1082O_0001) {
            case 0:
                String str = LivePlayActivity.f2957O_0094;
                ((LivePlayActivity) obj).O_0011((p_0033.O_0009) obj2, i, null);
                break;
            case 1:
                ListenerSet.lambda$queueEvent$0((CopyOnWriteArraySet) obj, i, (ListenerSet.Event) obj2);
                break;
            case 2:
                ((DrmSessionEventListener.EventDispatcher) obj).lambda$drmSessionAcquired$0((DrmSessionEventListener) obj2, i);
                break;
            default:
                ((DeviceProfileWriter) obj).lambda$result$0(i, obj2);
                break;
        }
    }

    public /* synthetic */ O_0005(Object obj, Object obj2, int i, int i2) {
        this.f1082O_0001 = i2;
        this.f1084O_0003 = obj;
        this.f1085O_0006 = obj2;
        this.f1083O_0002 = i;
    }
}
