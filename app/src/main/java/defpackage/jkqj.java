package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.AsyncTask;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.List;
import org.fourthline.cling.model.ServiceReference;

/* JADX INFO: loaded from: classes3.dex */
public final class jkqj {
    private static String BRIDGE_FILE;
    private static String CONFIG_DIR;
    private static String ROOT_DIR;
    private static String SAVE_FOLDER;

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

    /* JADX WARN: Type inference failed for: r4v24, types: [jkqj$100000000] */
    public static void show(Context context) {
        if (context != null) {
            migrateOldFolder(context);
            ROOT_DIR = new StringBuffer().append(new StringBuffer().append("/storage/emulated/0/").append(getAppName(context)).toString()).append(ServiceReference.DELIMITER).toString();
            CONFIG_DIR = new StringBuffer().append(ROOT_DIR).append("配置/").toString();
            BRIDGE_FILE = new StringBuffer().append(CONFIG_DIR).append("直播接口桥接.txt").toString();
            SAVE_FOLDER = new StringBuffer().append(ROOT_DIR).append("localData/").toString();
            initEmptyConfigFile();
            new AsyncTask<Void, Void, Void>() { // from class: jkqj.100000000

                /* JADX INFO: renamed from: doInBackground, reason: avoid collision after fix types in other method */
                protected Void doInBackground(Void... voidArr) {
                    try {
                        String oneUrl = jkqj.readOneUrl();
                        if (oneUrl == null || oneUrl.isEmpty()) {
                            return (Void) null;
                        }
                        List<UrlNameBean> remoteUrls = jkqj.getRemoteUrls(oneUrl);
                        if (remoteUrls.isEmpty()) {
                            return (Void) null;
                        }
                        File file = new File(jkqj.SAVE_FOLDER);
                        if (!file.exists()) {
                            file.mkdirs();
                        }
                        for (UrlNameBean urlNameBean : remoteUrls) {
                            String str = urlNameBean.realUrl;
                            if (str.endsWith(".txt") || str.endsWith(".m3u")) {
                                jkqj.download(urlNameBean, file);
                            }
                        }
                        return (Void) null;
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    return null;
                }
            }.execute(new Void[0]);
        }
    }

    private static void initEmptyConfigFile() {
        File file = new File(CONFIG_DIR);
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(BRIDGE_FILE);
        if (!file2.exists()) {
            try {
                file2.createNewFile();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String readOneUrl() {
        File file = new File(BRIDGE_FILE);
        if (!file.exists()) {
            return (String) null;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
            String line = bufferedReader.readLine();
            bufferedReader.close();
            return line == null ? "" : line.trim();
        } catch (Exception e) {
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static List<UrlNameBean> getRemoteUrls(String str) throws Exception {
        ArrayList arrayList = new ArrayList();
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setConnectTimeout(15000);
        httpURLConnection.setReadTimeout(15000);
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.setRequestProperty("User-Agent", "Mozilla/5.0");
        httpURLConnection.setInstanceFollowRedirects(true);
        InputStream inputStream = httpURLConnection.getInputStream();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        while (true) {
            String line = bufferedReader.readLine();
            if (line != null) {
                String strTrim = line.trim();
                if (!strTrim.isEmpty()) {
                    UrlNameBean urlNameBean = new UrlNameBean();
                    if (strTrim.contains(",")) {
                        String[] strArrSplit = strTrim.split(",", 2);
                        urlNameBean.customName = strArrSplit[0].trim();
                        urlNameBean.realUrl = strArrSplit[1].trim();
                    } else {
                        urlNameBean.customName = (String) null;
                        urlNameBean.realUrl = strTrim;
                    }
                    arrayList.add(urlNameBean);
                }
            } else {
                bufferedReader.close();
                inputStream.close();
                httpURLConnection.disconnect();
                return arrayList;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void download(UrlNameBean urlNameBean, File file) throws Exception {
        String strDecode;
        String str = urlNameBean.realUrl;
        if (urlNameBean.customName != null && !urlNameBean.customName.isEmpty()) {
            strDecode = new StringBuffer().append(urlNameBean.customName).append(str.endsWith(".m3u") ? ".m3u" : ".txt").toString();
        } else {
            strDecode = URLDecoder.decode(str.substring(str.lastIndexOf(ServiceReference.DELIMITER) + 1), "UTF-8");
        }
        File file2 = new File(file, strDecode);
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setConnectTimeout(15000);
        httpURLConnection.setReadTimeout(15000);
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.setRequestProperty("User-Agent", "Mozilla/5.0");
        httpURLConnection.setInstanceFollowRedirects(true);
        if (httpURLConnection.getContentLength() != (file2.exists() ? file2.length() : -1)) {
            InputStream inputStream = httpURLConnection.getInputStream();
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            byte[] bArr = new byte[4096];
            while (true) {
                int i = inputStream.read(bArr);
                if (i == -1) {
                    break;
                } else {
                    fileOutputStream.write(bArr, 0, i);
                }
            }
            fileOutputStream.close();
            inputStream.close();
        }
        httpURLConnection.disconnect();
    }
}
