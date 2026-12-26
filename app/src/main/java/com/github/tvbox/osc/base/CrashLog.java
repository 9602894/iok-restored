package com.github.tvbox.osc.base;

import android.content.Context;
import android.os.Build;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/**
 * Early crash logger installed from App.attachBaseContext, before the
 * app's own handler (p_0071.O_0001, installed in App.onCreate) takes
 * over. Writes the stack trace to crash.log in the external files dir
 * (falling back to the internal files dir), then chains to the
 * previous handler so the crash is not swallowed.
 */
public final class CrashLog implements Thread.UncaughtExceptionHandler {

    private final Context context;
    private final Thread.UncaughtExceptionHandler previous;

    private CrashLog(Context context, Thread.UncaughtExceptionHandler previous) {
        this.context = context;
        this.previous = previous;
    }

    public static void install(Context context) {
        Thread.UncaughtExceptionHandler previous =
                Thread.getDefaultUncaughtExceptionHandler();
        if (previous instanceof CrashLog) {
            return;
        }
        Thread.setDefaultUncaughtExceptionHandler(
                new CrashLog(context.getApplicationContext(), previous));
    }

    @Override
    public void uncaughtException(Thread thread, Throwable th) {
        try {
            File dir = context.getExternalFilesDir(null);
            if (dir == null) {
                dir = context.getFilesDir();
            }
            if (dir != null) {
                //noinspection ResultOfMethodCallIgnored
                dir.mkdirs();
                PrintWriter pw = new PrintWriter(
                        new FileWriter(new File(dir, "crash.log"), true));
                pw.println("==== " + new SimpleDateFormat(
                        "yyyy-MM-dd HH:mm:ss", Locale.CHINA).format(new Date())
                        + " thread=" + thread.getName()
                        + " device=" + Build.MANUFACTURER + " " + Build.MODEL
                        + " android=" + Build.VERSION.RELEASE
                        + " sdk=" + Build.VERSION.SDK_INT + " ====");
                th.printStackTrace(pw);
                pw.close();
            }
        } catch (Throwable ignored) {
            // Never let the logger mask the original crash.
        }
        if (previous != null) {
            previous.uncaughtException(thread, th);
        } else {
            System.exit(1);
        }
    }
}
