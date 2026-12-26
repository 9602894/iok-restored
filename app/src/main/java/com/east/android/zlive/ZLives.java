package com.east.android.zlive;

import p_0008.O_0001;
import org.fourthline.cling.model.ServiceReference;

/* JADX INFO: loaded from: classes.dex */
public class ZLives {
    private static final int PORT = 6677;
    private final String BASE = "http://127.0.0.1:6677/stream/";
    private boolean init;

    public static class Loader {
        static volatile ZLives INSTANCE = new ZLives();

        private Loader() {
        }
    }

    public static ZLives get() {
        return Loader.INSTANCE;
    }

    private String getLive(String str) {
        return O_0001.O_0029("http://127.0.0.1:6677/stream/live?uuid=", str);
    }

    private String getOpen(String str) {
        return O_0001.O_0029("http://127.0.0.1:6677/stream/open?uuid=", str);
    }

    public String fetch(String str) {
        if (!this.init) {
            init();
        }
        String[] strArrSplit = str.split(ServiceReference.DELIMITER);
        if (strArrSplit.length < 4) {
            return str.replace("zlive", "http");
        }
        String str2 = strArrSplit[2];
        String str3 = strArrSplit[3];
        String str4 = getLive(str3) + "&server=" + str2 + "&group=5850&mac=00:00:00:00:00:00&dir=" + FileUtil.getCacheDir();
        new Thread(new p_0015.O_0001(getOpen(str3), 5)).start();
        return str4;
    }

    public void init() {
        try {
            ZLive.INSTANCE.OnLiveStart(6677L);
            this.init = true;
        } catch (NoClassDefFoundError | UnsatisfiedLinkError unused) {
            this.init = false;
        }
    }

    public void stop() {
        try {
            if (this.init) {
                ZLive.INSTANCE.OnLiveStop();
            }
            this.init = false;
        } catch (UnsatisfiedLinkError e) {
            e.printStackTrace();
        }
    }
}
