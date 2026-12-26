package com.google.common.collect;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class O_0100 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final /* synthetic */ int[] f3495O_0001;

    static {
        int[] iArr = new int[O_0045.values().length];
        f3495O_0001 = iArr;
        try {
            iArr[O_0045.CLOSED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f3495O_0001[O_0045.OPEN.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
