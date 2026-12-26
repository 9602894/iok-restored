package defpackage;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.speech.tts.TextToSpeech;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.URL;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.fourthline.cling.model.ServiceReference;

/* JADX INFO: loaded from: classes3.dex */
public class zy {
    private static String basePath;
    private static File currentBrowseDir;
    private static FileWriter currentFw;
    private static File currentOutFile;
    private static File delBrowseDir;
    private static String inDir;
    private static File innerBrowseDir;
    private static LinearLayout llProgressContainer;
    public static String n;
    public static String o;
    private static String outDir;
    private static ExecutorService pool;
    private static Set sameLineSet;
    private static ScrollView scrollView;
    private static TextToSpeech tts;
    private static TextView tvLog;
    public static String i = "#1F1F23";
    public static String p = "#1F1F23";
    public static String e = "#FFFFFF";
    public static String g = "#E8E8ED";
    public static String f = "#505056";
    public static String j = "#505056";
    public static String h = "#505056";
    public static String d = "#505056";
    public static String a = "#505056";
    public static String c = "#E8E8ED";
    public static String k = "#E8E8ED";
    public static String l = "#E8E8ED";
    public static String m = "#E8E8ED";
    public static String b = "#E8E8ED";
    private static int currentThreadNum = 5;
    private static int currentTimeoutSec = 10;
    private static boolean isMainDialogOpen = false;
    private static boolean isRunning = false;
    private static AtomicBoolean isPaused = new AtomicBoolean(false);
    private static StringBuilder logCache = new StringBuilder();
    private static List<FileProgressItem> fileItemList = new ArrayList();
    private static List<File> allFileList = new ArrayList();
    private static List<CheckBox> checkBoxList = new ArrayList();
    private static final HashMap<String, Integer> HISTORY_PROGRESS = new HashMap<>();
    private static List<File> delSelectFileList = new ArrayList();
    private static List<CheckBox> delCheckBoxList = new ArrayList();
    private static List<File> innerSelectFileList = new ArrayList();
    private static List<CheckBox> innerCheckBoxList = new ArrayList();
    // Split out from fields whose names collided when the decompiled code was
    // renamed: isMainDialogOpen/isRunning/isPaused/pool/currentTimeoutSec were
    // also used as Handler, Dialog, Context and DecimalFormat.
    private static Context appContext;
    private static final Handler mainHandler = new Handler(Looper.getMainLooper());
    private static Dialog mainDialog;
    private static final DecimalFormat percentFormat = new DecimalFormat("#.00");
    private static ReceiveCallback receiveCallback;
    private static HttpFileServer httpFileServer;

    private static class FileProgressItem {
        String fileNameShow;
        LinearLayout itemView;
        ProgressBar progressBar;
        File targetFile;
        TextView tvName;
        TextView tvPercent;
        int progress = 0;
        boolean isFinish = false;
        int totalLines = 0;
        int processedLines = 0;
    }

    public interface ReceiveCallback {
        void onReceiveApk(Context context, File file);
    }

    private static String getAppName(Context context) {
        if (context == null) {
            return "酷9";
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            return packageManager.getApplicationLabel(packageManager.getApplicationInfo(context.getPackageName(), 0)).toString();
        } catch (Exception e2) {
            return "酷9";
        }
    }

    private static void migrateOldFolder(Context context) {
        String appName = getAppName(context);
        if (!"酷9".equals(appName)) {
            File file = new File(Environment.getExternalStorageDirectory(), "酷9");
            File file2 = new File(Environment.getExternalStorageDirectory(), appName);
            if (file.exists() && !file2.exists()) {
                file2.mkdirs();
                copyDir(file, file2);
            }
        }
    }


    private static String receiveBaseDir() {
        if (basePath != null) {
            return basePath;
        }
        return new StringBuffer().append(Environment.getExternalStorageDirectory().getAbsolutePath()).append(File.separator).toString();
    }

    private static File receiveSaveDir() {
        File file = new File(receiveBaseDir());
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    private static List<String> receiveDirNames() {
        ArrayList<String> arrayList = new ArrayList();
        File[] fileArrListFiles = receiveSaveDir().listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                if (file.isDirectory()) {
                    arrayList.add(file.getName());
                }
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add("localData");
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void showReceiveProgress(final String fileName, final String perStr) {
        mainHandler.post(new Runnable() {
            @Override // java.lang.Runnable
            public void run() {
                String str = perStr.endsWith("%") ? perStr : new StringBuffer().append(perStr).append("%").toString();
                for (FileProgressItem fileProgressItem : zy.fileItemList) {
                    if (fileProgressItem.fileNameShow != null && (fileProgressItem.fileNameShow.equals(fileName) || fileName.startsWith(fileProgressItem.fileNameShow))) {
                        fileProgressItem.tvPercent.setText(str);
                        try {
                            int i2 = (int) Double.parseDouble(perStr.replace("%", ""));
                            fileProgressItem.progress = i2;
                            fileProgressItem.progressBar.setProgress(i2);
                        } catch (Exception e2) {
                        }
                        return;
                    }
                }
                if (zy.tvLog != null) {
                    zy.tvLog.setText(new StringBuffer().append(zy.logCache.toString()).append(fileName).append(" ").append(str).toString());
                }
            }
        });
    }

    private static void onReceiveFileStart(String str) {
        showReceiveProgress(str, "0%");
    }

    private static void updateReceiveProgress(final int percent, final String perStr) {
        mainHandler.post(new Runnable() {
            @Override // java.lang.Runnable
            public void run() {
                String str = perStr.endsWith("%") ? perStr : new StringBuffer().append(perStr).append("%").toString();
                if (!zy.fileItemList.isEmpty()) {
                    FileProgressItem fileProgressItem = (FileProgressItem) zy.fileItemList.get(zy.fileItemList.size() - 1);
                    fileProgressItem.progress = percent;
                    fileProgressItem.progressBar.setProgress(percent);
                    fileProgressItem.tvPercent.setText(str);
                } else if (zy.tvLog != null) {
                    zy.tvLog.setText(new StringBuffer().append(zy.logCache.toString()).append(str).toString());
                }
            }
        });
    }

    private static void appendReceiveLog(String str) {
        logCache.append(str).append("\n");
        mainHandler.post(new Runnable() {
            @Override // java.lang.Runnable
            public void run() {
                if (zy.tvLog != null) {
                    zy.tvLog.setText(zy.logCache.toString());
                    if (zy.scrollView != null) {
                        zy.scrollView.fullScroll(130);
                    }
                }
            }
        });
    }

    private static void toastReceive(final String str) {
        if (appContext == null) {
            return;
        }
        mainHandler.post(new Runnable() {
            @Override // java.lang.Runnable
            public void run() {
                Toast.makeText(zy.appContext, str, 0).show();
            }
        });
    }

    private static void onReceiveFinished() {
        final Context context = appContext;
        if (context == null || llProgressContainer == null) {
            return;
        }
        mainHandler.post(new Runnable() {
            @Override // java.lang.Runnable
            public void run() {
                zy.initFileProgressUI(context);
            }
        });
    }

    private static void installReceivedApk(File file) {
        if (appContext == null) {
            return;
        }
        if (receiveCallback != null) {
            receiveCallback.onReceiveApk(appContext, file);
            return;
        }
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setDataAndType(Uri.fromFile(file), "application/vnd.android.package-archive");
            intent.addFlags(268435456);
            appContext.startActivity(intent);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private static void handleReceiveSocket(Context context, Socket socket) {
        if (context != null) {
            appContext = context;
        }
        new Thread(new ReceiveFileTask(socket)).start();
    }

    private static void handleReceiveTaskSocket(Context context, Socket socket) {
        if (context != null) {
            appContext = context;
        }
        new Thread(new ReceiveTask(socket)).start();
    }

    private static void stopReceiveService() {
        if (httpFileServer != null) {
            httpFileServer.stop();
            httpFileServer = (HttpFileServer) null;
        }
    }

    private static void onReceiveServiceStopped(Context context) {
        if (context != null) {
            appContext = context;
        }
        toastReceive("服务已停止");
    }

    private class ClientTask implements Runnable {
        private final Socket mClientSocket;
        private final zy this$0;

        public ClientTask(zy zyVar, Socket socket) {
            this.this$0 = zyVar;
            this.mClientSocket = socket;
        }

        /* JADX WARN: Code duplicated, block: B:72:0x02c2 A[Catch: IOException -> 0x02e8, TryCatch #2 {IOException -> 0x02e8, blocks: (B:69:0x02bb, B:72:0x02c2, B:75:0x02cb, B:76:0x02d0, B:78:0x02da), top: B:88:0x02bb }] */
        /* JADX WARN: Code duplicated, block: B:75:0x02cb A[Catch: IOException -> 0x02e8, TryCatch #2 {IOException -> 0x02e8, blocks: (B:69:0x02bb, B:72:0x02c2, B:75:0x02cb, B:76:0x02d0, B:78:0x02da), top: B:88:0x02bb }] */
        /* JADX WARN: Code duplicated, block: B:78:0x02da A[Catch: IOException -> 0x02e8, TRY_LEAVE, TryCatch #2 {IOException -> 0x02e8, blocks: (B:69:0x02bb, B:72:0x02c2, B:75:0x02cb, B:76:0x02d0, B:78:0x02da), top: B:88:0x02bb }] */
        @Override // java.lang.Runnable
        public void run() {
            String line;
            InputStream bufferedInputStream = (InputStream) null;
            FileOutputStream fileOutputStream = (FileOutputStream) null;
            BufferedReader bufferedReader = (BufferedReader) null;
            try {
                try {
                    bufferedInputStream = new BufferedInputStream(this.mClientSocket.getInputStream());
                    bufferedReader = new BufferedReader(new InputStreamReader(bufferedInputStream));
                    String str = "未知文件";
                    long j = 0;
                    boolean z = false;
                    do {
                        line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        if (line.startsWith(HlsMediaPlaylist.Interstitial.CUE_TRIGGER_POST)) {
                            z = true;
                        } else if (line.startsWith("File-Name:")) {
                            str = new String(Base64.decode(line.substring("File-Name:".length()).trim(), 0), "UTF-8");
                        } else if (line.startsWith("Content-Length:")) {
                            j = Long.parseLong(line.substring("Content-Length:".length()).trim());
                        }
                    } while (!line.trim().isEmpty());
                    if (!z || j <= 0) {
                        sendResponse("HTTP/1.1 400 Bad Request\r\n\r\n");
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e) {
                                e.printStackTrace();
                                return;
                            }
                        }
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                        if (bufferedInputStream != null) {
                            bufferedInputStream.close();
                        }
                        if (this.mClientSocket != null) {
                            this.mClientSocket.close();
                            return;
                        }
                        return;
                    }
                    zy.onReceiveFileStart(str);
                    zy.appendReceiveLog(new StringBuffer().append("正在接收：").append(str).toString());
                    File file = new File(zy.receiveSaveDir(), str);
                    fileOutputStream = new FileOutputStream(file);
                    byte[] bArr = new byte[4096];
                    long j2 = 0;
                    while (true) {
                        int i = bufferedInputStream.read(bArr);
                        if (i == -1) {
                            break;
                        }
                        fileOutputStream.write(bArr, 0, i);
                        j2 += (long) i;
                        zy.updateReceiveProgress((int) ((j2 * ((long) 100)) / j), zy.percentFormat.format((j2 * ((double) 100)) / j));
                    }
                    zy.mainHandler.post(new Runnable() { // from class: zy.ClientTask.100000002
                        private final File val$resultFile;

                        {
                            this.val$resultFile = file;
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            zy.onReceiveFinished();
                            zy.toastReceive(new StringBuffer().append("接收完成：").append(this.val$resultFile.getName()).toString());
                            zy.appendReceiveLog("文件接收完成");
                            if (this.val$resultFile.getName().toLowerCase().endsWith(".apk")) {
                                zy.installReceivedApk(this.val$resultFile);
                            }
                        }
                    });
                    sendResponse("HTTP/1.1 200 OK\r\nContent-Type:text/plain\r\n\r\nSuccess");
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e2) {
                            e2.printStackTrace();
                            return;
                        }
                    }
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    if (bufferedInputStream != null) {
                        bufferedInputStream.close();
                    }
                    if (this.mClientSocket != null) {
                        this.mClientSocket.close();
                    }
                } catch (Exception e3) {
                    e3.printStackTrace();
                    final String errMessage = e3.getMessage();
                    zy.mainHandler.post(new Runnable() { // from class: zy.ClientTask.100000003
                        private final String val$errMsg;

                        {
                            this.val$errMsg = errMessage;
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            zy.toastReceive(new StringBuffer().append("传输失败：").append(this.val$errMsg).toString());
                            zy.onReceiveFinished();
                        }
                    });
                }
            } catch (Throwable th) {
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                        if (bufferedInputStream != null) {
                            bufferedInputStream.close();
                        }
                        if (this.mClientSocket != null) {
                            this.mClientSocket.close();
                        }
                    } catch (IOException e4) {
                        e4.printStackTrace();
                        throw th;
                    }
                } else {
                    if (fileOutputStream != null) {
                        try { fileOutputStream.close(); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
                    }
                    if (bufferedInputStream != null) {
                        try { bufferedInputStream.close(); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
                    }
                    if (this.mClientSocket != null) {
                        try { this.mClientSocket.close(); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
                    }
                }
                throw th;
            }
        }

        private void sendResponse(String str) throws IOException {
            OutputStream outputStream = this.mClientSocket.getOutputStream();
            outputStream.write(str.getBytes());
            outputStream.flush();
        }
    }

