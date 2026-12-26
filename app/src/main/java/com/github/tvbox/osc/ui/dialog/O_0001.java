package com.github.tvbox.osc.ui.dialog;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;

/* JADX INFO: loaded from: classes.dex */
public final class O_0001 extends O_0003 {
    public O_0001(LivePlayActivity arg0) {
        super(arg0);
    }

    public static String O_0009(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null) {
            return "未知网络";
        }
        if (Build.VERSION.SDK_INT >= 23) {
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            if (networkCapabilities != null) {
                if (networkCapabilities.hasTransport(1)) {
                    return "无线网络";
                }
                if (networkCapabilities.hasTransport(0)) {
                    return "移动数据";
                }
            }
        } else {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                if (activeNetworkInfo.getType() == 1) {
                    return "无线网络";
                }
                if (activeNetworkInfo.getType() == 0) {
                    return "移动数据";
                }
            }
        }
        return "未知网络";
    }
}
