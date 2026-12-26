package p_0047;

import p_0033.O_0005;
import p_0076.O_0010;
import p_0039.O_0006;
import p_0023.O_0011;
import p_0023.O_0018;
import p_0023.O_0061;
import p_0048.O_0008;
import android.content.Context;
import android.content.ContextWrapper;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.Base64;
import androidx.media3.exoplayer.rtsp.RtspHeaders;
import com.bumptech.glide.O_0003;
import com.github.tvbox.osc.base.App;
import com.github.tvbox.osc.bean.AddressItem;
import com.google.common.base.O_0026;
import com.google.common.base.O_0028;
import com.google.common.base.O_0029;
import com.google.common.util.concurrent.O_0031;
import com.orhanobut.hawk.Hawk;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Serializable;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.zip.GZIPInputStream;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.O_0007;
import kotlin.jvm.internal.O_0021;
import kotlinx.coroutines.O_0014;
import kotlinx.coroutines.O_0057;
import kotlinx.coroutines.O_0070;
import okhttp3.Response;
import org.json.JSONException;
import org.json.JSONObject;
import xyz.doikki.videoplayer.player.AndroidMediaPlayerFactory;
import xyz.doikki.videoplayer.player.PlayerFactory;
import xyz.doikki.videoplayer.player.VideoView;
import xyz.doikki.videoplayer.render.RenderViewFactory;
import xyz.doikki.videoplayer.render.TextureRenderViewFactory;

