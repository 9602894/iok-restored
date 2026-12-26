package p_0087;

import java.util.Properties;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0019 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final O_0025 f1946O_0001;

    static {
        O_0025 o_0025 = new O_0025();
        Properties properties = System.getProperties();
        o_0025.f1948O_0001 = properties.containsKey("DEBUG");
        o_0025.f1949O_0002 = Integer.parseInt(properties.getProperty("STOP.PORT", "-1"));
        o_0025.f1950O_0003 = properties.getProperty("STOP.KEY", null);
        o_0025.f1951O_0006 = true;
        f1946O_0001 = o_0025;
    }
}
