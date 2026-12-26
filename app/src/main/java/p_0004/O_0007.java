package p_0004;

import p_0015.O_0032;
import p_0015.O_0035;
import p_0018.O_0021;
import p_0018.O_0019;
import p_0018.O_0029;
import p_0018.O_0038;
import p_0020.O_0017;
import android.graphics.Bitmap;
import android.util.Log;
import com.tencent.smtt.sdk.TbsListener;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes.dex */
public class O_0007 implements O_0012, p_0035.O_0003, p_0016.O_0002, p_0017.O_0001, O_0019, O_0017, O_0015, p_0035.O_0009, TbsListener, p_0178.O_0001 {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static int f190O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public static int f191O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public static int f192O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public static int f193O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public static int f194O_0009;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f195O_0001;

    public /* synthetic */ O_0007(int i) {
        this.f195O_0001 = i;
    }

    public static String O_0015() {
        switch (f191O_0003) {
            case 0:
                return "默认";
            case 1:
                return "16:9";
            case 2:
                return "4:3";
            case 3:
                return "填充";
            case 4:
                return "原始";
            case 5:
                return "裁剪";
            case 6:
                return "电影";
            default:
                return "未知比例";
        }
    }

    public static String O_0016() {
        int i = f190O_0002;
        if (i == 101) {
            return "浏览模式";
        }
        switch (i) {
            case 0:
                return "系统解码";
            case 1:
                return "IJK硬解";
            case 2:
                return "IJK软解";
            case 3:
                return "EXO硬解";
            case 4:
                return "EXO软解";
            case 5:
                return "MPV硬解";
            case 6:
                return "MPV软解";
            default:
                return "未知解码";
        }
    }

    public static int O_0018(Level level) {
        int iIntValue = level.intValue();
        if (iIntValue < 800) {
            return iIntValue < 500 ? 2 : 3;
        }
        if (iIntValue < 900) {
            return 4;
        }
        return iIntValue < 1000 ? 5 : 6;
    }

    @Override // p_0004.O_0015
    public O_0003 O_0001(O_0013 o_0013) {
        return O_0003.SOURCE;
    }

    @Override // p_0016.O_0002
    public Bitmap O_0003(int i, int i2, Bitmap.Config config) {
        return Bitmap.createBitmap(i, i2, config);
    }

    @Override // p_0016.O_0002
    public void O_0006(Bitmap bitmap) {
        bitmap.recycle();
    }

    @Override // p_0035.O_0003
    public Object O_0005() {
        switch (this.f195O_0001) {
            case 4:
                return new O_0032();
            default:
                try {
                    return new p_0017.O_0010(MessageDigest.getInstance("SHA-256"));
                } catch (NoSuchAlgorithmException e) {
                    throw new RuntimeException(e);
                }
        }
    }

    @Override // p_0017.O_0001
    public File O_0009(O_0010 o_0010) {
        return null;
    }

    @Override // p_0016.O_0002
    public Bitmap O_0007(int i, int i2, Bitmap.Config config) {
        return Bitmap.createBitmap(i, i2, config);
    }

    @Override // p_0004.O_0006
    public boolean O_0012(Object obj, File file, O_0013 o_0013) throws Throwable {
        try {
            p_0032.O_0003.O_0006(((p_0026.O_0003) ((O_0035) obj).get()).f662O_0001.f661O_0001.f680O_0001.f168O_0006.asReadOnlyBuffer(), file);
            return true;
        } catch (IOException e) {
            if (Log.isLoggable("GifEncoder", 5)) {
                Log.w("GifEncoder", "Failed to encode GIF drawable data", e);
            }
            return false;
        }
    }

    @Override // p_0018.O_0019
    public O_0021 O_0011(O_0029 o_0029) {
        return new O_0038(o_0029.O_0002(p_0018.O_0012.class, InputStream.class), 1);
    }

    public void O_0017(Level level, String str) {
        switch (this.f195O_0001) {
            case 25:
                System.out.println("[" + level + "] " + str);
                break;
            default:
                if (level != Level.OFF) {
                    Log.println(O_0018(level), "EventBus", str);
                }
                break;
        }
    }

    public void O_0022(Level level, String str, Throwable th) {
        switch (this.f195O_0001) {
            case 25:
                PrintStream printStream = System.out;
                printStream.println("[" + level + "] " + str);
                th.printStackTrace(printStream);
                break;
            default:
                if (level != Level.OFF) {
                    int iO_0018 = O_0018(level);
                    StringBuilder sbO_0025 = p_0008.O_0001.O_0025(str, "\n");
                    sbO_0025.append(Log.getStackTraceString(th));
                    Log.println(iO_0018, "EventBus", sbO_0025.toString());
                }
                break;
        }
    }

    @Override // com.tencent.smtt.sdk.TbsListener
    public void onInstallFinish(int i) {
        Log.d("WebViewUtil", "X5内核安装完成: " + i);
        if (i == 200) {
            p_0023.O_0011.O_0016(0, "X5内核安装完成，请重启应用");
        } else {
            p_0023.O_0011.O_0016(1, "X5内核安装失败");
        }
    }

    @Override // p_0020.O_0017
    public void O_0008() {
    }

    @Override // p_0016.O_0002
    public void O_0004() {
    }

    @Override // p_0035.O_0009
    public void O_0010(Object obj) {
    }

    @Override // com.tencent.smtt.sdk.TbsListener
    public void onDownloadFinish(int i) {
    }

    @Override // com.tencent.smtt.sdk.TbsListener
    public void onDownloadProgress(int i) {
    }

    @Override // p_0016.O_0002
    public void trimMemory(int i) {
    }

    @Override // p_0020.O_0017
    public void O_0014(p_0016.O_0002 o_0002, Bitmap bitmap) {
    }

    @Override // p_0017.O_0001
    public void O_0013(O_0010 o_0010, p_0015.O_0008 o_0008) {
    }

    @Override // p_0004.O_0012
    public void O_0002(byte[] bArr, Object obj, MessageDigest messageDigest) {
    }
}
