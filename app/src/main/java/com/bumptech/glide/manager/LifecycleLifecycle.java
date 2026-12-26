package com.bumptech.glide.manager;

import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
final class LifecycleLifecycle implements O_0010, LifecycleObserver {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final HashSet f2915O_0001 = new HashSet();

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final Lifecycle f2916O_0002;

    public LifecycleLifecycle(Lifecycle lifecycle) {
        this.f2916O_0002 = lifecycle;
        lifecycle.addObserver(this);
    }

    @Override // com.bumptech.glide.manager.O_0010
    public final void O_0001(O_0007 o_0007) {
        this.f2915O_0001.add(o_0007);
        Lifecycle lifecycle = this.f2916O_0002;
        if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
            o_0007.onDestroy();
        } else if (lifecycle.getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
            o_0007.onStart();
        } else {
            o_0007.onStop();
        }
    }

    @Override // com.bumptech.glide.manager.O_0010
    public final void O_0003(O_0007 o_0007) {
        this.f2915O_0001.remove(o_0007);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy(@NonNull LifecycleOwner lifecycleOwner) {
        Iterator it = p_0032.O_0016.O_0005(this.f2915O_0001).iterator();
        while (it.hasNext()) {
            ((O_0007) it.next()).onDestroy();
        }
        lifecycleOwner.getLifecycle().removeObserver(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public void onStart(@NonNull LifecycleOwner lifecycleOwner) {
        Iterator it = p_0032.O_0016.O_0005(this.f2915O_0001).iterator();
        while (it.hasNext()) {
            ((O_0007) it.next()).onStart();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onStop(@NonNull LifecycleOwner lifecycleOwner) {
        Iterator it = p_0032.O_0016.O_0005(this.f2915O_0001).iterator();
        while (it.hasNext()) {
            ((O_0007) it.next()).onStop();
        }
    }
}
