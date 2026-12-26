package com.android.cast.dlna.dmc;

import p_0008.O_0002;
import p_0010.O_0003;
import android.content.Intent;
import kotlin.jvm.internal.O_0007;
import org.fourthline.cling.UpnpServiceConfiguration;
import org.fourthline.cling.android.AndroidUpnpServiceImpl;

/* JADX INFO: loaded from: classes.dex */
public final class DLNACastService extends AndroidUpnpServiceImpl {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final O_0002 f2800O_0001 = new O_0002("CastService", 0);

    @Override // org.fourthline.cling.android.AndroidUpnpServiceImpl
    public final UpnpServiceConfiguration createConfiguration() {
        return new O_0003(0);
    }

    @Override // org.fourthline.cling.android.AndroidUpnpServiceImpl, android.app.Service
    public final void onCreate() {
        O_0002.O_0002(this.f2800O_0001, "DLNACastService onCreate");
        super.onCreate();
    }

    @Override // org.fourthline.cling.android.AndroidUpnpServiceImpl, android.app.Service
    public final void onDestroy() {
        O_0002.O_0003(this.f2800O_0001, "DLNACastService onDestroy");
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        O_0007.O_0005(intent, "intent");
        O_0002.O_0002(this.f2800O_0001, "DLNACastService onStartCommand: " + i + ", " + i2 + ", " + intent);
        return super.onStartCommand(intent, i, i2);
    }
}