    private static void copyDir(File file, File file2) {
        if (!file2.exists()) {
            file2.mkdirs();
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file3 : fileArrListFiles) {
            File file4 = new File(file2, file3.getName());
            if (file3.isDirectory()) {
                copyDir(file3, file4);
            } else {
                try {
                    FileInputStream fileInputStream = new FileInputStream(file3);
                    FileOutputStream fileOutputStream = new FileOutputStream(file4);
                    byte[] bArr = new byte[4096];
                    while (true) {
                        int i2 = fileInputStream.read(bArr);
                        if (i2 == -1) {
                            break;
                        } else {
                            fileOutputStream.write(bArr, 0, i2);
                        }
                    }
                    fileInputStream.close();
                    fileOutputStream.close();
                } catch (Exception e2) {
                }
            }
        }
    }

    private static void initAutoPath(Context context) {
        appContext = context;
        migrateOldFolder(context);
        basePath = new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(Environment.getExternalStorageDirectory()).append(ServiceReference.DELIMITER).toString()).append(getAppName(context)).toString()).append(ServiceReference.DELIMITER).toString();
        n = new StringBuffer().append(basePath).append("配置/").toString();
        o = new StringBuffer().append(n).append("源检测颜色.txt").toString();
        inDir = new StringBuffer().append(basePath).append("源检测/").toString();
        outDir = new StringBuffer().append(basePath).append("localData/").toString();
    }

    static class ReceiveFileTask implements Runnable {
        private DecimalFormat df = new DecimalFormat("#.00");
        private Socket mSocket;

        public ReceiveFileTask(Socket socket) {
            this.mSocket = socket;
        }

        /* JADX WARN: Code duplicated, block: B:54:0x0230 A[Catch: IOException -> 0x024d, TryCatch #4 {IOException -> 0x024d, blocks: (B:51:0x0229, B:54:0x0230, B:55:0x0235, B:57:0x023f), top: B:68:0x0229 }] */
        /* JADX WARN: Code duplicated, block: B:57:0x023f A[Catch: IOException -> 0x024d, TRY_LEAVE, TryCatch #4 {IOException -> 0x024d, blocks: (B:51:0x0229, B:54:0x0230, B:55:0x0235, B:57:0x023f), top: B:68:0x0229 }] */
        @Override // java.lang.Runnable
        public void run() {
            InputStream inputStream = (InputStream) null;
            FileOutputStream fileOutputStream = (FileOutputStream) null;
            try {
                inputStream = this.mSocket.getInputStream();
                byte[] bArr = new byte[1024];
                String[] strArrSplit = new String(bArr, 0, inputStream.read(bArr)).trim().split("\\|");
                if (strArrSplit.length >= 2) {
                    String str = strArrSplit[0];
                    File file = new File(new StringBuffer().append(new StringBuffer().append(zy.receiveBaseDir()).append(File.separator).toString()).append(strArrSplit[1]).toString());
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    File file2 = new File(file, str);
                    long jAvailable = inputStream.available();
                    long j = 0;
                    byte[] bArr2 = new byte[4096];
                    fileOutputStream = new FileOutputStream(file2);
                    zy.mainHandler.post(new Runnable() { // from class: zy.ReceiveFileTask.100000003
                        private final String val$fileName;

                        {
                            this.val$fileName = str;
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            zy.showReceiveProgress(this.val$fileName, "0%");
                        }
                    });
                    while (true) {
                        int i = inputStream.read(bArr2);
                        if (i == -1) {
                            break;
                        }
                        fileOutputStream.write(bArr2, 0, i);
                        j += (long) i;
                        final String percentText = this.df.format(jAvailable <= ((long) 0) ? 0 : (j / jAvailable) * 100);
                        zy.mainHandler.post(new Runnable() { // from class: zy.ReceiveFileTask.100000004
                            private final String val$fileName;
                            private final String val$perStr;

                            {
                                this.val$fileName = str;
                                this.val$perStr = percentText;
                            }

                            @Override // java.lang.Runnable
                            public void run() {
                                zy.showReceiveProgress(this.val$fileName, this.val$perStr);
                            }
                        });
                    }
                    fileOutputStream.flush();
                    zy.mainHandler.post(new Runnable() { // from class: zy.ReceiveFileTask.100000005
                        private final String val$fileName;
                        private final File val$saveFile;

                        {
                            this.val$fileName = str;
                            this.val$saveFile = file2;
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            Toast.makeText(zy.appContext, new StringBuffer().append(this.val$fileName).append("接收完成").toString(), 0).show();
                            if (this.val$fileName.endsWith(".apk")) {
                                zy.installReceivedApk(this.val$saveFile);
                            }
                        }
                    });
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e) {
                            return;
                        }
                    }
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    if (this.mSocket != null) {
                        this.mSocket.close();
                        return;
                    }
                    return;
                }
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e2) {
                        return;
                    }
                }
                if (fileOutputStream != null) {
                    fileOutputStream.close();
                }
                if (this.mSocket != null) {
                    this.mSocket.close();
                }
            } catch (Exception e3) {
            } catch (Throwable th) {
                if (inputStream != null) {
                    try {
                        inputStream.close();
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                        if (this.mSocket != null) {
                            this.mSocket.close();
                        }
                    } catch (IOException e4) {
                        throw th;
                    }
                } else {
                    if (fileOutputStream != null) {
                        try { fileOutputStream.close(); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
                    }
                    if (this.mSocket != null) {
                        try { this.mSocket.close(); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
                    }
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: zy$ReceiveFileTask$100000002, reason: invalid class name */
        class AnonymousClass100000002 implements Runnable {
            private final ReceiveFileTask this$0;
            private final String val$fileName;

            AnonymousClass100000002(ReceiveFileTask receiveFileTask, String str) {
                this.this$0 = receiveFileTask;
                this.val$fileName = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                zy.showReceiveProgress(this.val$fileName, "0%");
            }
        }

        /* JADX INFO: renamed from: zy$ReceiveFileTask$100000006, reason: invalid class name */
        class AnonymousClass100000006 implements Runnable {
            private final ReceiveFileTask this$0;
            private final String val$fileName;
            private final File val$saveFile;

            AnonymousClass100000006(ReceiveFileTask receiveFileTask, String str, File file) {
                this.this$0 = receiveFileTask;
                this.val$fileName = str;
                this.val$saveFile = file;
            }

            @Override // java.lang.Runnable
            public void run() {
                Toast.makeText(zy.appContext, new StringBuffer().append(this.val$fileName).append("接收完成").toString(), 0).show();
                if (this.val$fileName.endsWith(".apk")) {
                    zy.installReceivedApk(this.val$saveFile);
                }
            }
        }
    }

    public static void show(Context context) {
        initAutoPath(context);
        r();
        SharedPreferences sharedPreferences = context.getSharedPreferences("ku9_config", 0);
        currentThreadNum = sharedPreferences.getInt("last_thread", 5);
        currentTimeoutSec = sharedPreferences.getInt("last_timeout", 10);
        if (tts == null) {
            tts = new TextToSpeech(context.getApplicationContext(), new TextToSpeech.OnInitListener() { // from class: zy.100000000
                @Override // android.speech.tts.TextToSpeech.OnInitListener
                public void onInit(int i2) {
                    if (i2 == 0) {
                        zy.tts.setLanguage(Locale.CHINESE);
                        zy.tts.setPitch(1.0f);
                        zy.tts.setSpeechRate(1.0f);
                    }
                }
            });
        }
        Dialog dialog = new Dialog(context);
        dialog.requestWindowFeature(1);
        dialog.setCancelable(true);
        dialog.setCanceledOnTouchOutside(true);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(60, 20, 60, 20);
        linearLayout.setBackgroundColor(Color.parseColor(i));
        linearLayout.setGravity(48);
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setPadding(0, 0, 0, 15);
        linearLayout2.setGravity(16);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams.setMargins(5, 0, 5, 0);
        Button button = new Button(context);
        button.setText("删除内部");
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor(f));
        gradientDrawable.setCornerRadius(12);
        button.setBackground(gradientDrawable);
        button.setTextColor(Color.parseColor(e));
        button.setLayoutParams(layoutParams);
        button.setOnClickListener(new View.OnClickListener() { // from class: zy.100000001
            private final Context val$ctx;

            {
                this.val$ctx = context;
            }

            /* JADX INFO: renamed from: zy$100000001$100000000, reason: invalid class name */
            class AnonymousClass100000000 implements Runnable {
                private final Socket val$clientSock;

                AnonymousClass100000000(Socket socket) {
                    this.val$clientSock = socket;
                }

                @Override // java.lang.Runnable
                public void run() {
                    zy.handleReceiveSocket(val$ctx, this.val$clientSock);
                }
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                zy.showDeleteInnerDialog(this.val$ctx);
            }
        });
        linearLayout2.addView(button);
        Button button2 = new Button(context);
        button2.setText("删除文件");
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(Color.parseColor(f));
        gradientDrawable2.setCornerRadius(12);
        button2.setBackground(gradientDrawable2);
        button2.setTextColor(Color.parseColor(e));
        button2.setLayoutParams(layoutParams);
        button2.setOnClickListener(new View.OnClickListener() { // from class: zy.100000002
            private final Context val$ctx;

            {
                this.val$ctx = context;
            }

            /* JADX INFO: renamed from: zy$100000002$100000000, reason: invalid class name */
            class AnonymousClass100000000 implements Runnable {
                private final Socket val$client;

                AnonymousClass100000000(Socket socket) {
                    this.val$client = socket;
                }

                @Override // java.lang.Runnable
                public void run() {
                    zy.handleReceiveSocket(val$ctx, this.val$client);
                }
            }

            /* JADX INFO: renamed from: zy$100000002$100000001, reason: invalid class name */
            class AnonymousClass100000001 implements Runnable {
                private final Socket val$client;

                AnonymousClass100000001(Socket socket) {
                    this.val$client = socket;
                }

                @Override // java.lang.Runnable
                public void run() {
                    zy.handleReceiveTaskSocket(val$ctx, this.val$client);
                }
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                zy.showDeleteFileDialog(this.val$ctx);
            }
        });
        linearLayout2.addView(button2);
        Button button3 = new Button(context);
        button3.setText("选择文件");
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setColor(Color.parseColor(f));
        gradientDrawable3.setCornerRadius(12);
        button3.setBackground(gradientDrawable3);
        button3.setTextColor(Color.parseColor(e));
        button3.setLayoutParams(layoutParams);
        button3.setOnClickListener(new View.OnClickListener() { // from class: zy.100000003
            private final Context val$ctx;

            {
                this.val$ctx = context;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                zy.showFileSelectDialog(this.val$ctx);
            }
        });
        linearLayout2.addView(button3);
        Button button4 = new Button(context);
        button4.setText("休息一会");
        GradientDrawable gradientDrawable4 = new GradientDrawable();
        gradientDrawable4.setColor(Color.parseColor(f));
        gradientDrawable4.setCornerRadius(12);
        button4.setBackground(gradientDrawable4);
        button4.setTextColor(Color.parseColor(e));
        button4.setLayoutParams(layoutParams);
        button4.setOnClickListener(new View.OnClickListener() { // from class: zy.100000004
            private final Context val$ctx;

            {
                this.val$ctx = context;
            }

            /* JADX INFO: renamed from: zy$100000004$100000001, reason: invalid class name */
            class AnonymousClass100000001 implements Runnable {
                private final TextView val$statusText;

                AnonymousClass100000001(TextView textView) {
                    this.val$statusText = textView;
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (this.val$statusText != null) {
                        this.val$statusText.setText("状态：运行中");
                    }
                }
            }

            /* JADX INFO: renamed from: zy$100000004$100000002, reason: invalid class name */
            class AnonymousClass100000002 implements Runnable {
                private final Socket val$clientSocket;
                private final Context val$context;

                AnonymousClass100000002(Context context, Socket socket) {
                    this.val$context = context;
                    this.val$clientSocket = socket;
                }

                @Override // java.lang.Runnable
                public void run() {
                    zy.handleReceiveSocket(this.val$context, this.val$clientSocket);
                }
            }

            /* JADX INFO: renamed from: zy$100000004$100000003, reason: invalid class name */
            class AnonymousClass100000003 implements Runnable {
                private final Context val$context;
                private final Exception val$e;

                AnonymousClass100000003(Context context, Exception exc) {
                    this.val$context = context;
                    this.val$e = exc;
                }

                @Override // java.lang.Runnable
                public void run() {
                    Toast.makeText(this.val$context, new StringBuffer().append("服务异常：").append(this.val$e.getMessage()).toString(), 0).show();
                    if (zy.mainDialog == null || !zy.mainDialog.isShowing()) {
                        return;
                    }
                    zy.mainDialog.dismiss();
                }
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                zy.isMainDialogOpen = false;
                zy.isRunning = false;
                zy.isPaused.set(false);
                zy.closeCurrentFile();
                if (zy.pool != null && !zy.pool.isShutdown()) {
                    zy.pool.shutdownNow();
                }
                zy.logCache = new StringBuilder();
                if (zy.tvLog != null) {
                    zy.tvLog.setText("");
                }
                if (zy.llProgressContainer != null) {
                    zy.llProgressContainer.removeAllViews();
                }
                zy.fileItemList.clear();
                zy.HISTORY_PROGRESS.clear();
                dialog.dismiss();
                Toast.makeText(this.val$ctx, "已保存数据并清空状态", 0).show();
            }
        });
        linearLayout2.addView(button4);
        linearLayout.addView(linearLayout2);
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(0);
        linearLayout3.setPadding(0, 5, 0, 10);
        TextView textView = new TextView(context);
        textView.setText("并发线程：");
        textView.setTextSize(18);
        textView.setTextColor(Color.parseColor(g));
        textView.setPadding(0, 0, 20, 0);
        EditText editText = new EditText(context);
        editText.setText(String.valueOf(currentThreadNum));
        editText.setHint("1-40");
        editText.setTextColor(Color.parseColor(g));
        editText.setHintTextColor(Color.parseColor(g));
        editText.setShowSoftInputOnFocus(false);
        if (editText.getBackground() != null) {
            editText.getBackground().setColorFilter(Color.parseColor(c), PorterDuff.Mode.SRC_IN);
        }
        editText.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        editText.setOnClickListener(new View.OnClickListener() { // from class: zy.100000005
            private final Context val$ctx;
            private final EditText val$etThreadInput;

            {
                this.val$ctx = context;
                this.val$etThreadInput = editText;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ((InputMethodManager) this.val$ctx.getSystemService("input_method")).showSoftInput(this.val$etThreadInput, 0);
            }
        });
        Button button5 = new Button(context);
        button5.setText("确定");
        GradientDrawable gradientDrawable5 = new GradientDrawable();
        gradientDrawable5.setColor(Color.parseColor(j));
        gradientDrawable5.setCornerRadius(12);
        button5.setBackground(gradientDrawable5);
        button5.setTextColor(Color.parseColor(e));
        button5.setOnClickListener(new View.OnClickListener() { // from class: zy.100000006
            private final Context val$ctx;
            private final EditText val$etThreadInput;
            private final SharedPreferences val$sp;

            {
                this.val$etThreadInput = editText;
                this.val$ctx = context;
                this.val$sp = sharedPreferences;
            }

            /* JADX INFO: renamed from: zy$100000006$100000004, reason: invalid class name */
            class AnonymousClass100000004 implements View.OnClickListener {

                AnonymousClass100000004() {
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    zy.stopReceiveService();
                    zy.onReceiveServiceStopped(val$ctx);
                }
            }

            /* JADX INFO: renamed from: zy$100000006$100000005, reason: invalid class name */
            class AnonymousClass100000005 implements View.OnClickListener {

                AnonymousClass100000005() {
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    zy.onReceiveServiceStopped(val$ctx);
                }
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    int i2 = Integer.parseInt(this.val$etThreadInput.getText().toString().trim());
                    if (i2 < 1 || i2 > 40) {
                        Toast.makeText(this.val$ctx, "线程只能输入1~40", 0).show();
                    } else {
                        zy.currentThreadNum = i2;
                        this.val$sp.edit().putInt("last_thread", i2).apply();
                        Toast.makeText(this.val$ctx, new StringBuffer().append("已设置线程：").append(zy.currentThreadNum).toString(), 0).show();
                        zy.hideKeyboard(this.val$ctx, this.val$etThreadInput);
                    }
                } catch (Exception e2) {
                    Toast.makeText(this.val$ctx, "请输入数字", 0).show();
                }
            }
        });
        linearLayout3.addView(textView);
        linearLayout3.addView(editText);
        linearLayout3.addView(button5);
        linearLayout.addView(linearLayout3);
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setOrientation(0);
        linearLayout4.setPadding(0, 5, 0, 15);
        TextView textView2 = new TextView(context);
        textView2.setText("超时秒数：");
        textView2.setTextSize(18);
        textView2.setPadding(0, 0, 20, 0);
        textView2.setTextColor(Color.parseColor(g));
        EditText editText2 = new EditText(context);
        editText2.setText(String.valueOf(currentTimeoutSec));
        editText2.setHint("1-40");
        editText2.setHintTextColor(Color.parseColor(g));
        editText2.setTextColor(Color.parseColor(g));
        editText2.setShowSoftInputOnFocus(false);
        if (editText2.getBackground() != null) {
            editText2.getBackground().setColorFilter(Color.parseColor(k), PorterDuff.Mode.SRC_IN);
        }
        editText2.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        editText2.setOnClickListener(new View.OnClickListener() { // from class: zy.100000007
            private final Context val$ctx;
            private final EditText val$etTimeoutInput;

            {
                this.val$ctx = context;
                this.val$etTimeoutInput = editText2;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ((InputMethodManager) this.val$ctx.getSystemService("input_method")).showSoftInput(this.val$etTimeoutInput, 0);
            }
        });
        Button button6 = new Button(context);
        button6.setText("确定");
        GradientDrawable gradientDrawable6 = new GradientDrawable();
        gradientDrawable6.setColor(Color.parseColor(j));
        gradientDrawable6.setCornerRadius(12);
        button6.setTextColor(Color.parseColor(e));
        button6.setBackground(gradientDrawable6);
        button6.setOnClickListener(new View.OnClickListener() { // from class: zy.100000008
            private final Context val$ctx;
            private final EditText val$etTimeoutInput;
            private final SharedPreferences val$sp;

            {
                this.val$etTimeoutInput = editText2;
                this.val$ctx = context;
                this.val$sp = sharedPreferences;
            }

            /* JADX INFO: renamed from: zy$100000008$100000006, reason: invalid class name */
            class AnonymousClass100000006 implements View.OnClickListener {

                AnonymousClass100000006() {
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    zy.stopReceiveService();
                    zy.onReceiveServiceStopped(val$ctx);
                }
            }

            /* JADX INFO: renamed from: zy$100000008$100000007, reason: invalid class name */
            class AnonymousClass100000007 implements View.OnClickListener {

                AnonymousClass100000007() {
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    zy.onReceiveServiceStopped(val$ctx);
                }
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    int i2 = Integer.parseInt(this.val$etTimeoutInput.getText().toString().trim());
                    if (i2 < 1 || i2 > 40) {
                        Toast.makeText(this.val$ctx, "超时只能输入1~40", 0).show();
                    } else {
                        zy.currentTimeoutSec = i2;
                        this.val$sp.edit().putInt("last_timeout", i2).apply();
                        Toast.makeText(this.val$ctx, new StringBuffer().append(new StringBuffer().append("已设置超时：").append(zy.currentTimeoutSec).toString()).append(" 秒").toString(), 0).show();
                        zy.hideKeyboard(this.val$ctx, this.val$etTimeoutInput);
                    }
                } catch (Exception e2) {
                    Toast.makeText(this.val$ctx, "请输入整数数字", 0).show();
                }
            }
        });
        linearLayout4.addView(textView2);
        linearLayout4.addView(editText2);
        linearLayout4.addView(button6);
        linearLayout.addView(linearLayout4);
        LinearLayout linearLayout5 = new LinearLayout(context);
        linearLayout5.setOrientation(0);
        Button button7 = new Button(context);
        button7.setText("开始检测");
        button7.setTextSize(18);
        GradientDrawable gradientDrawable7 = new GradientDrawable();
        gradientDrawable7.setColor(Color.parseColor(h));
        gradientDrawable7.setColor(Color.parseColor(h));
        gradientDrawable7.setCornerRadius(15);
        button7.setBackground(gradientDrawable7);
        button7.setTextColor(Color.parseColor(e));
        button7.setPadding(0, 15, 0, 15);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams2.setMargins(0, 0, 8, 0);
        button7.setLayoutParams(layoutParams2);
        button7.setOnClickListener(new View.OnClickListener() { // from class: zy.100000009
            private final Button val$btnStart;
            private final Context val$ctx;
            private final EditText val$etThreadInput;

            {
                this.val$ctx = context;
                this.val$etThreadInput = editText;
                this.val$btnStart = button7;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                zy.hideKeyboard(this.val$ctx, this.val$etThreadInput);
                if (zy.isRunning) {
                    return;
                }
                zy.isPaused.set(false);
                zy.initFileProgressUI(this.val$ctx);
                zy.startCheckTask(this.val$ctx);
                this.val$btnStart.setText("源检测中");
                GradientDrawable gradientDrawable8 = new GradientDrawable();
                gradientDrawable8.setColor(Color.parseColor(zy.j));
                gradientDrawable8.setCornerRadius(15);
                this.val$btnStart.setTextColor(Color.parseColor(zy.e));
                this.val$btnStart.setBackground(gradientDrawable8);
            }
        });
        Button button8 = new Button(context);
        button8.setText("暂停停止");
        button8.setTextSize(18);
        GradientDrawable gradientDrawable8 = new GradientDrawable();
        gradientDrawable8.setColor(Color.parseColor(h));
        gradientDrawable8.setCornerRadius(15);
        button8.setBackground(gradientDrawable8);
        button8.setTextColor(Color.parseColor(e));
        button8.setPadding(0, 15, 0, 15);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams3.setMargins(8, 0, 0, 0);
        button8.setLayoutParams(layoutParams3);
        button8.setOnClickListener(new View.OnClickListener() { // from class: zy.100000010
            private final Button val$btnPause;
            private final Context val$ctx;

            {
                this.val$btnPause = button8;
                this.val$ctx = context;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (zy.isRunning) {
                    if (!zy.isPaused.get()) {
                        zy.isPaused.set(true);
                        this.val$btnPause.setText("恢复检测");
                        GradientDrawable gradientDrawable9 = new GradientDrawable();
                        gradientDrawable9.setColor(Color.parseColor(zy.d));
                        gradientDrawable9.setCornerRadius(15);
                        this.val$btnPause.setTextColor(Color.parseColor(zy.e));
                        this.val$btnPause.setBackground(gradientDrawable9);
                        Toast.makeText(this.val$ctx, "已暂停，数据实时保存", 0).show();
                        return;
                    }
                    zy.isPaused.set(false);
                    this.val$btnPause.setText("暂停停止");
                    GradientDrawable gradientDrawable10 = new GradientDrawable();
                    gradientDrawable10.setColor(Color.parseColor(zy.h));
                    gradientDrawable10.setCornerRadius(15);
                    this.val$btnPause.setBackground(gradientDrawable10);
                    this.val$btnPause.setTextColor(Color.parseColor(zy.e));
                    Toast.makeText(this.val$ctx, "已恢复继续检测", 0).show();
                }
            }
        });
        linearLayout5.addView(button7);
        linearLayout5.addView(button8);
        linearLayout.addView(linearLayout5);
        LinearLayout linearLayout6 = new LinearLayout(context);
        linearLayout6.setOrientation(0);
        linearLayout6.setLayoutParams(new LinearLayout.LayoutParams(-1, 0, 1.0f));
        scrollView = new ScrollView(context);
        scrollView.setLayoutParams(new LinearLayout.LayoutParams(0, -1, 0.7f));
        tvLog = new TextView(context);
        tvLog.setTextColor(Color.parseColor(g));
        tvLog.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        scrollView.addView(tvLog);
        linearLayout6.addView(scrollView);
        ScrollView scrollView2 = new ScrollView(context);
        scrollView2.setLayoutParams(new LinearLayout.LayoutParams(0, -1, 0.3f));
        scrollView2.setPadding(10, 0, 0, 0);
        llProgressContainer = new LinearLayout(context);
        llProgressContainer.setOrientation(1);
        llProgressContainer.setPadding(5, 10, 5, 10);
        scrollView2.addView(llProgressContainer);
        linearLayout6.addView(scrollView2);
        linearLayout.addView(linearLayout6);
        tvLog.setText(logCache.toString());
        initFileProgressUI(context);
        if (isRunning) {
            button7.setText("源检测中");
            GradientDrawable gradientDrawable9 = new GradientDrawable();
            gradientDrawable9.setColor(Color.parseColor(j));
            gradientDrawable9.setCornerRadius(15);
            button7.setBackground(gradientDrawable9);
            button7.setTextColor(Color.parseColor(e));
            if (isPaused.get()) {
                button8.setText("恢复检测");
                GradientDrawable gradientDrawable10 = new GradientDrawable();
                gradientDrawable10.setColor(Color.parseColor(d));
                gradientDrawable10.setCornerRadius(15);
                button8.setBackground(gradientDrawable10);
                button8.setTextColor(Color.parseColor(e));
            } else {
                button8.setText("暂停停止");
                GradientDrawable gradientDrawable11 = new GradientDrawable();
                gradientDrawable11.setColor(Color.parseColor(h));
                gradientDrawable11.setCornerRadius(15);
                button8.setBackground(gradientDrawable11);
                button8.setTextColor(Color.parseColor(e));
            }
        }
        dialog.setContentView(linearLayout);
        Window window = dialog.getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (context.getResources().getConfiguration().orientation == 2) {
            ((ViewGroup.LayoutParams) attributes).width = (getScreenWidth(context) * 55) / 100;
        } else {
            ((ViewGroup.LayoutParams) attributes).width = (getScreenWidth(context) * 85) / 100;
        }
        ((ViewGroup.LayoutParams) attributes).height = -2;
        attributes.gravity = 17;
        window.setAttributes(attributes);
        dialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: zy.100000011
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                zy.isMainDialogOpen = false;
                zy.mainDialog = (Dialog) null;
            }
        });
        mainDialog = dialog;
        isMainDialogOpen = true;
        dialog.show();
    }

    static class ReceiveTask implements Runnable {
        private Socket mSocket;
        private String saveDirName = "";
        private String fileName = "";

        public ReceiveTask(Socket socket) {
            this.mSocket = socket;
        }

        /* JADX WARN: Code duplicated, block: B:54:0x0244 A[Catch: Exception -> 0x0261, TryCatch #4 {Exception -> 0x0261, blocks: (B:51:0x023d, B:54:0x0244, B:55:0x0249, B:57:0x0253), top: B:70:0x023d }] */
        /* JADX WARN: Code duplicated, block: B:57:0x0253 A[Catch: Exception -> 0x0261, TRY_LEAVE, TryCatch #4 {Exception -> 0x0261, blocks: (B:51:0x023d, B:54:0x0244, B:55:0x0249, B:57:0x0253), top: B:70:0x023d }] */
        @Override // java.lang.Runnable
        public void run() {
            InputStream inputStream = (InputStream) null;
            OutputStream outputStream = (OutputStream) null;
            try {
                try {
                    inputStream = this.mSocket.getInputStream();
                    outputStream = this.mSocket.getOutputStream();
                    byte[] bArr = new byte[2048];
                    String[] strArrSplit = new String(bArr, 0, inputStream.read(bArr)).trim().split("\\|");
                    if (strArrSplit.length >= 2) {
                        this.saveDirName = strArrSplit[0];
                        this.fileName = strArrSplit[1];
                        File file = new File(zy.receiveBaseDir(), this.saveDirName);
                        if (!file.exists()) {
                            file.mkdirs();
                        }
                        File file2 = new File(file, this.fileName);
                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                        long jAvailable = inputStream.available();
                        long j = 0;
                        byte[] bArr2 = new byte[8192];
                        String str = this.fileName;
                        zy.mainHandler.post(new Runnable() { // from class: zy.ReceiveTask.100000004
                            private final String val$fName;

                            {
                                this.val$fName = str;
                            }

                            @Override // java.lang.Runnable
                            public void run() {
                                zy.showReceiveProgress(this.val$fName, "0%");
                            }
                        });
                        while (true) {
                            int i = inputStream.read(bArr2);
                            if (i == -1) {
                                break;
                            }
                            fileOutputStream.write(bArr2, 0, i);
                            j += (long) i;
                            final String percentText = zy.percentFormat.format(jAvailable <= ((long) 0) ? 0 : (j / jAvailable) * 100);
                            zy.mainHandler.post(new Runnable() { // from class: zy.ReceiveTask.100000005
                                private final String val$perStr;

                                {
                                    this.val$perStr = percentText;
                                }

                                @Override // java.lang.Runnable
                                public void run() {
                                    zy.showReceiveProgress(ReceiveTask.this.fileName, this.val$perStr);
                                }
                            });
                        }
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        zy.mainHandler.post(new Runnable() { // from class: zy.ReceiveTask.100000006
                            private final String val$fName;
                            private final File val$finalFile;

                            {
                                this.val$fName = str;
                                this.val$finalFile = file2;
                            }

                            @Override // java.lang.Runnable
                            public void run() {
                                Toast.makeText(zy.appContext, new StringBuffer().append(this.val$fName).append("接收完成").toString(), 0).show();
                                if (this.val$fName.toLowerCase().endsWith(".apk")) {
                                    zy.installReceivedApk(this.val$finalFile);
                                }
                            }
                        });
                        outputStream.write("HTTP/1.1 200 OK\r\nContent-Type:text/plain;charset=utf-8\r\n\r\n上传成功".getBytes("UTF-8"));
                    } else {
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Exception e) {
                                return;
                            }
                        }
                        if (outputStream != null) {
                            outputStream.close();
                        }
                        if (this.mSocket != null) {
                            this.mSocket.close();
                            return;
                        }
                        return;
                    }
                } catch (Throwable th) {
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                            if (outputStream != null) {
                                outputStream.close();
                            }
                            if (this.mSocket != null) {
                                this.mSocket.close();
                            }
                        } catch (Exception e2) {
                            throw th;
                        }
                    } else {
                        if (outputStream != null) {
                            outputStream.close();
                        }
                        if (this.mSocket != null) {
                            this.mSocket.close();
                        }
                    }
                    throw th;
                }
            } catch (Exception e3) {
            }
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Exception e4) {
                    return;
                }
            }
            if (outputStream != null) {
                try { outputStream.close(); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
            }
            if (this.mSocket != null) {
                try { this.mSocket.close(); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
            }
        }
    }

    private static class HttpFileServer {
        private ReceiveCallback callback;
        private int port;
        private String rootDir;
        private ServerSocket serverSocket;
        private boolean isRunning = false;
        private ExecutorService threadPool = Executors.newCachedThreadPool();

        public HttpFileServer(String str, int i, ReceiveCallback receiveCallback) {
            this.rootDir = str;
            this.port = i;
            this.callback = receiveCallback;
        }

        public void start() {
            if (!this.isRunning) {
                this.isRunning = true;
                new Thread(new Runnable() { // from class: zy.HttpFileServer.100000006
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            HttpFileServer.this.serverSocket = new ServerSocket(HttpFileServer.this.port);
                            while (HttpFileServer.this.isRunning) {
                                HttpFileServer.this.threadPool.execute(new ClientTask(HttpFileServer.this, HttpFileServer.this.serverSocket.accept()));
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }).start();
            }
        }

        /* JADX INFO: renamed from: zy$HttpFileServer$100000004, reason: invalid class name */
        class AnonymousClass100000004 implements Runnable {
            private final HttpFileServer this$0;

            AnonymousClass100000004(HttpFileServer httpFileServer) {
                this.this$0 = httpFileServer;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    this.this$0.serverSocket = new ServerSocket(this.this$0.port);
                    while (this.this$0.isRunning) {
                        this.this$0.threadPool.execute(new ClientTask(this.this$0, this.this$0.serverSocket.accept()));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        public void stop() {
            this.isRunning = false;
            try {
                if (this.serverSocket != null) {
                    this.serverSocket.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            this.threadPool.shutdownNow();
        }

        private class ClientTask implements Runnable {
            private Socket socket;
            private final HttpFileServer this$0;

            public ClientTask(HttpFileServer httpFileServer, Socket socket) {
                this.this$0 = httpFileServer;
                this.socket = socket;
            }

            /* JADX WARN: Code duplicated, block: B:60:0x0302 A[Catch: Exception -> 0x031f, TryCatch #1 {Exception -> 0x031f, blocks: (B:57:0x02fb, B:60:0x0302, B:61:0x0307, B:63:0x0311), top: B:72:0x02fb }] */
            /* JADX WARN: Code duplicated, block: B:63:0x0311 A[Catch: Exception -> 0x031f, TRY_LEAVE, TryCatch #1 {Exception -> 0x031f, blocks: (B:57:0x02fb, B:60:0x0302, B:61:0x0307, B:63:0x0311), top: B:72:0x02fb }] */
            @Override // java.lang.Runnable
            public void run() {
                InputStream inputStream = (InputStream) null;
                OutputStream outputStream = (OutputStream) null;
                try {
                    try {
                        inputStream = this.socket.getInputStream();
                        outputStream = this.socket.getOutputStream();
                        byte[] bArr = new byte[2048];
                        String[] strArrSplit = new String(bArr, 0, inputStream.read(bArr)).trim().split("\\|");
                        if (strArrSplit.length < 2) {
                            String string = "<html><body><h3>请选择保存目录</h3><select id='dirSel'>";
                            for (String str : zy.receiveDirNames()) {
                                string = new StringBuffer().append(string).append(new StringBuffer().append(new StringBuffer().append("<option>").append(str).toString()).append("</option>").toString()).toString();
                            }
                            String string2 = new StringBuffer().append(string).append("</select><br><br><input type='file' multiple id='fileInput'><button onclick='sendFile()'>确认传输</button><div id='msg'></div><script>async function sendFile(){let sel=document.getElementById('dirSel').value;let fs=document.getElementById('fileInput').files;document.getElementById('msg').innerText='选中'+fs.length+'个文件';for(let i=0;i<fs.length;i++){let f=fs[i];let buf=await f.arrayBuffer();let head=sel+'|'+f.name;await fetch(location.origin,{method:'POST',body:head+buf});document.getElementById('msg').innerText=f.name+'上传完毕';}}</script></body></html>").toString();
                            outputStream.write(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("HTTP/1.1 200 OK\r\nContent-Type:text/html;charset=utf-8\r\nContent-Length:").append(string2.getBytes().length).toString()).append("\r\n\r\n").toString()).append(string2).toString().getBytes("UTF-8"));
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (Exception e) {
                                    return;
                                }
                            }
                            if (outputStream != null) {
                                outputStream.close();
                            }
                            if (this.socket != null) {
                                this.socket.close();
                                return;
                            }
                            return;
                        }
                        String str2 = strArrSplit[0];
                        String str3 = strArrSplit[1];
                        File file = new File(this.this$0.rootDir, str2);
                        if (!file.exists()) {
                            file.mkdirs();
                        }
                        File file2 = new File(file, str3);
                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                        long jAvailable = inputStream.available();
                        long j = 0;
                        byte[] bArr2 = new byte[8192];
                        zy.showReceiveProgress(str3, "0%");
                        while (true) {
                            int i = inputStream.read(bArr2);
                            if (i <= 0) {
                                break;
                            }
                            fileOutputStream.write(bArr2, 0, i);
                            j += (long) i;
                            zy.showReceiveProgress(str3, zy.percentFormat.format(jAvailable <= ((long) 0) ? 0 : (j / jAvailable) * 100));
                        }
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        zy.mainHandler.post(new Runnable() { // from class: zy.HttpFileServer.ClientTask.100000007
                            private final File val$finalApk;

                            {
                                this.val$finalApk = file2;
                            }

                            @Override // java.lang.Runnable
                            public void run() {
                                Toast.makeText(zy.appContext, new StringBuffer().append(this.val$finalApk.getName()).append("接收完成").toString(), 0).show();
                                if (!this.val$finalApk.getName().toLowerCase().endsWith(".apk") || HttpFileServer.this.callback == null) {
                                    return;
                                }
                                HttpFileServer.this.callback.onReceiveApk(zy.appContext, this.val$finalApk);
                            }
                        });
                        outputStream.write("HTTP/1.1 200 OK\r\nContent-Type:text/plain;charset=utf-8\r\n\r\n上传成功".getBytes("UTF-8"));
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Exception e2) {
                                return;
                            }
                        }
                        if (outputStream != null) {
                            outputStream.close();
                        }
                        if (this.socket != null) {
                            this.socket.close();
                        }
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                } catch (Throwable th) {
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                            if (outputStream != null) {
                                outputStream.close();
                            }
                            if (this.socket != null) {
                                this.socket.close();
                            }
                        } catch (Exception e4) {
                            throw th;
                        }
                    } else {
                        if (outputStream != null) {
                            try { outputStream.close(); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
                        }
                        if (this.socket != null) {
                            try { this.socket.close(); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
                        }
                    }
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void showFileSelectDialog(Context context) {
        Dialog dialog = new Dialog(context);
        dialog.requestWindowFeature(1);
        dialog.setCancelable(true);
        dialog.setCanceledOnTouchOutside(true);
        String string = context.getSharedPreferences("file_home", 0).getString("save_dir_path", Environment.getExternalStorageDirectory().getAbsolutePath());
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(30, 20, 30, 20);
        linearLayout.setBackgroundColor(Color.parseColor(p));
        TextView textView = new TextView(context);
        textView.setText(new StringBuffer().append("当前目录：").append(string).toString());
        textView.setTextSize(14);
        linearLayout.addView(textView);
        ScrollView scrollView2 = new ScrollView(context);
        textView.setTextColor(Color.parseColor(g));
        scrollView2.setLayoutParams(new LinearLayout.LayoutParams(-1, 0, 1.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        scrollView2.addView(linearLayout2);
        linearLayout.addView(scrollView2);
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(0);
        linearLayout3.setPadding(0, 20, 0, 0);
        linearLayout3.setWeightSum(3);
        Button button = new Button(context);
        button.setText("设为首页");
        button.setTextColor(Color.parseColor(e));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, 80, 1.0f);
        layoutParams.setMargins(10, 0, 10, 0);
        button.setLayoutParams(layoutParams);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(20);
        gradientDrawable.setColor(Color.parseColor(f));
        button.setBackgroundDrawable(gradientDrawable);
        button.setPadding(0, 0, 0, 0);
        button.setClickable(true);
        button.setFocusable(false);
        button.setOnClickListener(new View.OnClickListener() { // from class: zy.100000012
            private final Context val$ctx;

            {
                this.val$ctx = context;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (zy.currentBrowseDir != null) {
                    this.val$ctx.getSharedPreferences("file_home", 0).edit().putString("save_dir_path", zy.currentBrowseDir.getAbsolutePath()).commit();
                    Toast.makeText(this.val$ctx, "已设为首页", 0).show();
                }
            }
        });
        linearLayout3.addView(button);
        Button button2 = new Button(context);
        button2.setText("返回上级");
        button2.setTextColor(Color.parseColor(e));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, 80, 1.0f);
        layoutParams2.setMargins(10, 0, 10, 0);
        button2.setLayoutParams(layoutParams2);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setCornerRadius(20);
        gradientDrawable2.setColor(Color.parseColor(f));
        button2.setBackgroundDrawable(gradientDrawable2);
        button2.setPadding(0, 0, 0, 0);
        button2.setClickable(true);
        button2.setFocusable(false);
        button2.setOnClickListener(new View.OnClickListener() { // from class: zy.100000013
            private final Context val$ctx;
            private final LinearLayout val$fileLin;
            private final TextView val$pathTv;

            {
                this.val$ctx = context;
                this.val$fileLin = linearLayout2;
                this.val$pathTv = textView;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                File parentFile;
                if (zy.currentBrowseDir != null && (parentFile = zy.currentBrowseDir.getParentFile()) != null) {
                    zy.currentBrowseDir = parentFile;
                    zy.refreshFileList(this.val$ctx, this.val$fileLin, this.val$pathTv);
                }
            }
        });
        linearLayout3.addView(button2);
        Button button3 = new Button(context);
        button3.setText("确认导入");
        button3.setTextColor(Color.parseColor(e));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, 80, 1.0f);
        layoutParams3.setMargins(10, 0, 10, 0);
        button3.setLayoutParams(layoutParams3);
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setCornerRadius(20);
        gradientDrawable3.setColor(Color.parseColor(j));
        button3.setBackgroundDrawable(gradientDrawable3);
        button3.setPadding(0, 0, 0, 0);
        button3.setClickable(true);
        button3.setFocusable(false);
        button3.setOnClickListener(new View.OnClickListener() { // from class: zy.100000014
            private final Context val$ctx;

            {
                this.val$ctx = context;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ArrayList<File> arrayList = new ArrayList();
                for (int i2 = 0; i2 < zy.checkBoxList.size(); i2++) {
                    if (((CheckBox) zy.checkBoxList.get(i2)).isChecked()) {
                        arrayList.add((File) zy.allFileList.get(i2));
                    }
                }
                if (arrayList.isEmpty()) {
                    Toast.makeText(this.val$ctx, "请选择文件", 0).show();
                    return;
                }
                File file = new File(zy.inDir);
                file.mkdirs();
                int i3 = 0;
                for (File file2 : arrayList) {
                    try {
                        zy.copyFile(file2, new File(file, file2.getName()));
                        i3++;
                    } catch (Exception e2) {
                    }
                }
                Toast.makeText(this.val$ctx, new StringBuffer().append(new StringBuffer().append("成功导入").append(i3).toString()).append("个文件").toString(), 0).show();
                zy.initFileProgressUI(this.val$ctx);
            }
        });
        linearLayout3.addView(button3);
        linearLayout.addView(linearLayout3);
        dialog.setContentView(linearLayout);
        Window window = dialog.getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        ((ViewGroup.LayoutParams) attributes).width = (getScreenWidth(context) * 55) / 100;
        ((ViewGroup.LayoutParams) attributes).height = -2;
        attributes.gravity = 49;
        attributes.y = 20;
        window.setBackgroundDrawable(new ColorDrawable(-1));
        window.setFlags(0, 512);
        window.setAttributes(attributes);
        currentBrowseDir = new File(string);
        refreshFileList(context, linearLayout2, textView);
        dialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void refreshFileList(Context context, LinearLayout linearLayout, TextView textView) {
        linearLayout.removeAllViews();
        allFileList.clear();
        checkBoxList.clear();
        textView.setText(new StringBuffer().append("当前目录：").append(currentBrowseDir.getAbsolutePath()).toString());
        File[] fileArrListFiles = currentBrowseDir.listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            String name = file.getName();
            if (file.isDirectory() || name.endsWith(".txt") || name.endsWith(".m3u")) {
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(0);
                linearLayout2.setPadding(5, 10, 5, 10);
                CheckBox checkBox = new CheckBox(context);
                checkBox.setButtonTintList(ColorStateList.valueOf(Color.parseColor(b)));
                if (file.isDirectory()) {
                    checkBox.setEnabled(false);
                }
                linearLayout2.addView(checkBox);
                TextView textView2 = new TextView(context);
                textView2.setText(file.isDirectory() ? new StringBuffer().append("【文件夹】").append(name).toString() : name);
                textView2.setTextSize(15);
                linearLayout2.addView(textView2);
                textView2.setTextColor(Color.parseColor(g));
                linearLayout.addView(linearLayout2);
                allFileList.add(file);
                checkBoxList.add(checkBox);
                if (file.isDirectory()) {
                    linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: zy.100000015
                        private final Context val$ctx;
                        private final File val$dir;
                        private final LinearLayout val$layout;
                        private final TextView val$pathText;

                        {
                            this.val$dir = file;
                            this.val$ctx = context;
                            this.val$layout = linearLayout;
                            this.val$pathText = textView;
                        }

                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            zy.currentBrowseDir = this.val$dir;
                            zy.refreshFileList(this.val$ctx, this.val$layout, this.val$pathText);
                        }
                    });
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void copyFile(File file, File file2) throws Exception {
        FileInputStream fileInputStream = new FileInputStream(file);
        FileOutputStream fileOutputStream = new FileOutputStream(file2);
        byte[] bArr = new byte[1024];
        while (true) {
            int i2 = fileInputStream.read(bArr);
            if (i2 != -1) {
                fileOutputStream.write(bArr, 0, i2);
            } else {
                fileInputStream.close();
                fileOutputStream.close();
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void hideKeyboard(Context context, View view) {
        ((InputMethodManager) context.getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    private static int getScreenWidth(Context context) {
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void initFileProgressUI(Context context) {
        llProgressContainer.removeAllViews();
        fileItemList.clear();
        File file = new File(inDir);
        file.mkdirs();
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                String name = file2.getName();
                if ((name.endsWith(".txt") || name.endsWith(".m3u")) && !name.contains("$有效源")) {
                    String strReplace = name.replace(".txt", "").replace(".m3u", "");
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(1);
                    linearLayout.setPadding(5, 8, 5, 8);
                    TextView textView = new TextView(context);
                    textView.setText(strReplace);
                    textView.setTextSize(13);
                    ProgressBar progressBar = new ProgressBar(context, (AttributeSet) null, R.attr.progressBarStyleHorizontal);
                    progressBar.setMax(100);
                    int iIntValue = 0;
                    if (HISTORY_PROGRESS.containsKey(strReplace)) {
                        iIntValue = HISTORY_PROGRESS.get(strReplace).intValue();
                    }
                    progressBar.setProgress(iIntValue);
                    if (iIntValue >= 100) {
                        textView.setTextColor(Color.parseColor(m));
                    } else {
                        textView.setTextColor(Color.parseColor(l));
                    }
                    if (progressBar.getProgressDrawable() != null) {
                        if (iIntValue >= 100) {
                            progressBar.getProgressDrawable().mutate().setColorFilter(Color.parseColor(m), PorterDuff.Mode.SRC_IN);
                        } else {
                            progressBar.getProgressDrawable().mutate().setColorFilter(Color.parseColor(l), PorterDuff.Mode.SRC_IN);
                        }
                    }
                    if (progressBar.getBackground() != null) {
                        if (iIntValue >= 100) {
                            progressBar.getBackground().mutate().setColorFilter(Color.parseColor(m), PorterDuff.Mode.SRC_IN);
                        } else {
                            progressBar.getBackground().mutate().setColorFilter(Color.parseColor(l), PorterDuff.Mode.SRC_IN);
                        }
                    }
                    progressBar.setLayoutParams(new LinearLayout.LayoutParams(-1, 30));
                    TextView textView2 = new TextView(context);
                    textView2.setTextColor(Color.parseColor(g));
                    textView2.setText(new StringBuffer().append(iIntValue).append("%").toString());
                    textView2.setTextSize(12);
                    textView2.setGravity(5);
                    if (iIntValue >= 100) {
                        textView2.setTextColor(Color.parseColor(m));
                    } else {
                        textView2.setTextColor(Color.parseColor(l));
                    }
                    linearLayout.addView(textView);
                    linearLayout.addView(progressBar);
                    linearLayout.addView(textView2);
                    FileProgressItem fileProgressItem = new FileProgressItem();
                    fileProgressItem.fileNameShow = strReplace;
                    fileProgressItem.targetFile = file2;
                    fileProgressItem.itemView = linearLayout;
                    fileProgressItem.progressBar = progressBar;
                    fileProgressItem.tvPercent = textView2;
                    fileProgressItem.tvName = textView;
                    fileProgressItem.totalLines = countFileLines(file2);
                    fileProgressItem.progress = iIntValue;
                    fileProgressItem.processedLines = (int) ((fileProgressItem.totalLines * iIntValue) / 100.0f);
                    if (iIntValue >= 100) {
                        fileProgressItem.isFinish = true;
                    }
                    fileItemList.add(fileProgressItem);
                    llProgressContainer.addView(linearLayout);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0095  */
    private static int countFileLines(File file) {
        int i2 = 0;
        BufferedReader bufferedReader = (BufferedReader) null;
        try {
            try {
                bufferedReader = new BufferedReader(new FileReader(file));
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    String strTrim = line.trim();
                    if (!strTrim.isEmpty() && !strTrim.startsWith("#genre#") && !strTrim.startsWith("#group#")) {
                        i2++;
                    }
                }
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (Exception e3) {
                    }
                }
                return i2 > 0 ? i2 : 1;
            } catch (Throwable th) {
                if (bufferedReader != null) {
                    bufferedReader.close();
                }
                throw th;
            }
        } catch (Exception e4) {
            if (bufferedReader != null) {
                try {
                    bufferedReader.close();
                } catch (Exception e5) {
                }
            }
            return 1;
        }
    }

    private static void updateSingleFileProgress(Context context, int i2, int i3) {
        new Handler(context.getMainLooper()).post(new Runnable() { // from class: zy.100000016
            private final int val$percent;
            private final int val$position;

            {
                this.val$position = i2;
                this.val$percent = i3;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.val$position >= 0 && this.val$position < zy.fileItemList.size()) {
                    FileProgressItem fileProgressItem = (FileProgressItem) zy.fileItemList.get(this.val$position);
                    if (!fileProgressItem.isFinish) {
                        fileProgressItem.progress = this.val$percent;
                        zy.HISTORY_PROGRESS.put(fileProgressItem.fileNameShow, new Integer(this.val$percent));
                        fileProgressItem.progressBar.setProgress(this.val$percent);
                        fileProgressItem.tvPercent.setText(new StringBuffer().append(this.val$percent).append("%").toString());
                        if (this.val$percent >= 100) {
                            fileProgressItem.isFinish = true;
                            fileProgressItem.tvName.setTextColor(Color.parseColor(zy.m));
                            fileProgressItem.tvPercent.setTextColor(Color.parseColor(zy.m));
                            if (fileProgressItem.progressBar.getProgressDrawable() != null) {
                                fileProgressItem.progressBar.getProgressDrawable().mutate().setColorFilter(Color.parseColor(zy.m), PorterDuff.Mode.SRC_IN);
                            }
                            if (fileProgressItem.progressBar.getBackground() != null) {
                                fileProgressItem.progressBar.getBackground().mutate().setColorFilter(Color.parseColor(zy.m), PorterDuff.Mode.SRC_IN);
                                return;
                            }
                            return;
                        }
                        fileProgressItem.tvName.setTextColor(Color.parseColor(zy.l));
                        fileProgressItem.tvPercent.setTextColor(Color.parseColor(zy.l));
                        if (fileProgressItem.progressBar.getProgressDrawable() != null) {
                            fileProgressItem.progressBar.getProgressDrawable().mutate().setColorFilter(Color.parseColor(zy.l), PorterDuff.Mode.SRC_IN);
                        }
                        if (fileProgressItem.progressBar.getBackground() != null) {
                            fileProgressItem.progressBar.getBackground().mutate().setColorFilter(Color.parseColor(zy.l), PorterDuff.Mode.SRC_IN);
                        }
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void appendLog(Context context, String str) {
        logCache.append(str).append("\n");
        new Handler(context.getMainLooper()).post(new Runnable() { // from class: zy.100000017
            @Override // java.lang.Runnable
            public void run() {
                if (zy.tvLog != null) {
                    zy.tvLog.setText(zy.logCache.toString());
                    zy.scrollView.fullScroll(130);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void speakText(String str) {
        if (tts != null) {
            tts.speak(str, 0, (HashMap) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void closeCurrentFile() {
        try {
            if (currentFw != null) {
                currentFw.flush();
                currentFw.close();
                currentFw = (FileWriter) null;
            }
        } catch (Exception e2) {
        }
    }

    private static synchronized void writeRealTime(String str) {
        try {
            if (currentFw != null) {
                currentFw.write(new StringBuffer().append(str).append("\n").toString());
                currentFw.flush();
            }
        } catch (Exception e2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void startCheckTask(Context context) {
        isRunning = true;
        pool = Executors.newFixedThreadPool(currentThreadNum);
        new Thread(new Runnable() { // from class: zy.100000018
            private final Context val$ctx;

            {
                this.val$ctx = context;
            }

            @Override // java.lang.Runnable
            public void run() {
                zy.appendLog(this.val$ctx, new StringBuffer().append(new StringBuffer().append("开始检测直播源 超时：").append(zy.currentTimeoutSec).toString()).append("秒").toString());
                zy.checkAll(this.val$ctx);
                zy.closeCurrentFile();
                zy.appendLog(this.val$ctx, "所有文件检测完成！");
                zy.speakText("检测完毕，请查看");
                zy.isRunning = false;
                zy.isPaused.set(false);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void checkAll(Context context) {
        File file = new File(inDir);
        file.mkdirs();
        new File(outDir).mkdirs();
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            while (isPaused.get()) {
                try {
                    TimeUnit.MILLISECONDS.sleep(200);
                } catch (InterruptedException e2) {
                }
            }
            if (!isRunning) {
                return;
            }
            String name = file2.getName();
            if (!name.contains("$有效源")) {
                int i2 = -1;
                for (int i3 = 0; i3 < fileItemList.size(); i3++) {
                    if (fileItemList.get(i3).targetFile.getAbsolutePath().equals(file2.getAbsolutePath())) {
                        i2 = i3;
                        break;
                    }
                }
                if (name.endsWith(".txt")) {
                    sameLineSet = new HashSet();
                    appendLog(context, "——————————————");
                    appendLog(context, new StringBuffer().append("正在检测：").append(name).toString());
                    processFile(context, file2, i2);
                    appendLog(context, new StringBuffer().append("完成：").append(name).toString());
                    appendLog(context, "——————————————");
                    closeCurrentFile();
                } else if (name.endsWith(".m3u")) {
                    sameLineSet = new HashSet();
                    appendLog(context, "——————————————");
                    appendLog(context, new StringBuffer().append("正在检测M3U：").append(name).toString());
                    processM3UFile(context, file2, i2);
                    appendLog(context, new StringBuffer().append("完成：").append(name).toString());
                    appendLog(context, "——————————————");
                    closeCurrentFile();
                }
            }
        }
    }

    private static void processFile(Context context, File file, int i2) {
        if (isRunning) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
                currentOutFile = new File(outDir, file.getName().replace(".txt", "$有效源.txt"));
                currentFw = new FileWriter(currentOutFile, false);
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null || !isRunning) {
                        break;
                    }
                    while (isPaused.get()) {
                        try {
                            TimeUnit.MILLISECONDS.sleep(200);
                        } catch (InterruptedException e2) {
                        }
                    }
                    String strTrim = line.trim();
                    if (!strTrim.isEmpty()) {
                        if (strTrim.contains("#genre#") || strTrim.contains("#group#")) {
                            writeRealTime(strTrim);
                        } else if (sameLineSet.contains(strTrim)) {
                            appendLog(context, new StringBuffer().append("⚠️ 重复已过滤：").append(strTrim).toString());
                        } else {
                            sameLineSet.add(strTrim);
                            String strTrim2 = strTrim;
                            if (strTrim2.contains("$")) {
                                strTrim2 = strTrim2.split("\\$")[0].trim();
                            }
                            if (strTrim2.contains(",")) {
                                String[] strArrSplit = strTrim2.split(",", 2);
                                if (strArrSplit.length >= 2) {
                                    String strTrim3 = strArrSplit[0].trim();
                                    String strTrim4 = strArrSplit[1].trim();
                                    boolean zTestRtspRtmp = false;
                                    if (strTrim4.startsWith("http")) {
                                        zTestRtspRtmp = testHttp(strTrim4);
                                    } else if (strTrim4.startsWith("rtsp") || strTrim4.startsWith("rtmp")) {
                                        zTestRtspRtmp = testRtspRtmp(strTrim4);
                                    }
                                    if (zTestRtspRtmp) {
                                        writeRealTime(strTrim);
                                        appendLog(context, new StringBuffer().append("✅ 有效：").append(strTrim3).toString());
                                    } else {
                                        appendLog(context, new StringBuffer().append("❌ 无效：").append(strTrim3).toString());
                                    }
                                    if (i2 != -1 && i2 < fileItemList.size()) {
                                        FileProgressItem fileProgressItem = fileItemList.get(i2);
                                        fileProgressItem.processedLines++;
                                        updateSingleFileProgress(context, i2, (int) ((((double) fileProgressItem.processedLines) * 100.0d) / ((double) fileProgressItem.totalLines)));
                                    }
                                }
                            }
                        }
                    }
                }
                bufferedReader.close();
                if (i2 != -1 && i2 < fileItemList.size()) {
                    updateSingleFileProgress(context, i2, 100);
                }
            } catch (Exception e3) {
                appendLog(context, "❌ 文件处理异常");
            }
        }
    }

    private static void processM3UFile(Context context, File file, int i2) {
        if (isRunning) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
                currentOutFile = new File(outDir, file.getName().replace(".m3u", "$有效源.m3u"));
                currentFw = new FileWriter(currentOutFile, false);
                String str = (String) null;
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null || !isRunning) {
                        break;
                    }
                    while (isPaused.get()) {
                        try {
                            TimeUnit.MILLISECONDS.sleep(200);
                        } catch (InterruptedException e2) {
                        }
                    }
                    String strTrim = line.trim();
                    if (!strTrim.isEmpty()) {
                        if (strTrim.startsWith("#EXTM3U")) {
                            writeRealTime(strTrim);
                        } else if (strTrim.startsWith("#EXTINF")) {
                            str = strTrim;
                        } else if (strTrim.startsWith("#")) {
                            writeRealTime(strTrim);
                            str = (String) null;
                        } else if (strTrim.startsWith("http") || strTrim.startsWith("rtsp") || strTrim.startsWith("rtmp")) {
                            boolean zTestRtspRtmp = false;
                            if (strTrim.startsWith("http")) {
                                zTestRtspRtmp = testHttp(strTrim);
                            } else if (strTrim.startsWith("rtsp") || strTrim.startsWith("rtmp")) {
                                zTestRtspRtmp = testRtspRtmp(strTrim);
                            }
                            if (zTestRtspRtmp) {
                                if (str != null) {
                                    writeRealTime(str);
                                }
                                writeRealTime(strTrim);
                                appendLog(context, new StringBuffer().append("✅ M3U有效：").append(strTrim).toString());
                            } else {
                                appendLog(context, new StringBuffer().append("❌ M3U无效：").append(strTrim).toString());
                            }
                            str = (String) null;
                            if (i2 != -1 && i2 < fileItemList.size()) {
                                FileProgressItem fileProgressItem = fileItemList.get(i2);
                                fileProgressItem.processedLines++;
                                updateSingleFileProgress(context, i2, (int) ((((double) fileProgressItem.processedLines) * 100.0d) / ((double) fileProgressItem.totalLines)));
                            }
                        } else {
                            writeRealTime(strTrim);
                            str = (String) null;
                        }
                    }
                }
                bufferedReader.close();
                if (i2 != -1 && i2 < fileItemList.size()) {
                    updateSingleFileProgress(context, i2, 100);
                }
            } catch (Exception e3) {
                appendLog(context, "❌ M3U文件处理异常");
            }
        }
    }

    private static boolean testUrl(String str) {
        HttpURLConnection httpURLConnection = (HttpURLConnection) null;
        try {
            try {
                HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL(str).openConnection();
                httpURLConnection2.setRequestMethod("GET");
                httpURLConnection2.setConnectTimeout(currentTimeoutSec * 1000);
                httpURLConnection2.setReadTimeout(currentTimeoutSec * 1000);
                httpURLConnection2.setUseCaches(false);
                int responseCode = httpURLConnection2.getResponseCode();
                boolean z = responseCode >= 200 && responseCode < 406;
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                return z;
            } catch (Exception e2) {
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                return false;
            }
        } catch (Throwable th) {
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
            throw th;
        }
    }

    private static boolean testHttp(String str) {
        return testUrl(str);
    }

    private static boolean testRtspRtmp(String str) {
        String strSubstring;
        try {
            int i2 = 0;
            String str2 = "";
            if (str.startsWith("rtsp://")) {
                str2 = str.replace("rtsp://", "").split(ServiceReference.DELIMITER)[0];
            } else if (str.startsWith("rtmp://")) {
                str2 = str.replace("rtmp://", "").split(ServiceReference.DELIMITER)[0];
            }
            if (str2.startsWith("[")) {
                int iIndexOf = str2.indexOf("]");
                if (iIndexOf == -1) {
                    return false;
                }
                strSubstring = str2.substring(1, iIndexOf);
                String strSubstring2 = str2.substring(iIndexOf + 1);
                if (strSubstring2.startsWith(":")) {
                    i2 = Integer.parseInt(strSubstring2.substring(1));
                }
            } else {
                String[] strArrSplit = str2.split(":");
                strSubstring = strArrSplit[0];
                if (strArrSplit.length > 1) {
                    i2 = Integer.parseInt(strArrSplit[1]);
                }
            }
            if (str.startsWith("rtsp://") && i2 <= 0) {
                i2 = 554;
            }
            if (str.startsWith("rtmp://") && i2 <= 0) {
                i2 = 1935;
            }
            if (strSubstring.isEmpty() || i2 == 0) {
                return false;
            }
            Socket socket = new Socket();
            socket.connect(new InetSocketAddress(strSubstring, i2), currentTimeoutSec * 1000);
            socket.close();
            return true;
        } catch (Exception e2) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void showDeleteFileDialog(Context context) {
        Dialog dialog = new Dialog(context);
        dialog.requestWindowFeature(1);
        dialog.setCancelable(true);
        dialog.setCanceledOnTouchOutside(true);
        delBrowseDir = new File(inDir);
        if (!delBrowseDir.exists()) {
            delBrowseDir.mkdirs();
        }
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(30, 20, 30, 20);
        linearLayout.setBackgroundColor(Color.parseColor(p));
        TextView textView = new TextView(context);
        textView.setText(new StringBuffer().append("当前目录：").append(delBrowseDir.getAbsolutePath()).toString());
        textView.setTextSize(14);
        linearLayout.addView(textView);
        textView.setTextColor(Color.parseColor(g));
        ScrollView scrollView2 = new ScrollView(context);
        scrollView2.setLayoutParams(new LinearLayout.LayoutParams(-1, 0, 1.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        scrollView2.addView(linearLayout2);
        linearLayout.addView(scrollView2);
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(0);
        linearLayout3.setPadding(0, 20, 0, 0);
        linearLayout3.setWeightSum(2);
        Button button = new Button(context);
        button.setText("取消");
        button.setTextColor(Color.parseColor(e));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, 80, 1.0f);
        layoutParams.setMargins(10, 0, 10, 0);
        button.setLayoutParams(layoutParams);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor(f));
        gradientDrawable.setCornerRadius(20);
        button.setBackgroundDrawable(gradientDrawable);
        button.setPadding(0, 0, 0, 0);
        button.setClickable(true);
        button.setFocusable(false);
        button.setOnClickListener(new View.OnClickListener() { // from class: zy.100000019
            private final Dialog val$delDialog;

            {
                this.val$delDialog = dialog;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.val$delDialog.dismiss();
            }
        });
        linearLayout3.addView(button);
        Button button2 = new Button(context);
        button2.setText("删除选中");
        button2.setTextColor(Color.parseColor(e));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, 80, 1.0f);
        layoutParams2.setMargins(10, 0, 10, 0);
        button2.setLayoutParams(layoutParams2);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(Color.parseColor(a));
        gradientDrawable2.setCornerRadius(20);
        button2.setBackgroundDrawable(gradientDrawable2);
        button2.setPadding(0, 0, 0, 0);
        button2.setClickable(true);
        button2.setFocusable(false);
        button2.setOnClickListener(new View.OnClickListener() { // from class: zy.100000022
            private final Context val$ctx;
            private final LinearLayout val$delFileLayout;
            private final TextView val$delPathTv;

            {
                this.val$ctx = context;
                this.val$delFileLayout = linearLayout2;
                this.val$delPathTv = textView;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                zy.delSelectFileList.clear();
                File[] fileArrListFiles = zy.delBrowseDir.listFiles();
                if (fileArrListFiles != null) {
                    for (int i2 = 0; i2 < zy.delCheckBoxList.size(); i2++) {
                        if (((CheckBox) zy.delCheckBoxList.get(i2)).isChecked()) {
                            zy.delSelectFileList.add(fileArrListFiles[i2]);
                        }
                    }
                    int size = zy.delSelectFileList.size();
                    if (size <= 0) {
                        Toast.makeText(this.val$ctx, "请先勾选要删除的文件", 0).show();
                        return;
                    }
                    Dialog dialog2 = new Dialog(this.val$ctx);
                    dialog2.requestWindowFeature(1);
                    dialog2.setCancelable(true);
                    dialog2.setCanceledOnTouchOutside(true);
                    LinearLayout linearLayout4 = new LinearLayout(this.val$ctx);
                    linearLayout4.setBackgroundColor(Color.parseColor(zy.p));
                    linearLayout4.setOrientation(1);
                    linearLayout4.setPadding(40, 30, 40, 30);
                    TextView textView2 = new TextView(this.val$ctx);
                    textView2.setText(new StringBuffer().append(new StringBuffer().append("是否删除选中 ").append(size).toString()).append(" 个文件？").toString());
                    textView2.setTextSize(17);
                    textView2.setGravity(17);
                    textView2.setTextColor(Color.parseColor(zy.g));
                    linearLayout4.addView(textView2);
                    LinearLayout linearLayout5 = new LinearLayout(this.val$ctx);
                    linearLayout5.setOrientation(0);
                    linearLayout5.setPadding(0, 25, 0, 0);
                    Button button3 = new Button(this.val$ctx);
                    button3.setText("取消");
                    GradientDrawable gradientDrawable3 = new GradientDrawable();
                    gradientDrawable3.setColor(Color.parseColor(zy.f));
                    gradientDrawable3.setCornerRadius(12);
                    button3.setBackground(gradientDrawable3);
                    button3.setTextColor(Color.parseColor(zy.e));
                    LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, -2, 1.0f);
                    layoutParams3.setMargins(5, 0, 5, 0);
                    button3.setLayoutParams(layoutParams3);
                    final Context context2 = this.val$ctx;
                    final LinearLayout fileLayout = this.val$delFileLayout;
                    final TextView pathTextView = this.val$delPathTv;
                    button3.setOnClickListener(new View.OnClickListener() { // from class: zy.100000022.100000020
                        private final Dialog val$tipDialog;

                        {
                            this.val$tipDialog = dialog2;
                        }

                        @Override // android.view.View.OnClickListener
                        public void onClick(View view2) {
                            this.val$tipDialog.dismiss();
                        }
                    });
                    linearLayout5.addView(button3);
                    Button button4 = new Button(this.val$ctx);
                    button4.setText("删除");
                    GradientDrawable gradientDrawable4 = new GradientDrawable();
                    gradientDrawable4.setColor(Color.parseColor(zy.a));
                    gradientDrawable4.setCornerRadius(12);
                    button4.setBackground(gradientDrawable4);
                    button4.setTextColor(Color.parseColor(zy.e));
                    LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, -2, 1.0f);
                    layoutParams4.setMargins(5, 0, 5, 0);
                    button4.setLayoutParams(layoutParams4);
                    button4.setOnClickListener(new View.OnClickListener() { // from class: zy.100000022.100000021
                        private final Context val$ctx;
                        private final LinearLayout val$delFileLayout;
                        private final TextView val$delPathTv;
                        private final Dialog val$tipDialog;

                        {
                            this.val$ctx = context2;
                            this.val$tipDialog = dialog2;
                            this.val$delFileLayout = fileLayout;
                            this.val$delPathTv = pathTextView;
                        }

                        @Override // android.view.View.OnClickListener
                        public void onClick(View view2) {
                            int i3 = 0;
                            for (File file : zy.delSelectFileList) {
                                if (file.exists() && file.delete()) {
                                    i3++;
                                }
                            }
                            Toast.makeText(this.val$ctx, new StringBuffer().append(new StringBuffer().append("成功删除 ").append(i3).toString()).append(" 个文件").toString(), 0).show();
                            this.val$tipDialog.dismiss();
                            zy.refreshDelFileList(this.val$ctx, this.val$delFileLayout, this.val$delPathTv);
                            zy.initFileProgressUI(this.val$ctx);
                        }
                    });
                    linearLayout5.addView(button4);
                    linearLayout4.addView(linearLayout5);
                    dialog2.setContentView(linearLayout4);
                    dialog2.show();
                }
            }
        });
        linearLayout3.addView(button2);
        linearLayout.addView(linearLayout3);
        dialog.setContentView(linearLayout);
        Window window = dialog.getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        ((ViewGroup.LayoutParams) attributes).width = (getScreenWidth(context) * 55) / 100;
        ((ViewGroup.LayoutParams) attributes).height = -2;
        attributes.gravity = 49;
        attributes.y = 20;
        window.setBackgroundDrawable(new ColorDrawable(Color.parseColor(p)));
        window.setFlags(0, 512);
        window.setAttributes(attributes);
        refreshDelFileList(context, linearLayout2, textView);
        dialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void refreshDelFileList(Context context, LinearLayout linearLayout, TextView textView) {
        linearLayout.removeAllViews();
        delCheckBoxList.clear();
        if (delBrowseDir == null) {
            return;
        }
        textView.setText(new StringBuffer().append("当前目录：").append(delBrowseDir.getAbsolutePath()).toString());
        File[] fileArrListFiles = delBrowseDir.listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            String name = file.getName();
            if (name.endsWith(".txt") || name.endsWith(".m3u")) {
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(0);
                linearLayout2.setPadding(5, 10, 5, 10);
                CheckBox checkBox = new CheckBox(context);
                checkBox.setButtonTintList(ColorStateList.valueOf(Color.parseColor(b)));
                linearLayout2.addView(checkBox);
                delCheckBoxList.add(checkBox);
                TextView textView2 = new TextView(context);
                textView2.setText(name);
                textView2.setTextSize(15);
                linearLayout2.addView(textView2);
                textView2.setTextColor(Color.parseColor(g));
                linearLayout.addView(linearLayout2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void showDeleteInnerDialog(Context context) {
        Dialog dialog = new Dialog(context);
        dialog.requestWindowFeature(1);
        dialog.setCancelable(true);
        dialog.setCanceledOnTouchOutside(true);
        innerBrowseDir = new File(outDir);
        if (!innerBrowseDir.exists()) {
            innerBrowseDir.mkdirs();
        }
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(30, 20, 30, 20);
        linearLayout.setBackgroundColor(Color.parseColor(p));
        TextView textView = new TextView(context);
        textView.setText(new StringBuffer().append("当前目录：").append(innerBrowseDir.getAbsolutePath()).toString());
        textView.setTextSize(14);
        linearLayout.addView(textView);
        textView.setTextColor(Color.parseColor(g));
        ScrollView scrollView2 = new ScrollView(context);
        scrollView2.setLayoutParams(new LinearLayout.LayoutParams(-1, 0, 1.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        scrollView2.addView(linearLayout2);
        linearLayout.addView(scrollView2);
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(0);
        linearLayout3.setPadding(0, 20, 0, 0);
        linearLayout3.setWeightSum(2);
        Button button = new Button(context);
        button.setText("取消");
        button.setTextColor(Color.parseColor(e));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, 80, 1.0f);
        layoutParams.setMargins(10, 0, 10, 0);
        button.setLayoutParams(layoutParams);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor(f));
        gradientDrawable.setCornerRadius(20);
        button.setBackgroundDrawable(gradientDrawable);
        button.setPadding(0, 0, 0, 0);
        button.setClickable(true);
        button.setFocusable(false);
        button.setOnClickListener(new View.OnClickListener() { // from class: zy.100000023
            private final Dialog val$innerDialog;

            {
                this.val$innerDialog = dialog;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.val$innerDialog.dismiss();
            }
        });
        linearLayout3.addView(button);
        Button button2 = new Button(context);
        button2.setText("删除选中");
        button2.setTextColor(Color.parseColor(e));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, 80, 1.0f);
        layoutParams2.setMargins(10, 0, 10, 0);
        button2.setLayoutParams(layoutParams2);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(Color.parseColor(a));
        gradientDrawable2.setCornerRadius(20);
        button2.setBackgroundDrawable(gradientDrawable2);
        button2.setPadding(0, 0, 0, 0);
        button2.setClickable(true);
        button2.setFocusable(false);
        button2.setOnClickListener(new View.OnClickListener() { // from class: zy.100000028
            private final Context val$ctx;
            private final LinearLayout val$innerFileLayout;
            private final TextView val$innerPathTv;

            {
                this.val$ctx = context;
                this.val$innerFileLayout = linearLayout2;
                this.val$innerPathTv = textView;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                zy.innerSelectFileList.clear();
                File[] fileArrListFiles = zy.innerBrowseDir.listFiles();
                if (fileArrListFiles != null) {
                    for (int i2 = 0; i2 < zy.innerCheckBoxList.size(); i2++) {
                        if (((CheckBox) zy.innerCheckBoxList.get(i2)).isChecked()) {
                            zy.innerSelectFileList.add(fileArrListFiles[i2]);
                        }
                    }
                    int size = zy.innerSelectFileList.size();
                    if (size <= 0) {
                        Toast.makeText(this.val$ctx, "请先勾选要删除的文件", 0).show();
                        return;
                    }
                    Dialog dialog2 = new Dialog(this.val$ctx);
                    dialog2.requestWindowFeature(1);
                    dialog2.setCancelable(true);
                    dialog2.setCanceledOnTouchOutside(true);
                    LinearLayout linearLayout4 = new LinearLayout(this.val$ctx);
                    linearLayout4.setOrientation(1);
                    linearLayout4.setPadding(40, 30, 40, 30);
                    linearLayout4.setBackgroundColor(Color.parseColor(zy.p));
                    TextView textView2 = new TextView(this.val$ctx);
                    textView2.setText(new StringBuffer().append(new StringBuffer().append("是否删除选中 ").append(size).toString()).append(" 个文件？").toString());
                    textView2.setTextSize(17);
                    textView2.setGravity(17);
                    linearLayout4.addView(textView2);
                    textView2.setTextColor(Color.parseColor(zy.g));
                    LinearLayout linearLayout5 = new LinearLayout(this.val$ctx);
                    linearLayout5.setOrientation(0);
                    linearLayout5.setPadding(0, 25, 0, 0);
                    Button button3 = new Button(this.val$ctx);
                    button3.setText("取消");
                    GradientDrawable gradientDrawable3 = new GradientDrawable();
                    gradientDrawable3.setColor(Color.parseColor(zy.f));
                    gradientDrawable3.setCornerRadius(12);
                    button3.setBackground(gradientDrawable3);
                    button3.setTextColor(Color.parseColor(zy.e));
                    LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, -2, 1.0f);
                    layoutParams3.setMargins(5, 0, 5, 0);
                    button3.setLayoutParams(layoutParams3);
                    final Context context2 = this.val$ctx;
                    final LinearLayout innerLayout = this.val$innerFileLayout;
                    final TextView innerPathTextView = this.val$innerPathTv;
                    button3.setOnClickListener(new View.OnClickListener() { // from class: zy.100000028.100000024
                        private final Dialog val$innerTipDialog;

                        {
                            this.val$innerTipDialog = dialog2;
                        }

                        @Override // android.view.View.OnClickListener
                        public void onClick(View view2) {
                            this.val$innerTipDialog.dismiss();
                        }
                    });
                    linearLayout5.addView(button3);
                    Button button4 = new Button(this.val$ctx);
                    button4.setText("删除");
                    GradientDrawable gradientDrawable4 = new GradientDrawable();
                    gradientDrawable4.setColor(Color.parseColor(zy.a));
                    gradientDrawable4.setCornerRadius(12);
                    button4.setBackground(gradientDrawable4);
                    button4.setTextColor(Color.parseColor(zy.e));
                    LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, -2, 1.0f);
                    layoutParams4.setMargins(5, 0, 5, 0);
                    button4.setLayoutParams(layoutParams4);
                    button4.setOnClickListener(new View.OnClickListener() { // from class: zy.100000028.100000027
                        private final Context val$ctx;
                        private final LinearLayout val$innerFileLayout;
                        private final TextView val$innerPathTv;
                        private final Dialog val$innerTipDialog;

                        {
                            this.val$ctx = context2;
                            this.val$innerTipDialog = dialog2;
                            this.val$innerFileLayout = innerLayout;
                            this.val$innerPathTv = innerPathTextView;
                        }

                        @Override // android.view.View.OnClickListener
                        public void onClick(View view2) {
                            Dialog dialog3 = new Dialog(this.val$ctx);
                            dialog3.requestWindowFeature(1);
                            dialog3.setCanceledOnTouchOutside(false);
                            LinearLayout linearLayout6 = new LinearLayout(this.val$ctx);
                            linearLayout6.setOrientation(1);
                            linearLayout6.setPadding(35, 30, 35, 30);
                            linearLayout6.setBackgroundColor(Color.parseColor(zy.p));
                            TextView textView3 = new TextView(this.val$ctx);
                            textView3.setText("请点击2次确认删除");
                            textView3.setTextSize(16);
                            textView3.setGravity(17);
                            linearLayout6.addView(textView3);
                            textView3.setTextColor(Color.parseColor(zy.g));
                            LinearLayout linearLayout7 = new LinearLayout(this.val$ctx);
                            linearLayout7.setOrientation(0);
                            linearLayout7.setPadding(0, 20, 0, 0);
                            linearLayout7.setWeightSum(2);
                            Button button5 = new Button(this.val$ctx);
                            button5.setText("取消");
                            GradientDrawable gradientDrawable5 = new GradientDrawable();
                            gradientDrawable5.setColor(Color.parseColor(zy.f));
                            gradientDrawable5.setCornerRadius(12);
                            button5.setBackground(gradientDrawable5);
                            button5.setTextColor(Color.parseColor(zy.e));
                            LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(0, 95, 1.0f);
                            layoutParams5.setMargins(5, 0, 5, 0);
                            button5.setLayoutParams(layoutParams5);
                            final Context context2 = this.val$ctx;
                            final LinearLayout innerLayout = this.val$innerFileLayout;
                            final TextView innerPathTextView = this.val$innerPathTv;
                            final Dialog tipDialog2 = this.val$innerTipDialog;
                            final int[] clickCounter = new int[1];
                            button5.setOnClickListener(new View.OnClickListener() { // from class: zy.100000028.100000027.100000025
                                private final Dialog val$pwdDialog;

                                {
                                    this.val$pwdDialog = dialog3;
                                }

                                @Override // android.view.View.OnClickListener
                                public void onClick(View view3) {
                                    this.val$pwdDialog.dismiss();
                                }
                            });
                            linearLayout7.addView(button5);
                            Button button6 = new Button(this.val$ctx);
                            button6.setText("确认删除");
                            GradientDrawable gradientDrawable6 = new GradientDrawable();
                            gradientDrawable6.setColor(Color.parseColor(zy.a));
                            gradientDrawable6.setCornerRadius(12);
                            button6.setBackground(gradientDrawable6);
                            button6.setTextColor(Color.parseColor(zy.e));
                            LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(0, 95, 1.0f);
                            layoutParams6.setMargins(5, 0, 5, 0);
                            button6.setLayoutParams(layoutParams6);
                            button6.setOnClickListener(new View.OnClickListener() { // from class: zy.100000028.100000027.100000026
                                private final int[] val$clickCount;
                                private final Context val$ctx;
                                private final LinearLayout val$innerFileLayout;
                                private final TextView val$innerPathTv;
                                private final Dialog val$innerTipDialog;
                                private final Dialog val$pwdDialog;
                                private final TextView val$pwdTip;

                                {
                                    this.val$clickCount = clickCounter;
                                    this.val$pwdDialog = dialog3;
                                    this.val$innerTipDialog = tipDialog2;
                                    this.val$ctx = context2;
                                    this.val$innerFileLayout = innerLayout;
                                    this.val$innerPathTv = innerPathTextView;
                                    this.val$pwdTip = textView3;
                                }

                                @Override // android.view.View.OnClickListener
                                public void onClick(View view3) {
                                    int[] iArr = this.val$clickCount;
                                    iArr[0] = iArr[0] + 1;
                                    if (this.val$clickCount[0] >= 2) {
                                        this.val$pwdDialog.dismiss();
                                        this.val$innerTipDialog.dismiss();
                                        int i3 = 0;
                                        for (File file : zy.innerSelectFileList) {
                                            if (file.exists() && file.delete()) {
                                                i3++;
                                            }
                                        }
                                        Toast.makeText(this.val$ctx, new StringBuffer().append(new StringBuffer().append("成功删除 ").append(i3).toString()).append(" 个文件").toString(), 0).show();
                                        zy.refreshInnerFileList(this.val$ctx, this.val$innerFileLayout, this.val$innerPathTv);
                                        return;
                                    }
                                    this.val$pwdTip.setText("再点击一次确认删除");
                                }
                            });
                            linearLayout7.addView(button6);
                            linearLayout6.addView(linearLayout7);
                            dialog3.setContentView(linearLayout6);
                            dialog3.show();
                        }
                    });
                    linearLayout5.addView(button4);
                    linearLayout4.addView(linearLayout5);
                    dialog2.setContentView(linearLayout4);
                    dialog2.show();
                }
            }
        });
        linearLayout3.addView(button2);
        linearLayout.addView(linearLayout3);
        dialog.setContentView(linearLayout);
        Window window = dialog.getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        ((ViewGroup.LayoutParams) attributes).width = (getScreenWidth(context) * 55) / 100;
        ((ViewGroup.LayoutParams) attributes).height = -2;
        attributes.gravity = 49;
        attributes.y = 20;
        window.setBackgroundDrawable(new ColorDrawable(Color.parseColor(p)));
        window.setFlags(0, 512);
        window.setAttributes(attributes);
        refreshInnerFileList(context, linearLayout2, textView);
        dialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void refreshInnerFileList(Context context, LinearLayout linearLayout, TextView textView) {
        linearLayout.removeAllViews();
        innerCheckBoxList.clear();
        if (innerBrowseDir == null) {
            return;
        }
        textView.setText(new StringBuffer().append("当前目录：").append(innerBrowseDir.getAbsolutePath()).toString());
        File[] fileArrListFiles = innerBrowseDir.listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            String name = file.getName();
            if (name.endsWith(".txt") || name.endsWith(".m3u")) {
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(0);
                linearLayout2.setPadding(5, 10, 5, 10);
                CheckBox checkBox = new CheckBox(context);
                checkBox.setButtonTintList(ColorStateList.valueOf(Color.parseColor(b)));
                linearLayout2.addView(checkBox);
                innerCheckBoxList.add(checkBox);
                TextView textView2 = new TextView(context);
                textView2.setText(name);
                textView2.setTextSize(15);
                linearLayout2.addView(textView2);
                textView2.setTextColor(Color.parseColor(g));
                linearLayout.addView(linearLayout2);
            }
        }
    }

    public static void r() {
        File file = new File(n);
        if (!file.exists()) {
            file.mkdirs();
        }
        if (!new File(o).exists()) {
            q();
        } else {
            s();
        }
    }

    public static void q() {
        try {
            FileWriter fileWriter = new FileWriter(o);
            fileWriter.write("界面背景=#1F1F23\r\n");
            fileWriter.write("页面背景=#1F1F23\r\n");
            fileWriter.write("按钮文字=#FFFFFF\r\n");
            fileWriter.write("文字颜色=#E8E8ED\r\n");
            fileWriter.write("文件按钮=#505056\r\n");
            fileWriter.write("确认按钮=#505056\r\n");
            fileWriter.write("检测按钮=#505056\r\n");
            fileWriter.write("恢复按钮=#505056\r\n");
            fileWriter.write("删除按钮=#505056\r\n");
            fileWriter.write("并发线程=#E8E8ED\r\n");
            fileWriter.write("超时秒速=#E8E8ED\r\n");
            fileWriter.write("进度色中=#E8E8ED\r\n");
            fileWriter.write("进度色完=#E8E8ED\r\n");
            fileWriter.write("复选框色=#E8E8ED\r\n");
            fileWriter.flush();
            fileWriter.close();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    public static void s() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(o));
            while (true) {
                String line = bufferedReader.readLine();
                if (line != null) {
                    if (line.startsWith("界面背景=")) {
                        i = line.split("=")[1];
                    }
                    if (line.startsWith("页面背景=")) {
                        p = line.split("=")[1];
                    }
                    if (line.startsWith("按钮文字=")) {
                        e = line.split("=")[1];
                    }
                    if (line.startsWith("文字颜色=")) {
                        g = line.split("=")[1];
                    }
                    if (line.startsWith("文件按钮=")) {
                        f = line.split("=")[1];
                    }
                    if (line.startsWith("确认按钮=")) {
                        j = line.split("=")[1];
                    }
                    if (line.startsWith("检测按钮=")) {
                        h = line.split("=")[1];
                    }
                    if (line.startsWith("恢复按钮=")) {
                        d = line.split("=")[1];
                    }
                    if (line.startsWith("删除按钮=")) {
                        a = line.split("=")[1];
                    }
                    if (line.startsWith("并发线程=")) {
                        c = line.split("=")[1];
                    }
                    if (line.startsWith("超时秒速=")) {
                        k = line.split("=")[1];
                    }
                    if (line.startsWith("进度色中=")) {
                        l = line.split("=")[1];
                    }
                    if (line.startsWith("进度色完=")) {
                        m = line.split("=")[1];
                    }
                    if (line.startsWith("复选框色=")) {
                        b = line.split("=")[1];
                    }
                } else {
                    bufferedReader.close();
                    return;
                }
            }
        } catch (Exception e2) {
            q();
        }
    }
}
