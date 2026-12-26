package com.east.android.zlive;

import com.github.tvbox.osc.base.App;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class FileUtil {
    private static final String TAG = "FileUtil";

    public static File getCacheDir() {
        return App.f2953O_0001.getCacheDir();
    }

    public static String getCachePath() {
        return getCacheDir().getAbsolutePath();
    }
}
