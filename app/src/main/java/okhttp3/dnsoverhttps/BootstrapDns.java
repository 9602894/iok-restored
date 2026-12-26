package okhttp3.dnsoverhttps;

import p_0008.O_0001;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;
import okhttp3.Dns;

/* JADX INFO: loaded from: classes2.dex */
final class BootstrapDns implements Dns {
    private final String dnsHostname;
    private final List<InetAddress> dnsServers;

    public BootstrapDns(String str, List<InetAddress> list) {
        this.dnsHostname = str;
        this.dnsServers = list;
    }

    @Override // okhttp3.Dns
    public List<InetAddress> lookup(String str) throws UnknownHostException {
        if (this.dnsHostname.equals(str)) {
            return this.dnsServers;
        }
        StringBuilder sbO_0031 = O_0001.O_0031("BootstrapDns called for ", str, " instead of ");
        sbO_0031.append(this.dnsHostname);
        throw new UnknownHostException(sbO_0031.toString());
    }
}
