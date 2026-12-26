package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class spyp {
    private static String ROOT_DIR;
    private static RefreshCallBack mCallBack;

    public interface RefreshCallBack {
        void refresh();
    }

    private static String getAppName(Context context) {
        if (context == null) {
            return "酷9";
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            return packageManager.getApplicationLabel(packageManager.getApplicationInfo(context.getPackageName(), 0)).toString();
        } catch (Exception e) {
            return "酷9";
        }
    }

    private static void migrateOldFolder(Context context) {
        String appName = getAppName(context);
        if (!"酷9".equals(appName)) {
            File file = new File(new StringBuffer().append("/storage/emulated/0/").append("酷9").toString());
            File file2 = new File(new StringBuffer().append("/storage/emulated/0/").append(appName).toString());
            if (file.exists() && !file2.exists()) {
                file2.mkdirs();
                try {
                    copyDirectory(file, file2);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    private static void copyDirectory(File file, File file2) throws IOException {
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
                copyDirectory(file3, file4);
            } else {
                FileInputStream fileInputStream = new FileInputStream(file3);
                FileOutputStream fileOutputStream = new FileOutputStream(file4);
                byte[] bArr = new byte[4096];
                while (true) {
                    int i = fileInputStream.read(bArr);
                    if (i == -1) {
                        break;
                    } else {
                        fileOutputStream.write(bArr, 0, i);
                    }
                }
                fileInputStream.close();
                fileOutputStream.close();
            }
        }
    }

    public static void show(Context context) {
        show(context, (RefreshCallBack) null);
    }

    public static void show(Context context, RefreshCallBack refreshCallBack) {
        mCallBack = refreshCallBack;
        if (context != null) {
            migrateOldFolder(context);
            ROOT_DIR = new StringBuffer().append(new StringBuffer().append("/storage/emulated/0/").append(getAppName(context)).toString()).append("/localData/").toString();
            if (mCallBack != null) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: spyp.100000000
                    @Override // java.lang.Runnable
                    public void run() {
                        spyp.mCallBack.refresh();
                    }
                });
            }
            new Thread(new Runnable() { // from class: spyp.100000004
                @Override // java.lang.Runnable
                public void run() {
                    Process.setThreadPriority(-2);
                    File file = new File(new StringBuffer().append(spyp.ROOT_DIR).append("0#设备视频.txt").toString());
                    File parentFile = file.getParentFile();
                    if (!parentFile.exists()) {
                        parentFile.mkdirs();
                    }
                    HashSet hashSet = new HashSet();
                    HashSet hashSet2 = new HashSet();
                    HashSet hashSet3 = new HashSet();
                    StringBuilder sb = new StringBuilder(512);
                    sb.append("设备视频,#group#\n");
                    spyp.scanMp4(new File("/storage/emulated/0/"), sb, hashSet, hashSet2, hashSet3);
                    try {
                        FileWriter fileWriter = new FileWriter(file);
                        fileWriter.write(sb.toString());
                        fileWriter.flush();
                        fileWriter.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    new Thread(new Runnable(this) { // from class: spyp.100000004.100000002
                        private final AnonymousClass100000004 this$0;

                        {
                            this.this$0 = this;
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            Process.setThreadPriority(-2);
                            File file2 = new File(new StringBuffer().append(spyp.ROOT_DIR).append("1#设备音频.txt").toString());
                            File parentFile2 = file2.getParentFile();
                            if (!parentFile2.exists()) {
                                parentFile2.mkdirs();
                            }
                            HashSet hashSet4 = new HashSet();
                            HashSet hashSet5 = new HashSet();
                            HashSet hashSet6 = new HashSet();
                            StringBuilder sb2 = new StringBuilder(512);
                            sb2.append("设备音频,#group#\n");
                            spyp.scanMP3(new File("/storage/emulated/0/"), sb2, hashSet4, hashSet5, hashSet6);
                            try {
                                FileWriter fileWriter2 = new FileWriter(file2);
                                fileWriter2.write(sb2.toString());
                                fileWriter2.flush();
                                fileWriter2.close();
                            } catch (IOException e2) {
                                e2.printStackTrace();
                            }
                            new Handler(Looper.getMainLooper()).post(new Runnable(this) { // from class: spyp.100000004.100000002.100000001
                                private final AnonymousClass100000002 this$0;

                                {
                                    this.this$0 = this;
                                }

                                @Override // java.lang.Runnable
                                public void run() {
                                    if (spyp.mCallBack != null) {
                                        spyp.mCallBack.refresh();
                                    }
                                }
                            });
                        }
                    }).start();
                    new Handler(Looper.getMainLooper()).post(new Runnable(this) { // from class: spyp.100000004.100000003
                        private final AnonymousClass100000004 this$0;

                        {
                            this.this$0 = this;
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            if (spyp.mCallBack != null) {
                                spyp.mCallBack.refresh();
                            }
                        }
                    });
                }
            }).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void scanMp4(File file, StringBuilder sb, Set set, Set set2, Set<String> set3) {
        File[] fileArrListFiles;
        String name = file.getName();
        if (name.startsWith(".") || name.equalsIgnoreCase("android") || name.equalsIgnoreCase("cache") || name.equalsIgnoreCase("temp") || !file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null || fileArrListFiles.length == 0) {
            return;
        }
        boolean z = false;
        for (File file2 : fileArrListFiles) {
            if (!file2.isDirectory() && file2.length() > 0) {
                String lowerCase = file2.getName().toLowerCase();
                if (lowerCase.endsWith(".mp4") || lowerCase.endsWith(".m4v") || lowerCase.endsWith(".mkv") || lowerCase.endsWith(".avi") || lowerCase.endsWith(".flv") || lowerCase.endsWith(".f4v") || lowerCase.endsWith(".rm") || lowerCase.endsWith(".rmvb") || lowerCase.endsWith(".mov") || lowerCase.endsWith(".wmv") || lowerCase.endsWith(".asf") || lowerCase.endsWith(".ts") || lowerCase.endsWith(".tp") || lowerCase.endsWith(".mpeg") || lowerCase.endsWith(".mpg") || lowerCase.endsWith(".3gp") || lowerCase.endsWith(".webm")) {
                    z = true;
                    break;
                }
            }
        }
        if (z) {
            String absolutePath = file.getAbsolutePath();
            String name2 = file.getName();
            if (!set2.contains(absolutePath)) {
                set2.add(absolutePath);
                set3.add(name2);
                sb.append(name2).append(",#genre#\n");
            }
        }
        for (File file3 : fileArrListFiles) {
            if (file3.isDirectory()) {
                scanMp4(file3, sb, set, set2, set3);
            } else {
                String lowerCase2 = file3.getName().toLowerCase();
                if (!lowerCase2.contains("-") && file3.length() > 0) {
                    if (lowerCase2.endsWith(".mp4") || lowerCase2.endsWith(".m4v") || lowerCase2.endsWith(".mkv") || lowerCase2.endsWith(".avi") || lowerCase2.endsWith(".flv") || lowerCase2.endsWith(".f4v") || lowerCase2.endsWith(".rm") || lowerCase2.endsWith(".rmvb") || lowerCase2.endsWith(".mov") || lowerCase2.endsWith(".wmv") || lowerCase2.endsWith(".asf") || lowerCase2.endsWith(".ts") || lowerCase2.endsWith(".tp") || lowerCase2.endsWith(".mpeg") || lowerCase2.endsWith(".mpg") || lowerCase2.endsWith(".3gp") || lowerCase2.endsWith(".webm")) {
                        String absolutePath2 = file3.getAbsolutePath();
                        if (!set.contains(absolutePath2)) {
                            set.add(absolutePath2);
                            sb.append(file3.getName().substring(0, file3.getName().lastIndexOf("."))).append(",//").append(absolutePath2).append("\n");
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void scanMP3(File file, StringBuilder sb, Set set, Set set2, Set<String> set3) {
        File[] fileArrListFiles;
        String name = file.getName();
        if (name.startsWith(".") || name.equalsIgnoreCase("Record") || name.equalsIgnoreCase("Recorder") || name.equalsIgnoreCase("Voice") || name.equalsIgnoreCase("VoiceRecord") || name.equalsIgnoreCase("Audio") || name.equalsIgnoreCase("Sound") || name.equalsIgnoreCase("VoiceMemo") || name.equalsIgnoreCase("VoiceNote") || name.equalsIgnoreCase("MyRecordings") || name.equalsIgnoreCase("AudioRecord") || name.equalsIgnoreCase("录音") || name.equalsIgnoreCase("语音") || name.equalsIgnoreCase("声音") || name.equalsIgnoreCase("语音备忘录") || name.equalsIgnoreCase("我的录音") || name.equalsIgnoreCase("语音笔记") || name.equalsIgnoreCase("CallRecord") || name.equalsIgnoreCase("CallRecorder") || name.equalsIgnoreCase("PhoneRecord") || name.equalsIgnoreCase("TelephonyRecord") || name.equalsIgnoreCase("CallAudio") || name.equalsIgnoreCase("InCallRecord") || name.equalsIgnoreCase("CallVoice") || name.equalsIgnoreCase("CallLogRecord") || name.equalsIgnoreCase("PhoneCallRecord") || name.equalsIgnoreCase("通话录音") || name.equalsIgnoreCase("电话录音") || name.equalsIgnoreCase("来电录音") || name.equalsIgnoreCase("呼叫录音") || name.equalsIgnoreCase("通话记录录音") || !file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null || fileArrListFiles.length == 0) {
            return;
        }
        boolean z = false;
        for (File file2 : fileArrListFiles) {
            if (!file2.isDirectory() && file2.length() > 0) {
                String lowerCase = file2.getName().toLowerCase();
                if (lowerCase.endsWith(".mp3") || lowerCase.endsWith(".flac") || lowerCase.endsWith(".ape") || lowerCase.endsWith(".m4a") || lowerCase.endsWith(".aac") || lowerCase.endsWith(".wav") || lowerCase.endsWith(".ogg")) {
                    z = true;
                    break;
                }
            }
        }
        if (z) {
            String absolutePath = file.getAbsolutePath();
            String name2 = file.getName();
            if (!set2.contains(absolutePath)) {
                set2.add(absolutePath);
                set3.add(name2);
                sb.append(name2).append(",#genre#\n");
            }
        }
        for (File file3 : fileArrListFiles) {
            if (file3.isDirectory()) {
                scanMP3(file3, sb, set, set2, set3);
            } else if (file3.length() > 0) {
                String lowerCase2 = file3.getName().toLowerCase();
                if (lowerCase2.endsWith(".mp3") || lowerCase2.endsWith(".flac") || lowerCase2.endsWith(".ape") || lowerCase2.endsWith(".m4a") || lowerCase2.endsWith(".aac") || lowerCase2.endsWith(".wav") || lowerCase2.endsWith(".ogg")) {
                    String absolutePath2 = file3.getAbsolutePath();
                    if (!set.contains(absolutePath2)) {
                        set.add(absolutePath2);
                        sb.append(file3.getName().substring(0, file3.getName().lastIndexOf("."))).append(",//").append(absolutePath2).append("\n");
                    }
                }
            }
        }
    }
}
