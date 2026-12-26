package p_0064;

import android.os.Handler;
import android.os.Looper;
import java.io.InputStream;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0001 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final O_0002 f1615O_0001;

    static {
        X509TrustManager x509TrustManager;
        O_0002 o_0002 = new O_0002();
        o_0002.f1616O_0001 = new Handler(Looper.getMainLooper());
        o_0002.f1618O_0003 = 3;
        o_0002.f1620O_0005 = -1L;
        o_0002.f1619O_0006 = p_0077.O_0001.NO_CACHE;
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        p_0046.O_0002 o_00022 = new p_0046.O_0002("OkGo");
        o_00022.O_0006(p_0046.O_0001.BODY);
        o_00022.f1630O_0002 = Level.INFO;
        builder.addInterceptor(o_00022);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        builder.readTimeout(60000L, timeUnit);
        builder.writeTimeout(60000L, timeUnit);
        builder.connectTimeout(60000L, timeUnit);
        try {
            TrustManager[] trustManagerArrO_0001 = p_0113.O_0002.O_0001(new InputStream[0]);
            if (trustManagerArrO_0001 != null) {
                int length = trustManagerArrO_0001.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        x509TrustManager = null;
                        break;
                    }
                    TrustManager trustManager = trustManagerArrO_0001[i];
                    if (trustManager instanceof X509TrustManager) {
                        x509TrustManager = (X509TrustManager) trustManager;
                        break;
                    }
                    i++;
                }
            } else {
                x509TrustManager = p_0113.O_0002.f1625O_0001;
            }
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            sSLContext.init(null, new TrustManager[]{x509TrustManager}, null);
            builder.sslSocketFactory(sSLContext.getSocketFactory(), x509TrustManager);
            builder.hostnameVerifier(p_0113.O_0002.f1626O_0002);
            o_0002.f1617O_0002 = builder.build();
            f1615O_0001 = o_0002;
        } catch (KeyManagementException e) {
            throw new AssertionError(e);
        } catch (NoSuchAlgorithmException e2) {
            throw new AssertionError(e2);
        }
    }
}
