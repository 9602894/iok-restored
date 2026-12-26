package com.google.common.util.concurrent;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0006 {

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public static final O_0006 f3735O_0006 = new O_0006();

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final Runnable f3736O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final Executor f3737O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public O_0006 f3738O_0003;

    public O_0006(Runnable runnable, Executor executor) {
        this.f3736O_0001 = runnable;
        this.f3737O_0002 = executor;
    }

    public O_0006() {
        this.f3736O_0001 = null;
        this.f3737O_0002 = null;
    }
}
