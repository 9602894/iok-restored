package p_0139;

import p_0034.O_0003;
import p_0034.O_0006;
import p_0034.O_0005;
import p_0120.O_0009;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.Security;
import java.security.UnrecoverableKeyException;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Properties;
import javax.net.ssl.KeyManager;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import org.eclipse.jetty.util.O_0008;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0001 extends org.eclipse.jetty.util.component.O_0001 {

    /* JADX INFO: renamed from: O_0011, reason: collision with root package name */
    public static final TrustManager[] f2022O_0011 = {new p_0084.O_0001(2)};

    /* JADX INFO: renamed from: O_0015, reason: collision with root package name */
    public static final O_0006 f2023O_0015;

    /* JADX INFO: renamed from: O_0016, reason: collision with root package name */
    public static final String f2024O_0016;

    /* JADX INFO: renamed from: O_0017, reason: collision with root package name */
    public static final String f2025O_0017;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public ByteArrayInputStream f2031O_0009;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public ByteArrayInputStream f2033O_0010;

    /* JADX INFO: renamed from: O_0013, reason: collision with root package name */
    public SSLContext f2037O_0013;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final LinkedHashSet f2026O_0001 = new LinkedHashSet();

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final LinkedHashSet f2027O_0002 = new LinkedHashSet();

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final LinkedHashSet f2028O_0003 = new LinkedHashSet();

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final LinkedHashSet f2029O_0006 = new LinkedHashSet();

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final String f2030O_0005 = "JKS";

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public String f2032O_0008 = "JKS";

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public final String f2034O_0007 = "TLS";

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public String f2035O_0012 = f2025O_0017;

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public final boolean f2036O_0014 = true;

    /* JADX INFO: renamed from: O_0004, reason: collision with root package name */
    public final boolean f2038O_0004 = true;

    static {
        Properties properties = O_0003.f1983O_0001;
        f2023O_0015 = O_0003.O_0001(O_0001.class.getName());
        f2024O_0016 = Security.getProperty("ssl.KeyManagerFactory.algorithm") == null ? "SunX509" : Security.getProperty("ssl.KeyManagerFactory.algorithm");
        f2025O_0017 = Security.getProperty("ssl.TrustManagerFactory.algorithm") != null ? Security.getProperty("ssl.TrustManagerFactory.algorithm") : "SunX509";
        System.getProperty("user.home");
        String str = File.separator;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.io.ByteArrayInputStream] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.security.KeyStore] */
    public static KeyStore O_0014(ByteArrayInputStream byteArrayInputStream, String str) throws IOException {
        byteArrayInputStream = byteArrayInputStream;
        if (byteArrayInputStream == null) {
            return null;
        }
        if (byteArrayInputStream == null) {
            try {
                byteArrayInputStream = O_0009.O_0003(null).O_0001();
            } finally {
                if (byteArrayInputStream != null) {
                    byteArrayInputStream.close();
                }
            }
        }
        var keyStore = KeyStore.getInstance(str);
        keyStore.load(byteArrayInputStream, null);
        return keyStore;
    }

    public final String[] O_0013(String[] strArr, String[] strArr2) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet<String> linkedHashSet2 = this.f2029O_0006;
        if (linkedHashSet2.isEmpty()) {
            linkedHashSet.addAll(Arrays.asList(strArr));
        } else {
            for (String str : linkedHashSet2) {
                if (Arrays.asList(strArr2).contains(str)) {
                    linkedHashSet.add(str);
                }
            }
        }
        LinkedHashSet linkedHashSet3 = this.f2028O_0003;
        if (linkedHashSet3 != null) {
            linkedHashSet.removeAll(linkedHashSet3);
        }
        return (String[]) linkedHashSet.toArray(new String[linkedHashSet.size()]);
    }

    public final String[] O_0004(String[] strArr, String[] strArr2) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet<String> linkedHashSet2 = this.f2027O_0002;
        if (linkedHashSet2.isEmpty()) {
            linkedHashSet.addAll(Arrays.asList(strArr));
        } else {
            for (String str : linkedHashSet2) {
                if (Arrays.asList(strArr2).contains(str)) {
                    linkedHashSet.add(str);
                }
            }
        }
        LinkedHashSet linkedHashSet3 = this.f2026O_0001;
        if (linkedHashSet3 != null) {
            linkedHashSet.removeAll(linkedHashSet3);
        }
        return (String[]) linkedHashSet.toArray(new String[linkedHashSet.size()]);
    }

    @Override // org.eclipse.jetty.util.component.O_0001
    public final void doStart() throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, KeyManagementException, KeyStoreException {
        KeyManager[] keyManagers;
        TrustManager[] trustManagers;
        TrustManager[] trustManagerArr;
        String str = this.f2030O_0005;
        SSLContext sSLContext = this.f2037O_0013;
        if (sSLContext == null) {
            ByteArrayInputStream byteArrayInputStream = this.f2031O_0009;
            String str2 = this.f2034O_0007;
            O_0006 o_0006 = f2023O_0015;
            if (byteArrayInputStream == null && this.f2033O_0010 == null) {
                if (this.f2038O_0004) {
                    ((O_0005) o_0006).O_0006("No keystore or trust store configured.  ACCEPTING UNTRUSTED CERTIFICATES!!!!!", new Object[0]);
                    trustManagerArr = f2022O_0011;
                } else {
                    trustManagerArr = null;
                }
                SSLContext sSLContext2 = SSLContext.getInstance(str2);
                this.f2037O_0013 = sSLContext2;
                sSLContext2.init(null, trustManagerArr, null);
                return;
            }
            String str3 = f2024O_0016;
            if (sSLContext == null) {
                if (byteArrayInputStream == null) {
                    throw new IllegalStateException("SSL doesn't have a valid keystore");
                }
                if (this.f2033O_0010 == null) {
                    this.f2033O_0010 = byteArrayInputStream;
                    this.f2032O_0008 = str;
                    this.f2035O_0012 = str3;
                }
                if (byteArrayInputStream == this.f2033O_0010) {
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        ByteArrayInputStream byteArrayInputStream2 = this.f2031O_0009;
                        int i = O_0008.f4480O_0002;
                        byte[] bArr = new byte[i];
                        while (true) {
                            int i2 = byteArrayInputStream2.read(bArr, 0, i);
                            if (i2 < 0) {
                                break;
                            } else {
                                byteArrayOutputStream.write(bArr, 0, i2);
                            }
                        }
                        this.f2031O_0009.close();
                        this.f2031O_0009 = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                        this.f2033O_0010 = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                    } catch (Exception e) {
                        throw new IllegalStateException(e);
                    }
                }
            }
            KeyStore keyStoreO_0014 = O_0014(this.f2031O_0009, str);
            KeyStore keyStoreO_00142 = O_0014(this.f2033O_0010, this.f2032O_0008);
            if (keyStoreO_0014 != null) {
                KeyManagerFactory keyManagerFactory = KeyManagerFactory.getInstance(str3);
                keyManagerFactory.init(keyStoreO_0014, null);
                keyManagers = keyManagerFactory.getKeyManagers();
            } else {
                keyManagers = null;
            }
            if (keyStoreO_00142 != null) {
                TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(this.f2035O_0012);
                trustManagerFactory.init(keyStoreO_00142);
                trustManagers = trustManagerFactory.getTrustManagers();
            } else {
                trustManagers = null;
            }
            SSLContext sSLContext3 = SSLContext.getInstance(str2);
            this.f2037O_0013 = sSLContext3;
            sSLContext3.init(keyManagers, trustManagers, null);
            SSLEngine sSLEngineCreateSSLEngine = this.f2037O_0013.createSSLEngine();
            sSLEngineCreateSSLEngine.setEnabledCipherSuites(O_0013(sSLEngineCreateSSLEngine.getEnabledCipherSuites(), sSLEngineCreateSSLEngine.getSupportedCipherSuites()));
            sSLEngineCreateSSLEngine.setEnabledProtocols(O_0004(sSLEngineCreateSSLEngine.getEnabledProtocols(), sSLEngineCreateSSLEngine.getSupportedProtocols()));
            O_0005 o_0005 = (O_0005) o_0006;
            o_0005.O_0013("Enabled Protocols {} of {}", Arrays.asList(sSLEngineCreateSSLEngine.getEnabledProtocols()), Arrays.asList(sSLEngineCreateSSLEngine.getSupportedProtocols()));
            if (o_0005.O_0004()) {
                o_0005.O_0006("Enabled Ciphers   {} of {}", Arrays.asList(sSLEngineCreateSSLEngine.getEnabledCipherSuites()), Arrays.asList(sSLEngineCreateSSLEngine.getSupportedCipherSuites()));
            }
        }
    }

    public final String toString() {
        return String.format("%s@%x(%s,%s)", O_0001.class.getSimpleName(), Integer.valueOf(hashCode()), null, null);
    }
}
