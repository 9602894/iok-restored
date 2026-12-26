package p_0076;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.forcetech.service.PxpUtil;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class O_0002 implements ServiceConnection {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ p_0015.O_0008 f983O_0001;

    public O_0002(p_0015.O_0008 o_0008) {
        this.f983O_0001 = o_0008;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        ((HashSet) this.f983O_0001.f233O_0003).add(PxpUtil.trans(componentName));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        ((HashSet) this.f983O_0001.f233O_0003).remove(PxpUtil.trans(componentName));
    }
}
