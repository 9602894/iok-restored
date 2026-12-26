package io.antmedia.rtmp_client;

import p_0171.O_0001;

/* JADX INFO: loaded from: classes2.dex */
public class RtmpClient {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public long f4002O_0001;

    static {
        System.loadLibrary("rtmp-jni");
    }

    private native long nativeAlloc();

    private native void nativeClose(long j);

    private native int nativeOpen(String str, boolean z, long j, int i, int i2);

    private native int nativeRead(byte[] bArr, int i, int i2, long j);

    public final void O_0001() {
        nativeClose(this.f4002O_0001);
        this.f4002O_0001 = 0L;
    }

    public final void O_0002(String str) throws O_0001 {
        long jNativeAlloc = nativeAlloc();
        this.f4002O_0001 = jNativeAlloc;
        if (jNativeAlloc == 0) {
            throw new O_0001(-2);
        }
        int iNativeOpen = nativeOpen(str, false, jNativeAlloc, 10000, 10000);
        if (iNativeOpen == 0) {
            return;
        }
        this.f4002O_0001 = 0L;
        throw new O_0001(iNativeOpen);
    }

    public final int O_0003(byte[] bArr, int i, int i2) throws O_0001 {
        int iNativeRead = nativeRead(bArr, i, i2, this.f4002O_0001);
        if (iNativeRead >= 0 || iNativeRead == -1) {
            return iNativeRead;
        }
        throw new O_0001(iNativeRead);
    }
}
