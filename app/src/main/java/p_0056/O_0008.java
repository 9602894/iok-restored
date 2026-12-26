package p_0056;

import java.util.ArrayList;
import okhttp3.OkHttpClient;
import okhttp3.dnsoverhttps.DnsOverHttps;

/* JADX INFO: loaded from: classes.dex */
public abstract class O_0008 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static DnsOverHttps f1602O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final ArrayList f1603O_0002;

    static {
        new O_0009();
        f1602O_0001 = null;
        f1603O_0002 = new ArrayList();
    }

    public static synchronized void O_0001(OkHttpClient.Builder builder) {
        try {
            builder.sslSocketFactory(new p_0084.O_0002(), p_0084.O_0002.f875O_0006);
            builder.hostnameVerifier(p_0113.O_0002.f1626O_0002);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
