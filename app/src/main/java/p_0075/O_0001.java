package p_0075;

import p_0023.O_0011;
import android.os.Environment;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes.dex */
public abstract class O_0001 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final int[] f877O_0001 = {1601, 1637, 1833, 2078, 2274, 2302, 2433, 2594, 2787, 3106, 3212, 3472, 3635, 3722, 3730, 3858, 4027, 4086, 4390, 4558, 4684, 4925, 5249, 5590};

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final String[] f878O_0002 = {CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "c", "d", "e", "f", "g", CmcdData.STREAMING_FORMAT_HLS, "j", "k", CmcdData.STREAM_TYPE_LIVE, "m", "n", "o", TtmlNode.TAG_P, "q", "r", CmcdData.STREAMING_FORMAT_SS, "t", "w", "x", "y", "z"};

    public static String O_0001(FileInputStream fileInputStream) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream, StandardCharsets.UTF_8));
            try {
                StringBuilder sb = new StringBuilder();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        String string = sb.toString();
                        bufferedReader.close();
                        return string;
                    }
                    sb.append(line);
                    sb.append("\n");
                    e.printStackTrace();
                    return "";
                }
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String O_0002(String str) {
        try {
            File file = new File(str.replace("file:/", ""));
            File file2 = new File(str.replace("file:/", Environment.getExternalStorageDirectory().getAbsolutePath()));
            if (file2.exists()) {
                file = file2;
            } else if (!file.exists()) {
                file = new File(str);
            }
            return O_0001(new FileInputStream(file));
        } catch (Exception unused) {
            return "";
        }
    }

    public static boolean O_0003(String str, String str2) {
        File file = new File(str);
        if (!file.exists()) {
            O_0011.O_0016(1, "原文件不存在!");
            return false;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(file.getParent());
        File file2 = new File(p_0008.O_0001.O_0015(sb, File.separator, str2));
        if (!file2.exists()) {
            return file.renameTo(file2);
        }
        O_0011.O_0016(1, "目标文件已经存在!");
        return false;
    }

    public static String O_0006(String str, String str2, String str3) {
        File file = new File(str);
        String name = file.getName();
        String strSubstring = name.substring(name.lastIndexOf(46));
        StringBuilder sb = new StringBuilder();
        sb.append(str3);
        sb.append(strSubstring);
        String strO_0012 = name.equals(sb.toString()) ? name : p_0008.O_0001.O_0012(str3, strSubstring);
        String strO_0015 = p_0008.O_0001.O_0015(p_0008.O_0001.O_0020(file.getParent()), File.separator, strO_0012);
        if (!strO_0012.equals(name)) {
            File file2 = new File(str);
            if (file2.exists()) {
                file2.delete();
            }
        }
        p_0047.O_0001.O_0009(str2, strO_0015);
        return strO_0015;
    }
}
