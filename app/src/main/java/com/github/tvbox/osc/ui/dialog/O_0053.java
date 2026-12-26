package com.github.tvbox.osc.ui.dialog;

import android.widget.EditText;
import com.github.tvbox.osc.bean.AddressItem;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.github.tvbox.osc.ui.tv.CustomView.CustomRecyclerView;
import com.orhanobut.hawk.Hawk;
import java.util.ArrayList;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public final class O_0053 extends O_0003 {
    public O_0053(LivePlayActivity arg0) {
        super(arg0);
    }


    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public EditText f3180O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public EditText f3181O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public p_0037.O_0061 f3182O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public ArrayList f3183O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public CustomRecyclerView f3184O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public LivePlayActivity f3185O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public O_0044 f3186O_0008;

    public final void O_0009(AddressItem addressItem) {
        ArrayList arrayList = this.f3183O_0006;
        arrayList.add(addressItem);
        int iIndexOf = arrayList.indexOf(addressItem);
        p_0037.O_0061 o_0061 = this.f3182O_0003;
        o_0061.notifyItemInserted(iIndexOf);
        o_0061.notifyItemChanged(arrayList.indexOf(addressItem));
        o_0061.f1199O_0006 = false;
        p_0023.O_0018.O_0004().getClass();
        Hawk.put("live_json_list", arrayList);
        this.f3184O_0005.scrollToPosition(arrayList.indexOf(addressItem));
    }

    @p_0080.O_0012(threadMode = ThreadMode.MAIN)
    public void refresh(p_0073.O_0001 o_0001) {
        int i = o_0001.f978O_0001;
        String str = o_0001.f979O_0002;
        if (i == 1) {
            this.f3180O_0001.setText(str);
        }
        if (o_0001.f978O_0001 == 2) {
            this.f3181O_0002.setText(str);
        }
    }
}
