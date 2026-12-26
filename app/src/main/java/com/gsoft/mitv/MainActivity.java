package com.gsoft.mitv;

import p_0047.O_0001;
import p_0023.O_0011;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import com.anymediacloud.iptv.standard.ForceTV;
import com.forcetech.service.PxpUtil;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class MainActivity extends Service {
    private IBinder binder;
    private ForceTV forceTV;

    public MainActivity() {
        try {
            System.loadLibrary("mitv");
        } catch (UnsatisfiedLinkError e) {
            O_0011.O_0016(1, "mitv相关Libs不存在");
            e.printStackTrace();
        }
    }

    private void checkLibrary() {
        if (new File(getCacheDir() + "/libmitv.so").exists()) {
            return;
        }
        O_0001.O_0003(this, "libmitv.so", getCacheDir() + "/libmitv.so");
    }

    private native void loadLibrary(int i);

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        ForceTV forceTV = new ForceTV();
        this.forceTV = forceTV;
        forceTV.start(PxpUtil.MTV);
        return this.binder;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.binder = new LocalBinder();
        checkLibrary();
        try {
            loadLibrary(1);
        } catch (UnsatisfiedLinkError e) {
            e.printStackTrace();
        }
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        ForceTV forceTV = this.forceTV;
        if (forceTV != null) {
            forceTV.stop();
        }
        return super.onUnbind(intent);
    }
}
