package fi.iki.elonen;

import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.URLDecoder;
import java.nio.charset.Charset;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0004 {

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public static final Pattern f3994O_0005 = Pattern.compile("([ |\t]*Content-Disposition[ |\t]*:)(.*)", 2);

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public static final Pattern f3995O_0009 = Pattern.compile("([ |\t]*content-type[ |\t]*:)(.*)", 2);

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public static final Pattern f3996O_0008 = Pattern.compile("[ |\t]*([a-zA-Z]*)[ |\t]*=[ |\t]*['|\"]([^\"^']*)['|\"]");

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public static final Logger f3997O_0010 = Logger.getLogger(O_0004.class.getName());

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final int f3998O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public volatile ServerSocket f3999O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public Thread f4000O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final O_0003 f4001O_0006 = new O_0003();

    public O_0004(int i) {
        this.f3998O_0001 = i;
    }

    public static String O_0002(String str) {
        try {
            return URLDecoder.decode(str, "UTF8");
        } catch (UnsupportedEncodingException e) {
            f3997O_0010.log(Level.WARNING, "Encoding not supported, ignored", (Throwable) e);
            return null;
        }
    }

    public static O_0012 O_0003(O_0007 o_0007, String str, String str2) {
        byte[] bytes;
        O_0002 o_0002 = new O_0002(str);
        if (str2 == null) {
            return new O_0012(o_0007, str, new ByteArrayInputStream(new byte[0]), 0L);
        }
        try {
            if (!Charset.forName(o_0002.O_0001()).newEncoder().canEncode(str2) && o_0002.f3959O_0003 == null) {
                o_0002 = new O_0002(str.concat("; charset=UTF-8"));
            }
            bytes = str2.getBytes(o_0002.O_0001());
        } catch (UnsupportedEncodingException e) {
            f3997O_0010.log(Level.SEVERE, "encoding problem, responding nothing", (Throwable) e);
            bytes = new byte[0];
        }
        return new O_0012(o_0007, o_0002.f3957O_0001, new ByteArrayInputStream(bytes), bytes.length);
    }

    public static final void O_0006(Object obj) {
        if (obj != null) {
            try {
                if (obj instanceof Closeable) {
                    ((Closeable) obj).close();
                } else if (obj instanceof Socket) {
                    ((Socket) obj).close();
                } else {
                    if (!(obj instanceof ServerSocket)) {
                        throw new IllegalArgumentException("Unknown object to close");
                    }
                    ((ServerSocket) obj).close();
                }
            } catch (IOException e) {
                f3997O_0010.log(Level.SEVERE, "Could not close", (Throwable) e);
            }
        }
    }

    public static boolean O_0009(O_0012 o_0012) {
        String str = o_0012.f3982O_0002;
        return str != null && (str.toLowerCase().contains("text/") || o_0012.f3982O_0002.toLowerCase().contains("/json"));
    }

    public final void O_0005() throws IOException {
        p_0042.O_0005 o_0005 = (p_0042.O_0005) this;
        o_0005.f1064O_0012 = true;
        o_0005.f3999O_0002 = new ServerSocket();
        o_0005.f3999O_0002.setReuseAddress(true);
        O_0013 o_0013 = new O_0013(o_0005);
        Thread thread = new Thread(o_0013);
        o_0005.f4000O_0003 = thread;
        thread.setDaemon(true);
        o_0005.f4000O_0003.setName("NanoHttpd Main Listener");
        o_0005.f4000O_0003.start();
        while (!o_0013.f3992O_0002 && o_0013.f3991O_0001 == null) {
            try {
                Thread.sleep(10L);
            } catch (Throwable unused) {
            }
        }
        IOException iOException = o_0013.f3991O_0001;
        if (iOException != null) {
            throw iOException;
        }
        p_0080.O_0006.O_0002().O_0009(new p_0004.O_0007(19));
    }
}
