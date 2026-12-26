package com.bumptech.glide.manager;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class O_0009 implements O_0008 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final Set f2921O_0001 = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public volatile boolean f2922O_0002;

    @Override // com.bumptech.glide.manager.O_0008
    public final void O_0002(FragmentActivity fragmentActivity) {
        if (!this.f2922O_0002 && this.f2921O_0001.add(fragmentActivity)) {
            View decorView = fragmentActivity.getWindow().getDecorView();
            decorView.getViewTreeObserver().addOnDrawListener(new O_0005(this, decorView));
        }
    }
}
