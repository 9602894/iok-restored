package org.eclipse.jetty.util;

import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.Properties;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0008 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final p_0034.O_0006 f4479O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final int f4480O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public static final O_0005 f4481O_0003;

    static {
        Properties properties = p_0034.O_0003.f1983O_0001;
        f4479O_0001 = p_0034.O_0003.O_0001(O_0008.class.getName());
        f4480O_0002 = 65536;
        new p_0091.O_0001(1);
        f4481O_0003 = new O_0005();
        new PrintWriter(new O_0009());
    }

    public static void O_0001(InputStream inputStream) {
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e) {
                ((p_0034.O_0005) f4479O_0001).O_0014(e);
            }
        }
    }
}
