package p_0106;

import javax.net.ssl.SSLEngineResult;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class O_0013 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final /* synthetic */ int[] f1813O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final /* synthetic */ int[] f1814O_0002;

    static {
        int[] iArr = new int[SSLEngineResult.Status.values().length];
        f1814O_0002 = iArr;
        try {
            iArr[SSLEngineResult.Status.BUFFER_UNDERFLOW.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f1814O_0002[SSLEngineResult.Status.BUFFER_OVERFLOW.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f1814O_0002[SSLEngineResult.Status.OK.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f1814O_0002[SSLEngineResult.Status.CLOSED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        int[] iArr2 = new int[SSLEngineResult.HandshakeStatus.values().length];
        f1813O_0001 = iArr2;
        try {
            iArr2[SSLEngineResult.HandshakeStatus.FINISHED.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f1813O_0001[SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            f1813O_0001[SSLEngineResult.HandshakeStatus.NEED_TASK.ordinal()] = 3;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            f1813O_0001[SSLEngineResult.HandshakeStatus.NEED_WRAP.ordinal()] = 4;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            f1813O_0001[SSLEngineResult.HandshakeStatus.NEED_UNWRAP.ordinal()] = 5;
        } catch (NoSuchFieldError unused9) {
        }
    }
}
