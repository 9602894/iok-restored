package p_0014;

import android.os.Build;
import android.os.StrictMode;
import androidx.media3.extractor.metadata.icy.IcyHeaders;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class O_0005 implements Closeable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final File f119O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final File f120O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final File f121O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final File f122O_0006;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final long f124O_0009;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public BufferedWriter f127O_0007;

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public int f129O_0014;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public long f126O_0010 = 0;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public final LinkedHashMap f128O_0012 = new LinkedHashMap(0, 0.75f, true);

    /* JADX INFO: renamed from: O_0013, reason: collision with root package name */
    public long f130O_0013 = 0;

    /* JADX INFO: renamed from: O_0004, reason: collision with root package name */
    public final ThreadPoolExecutor f131O_0004 = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new O_0002());

    /* JADX INFO: renamed from: O_0011, reason: collision with root package name */
    public final O_0001 f132O_0011 = new O_0001(this, 0);

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final int f123O_0005 = 1;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public final int f125O_0008 = 1;

    public O_0005(File file, long j) {
        this.f119O_0001 = file;
        this.f120O_0002 = new File(file, "journal");
        this.f121O_0003 = new File(file, "journal.tmp");
        this.f122O_0006 = new File(file, "journal.bkp");
        this.f124O_0009 = j;
    }

    public static void O_0001(O_0005 o_0005, O_0003 o_0003, boolean z) {
        synchronized (o_0005) {
            O_0006 o_0006 = (O_0006) o_0003.f109O_0002;
            if (o_0006.f117O_0009 != o_0003) {
                throw new IllegalStateException();
            }
            if (z && !o_0006.f116O_0005) {
                for (int i = 0; i < o_0005.f125O_0008; i++) {
                    if (!((boolean[]) o_0003.f110O_0003)[i]) {
                        o_0003.O_0003();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                    }
                    if (!o_0006.f115O_0006[i].exists()) {
                        o_0003.O_0003();
                        return;
                    }
                }
            }
            for (int i2 = 0; i2 < o_0005.f125O_0008; i2++) {
                File file = o_0006.f115O_0006[i2];
                if (!z) {
                    try { O_0003(file); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
                } else if (file.exists()) {
                    File file2 = o_0006.f114O_0003[i2];
                    file.renameTo(file2);
                    long j = o_0006.f113O_0002[i2];
                    long length = file2.length();
                    o_0006.f113O_0002[i2] = length;
                    o_0005.f126O_0010 = (o_0005.f126O_0010 - j) + length;
                }
            }
            o_0005.f129O_0014++;
            o_0006.f117O_0009 = null;
            if (o_0006.f116O_0005 || z) {
                o_0006.f116O_0005 = true;
                try { o_0005.f127O_0007.append((CharSequence) "CLEAN"); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
                try { o_0005.f127O_0007.append(' '); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
                try { o_0005.f127O_0007.append((CharSequence) o_0006.f112O_0001); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
                try { o_0005.f127O_0007.append((CharSequence) o_0006.O_0001()); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
                try { o_0005.f127O_0007.append('\n'); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
                if (z) {
                    o_0005.f130O_0013++;
                }
            } else {
                o_0005.f128O_0012.remove(o_0006.f112O_0001);
                try { o_0005.f127O_0007.append((CharSequence) "REMOVE"); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
                try { o_0005.f127O_0007.append(' '); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
                try { o_0005.f127O_0007.append((CharSequence) o_0006.f112O_0001); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
                try { o_0005.f127O_0007.append('\n'); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
            }
            try { O_0005(o_0005.f127O_0007); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
            if (o_0005.f126O_0010 > o_0005.f124O_0009 || o_0005.O_0008()) {
                o_0005.f131O_0004.submit(o_0005.f132O_0011);
            }
        }
    }

    public static void O_0002(BufferedWriter bufferedWriter) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            bufferedWriter.close();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            bufferedWriter.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public static void O_0003(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    public static void O_0005(BufferedWriter bufferedWriter) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            bufferedWriter.flush();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            bufferedWriter.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public static O_0005 O_0010(File file, long j) throws IOException {
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                O_0004(file2, file3, false);
            }
        }
        O_0005 o_0005 = new O_0005(file, j);
        if (o_0005.f120O_0002.exists()) {
            try {
                o_0005.O_0012();
                o_0005.O_0007();
                return o_0005;
            } catch (IOException e) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e.getMessage() + ", removing");
                o_0005.close();
                O_0010.O_0001(o_0005.f119O_0001);
            }
        }
        file.mkdirs();
        O_0005 o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = new O_0005(file, j);
        o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1.O_0013();
        return o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1;
    }

    public static void O_0004(File file, File file2, boolean z) throws IOException {
        if (z) {
            O_0003(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    public final O_0003 O_0006(String str) {
        synchronized (this) {
            try {
                if (this.f127O_0007 == null) {
                    throw new IllegalStateException("cache is closed");
                }
                O_0006 o_0006 = (O_0006) this.f128O_0012.get(str);
                if (o_0006 == null) {
                    o_0006 = new O_0006(this, str);
                    this.f128O_0012.put(str, o_0006);
                } else if (o_0006.f117O_0009 != null) {
                    return null;
                }
                O_0003 o_0003 = new O_0003(this, o_0006);
                o_0006.f117O_0009 = o_0003;
                this.f127O_0007.append((CharSequence) "DIRTY");
                this.f127O_0007.append(' ');
                this.f127O_0007.append((CharSequence) str);
                this.f127O_0007.append('\n');
                O_0005(this.f127O_0007);
                return o_0003;
            } catch (Throwable th) {
                try { throw th; } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
            }
        }
    }

    public final synchronized p_0042.O_0001 O_0009(String str) {
        if (this.f127O_0007 == null) {
            throw new IllegalStateException("cache is closed");
        }
        O_0006 o_0006 = (O_0006) this.f128O_0012.get(str);
        if (o_0006 == null) {
            return null;
        }
        if (!o_0006.f116O_0005) {
            return null;
        }
        for (File file : o_0006.f114O_0003) {
            if (!file.exists()) {
                return null;
            }
        }
        this.f129O_0014++;
        try { this.f127O_0007.append((CharSequence) "READ"); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        try { this.f127O_0007.append(' '); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        try { this.f127O_0007.append((CharSequence) str); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        try { this.f127O_0007.append('\n'); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        if (O_0008()) {
            this.f131O_0004.submit(this.f132O_0011);
        }
        return new p_0042.O_0001(o_0006.f114O_0003, 1);
    }

    public final boolean O_0008() {
        int i = this.f129O_0014;
        return i >= 2000 && i >= this.f128O_0012.size();
    }

    public final void O_0007() throws IOException {
        O_0003(this.f121O_0003);
        Iterator it = this.f128O_0012.values().iterator();
        while (it.hasNext()) {
            O_0006 o_0006 = (O_0006) it.next();
            O_0003 o_0003 = o_0006.f117O_0009;
            int i = this.f125O_0008;
            int i2 = 0;
            if (o_0003 == null) {
                while (i2 < i) {
                    this.f126O_0010 += o_0006.f113O_0002[i2];
                    i2++;
                }
            } else {
                o_0006.f117O_0009 = null;
                while (i2 < i) {
                    O_0003(o_0006.f114O_0003[i2]);
                    O_0003(o_0006.f115O_0006[i2]);
                    i2++;
                }
                it.remove();
            }
        }
    }

    public final void O_0012() {
        File file = this.f120O_0002;
        FileInputStream fileInputStream = null;
        try { fileInputStream = new FileInputStream(file); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        Charset charset = O_0010.f138O_0001;
        O_0008 o_0008 = new O_0008(fileInputStream);
        try {
            String strO_0001 = o_0008.O_0001();
            String strO_00012 = o_0008.O_0001();
            String strO_00013 = o_0008.O_0001();
            String strO_00014 = o_0008.O_0001();
            String strO_00015 = o_0008.O_0001();
            if (!"libcore.io.DiskLruCache".equals(strO_0001) || !IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(strO_00012) || !Integer.toString(this.f123O_0005).equals(strO_00013) || !Integer.toString(this.f125O_0008).equals(strO_00014) || !"".equals(strO_00015)) {
                throw new IOException("unexpected journal header: [" + strO_0001 + ", " + strO_00012 + ", " + strO_00014 + ", " + strO_00015 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    O_0014(o_0008.O_0001());
                    i++;
                } catch (EOFException unused) {
                    this.f129O_0014 = i - this.f128O_0012.size();
                    if (o_0008.f137O_0006 == -1) {
                        O_0013();
                    } else {
                        this.f127O_0007 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file, true), O_0010.f138O_0001));
                    }
                    try {
                        o_0008.close();
                        return;
                    } catch (RuntimeException e) {
                        throw e;
                    } catch (Exception unused2) {
                        return;
                    }
                }
            }
        } catch (Throwable th) {
            try {
                o_0008.close();
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception unused3) {
            }
            try { throw th; } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        }
    }

    public final void O_0014(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: ".concat(str));
        }
        int i = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i);
        LinkedHashMap linkedHashMap = this.f128O_0012;
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                linkedHashMap.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i, iIndexOf2);
        }
        O_0006 o_0006 = (O_0006) linkedHashMap.get(strSubstring);
        if (o_0006 == null) {
            o_0006 = new O_0006(this, strSubstring);
            linkedHashMap.put(strSubstring, o_0006);
        }
        if (iIndexOf2 == -1 || iIndexOf != 5 || !str.startsWith("CLEAN")) {
            if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
                o_0006.f117O_0009 = new O_0003(this, o_0006);
                return;
            } else {
                if (iIndexOf2 != -1 || iIndexOf != 4 || !str.startsWith("READ")) {
                    throw new IOException("unexpected journal line: ".concat(str));
                }
                return;
            }
        }
        String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
        o_0006.f116O_0005 = true;
        o_0006.f117O_0009 = null;
        if (strArrSplit.length != o_0006.f118O_0008.f125O_0008) {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArrSplit));
        }
        for (int i2 = 0; i2 < strArrSplit.length; i2++) {
            try {
                o_0006.f113O_0002[i2] = Long.parseLong(strArrSplit[i2]);
            } catch (NumberFormatException unused) {
                throw new IOException("unexpected journal line: " + Arrays.toString(strArrSplit));
            }
        }
    }

    public final synchronized void O_0013() {
        try {
            BufferedWriter bufferedWriter = this.f127O_0007;
            if (bufferedWriter != null) {
                O_0002(bufferedWriter);
            }
            BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f121O_0003), O_0010.f138O_0001));
            try {
                bufferedWriter2.write("libcore.io.DiskLruCache");
                bufferedWriter2.write("\n");
                bufferedWriter2.write(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
                bufferedWriter2.write("\n");
                bufferedWriter2.write(Integer.toString(this.f123O_0005));
                bufferedWriter2.write("\n");
                bufferedWriter2.write(Integer.toString(this.f125O_0008));
                bufferedWriter2.write("\n");
                bufferedWriter2.write("\n");
                for (O_0006 o_0006 : (Iterable<O_0006>) (Iterable) (this.f128O_0012.values())) {
                    if (o_0006.f117O_0009 != null) {
                        bufferedWriter2.write("DIRTY " + o_0006.f112O_0001 + '\n');
                    } else {
                        bufferedWriter2.write("CLEAN " + o_0006.f112O_0001 + o_0006.O_0001() + '\n');
                    }
                }
                O_0002(bufferedWriter2);
                if (this.f120O_0002.exists()) {
                    O_0004(this.f120O_0002, this.f122O_0006, true);
                }
                O_0004(this.f121O_0003, this.f120O_0002, false);
                this.f122O_0006.delete();
                this.f127O_0007 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f120O_0002, true), O_0010.f138O_0001));
            } catch (Throwable th) {
                O_0002(bufferedWriter2);
                throw th;
            }
        } catch (Throwable th2) {
            try { throw th2; } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        }
    }

    public final void O_0011() {
        while (this.f126O_0010 > this.f124O_0009) {
            String str = (String) ((Map.Entry) this.f128O_0012.entrySet().iterator().next()).getKey();
            synchronized (this) {
                try {
                    if (this.f127O_0007 == null) {
                        throw new IllegalStateException("cache is closed");
                    }
                    O_0006 o_0006 = (O_0006) this.f128O_0012.get(str);
                    if (o_0006 != null && o_0006.f117O_0009 == null) {
                        for (int i = 0; i < this.f125O_0008; i++) {
                            File file = o_0006.f114O_0003[i];
                            if (file.exists() && !file.delete()) {
                                throw new IOException("failed to delete " + file);
                            }
                            long j = this.f126O_0010;
                            long[] jArr = o_0006.f113O_0002;
                            this.f126O_0010 = j - jArr[i];
                            jArr[i] = 0;
                        }
                        this.f129O_0014++;
                        this.f127O_0007.append((CharSequence) "REMOVE");
                        this.f127O_0007.append(' ');
                        this.f127O_0007.append((CharSequence) str);
                        this.f127O_0007.append('\n');
                        this.f128O_0012.remove(str);
                        if (O_0008()) {
                            this.f131O_0004.submit(this.f132O_0011);
                        }
                    }
                } catch (Throwable th) {
                    try { throw th; } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
                }
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (this.f127O_0007 == null) {
                return;
            }
            Iterator it = new ArrayList(this.f128O_0012.values()).iterator();
            while (it.hasNext()) {
                O_0003 o_0003 = ((O_0006) it.next()).f117O_0009;
                if (o_0003 != null) {
                    o_0003.O_0003();
                }
            }
            O_0011();
            O_0002(this.f127O_0007);
            this.f127O_0007 = null;
        } catch (Throwable th) {
            try { throw th; } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        }
    }
}
