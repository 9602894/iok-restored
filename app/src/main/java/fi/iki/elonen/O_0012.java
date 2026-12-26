package fi.iki.elonen;

import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.Writer;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.logging.Level;
import java.util.zip.GZIPOutputStream;
import java.util.Map.Entry;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0012 implements Closeable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final O_0007 f3981O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final String f3982O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final InputStream f3983O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final long f3984O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final O_0008 f3985O_0005 = new O_0008(this);

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final HashMap f3986O_0009 = new HashMap();

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public O_0009 f3987O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public boolean f3988O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public boolean f3989O_0007;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public boolean f3990O_0012;

    public O_0012(O_0007 o_0007, String str, InputStream inputStream, long j) {
        this.f3981O_0001 = o_0007;
        this.f3982O_0002 = str;
        if (inputStream == null) {
            this.f3983O_0003 = new ByteArrayInputStream(new byte[0]);
            this.f3984O_0006 = 0L;
        } else {
            this.f3983O_0003 = inputStream;
            this.f3984O_0006 = j;
        }
        this.f3988O_0010 = this.f3984O_0006 < 0;
        this.f3990O_0012 = true;
    }

    public static void O_0003(PrintWriter printWriter, String str, String str2) {
        printWriter.append((CharSequence) str).append(": ").append((CharSequence) str2).append("\r\n");
    }

    public final String O_0001(String str) {
        return (String) this.f3986O_0009.get(str.toLowerCase());
    }

    public final boolean O_0002() {
        return p_0074.O_0001.HEAD_VALUE_CONNECTION_CLOSE.equals(O_0001("connection"));
    }

    public final void O_0006(OutputStream outputStream) {
        String str = this.f3982O_0002;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("E, d MMM yyyy HH:mm:ss 'GMT'", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        O_0007 o_0007 = this.f3981O_0001;
        try {
            if (o_0007 == null) {
                throw new Error("sendResponse(): Status can't be null.");
            }
            PrintWriter printWriter = new PrintWriter((Writer) new BufferedWriter(new OutputStreamWriter(outputStream, new O_0002(str).O_0001())), false);
            printWriter.append("HTTP/1.1 ").append(o_0007.getDescription()).append(" \r\n");
            if (str != null) {
                O_0003(printWriter, "Content-Type", str);
            }
            if (O_0001(p_0074.O_0008.DATE) == null) {
                O_0003(printWriter, "Date", simpleDateFormat.format(new Date()));
            }
            for (Map.Entry entry : (Iterable<Map.Entry>) (Iterable) (this.f3985O_0005.entrySet())) {
                O_0003(printWriter, (String) entry.getKey(), (String) entry.getValue());
            }
            if (O_0001("connection") == null) {
                O_0003(printWriter, "Connection", this.f3990O_0012 ? p_0074.O_0001.HEAD_VALUE_CONNECTION_KEEP_ALIVE : p_0074.O_0001.HEAD_VALUE_CONNECTION_CLOSE);
            }
            if (O_0001("content-length") != null) {
                this.f3989O_0007 = false;
            }
            if (this.f3989O_0007) {
                O_0003(printWriter, "Content-Encoding", "gzip");
                this.f3988O_0010 = true;
            }
            InputStream inputStream = this.f3983O_0003;
            long jO_0009 = inputStream != null ? this.f3984O_0006 : 0L;
            O_0009 o_0009 = this.f3987O_0008;
            O_0009 o_00092 = O_0009.HEAD;
            if (o_0009 != o_00092 && this.f3988O_0010) {
                O_0003(printWriter, "Transfer-Encoding", "chunked");
            } else if (!this.f3989O_0007) {
                jO_0009 = O_0009(jO_0009, printWriter);
            }
            printWriter.append("\r\n");
            printWriter.flush();
            if (this.f3987O_0008 != o_00092 && this.f3988O_0010) {
                O_0010 o_0010 = new O_0010(outputStream);
                if (this.f3989O_0007) {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(o_0010);
                    O_0005(gZIPOutputStream, -1L);
                    gZIPOutputStream.finish();
                } else {
                    O_0005(o_0010, -1L);
                }
                o_0010.O_0001();
            } else if (this.f3989O_0007) {
                GZIPOutputStream gZIPOutputStream2 = new GZIPOutputStream(outputStream);
                O_0005(gZIPOutputStream2, -1L);
                gZIPOutputStream2.finish();
            } else {
                O_0005(outputStream, jO_0009);
            }
            outputStream.flush();
            O_0004.O_0006(inputStream);
        } catch (IOException e) {
            O_0004.f3997O_0010.log(Level.SEVERE, "Could not send response to the client", (Throwable) e);
        }
    }

    public final void O_0005(OutputStream outputStream, long j) throws IOException {
        byte[] bArr = new byte[(int) 16384];
        boolean z = j == -1;
        while (true) {
            if (j <= 0 && !z) {
                return;
            }
            int i = this.f3983O_0003.read(bArr, 0, (int) (z ? 16384L : Math.min(j, 16384L)));
            if (i <= 0) {
                return;
            }
            outputStream.write(bArr, 0, i);
            if (!z) {
                j -= (long) i;
            }
        }
    }

    public final long O_0009(long j, PrintWriter printWriter) {
        String strO_0001 = O_0001("content-length");
        if (strO_0001 != null) {
            try {
                j = Long.parseLong(strO_0001);
            } catch (NumberFormatException unused) {
                O_0004.f3997O_0010.severe("content-length was no number ".concat(strO_0001));
            }
        }
        printWriter.print("Content-Length: " + j + "\r\n");
        return j;
    }

    public final void O_0008(boolean z) {
        this.f3989O_0007 = z;
    }

    public final void O_0010(boolean z) {
        this.f3990O_0012 = z;
    }

    public final void O_0007(O_0009 o_0009) {
        this.f3987O_0008 = o_0009;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        InputStream inputStream = this.f3983O_0003;
        if (inputStream != null) {
            inputStream.close();
        }
    }
}
