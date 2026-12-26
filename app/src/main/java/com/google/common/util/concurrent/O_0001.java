package com.google.common.util.concurrent;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0001 {

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public static final O_0001 f3729O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public static final O_0001 f3730O_0006;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final boolean f3731O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final RuntimeException f3732O_0002;

    static {
        if (O_0016.f3755O_0006) {
            f3730O_0006 = null;
            f3729O_0003 = null;
        } else {
            f3730O_0006 = new O_0001(false, null);
            f3729O_0003 = new O_0001(true, null);
        }
    }

    public O_0001(boolean z, RuntimeException runtimeException) {
        this.f3731O_0001 = z;
        this.f3732O_0002 = runtimeException;
    }
}
