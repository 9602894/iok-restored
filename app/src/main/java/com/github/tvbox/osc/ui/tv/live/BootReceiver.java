package com.github.tvbox.osc.ui.tv.live;

import p_0042.O_0005;
import p_0023.O_0018;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import com.github.tvbox.osc.ui.activity.LoginActivity;
import com.github.tvbox.osc.ui.tv.live.BootReceiver;
import com.orhanobut.hawk.Hawk;

/* JADX INFO: loaded from: classes.dex */
public class BootReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static boolean f3362O_0002;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final Handler f3363O_0001 = new Handler();

    public final void O_0001(final Context context) {
        String strO_0007 = O_0005.O_0007(context);
        boolean zO_0016 = O_0018.O_0004().O_0016();
        Handler handler = this.f3363O_0001;
        if (zO_0016 && (strO_0007 == null || strO_0007.equals("0.0.0.0"))) {
            final int i = 0;
            handler.postDelayed(new Runnable() { // from class: O_0023.O_0003

                /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
                public final /* synthetic */ BootReceiver f1373O_0002;

                {
                    this.f1373O_0002 = BootReceiver.this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    Context context2 = context;
                    BootReceiver bootReceiver = this.f1373O_0002;
                    switch (i) {
                        case 0:
                            boolean z = BootReceiver.f3362O_0002;
                            bootReceiver.O_0001(context2);
                            break;
                        default:
                            boolean z2 = BootReceiver.f3362O_0002;
                            bootReceiver.getClass();
                            Intent intent = new Intent(context2, (Class<?>) LoginActivity.class);
                            intent.addFlags(268435456);
                            context2.startActivity(intent);
                            BootReceiver.f3362O_0002 = true;
                            break;
                    }
                }
            }, 1000L);
        } else {
            final int i2 = 1;
            handler.postDelayed(new Runnable() { // from class: O_0023.O_0003

                /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
                public final /* synthetic */ BootReceiver f1373O_0002;

                {
                    this.f1373O_0002 = BootReceiver.this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    Context context2 = context;
                    BootReceiver bootReceiver = this.f1373O_0002;
                    switch (i2) {
                        case 0:
                            boolean z = BootReceiver.f3362O_0002;
                            bootReceiver.O_0001(context2);
                            break;
                        default:
                            boolean z2 = BootReceiver.f3362O_0002;
                            bootReceiver.getClass();
                            Intent intent = new Intent(context2, (Class<?>) LoginActivity.class);
                            intent.addFlags(268435456);
                            context2.startActivity(intent);
                            BootReceiver.f3362O_0002 = true;
                            break;
                    }
                }
            }, 6000L);
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        boolean zBooleanValue = ((Boolean) Hawk.get("开机自启", Boolean.valueOf(O_0018.O_0004().f1469O_0041))).booleanValue();
        if (f3362O_0002 || !zBooleanValue) {
            return;
        }
        O_0001(context);
    }
}
