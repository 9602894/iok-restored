package org.eclipse.jetty.servlet;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class O_0002 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final /* synthetic */ int[] f4406O_0001;

    static {
        int[] iArr = new int[p_0065.O_0006.values().length];
        f4406O_0001 = iArr;
        try {
            iArr[p_0065.O_0006.REQUEST.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f4406O_0001[p_0065.O_0006.ASYNC.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f4406O_0001[p_0065.O_0006.FORWARD.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f4406O_0001[p_0065.O_0006.INCLUDE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f4406O_0001[p_0065.O_0006.ERROR.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
    }
}
