package p_0071;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Process;
import android.util.Log;
import com.github.tvbox.osc.ui.activity.CrashActivity;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class O_0001 implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static String f890O_0002;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public Context f891O_0001;

    public final void O_0001(Throwable th) throws PackageManager.NameNotFoundException {
        File file = new File(f890O_0002);
        String str = p_0023.O_0001.f1326O_0002;
        File file2 = new File(f890O_0002 + "/errorLog.txt");
        if (!file.exists()) {
            file.mkdirs();
        }
        String str2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.CHINA).format(new Date(System.currentTimeMillis()));
        PrintWriter printWriter = null;
        try { printWriter = new PrintWriter(new BufferedWriter(new FileWriter(file2))); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
        printWriter.println("日志时间：" + str2);
        PackageInfo packageInfo = this.f891O_0001.getPackageManager().getPackageInfo(this.f891O_0001.getPackageName(), 1);
        printWriter.println("软件版本：" + packageInfo.versionName + "_" + packageInfo.versionCode);
        printWriter.println("系统版本：" + Build.VERSION.RELEASE + "_" + Build.VERSION.SDK_INT);
        StringBuilder sb = new StringBuilder("设备品牌：");
        sb.append(Build.MANUFACTURER);
        printWriter.println(sb.toString());
        printWriter.println("设备型号：" + Build.MODEL);
        printWriter.println("CPU架构：" + Build.CPU_ABI);
        printWriter.println("系统架构：" + System.getProperty("os.arch"));
        printWriter.println("报错内容：");
        th.printStackTrace(printWriter);
        printWriter.close();
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        Log.e("zsq信息", th.getMessage());
        try {
            O_0001(th);
            String packageName = this.f891O_0001.getApplicationContext().getPackageName();
            Intent intent = new Intent();
            intent.setComponent(new ComponentName(packageName, CrashActivity.class.getName()));
            intent.addFlags(335577088);
            this.f891O_0001.getApplicationContext().startActivity(intent);
            System.exit(0);
            Process.killProcess(Process.myPid());
        } catch (Exception e) {
            p_0008.O_0001.O_0026(e, new StringBuilder("运行出错！CrashActivity启动失败 "), 1);
        }
    }
}
