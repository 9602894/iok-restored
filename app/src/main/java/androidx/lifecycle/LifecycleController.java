package androidx.lifecycle;

import androidx.annotation.MainThread;
import kotlin.jvm.internal.O_0007;
import kotlinx.coroutines.O_0026;
import kotlinx.coroutines.O_0051;

/* JADX INFO: loaded from: classes.dex */
@MainThread
public final class LifecycleController {
    private final DispatchQueue dispatchQueue;
    private final Lifecycle lifecycle;
    private final Lifecycle.State minState;
    private final LifecycleEventObserver observer;

    public LifecycleController(Lifecycle lifecycle, Lifecycle.State minState, DispatchQueue dispatchQueue, final O_0051 parentJob) {
        O_0007.O_0005(lifecycle, "lifecycle");
        O_0007.O_0005(minState, "minState");
        O_0007.O_0005(dispatchQueue, "dispatchQueue");
        O_0007.O_0005(parentJob, "parentJob");
        this.lifecycle = lifecycle;
        this.minState = minState;
        this.dispatchQueue = dispatchQueue;
        LifecycleEventObserver lifecycleEventObserver = new LifecycleEventObserver() { // from class: androidx.lifecycle.O_0006
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                LifecycleController.observer$lambda$0(LifecycleController.this, parentJob, lifecycleOwner, event);
            }
        };
        this.observer = lifecycleEventObserver;
        if (lifecycle.getCurrentState() != Lifecycle.State.DESTROYED) {
            lifecycle.addObserver(lifecycleEventObserver);
        } else {
            O_0026.O_0001(parentJob);
            finish();
        }
    }

    private final void handleDestroy(O_0051 o_0051) {
        O_0026.O_0001(o_0051);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observer$lambda$0(LifecycleController this$0, O_0051 parentJob, LifecycleOwner source, Lifecycle.Event event) {
        O_0007.O_0005(this$0, "this$0");
        O_0007.O_0005(parentJob, "$parentJob");
        O_0007.O_0005(source, "source");
        O_0007.O_0005(event, "<anonymous parameter 1>");
        if (source.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            O_0026.O_0001(parentJob);
            this$0.finish();
        } else if (source.getLifecycle().getCurrentState().compareTo(this$0.minState) < 0) {
            this$0.dispatchQueue.pause();
        } else {
            this$0.dispatchQueue.resume();
        }
    }

    @MainThread
    public final void finish() {
        this.lifecycle.removeObserver(this.observer);
        this.dispatchQueue.finish();
    }
}
