package com.github.tvbox.osc.ui.dialog;

import p_0037.O_0137;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.github.tvbox.osc.bean.AddressItem;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.github.tvbox.osc.ui.tv.CustomView.CustomRecyclerView;
import com.orhanobut.hawk.Hawk;
import com.player.ku9pz.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0032 implements View.OnClickListener {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f3175O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ LivePlayActivity f3176O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ O_0003 f3177O_0003;

    public /* synthetic */ O_0032(O_0003 o_0003, LivePlayActivity livePlayActivity, int i) {
        this.f3175O_0001 = i;
        this.f3177O_0003 = o_0003;
        this.f3176O_0002 = livePlayActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f3175O_0001) {
            case 0:
                O_0053 o_0053 = (O_0053) this.f3177O_0003;
                if (o_0053.f3186O_0008 == null) {
                    LivePlayActivity livePlayActivity = this.f3176O_0002;
                    O_0044 o_0044 = new O_0044(livePlayActivity, R.style.CustomDialogStyleDim);
                    o_0044.setContentView(R.layout.dialog_backup);
                    o_0044.setCanceledOnTouchOutside(true);
                    CustomRecyclerView customRecyclerView = (CustomRecyclerView) o_0044.findViewById(R.id.mBackupGridView);
                    o_0044.f3313O_0003 = customRecyclerView;
                    customRecyclerView.addItemDecoration(new p_0044.O_0008(6));
                    TextView textView = (TextView) o_0044.findViewById(R.id.backup);
                    textView.setText("全部复制到订阅列表");
                    TextView textView2 = (TextView) o_0044.findViewById(R.id.title);
                    o_0044.f3312O_0002 = textView2;
                    textView2.setText("点击列表项添加至订阅列表");
                    O_0137 o_0137 = new O_0137();
                    o_0137.f1316O_0002 = new ArrayList();
                    o_0137.f1315O_0001 = livePlayActivity;
                    o_0137.f1317O_0003 = o_0044;
                    o_0137.setHasStableIds(true);
                    o_0044.f3311O_0001 = o_0137;
                    customRecyclerView.setAdapter(o_0137);
                    textView.setOnClickListener(o_0044);
                    o_0053.f3186O_0008 = o_0044;
                }
                ArrayList arrayList = p_0023.O_0010.f1384O_0002;
                if (arrayList != null) {
                    O_0044 o_00442 = o_0053.f3186O_0008;
                    O_0137 o0000oO0oOOOoo0ooO0OoOoooOo0oo000Oo0ooO1 = o_00442.f3311O_0001;
                    ArrayList arrayList2 = o0000oO0oOOOoo0ooO0OoOoooOo0oo000Oo0ooO1.f1316O_0002;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    o0000oO0oOOOoo0ooO0OoOoooOo0oo000Oo0ooO1.notifyDataSetChanged();
                    o_00442.f3312O_0002.setText("共获取" + o0000oO0oOOOoo0ooO0OoOoooOo0oo000Oo0ooO1.f1316O_0002.size() + "个线路  点击列表项添加至订阅列表");
                }
                o_0053.f3186O_0008.show();
                break;
            default:
                O_0045 o_0045 = (O_0045) this.f3177O_0003;
                String strTrim = o_0045.f3197O_0001.getText().toString().trim();
                String strTrim2 = o_0045.f3198O_0002.getText().toString().trim();
                AddressItem addressItem = new AddressItem();
                if (TextUtils.isEmpty(strTrim2)) {
                    p_0023.O_0011.O_0016(2, "请输入地址后保存");
                } else {
                    if (strTrim.isEmpty()) {
                        strTrim = strTrim2;
                    }
                    addressItem.setLiveUrl(strTrim2);
                    addressItem.setLiveUrlName(strTrim);
                    p_0037.O_0042 o_0042 = o_0045.f3199O_0003;
                    boolean z = o_0042.f1236O_0005;
                    ArrayList<AddressItem> arrayList3 = o_0045.f3200O_0006;
                    if (!z && arrayList3.contains(addressItem)) {
                        p_0023.O_0011.O_0016(2, "列表已存在相同名称");
                    } else if (o_0042.f1236O_0005) {
                        AddressItem addressItem2 = o_0042.f1239O_0010;
                        int iIndexOf = arrayList3.indexOf(addressItem2);
                        if (iIndexOf != -1) {
                            for (AddressItem addressItem3 : arrayList3) {
                                if (!addressItem3.equals(addressItem2) && addressItem3.getLiveUrlName().equals(strTrim)) {
                                    p_0023.O_0011.O_0016(2, "列表已存在相同名称");
                                    break;
                                }
                            }
                            arrayList3.set(iIndexOf, addressItem);
                            o_0042.notifyItemChanged(iIndexOf);
                            o_0042.f1236O_0005 = false;
                            p_0023.O_0018.O_0004().getClass();
                            Hawk.put("live_ua_list", arrayList3);
                            if (o_0042.f1240O_0007) {
                                O_0043.O_0008(p_0008.O_0001.O_0014("{\"User-Agent\": \"", strTrim2, "\"}"), this.f3176O_0002);
                            }
                        } else {
                            o_0045.O_0009(addressItem);
                        }
                        p_0023.O_0011.O_0016(0, "修改成功");
                    } else {
                        o_0045.O_0009(addressItem);
                        p_0023.O_0011.O_0016(0, "已添加");
                    }
                }
                break;
        }
    }
}
