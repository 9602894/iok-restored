package p_0014;

import p_0015.O_0020;
import android.net.ConnectivityManager;
import android.util.Log;
import com.bumptech.glide.manager.O_0004;
import com.bumptech.glide.manager.O_0011;
import com.bumptech.glide.manager.O_0016;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class O_0003 implements O_0011 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public boolean f108O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final Object f109O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final Object f110O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final Object f111O_0006;

    public O_0003(O_0020 o_0020, O_0004 o_0004) {
        this.f111O_0006 = new O_0016(this);
        this.f110O_0003 = o_0020;
        this.f109O_0002 = o_0004;
    }

    @Override // com.bumptech.glide.manager.O_0011
    public boolean O_0001() {
        O_0020 o_0020 = (O_0020) this.f110O_0003;
        this.f108O_0001 = ((ConnectivityManager) o_0020.get()).getActiveNetwork() != null;
        try {
            ((ConnectivityManager) o_0020.get()).registerDefaultNetworkCallback((O_0016) this.f111O_0006);
            return true;
        } catch (RuntimeException e) {
            if (Log.isLoggable("ConnectivityMonitor", 5)) {
                Log.w("ConnectivityMonitor", "Failed to register callback", e);
            }
            return false;
        }
    }

    @Override // com.bumptech.glide.manager.O_0011
    public void O_0002() {
        ((ConnectivityManager) ((O_0020) this.f110O_0003).get()).unregisterNetworkCallback((O_0016) this.f111O_0006);
    }

    public void O_0003() {
        O_0005.O_0001((O_0005) this.f111O_0006, this, false);
    }

    public File O_0006() {
        File file;
        synchronized (((O_0005) this.f111O_0006)) {
            try {
                O_0006 o_0006 = (O_0006) this.f109O_0002;
                if (o_0006.f117O_0009 != this) {
                    throw new IllegalStateException();
                }
                if (!o_0006.f116O_0005) {
                    ((boolean[]) this.f110O_0003)[0] = true;
                }
                file = o_0006.f115O_0006[0];
                ((O_0005) this.f111O_0006).f119O_0001.mkdirs();
            } catch (Throwable th) {
                throw th;
            }
        }
        return file;
    }

    public O_0003(O_0005 o_0005, O_0006 o_0006) {
        this.f111O_0006 = o_0005;
        this.f109O_0002 = o_0006;
        this.f110O_0003 = o_0006.f116O_0005 ? null : new boolean[o_0005.f125O_0008];
    }
}