/* JADX INFO: loaded from: classes.dex */
public abstract class O_0001 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static ExecutorService f1071O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static ExecutorService f1072O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public static ExecutorService f1073O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public static ExecutorService f1074O_0006;

    /* JADX WARN: Code duplicated, block: B:17:0x0080 A[Catch: Exception | OutOfMemoryError -> 0x00d6, TryCatch #0 {Exception | OutOfMemoryError -> 0x00d6, blocks: (B:3:0x000e, B:5:0x0016, B:8:0x0021, B:10:0x0036, B:15:0x0077, B:17:0x0080, B:21:0x009c, B:22:0x00a2, B:24:0x00aa, B:25:0x00b3, B:27:0x00ba, B:28:0x00be, B:30:0x00c3, B:32:0x00d1, B:11:0x006c), top: B:36:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:24:0x00aa A[Catch: Exception | OutOfMemoryError -> 0x00d6, TryCatch #0 {Exception | OutOfMemoryError -> 0x00d6, blocks: (B:3:0x000e, B:5:0x0016, B:8:0x0021, B:10:0x0036, B:15:0x0077, B:17:0x0080, B:21:0x009c, B:22:0x00a2, B:24:0x00aa, B:25:0x00b3, B:27:0x00ba, B:28:0x00be, B:30:0x00c3, B:32:0x00d1, B:11:0x006c), top: B:36:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:27:0x00ba A[Catch: Exception | OutOfMemoryError -> 0x00d6, LOOP:0: B:25:0x00b3->B:27:0x00ba, LOOP_END, TryCatch #0 {Exception | OutOfMemoryError -> 0x00d6, blocks: (B:3:0x000e, B:5:0x0016, B:8:0x0021, B:10:0x0036, B:15:0x0077, B:17:0x0080, B:21:0x009c, B:22:0x00a2, B:24:0x00aa, B:25:0x00b3, B:27:0x00ba, B:28:0x00be, B:30:0x00c3, B:32:0x00d1, B:11:0x006c), top: B:36:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:30:0x00c3 A[Catch: Exception | OutOfMemoryError -> 0x00d6, TryCatch #0 {Exception | OutOfMemoryError -> 0x00d6, blocks: (B:3:0x000e, B:5:0x0016, B:8:0x0021, B:10:0x0036, B:15:0x0077, B:17:0x0080, B:21:0x009c, B:22:0x00a2, B:24:0x00aa, B:25:0x00b3, B:27:0x00ba, B:28:0x00be, B:30:0x00c3, B:32:0x00d1, B:11:0x006c), top: B:36:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00d1 A[Catch: Exception | OutOfMemoryError -> 0x00d6, TRY_LEAVE, TryCatch #0 {Exception | OutOfMemoryError -> 0x00d6, blocks: (B:3:0x000e, B:5:0x0016, B:8:0x0021, B:10:0x0036, B:15:0x0077, B:17:0x0080, B:21:0x009c, B:22:0x00a2, B:24:0x00aa, B:25:0x00b3, B:27:0x00ba, B:28:0x00be, B:30:0x00c3, B:32:0x00d1, B:11:0x006c), top: B:36:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00be A[EDGE_INSN: B:37:0x00be->B:28:0x00be BREAK  A[LOOP:0: B:25:0x00b3->B:27:0x00ba], SYNTHETIC] */
    public static String O_0001(AddressItem addressItem, String str) {
        boolean z;
        InputStream inputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        byte[] bArr;
        int i;
        BufferedInputStream bufferedInputStream;
        int i2;
        FilterInputStream gZIPInputStream;
        boolean zIsB64decode = addressItem.isB64decode();
        String headers = addressItem.getHeaders();
        String format = addressItem.getFormat();
        try {
            if (!str.startsWith("file")) {
                String strO_0011 = O_0011(str);
                if (!TextUtils.isEmpty(strO_0011)) {
                    str = strO_0011;
                }
            }
            URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
            O_0055(headers, uRLConnectionOpenConnection);
            if (!"scheme".equals(format)) {
                z = "XML".equals(format);
                uRLConnectionOpenConnection.connect();
                inputStream = uRLConnectionOpenConnection.getInputStream();
                if (z) {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    bArr = new byte[1024];
                    while (true) {
                        i = inputStream.read(bArr);
                        if (i != -1) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr, 0, i);
                    }
                    inputStream.close();
                    return zIsB64decode ? new String(Base64.decode(byteArrayOutputStream.toString(), 0)) : byteArrayOutputStream.toString();
                }
                bufferedInputStream = new BufferedInputStream(inputStream);
                bufferedInputStream.mark(2);
                i2 = bufferedInputStream.read();
                int i3 = bufferedInputStream.read();
                bufferedInputStream.reset();
                if (i2 == 31 && i3 == 139) {
                    gZIPInputStream = bufferedInputStream;
                    gZIPInputStream = bufferedInputStream;
                    gZIPInputStream = new GZIPInputStream(bufferedInputStream);
                }
                gZIPInputStream = bufferedInputStream;
                gZIPInputStream = bufferedInputStream;
                gZIPInputStream = bufferedInputStream;
                O_0061.O_0002(gZIPInputStream);
                return "<?xml";
            }
            String strEncodeToString = Base64.encodeToString((addressItem.getUser() + ":" + addressItem.getPass()).getBytes(), 0);
            StringBuilder sb = new StringBuilder("Basic ");
            sb.append(strEncodeToString);
            uRLConnectionOpenConnection.setRequestProperty(RtspHeaders.AUTHORIZATION, sb.toString());
            uRLConnectionOpenConnection.connect();
            inputStream = uRLConnectionOpenConnection.getInputStream();
            if (z) {
                byteArrayOutputStream = new ByteArrayOutputStream();
                bArr = new byte[1024];
                while (true) {
                    i = inputStream.read(bArr);
                    if (i != -1) {
                        break;
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i);
                }
                inputStream.close();
                if (zIsB64decode) {
                }
            }
            bufferedInputStream = new BufferedInputStream(inputStream);
            bufferedInputStream.mark(2);
            i2 = bufferedInputStream.read();
            int i4 = bufferedInputStream.read();
            bufferedInputStream.reset();
            if (i2 == 31) {
                gZIPInputStream = bufferedInputStream;
                gZIPInputStream = bufferedInputStream;
                gZIPInputStream = new GZIPInputStream(bufferedInputStream);
            }
            gZIPInputStream = bufferedInputStream;
            gZIPInputStream = bufferedInputStream;
            gZIPInputStream = bufferedInputStream;
            O_0061.O_0002(gZIPInputStream);
            return "<?xml";
        } catch (Exception | OutOfMemoryError unused) {
            return null;
        }
    }

    public static void O_0003(ContextWrapper contextWrapper, String str, String str2) {
        try {
            InputStream inputStreamOpen = contextWrapper.getAssets().open(str);
            FileOutputStream fileOutputStream = new FileOutputStream(str2);
            byte[] bArr = new byte[1024];
            while (true) {
                int i = inputStreamOpen.read(bArr);
                if (-1 == i) {
                    inputStreamOpen.close();
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    return;
                }
                fileOutputStream.write(bArr, 0, i);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static final O_0008 O_0006(Throwable exception) {
        O_0007.O_0005(exception, "exception");
        return new O_0008(exception);
    }

    public static void O_0009(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        File file = new File(str2);
        File parentFile = file.getParentFile();
        if (parentFile == null || parentFile.exists() || parentFile.isDirectory() || parentFile.mkdirs()) {
            try {
                BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
                try {
                    bufferedWriter.write(str);
                    bufferedWriter.close();
                } catch (Throwable th) {
                    try {
                        bufferedWriter.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public static boolean O_0010(String str, String str2) {
        char c;
        int length = str.length();
        if (str == str2) {
            return true;
        }
        if (length != str2.length()) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            char cCharAt2 = str2.charAt(i);
            if (cCharAt != cCharAt2 && ((c = (char) ((cCharAt | ' ') - 97)) >= 26 || c != ((char) ((cCharAt2 | ' ') - 97)))) {
                return false;
            }
        }
        return true;
    }

    public static void O_0007(Runnable runnable) {
        ExecutorService executorService;
        synchronized (O_0001.class) {
            try {
                ExecutorService executorService2 = f1072O_0002;
                if (executorService2 == null || executorService2.isShutdown()) {
                    f1072O_0002 = Executors.newFixedThreadPool(3);
                }
                executorService = f1072O_0002;
            } catch (Throwable th) {
                throw th;
            }
        }
        executorService.execute(runnable);
    }

    public static void O_0012(Runnable runnable) {
        ExecutorService executorService;
        synchronized (O_0001.class) {
            try {
                ExecutorService executorService2 = f1073O_0003;
                if (executorService2 == null || executorService2.isShutdown()) {
                    f1073O_0003 = Executors.newFixedThreadPool(3);
                }
                executorService = f1073O_0003;
            } catch (Throwable th) {
                throw th;
            }
        }
        executorService.execute(runnable);
    }

    public static void O_0014(Runnable runnable) {
        AsyncTask.THREAD_POOL_EXECUTOR.execute(runnable);
    }

    public static void O_0013(Runnable runnable) {
        ExecutorService executorService;
        synchronized (O_0001.class) {
            try {
                ExecutorService executorService2 = f1074O_0006;
                if (executorService2 == null || executorService2.isShutdown()) {
                    f1074O_0006 = Executors.newSingleThreadExecutor();
                }
                executorService = f1074O_0006;
            } catch (Throwable th) {
                throw th;
            }
        }
        executorService.execute(runnable);
    }

    public static String O_0004(Context context, String str) {
        StringBuilder sb = new StringBuilder();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(context.getAssets().open(str)));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb.append(line);
                sb.append("\n");
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return sb.toString();
    }

    public static String O_0011(String str) {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setConnectTimeout(5000);
        return httpURLConnection.getHeaderField("location");
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0046 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static String O_0016(String str, String str2) {
        if (str == null) {
            return null;
        }
        try {
            URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
            O_0055(str2, uRLConnectionOpenConnection);
            uRLConnectionOpenConnection.connect();
            InputStream inputStream = uRLConnectionOpenConnection.getInputStream();
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i = inputStream.read(bArr);
                        if (i == -1) {
                            String string = byteArrayOutputStream.toString();
                            byteArrayOutputStream.close();
                            inputStream.close();
                            return string;
                        }
                        byteArrayOutputStream.write(bArr, 0, i);
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Throwable th) {
                                th.addSuppressed(th);
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            } catch (Throwable th4) {
                if (inputStream != null) {
                    inputStream.close();
                }
                throw th4;
            }
        } catch (Exception | OutOfMemoryError unused) {
            return null;
        }
    }

    public static boolean O_0017(Uri uri) {
        return uri != null && "content".equals(uri.getScheme()) && "media".equals(uri.getAuthority());
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0047  */
    public static boolean O_0022(SQLiteDatabase sQLiteDatabase, O_0003 o_0003) throws Throwable {
        boolean z;
        Cursor cursorRawQuery;
        int i;
        o_0003.getClass();
        Cursor cursor = null;
        if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
            try {
                cursorRawQuery = sQLiteDatabase.rawQuery("SELECT COUNT(*) FROM sqlite_master WHERE type = ? AND name = ?", new String[]{"table", null});
                try {
                    try {
                        if (cursorRawQuery.moveToFirst()) {
                            i = cursorRawQuery.getInt(0);
                            cursorRawQuery.close();
                            z = i > 0;
                        } else {
                            cursorRawQuery.close();
                        }
                    } catch (Throwable th) {
                        th = th;
                        cursor = cursorRawQuery;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                } catch (Exception e) {
                    e = e;
                    e.printStackTrace();
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    i = 0;
                }
            } catch (Exception e2) {
                e = e2;
                cursorRawQuery = null;
            } catch (Throwable th2) {
                th = th2;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        }
        if (!z) {
            return true;
        }
        Cursor cursorRawQuery2 = sQLiteDatabase.rawQuery("select * from ".concat(null), null);
        if (cursorRawQuery2 == null) {
            return false;
        }
        try {
            throw null;
        } catch (Throwable th3) {
            cursorRawQuery2.close();
            throw th3;
        }
    }

    public static O_0026 O_0018(O_0026 o_0026) {
        if ((o_0026 instanceof O_0029) || (o_0026 instanceof O_0028)) {
            return o_0026;
        }
        return o_0026 instanceof Serializable ? new O_0028(o_0026) : new O_0029(o_0026);
    }

    public static String O_0019(String str, String str2, boolean z, String str3) {
        Response responseExecute;
        BufferedInputStream bufferedInputStream;
        try {
            HashMap map = new HashMap();
            FilterInputStream gZIPInputStream = null;
            if (str2 != null) {
                try {
                    JSONObject jSONObject = new JSONObject(str2);
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        map.put(next, jSONObject.getString(next));
                    }
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }
            } else {
                map = null;
            }
            p_0074.O_0001 o_0001 = new p_0074.O_0001();
            if (map != null) {
                for (String str4 : map.keySet()) {
                    o_0001.put(str4, (String) map.get(str4));
                }
                responseExecute = ((p_0105.O_0001) new p_0105.O_0001(str).headers(o_0001)).execute();
            } else {
                responseExecute = ((p_0105.O_0001) new p_0105.O_0001(str).headers("User-Agent", str.startsWith("https://gitcode.net/") ? p_0050.O_0003.O_0018() : "okhttp/3.15")).execute();
            }
            if (!responseExecute.isSuccessful() || responseExecute.body() == null) {
                return "";
            }
            if ("XML".equals(str3)) {
                bufferedInputStream = new BufferedInputStream(responseExecute.body().byteStream());
                bufferedInputStream.mark(2);
                int i = bufferedInputStream.read();
                int i2 = bufferedInputStream.read();
                bufferedInputStream.reset();
                if (i == 31 && i2 == 139) {
                    gZIPInputStream = bufferedInputStream;
                    gZIPInputStream = bufferedInputStream;
                    gZIPInputStream = new GZIPInputStream(bufferedInputStream);
                }
            }
            if (gZIPInputStream == null) {
                return z ? new String(Base64.decode(responseExecute.body().bytes(), 0), StandardCharsets.UTF_8) : new String(responseExecute.body().bytes(), StandardCharsets.UTF_8);
            }
            O_0061.O_0002(gZIPInputStream);
            return "<?xml";
        } catch (IOException | OutOfMemoryError e2) {
            O_0011.O_0016(1, "错误信息: " + e2.getMessage());
            return "";
        }
    }

    public static String O_0025(String str) {
        StringBuilder sb = new StringBuilder();
        try {
            InputStreamReader inputStreamReader = new InputStreamReader(App.f2953O_0001.getAssets().open(str), "UTF-8");
            BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    bufferedReader.close();
                    inputStreamReader.close();
                    return sb.toString();
                }
                sb.append(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
            return sb.toString();
        }
    }

    public static void O_0031(ExecutorService executorService) {
        if (executorService == null || executorService.isShutdown()) {
            return;
        }
        executorService.shutdownNow();
        try {
            executorService.awaitTermination(1L, TimeUnit.SECONDS);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    public static final Object O_0028(kotlinx.coroutines.internal.O_0011 o_0011, kotlinx.coroutines.internal.O_0011 o00000O00oOOo000000OOOo00OOOo0OooOO00OO1, Function2 function2) throws Throwable {
        Object o_0014;
        Object objO_0019;
        O_0057 o_0057;
        try {
            O_0021.O_0001(2, function2);
            o_0014 = function2.invoke(o00000O00oOOo000000OOOo00OOOo0OooOO00OO1, o_0011);
        } catch (Throwable th) {
            o_0014 = new O_0014(th, false);
        }
        kotlin.coroutines.intrinsics.O_0001 o_0001 = kotlin.coroutines.intrinsics.O_0001.COROUTINE_SUSPENDED;
        if (o_0014 == o_0001 || (objO_0019 = o_0011.O_0019(o_0014)) == kotlinx.coroutines.O_0026.f4085O_0003) {
            return o_0001;
        }
        if (objO_0019 instanceof O_0014) {
            throw ((O_0014) objO_0019).f4073O_0001;
        }
        O_0070 o_0070 = objO_0019 instanceof O_0070 ? (O_0070) objO_0019 : null;
        return (o_0070 == null || (o_0057 = o_0070.f4104O_0001) == null) ? objO_0019 : o_0057;
    }

    public static final void O_0029(Object obj) throws Throwable {
        if (obj instanceof O_0008) {
            throw ((O_0008) obj).exception;
        }
    }

    public static String O_0030(String str) {
        int length = str.length();
        int i = 0;
        while (i < length) {
            char cCharAt = str.charAt(i);
            if (cCharAt >= 'A' && cCharAt <= 'Z') {
                char[] charArray = str.toCharArray();
                while (i < length) {
                    char c = charArray[i];
                    if (c >= 'A' && c <= 'Z') {
                        charArray[i] = (char) (c ^ ' ');
                    }
                    i++;
                }
                return String.valueOf(charArray);
            }
            i++;
        }
        return str;
    }

    public static String O_0038(String str) {
        int length = str.length();
        int i = 0;
        while (i < length) {
            char cCharAt = str.charAt(i);
            if (cCharAt >= 'a' && cCharAt <= 'z') {
                char[] charArray = str.toCharArray();
                while (i < length) {
                    char c = charArray[i];
                    if (c >= 'a' && c <= 'z') {
                        charArray[i] = (char) (c ^ ' ');
                    }
                    i++;
                }
                return String.valueOf(charArray);
            }
            i++;
        }
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:66:0x00e3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:67:0x00e4 A[Catch: JSONException -> 0x0051, TryCatch #0 {JSONException -> 0x0051, blocks: (B:4:0x0003, B:6:0x0039, B:9:0x0054, B:18:0x0066, B:27:0x0078, B:31:0x0080, B:35:0x008b, B:39:0x0094, B:43:0x009d, B:45:0x00a3, B:67:0x00e4, B:69:0x00ec, B:74:0x010b, B:80:0x0123, B:75:0x0111, B:77:0x0115, B:78:0x011c, B:79:0x011f, B:49:0x00ae, B:61:0x00c5, B:62:0x00ce, B:63:0x00d3, B:64:0x00da, B:42:0x009b, B:38:0x0092, B:34:0x0089, B:26:0x0075, B:21:0x006c, B:17:0x0064, B:12:0x005b), top: B:84:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0109 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x010b A[Catch: JSONException -> 0x0051, TryCatch #0 {JSONException -> 0x0051, blocks: (B:4:0x0003, B:6:0x0039, B:9:0x0054, B:18:0x0066, B:27:0x0078, B:31:0x0080, B:35:0x008b, B:39:0x0094, B:43:0x009d, B:45:0x00a3, B:67:0x00e4, B:69:0x00ec, B:74:0x010b, B:80:0x0123, B:75:0x0111, B:77:0x0115, B:78:0x011c, B:79:0x011f, B:49:0x00ae, B:61:0x00c5, B:62:0x00ce, B:63:0x00d3, B:64:0x00da, B:42:0x009b, B:38:0x0092, B:34:0x0089, B:26:0x0075, B:21:0x006c, B:17:0x0064, B:12:0x005b), top: B:84:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0111 A[Catch: JSONException -> 0x0051, TryCatch #0 {JSONException -> 0x0051, blocks: (B:4:0x0003, B:6:0x0039, B:9:0x0054, B:18:0x0066, B:27:0x0078, B:31:0x0080, B:35:0x008b, B:39:0x0094, B:43:0x009d, B:45:0x00a3, B:67:0x00e4, B:69:0x00ec, B:74:0x010b, B:80:0x0123, B:75:0x0111, B:77:0x0115, B:78:0x011c, B:79:0x011f, B:49:0x00ae, B:61:0x00c5, B:62:0x00ce, B:63:0x00d3, B:64:0x00da, B:42:0x009b, B:38:0x0092, B:34:0x0089, B:26:0x0075, B:21:0x006c, B:17:0x0064, B:12:0x005b), top: B:84:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0115 A[Catch: JSONException -> 0x0051, TryCatch #0 {JSONException -> 0x0051, blocks: (B:4:0x0003, B:6:0x0039, B:9:0x0054, B:18:0x0066, B:27:0x0078, B:31:0x0080, B:35:0x008b, B:39:0x0094, B:43:0x009d, B:45:0x00a3, B:67:0x00e4, B:69:0x00ec, B:74:0x010b, B:80:0x0123, B:75:0x0111, B:77:0x0115, B:78:0x011c, B:79:0x011f, B:49:0x00ae, B:61:0x00c5, B:62:0x00ce, B:63:0x00d3, B:64:0x00da, B:42:0x009b, B:38:0x0092, B:34:0x0089, B:26:0x0075, B:21:0x006c, B:17:0x0064, B:12:0x005b), top: B:84:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x011f A[Catch: JSONException -> 0x0051, TryCatch #0 {JSONException -> 0x0051, blocks: (B:4:0x0003, B:6:0x0039, B:9:0x0054, B:18:0x0066, B:27:0x0078, B:31:0x0080, B:35:0x008b, B:39:0x0094, B:43:0x009d, B:45:0x00a3, B:67:0x00e4, B:69:0x00ec, B:74:0x010b, B:80:0x0123, B:75:0x0111, B:77:0x0115, B:78:0x011c, B:79:0x011f, B:49:0x00ae, B:61:0x00c5, B:62:0x00ce, B:63:0x00d3, B:64:0x00da, B:42:0x009b, B:38:0x0092, B:34:0x0089, B:26:0x0075, B:21:0x006c, B:17:0x0064, B:12:0x005b), top: B:84:0x0003 }] */
    public static void O_0041(VideoView videoView, JSONObject jSONObject, String str, O_0005 o_0005, boolean z) {
        PlayerFactory o_0007;
        RenderViewFactory renderViewFactoryCreate;
        if (o_0005 == null) {
            return;
        }
        try {
            int iIntValue = jSONObject.getInt("pl");
            int iIntValue2 = ((Integer) Hawk.get("画面比例", Integer.valueOf(O_0018.O_0004().f1441O_0001))).intValue();
            int iIntValue3 = ((Integer) Hawk.get("渲染类型", Integer.valueOf(O_0018.O_0004().f1443O_0003))).intValue();
            if (!z) {
                iIntValue = ((Integer) Hawk.get("解码方式", Integer.valueOf(O_0018.O_0004().f1442O_0002))).intValue();
            }
            int i = o_0005.f934O_0031;
            if ((i != -1 ? i : o_0005.f918O_0010) != -1) {
                iIntValue = i != -1 ? i : o_0005.f918O_0010;
            }
            int i2 = o_0005.O_0040;
            if ((i2 != -1 ? i2 : o_0005.f919O_0007) != -1) {
                if (i2 == -1) {
                    i2 = o_0005.f919O_0007;
                }
                iIntValue2 = i2;
            }
            boolean z2 = true;
            boolean z3 = p_0004.O_0007.f190O_0002 != iIntValue;
            p_0004.O_0007.f190O_0002 = iIntValue;
            p_0004.O_0007.f191O_0003 = iIntValue2;
            int i3 = o_0005.f938O_0038;
            if (i3 == -1) {
                i3 = o_0005.f927O_0017;
            }
            p_0004.O_0007.f194O_0009 = i3;
            int i4 = o_0005.O_0029;
            if (i4 == -1) {
                i4 = o_0005.f926O_0016;
            }
            p_0004.O_0007.f192O_0006 = i4;
            int i5 = o_0005.f937O_0030;
            if (i5 == -1) {
                i5 = o_0005.f928O_0022;
            }
            p_0004.O_0007.f193O_0005 = i5;
            if (iIntValue == 1) {
                o_0007 = new O_0010(str, 0);
            } else if (iIntValue == 2) {
                o_0007 = new O_0010(str, 1);
            } else if (iIntValue == 3 || iIntValue == 4) {
                o_0007 = new p_0076.O_0007(0);
            } else {
                if (iIntValue != 5 && iIntValue != 6) {
                    if (iIntValue == 101) {
                        o_0007 = new p_0076.O_0007(2);
                        iIntValue3 = 101;
                    } else {
                        o_0007 = AndroidMediaPlayerFactory.create();
                    }
                    if (videoView == null) {
                        return;
                    }
                    videoView.setPlayerFactory(o_0007);
                    videoView.setCurrentScreenScaleType(iIntValue2);
                    if (z2 && ((Boolean) Hawk.get("画面锁定", Boolean.valueOf(O_0018.O_0004().f1487O_0073))).booleanValue() && iIntValue3 != 101) {
                        return;
                    }
                    if (iIntValue3 != 0) {
                        renderViewFactoryCreate = TextureRenderViewFactory.create();
                    } else if (iIntValue3 != 101) {
                        renderViewFactoryCreate = new p_0039.O_0003();
                    } else {
                        if (O_0006.f1049O_0003 == null) {
                            O_0006.f1049O_0003 = new O_0006();
                        }
                        renderViewFactoryCreate = O_0006.f1049O_0003;
                    }
                    videoView.setRenderViewFactory(renderViewFactoryCreate);
                    videoView.initRenderView();
                }
                o_0007 = new p_0076.O_0007(1);
            }
            z2 = z3;
            if (videoView == null) {
                return;
            }
            videoView.setPlayerFactory(o_0007);
            videoView.setCurrentScreenScaleType(iIntValue2);
            if (z2) {
            }
            if (iIntValue3 != 0) {
                renderViewFactoryCreate = TextureRenderViewFactory.create();
            } else if (iIntValue3 != 101) {
                renderViewFactoryCreate = new p_0039.O_0003();
            } else {
                if (O_0006.f1049O_0003 == null) {
                    O_0006.f1049O_0003 = new O_0006();
                }
                renderViewFactoryCreate = O_0006.f1049O_0003;
            }
            videoView.setRenderViewFactory(renderViewFactoryCreate);
            videoView.initRenderView();
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public static void O_0055(String str, URLConnection uRLConnection) {
        uRLConnection.setConnectTimeout(5000);
        uRLConnection.setReadTimeout(15000);
        uRLConnection.setRequestProperty("accept", "*/*");
        uRLConnection.setRequestProperty("connection", "Keep-Alive");
        uRLConnection.setRequestProperty("user-agent", "MTV");
        HashMap map = new HashMap();
        HashMap map2 = null;
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, jSONObject.getString(next));
                }
            } catch (JSONException unused) {
            }
        } else {
            map = null;
        }
        map2 = map;
        if (map2 != null) {
            for (Map.Entry entry : map2.entrySet()) {
                uRLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
        }
    }

    public abstract void O_0002(p_0024.O_0001 o_0001);

    public abstract int O_0005(O_0031 o_0031);

    public abstract void O_0008();

    public abstract void O_0015();

    public abstract void O_0021();

    public abstract void O_0020(p_0024.O_0008 o_0008, p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001);

    public abstract void O_0040(p_0024.O_0008 o_0008, p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001, p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002);

    public abstract void O_0026(p_0024.O_0008 o_0008, int i, p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001);
}
