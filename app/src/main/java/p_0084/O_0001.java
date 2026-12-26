package p_0084;

import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes.dex */
public final class O_0001 implements X509TrustManager {
    public O_0001(int arg0) {}


    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f872O_0001;

    @Override // javax.net.ssl.X509TrustManager
    public final void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
        int i = this.f872O_0001;
    }

    @Override // javax.net.ssl.X509TrustManager
    public final void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
        int i = this.f872O_0001;
    }

    @Override // javax.net.ssl.X509TrustManager
    public final X509Certificate[] getAcceptedIssuers() {
        switch (this.f872O_0001) {
            case 0:
                return new X509Certificate[0];
            case 1:
                return new X509Certificate[0];
            default:
                return new X509Certificate[0];
        }
    }

    private final void O_0001(X509Certificate[] x509CertificateArr, String str) {
    }

    private final void O_0002(X509Certificate[] x509CertificateArr, String str) {
    }

    private final void O_0003(X509Certificate[] x509CertificateArr, String str) {
    }

    private final void O_0006(X509Certificate[] x509CertificateArr, String str) {
    }

    private final void O_0005(X509Certificate[] x509CertificateArr, String str) {
    }

    private final void O_0009(X509Certificate[] x509CertificateArr, String str) {
    }
}
