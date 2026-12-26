package com.github.tvbox.osc.ui.dialog;

import android.view.View;
import android.widget.ImageView;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import java.util.Iterator;
import org.fourthline.cling.model.meta.Device;

/* JADX INFO: loaded from: classes.dex */
public final class O_0022 extends O_0003 implements View.OnClickListener, p_0010.O_0009, p_0007.O_0011, p_0007.O_0015, p_0037.O_0008 {
    public O_0022(LivePlayActivity arg0) {
        super(arg0);
    }


    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public p_0037.O_0010 f3114O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public p_0007.O_0013 f3115O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public LivePlayActivity f3116O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public p_0010.O_0002 f3117O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public Device f3118O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public ImageView f3119O_0009;

    @Override // p_0010.O_0009
    public final void O_0003(Device device) {
        p_0037.O_0010 o_0010 = this.f3114O_0001;
        o_0010.f1112O_0001.remove(device);
        o_0010.notifyDataSetChanged();
    }

    @Override // p_0010.O_0009
    public final void O_0005(Device device) {
        p_0037.O_0010 o_0010 = this.f3114O_0001;
        Iterator it = o_0010.f1112O_0001.iterator();
        while (it.hasNext()) {
            Device device2 = ((p_0033.O_0001) it.next()).f894O_0003;
            if (device2 != null && device2.equals(device)) {
                return;
            }
        }
        p_0033.O_0001 o_0001 = new p_0033.O_0001();
        o_0001.f892O_0001 = device.getDetails().getFriendlyName();
        o_0001.f894O_0003 = device;
        o_0001.f893O_0002 = device.getIdentity().getUdn().getIdentifierString();
        o_0010.f1112O_0001.add(o_0001);
        o_0010.notifyDataSetChanged();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        Device device = this.f3118O_0005;
        if (device != null) {
            this.f3117O_0006.getClass();
            p_0010.O_0002.O_0001(device);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        p_0037.O_0010 o_0010 = this.f3114O_0001;
        if (o_0010 != null) {
            o_0010.f1112O_0001.clear();
        }
        Device device = this.f3118O_0005;
        p_0010.O_0002 o_0002 = this.f3117O_0006;
        if (device != null) {
            o_0002.getClass();
            p_0010.O_0002.O_0001(device);
        }
        o_0002.getClass();
        p_0010.O_0002.O_0002(null);
    }
}
