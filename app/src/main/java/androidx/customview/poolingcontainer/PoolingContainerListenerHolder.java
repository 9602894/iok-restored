package androidx.customview.poolingcontainer;

import java.util.ArrayList;
import kotlin.collections.O_0004;
import kotlin.jvm.internal.O_0007;

/* JADX INFO: loaded from: classes.dex */
final class PoolingContainerListenerHolder {
    private final ArrayList<PoolingContainerListener> listeners = new ArrayList<>();

    public final void addListener(PoolingContainerListener listener) {
        O_0007.O_0005(listener, "listener");
        this.listeners.add(listener);
    }

    public final void onRelease() {
        for (int iO_0035 = O_0004.O_0035(this.listeners); -1 < iO_0035; iO_0035--) {
            this.listeners.get(iO_0035).onRelease();
        }
    }

    public final void removeListener(PoolingContainerListener listener) {
        O_0007.O_0005(listener, "listener");
        this.listeners.remove(listener);
    }
}
