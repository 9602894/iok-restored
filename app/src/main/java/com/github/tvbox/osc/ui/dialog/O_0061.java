package com.github.tvbox.osc.ui.dialog;

import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.github.tvbox.osc.bean.AddressItem;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.github.tvbox.osc.ui.tv.CustomView.CustomRecyclerView;
import com.player.ku9pz.R;
import java.util.ArrayList;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public final class O_0061 extends O_0003 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final EditText f3189O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final EditText f3190O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final p_0037.O_0076 f3191O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final ArrayList f3192O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final CustomRecyclerView f3193O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final LivePlayActivity f3194O_0009;

    public O_0061(LivePlayActivity livePlayActivity) {
        super(livePlayActivity);
        this.f3194O_0009 = livePlayActivity;
        setContentView(R.layout.dialog_url_edit);
        setCanceledOnTouchOutside(true);
        ((TextView) findViewById(R.id.title)).setText("测试频道推送");
        ImageView imageView = (ImageView) findViewById(R.id.ivQRCode);
        TextView textView = (TextView) findViewById(R.id.tvAddress);
        EditText editText = (EditText) findViewById(R.id.input_liveName);
        this.f3189O_0001 = editText;
        editText.setHint("频道名称");
        EditText editText2 = (EditText) findViewById(R.id.input_live);
        this.f3190O_0002 = editText2;
        editText2.setHint("输入频道地址");
        CustomRecyclerView customRecyclerView = (CustomRecyclerView) findViewById(R.id.mLiveUrlGridView);
        this.f3193O_0005 = customRecyclerView;
        ImageView imageView2 = (ImageView) findViewById(R.id.urlClearButton);
        imageView2.requestFocus();
        TextView textView2 = (TextView) findViewById(R.id.okButton);
        ArrayList arrayList = p_0023.O_0001.f1340O_0016;
        this.f3192O_0006 = arrayList;
        customRecyclerView.addItemDecoration(new p_0044.O_0008(6));
        p_0037.O_0076 o_0076 = new p_0037.O_0076();
        o_0076.f1220O_0001 = -1;
        o_0076.f1225O_0009 = new ArrayList();
        o_0076.f1221O_0002 = livePlayActivity;
        o_0076.f1222O_0003 = this;
        o_0076.f1224O_0005 = arrayList;
        o_0076.setHasStableIds(true);
        this.f3191O_0003 = o_0076;
        customRecyclerView.setAdapter(o_0076);
        final int i = 0;
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.github.tvbox.osc.ui.dialog.O_0050

            /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
            public final /* synthetic */ O_0061 f3188O_0002;

            {
                this.f3188O_0002 = O_0061.this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i) {
                    case 0:
                        O_0061 o_0061 = this.f3188O_0002;
                        String strTrim = o_0061.f3189O_0001.getText().toString().trim();
                        String strTrim2 = o_0061.f3190O_0002.getText().toString().trim();
                        AddressItem addressItem = new AddressItem();
                        if (TextUtils.isEmpty(strTrim2)) {
                            p_0023.O_0011.O_0016(2, "请输入地址后保存");
                        } else {
                            if (strTrim.isEmpty()) {
                                strTrim = strTrim2;
                            }
                            addressItem.setLiveUrl(strTrim2);
                            addressItem.setLiveUrlName(strTrim);
                            p_0037.O_0076 o_00762 = o_0061.f3191O_0003;
                            boolean z = o_00762.f1223O_0006;
                            ArrayList<AddressItem> arrayList2 = o_0061.f3192O_0006;
                            if (z || !arrayList2.contains(addressItem)) {
                                boolean z2 = o_00762.f1223O_0006;
                                LivePlayActivity livePlayActivity2 = o_0061.f3194O_0009;
                                if (z2) {
                                    AddressItem addressItem2 = o_00762.f1226O_0008;
                                    int iIndexOf = arrayList2.indexOf(addressItem2);
                                    if (iIndexOf != -1) {
                                        for (AddressItem addressItem3 : arrayList2) {
                                            if (!addressItem3.equals(addressItem2) && addressItem3.getLiveUrlName().equals(strTrim)) {
                                                p_0023.O_0011.O_0016(2, "列表已存在相同名称");
                                                break;
                                            }
                                        }
                                        arrayList2.set(iIndexOf, addressItem);
                                        o_00762.f1223O_0006 = false;
                                        livePlayActivity2.O_0053(4);
                                        o_00762.O_0002(p_0051.O_0001.O_0002().f883O_0006);
                                        p_0023.O_0011.O_0016(0, "修改成功");
                                    } else {
                                        p_0023.O_0011.O_0016(1, "修改失败，该频道项不存在");
                                    }
                                } else {
                                    arrayList2.add(addressItem);
                                    o_00762.f1223O_0006 = false;
                                    livePlayActivity2.O_0053(4);
                                    o_00762.O_0002(p_0051.O_0001.O_0002().f883O_0006);
                                    o_0061.f3193O_0005.scrollToPosition(arrayList2.indexOf(addressItem));
                                    p_0023.O_0011.O_0016(0, "已添加");
                                }
                            } else {
                                p_0023.O_0011.O_0016(2, "列表已存在相同名称");
                            }
                        }
                        break;
                    case 1:
                        O_0061 o_00612 = this.f3188O_0002;
                        o_00612.f3189O_0001.setText("");
                        o_00612.f3190O_0002.setText("");
                        o_00612.f3191O_0003.f1223O_0006 = false;
                        break;
                    default:
                        O_0061 o_00613 = this.f3188O_0002;
                        o_00613.getClass();
                        o_00613.f3194O_0009.O_0022(5, LivePlayActivity.f2963O_0101);
                        o_00613.dismiss();
                        break;
                }
            }
        });
        final int i2 = 1;
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.github.tvbox.osc.ui.dialog.O_0050

            /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
            public final /* synthetic */ O_0061 f3188O_0002;

            {
                this.f3188O_0002 = O_0061.this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i2) {
                    case 0:
                        O_0061 o_0061 = this.f3188O_0002;
                        String strTrim = o_0061.f3189O_0001.getText().toString().trim();
                        String strTrim2 = o_0061.f3190O_0002.getText().toString().trim();
                        AddressItem addressItem = new AddressItem();
                        if (TextUtils.isEmpty(strTrim2)) {
                            p_0023.O_0011.O_0016(2, "请输入地址后保存");
                        } else {
                            if (strTrim.isEmpty()) {
                                strTrim = strTrim2;
                            }
                            addressItem.setLiveUrl(strTrim2);
                            addressItem.setLiveUrlName(strTrim);
                            p_0037.O_0076 o_00762 = o_0061.f3191O_0003;
                            boolean z = o_00762.f1223O_0006;
                            ArrayList<AddressItem> arrayList2 = o_0061.f3192O_0006;
                            if (z || !arrayList2.contains(addressItem)) {
                                boolean z2 = o_00762.f1223O_0006;
                                LivePlayActivity livePlayActivity2 = o_0061.f3194O_0009;
                                if (z2) {
                                    AddressItem addressItem2 = o_00762.f1226O_0008;
                                    int iIndexOf = arrayList2.indexOf(addressItem2);
                                    if (iIndexOf != -1) {
                                        for (AddressItem addressItem3 : arrayList2) {
                                            if (!addressItem3.equals(addressItem2) && addressItem3.getLiveUrlName().equals(strTrim)) {
                                                p_0023.O_0011.O_0016(2, "列表已存在相同名称");
                                                break;
                                            }
                                        }
                                        arrayList2.set(iIndexOf, addressItem);
                                        o_00762.f1223O_0006 = false;
                                        livePlayActivity2.O_0053(4);
                                        o_00762.O_0002(p_0051.O_0001.O_0002().f883O_0006);
                                        p_0023.O_0011.O_0016(0, "修改成功");
                                    } else {
                                        p_0023.O_0011.O_0016(1, "修改失败，该频道项不存在");
                                    }
                                } else {
                                    arrayList2.add(addressItem);
                                    o_00762.f1223O_0006 = false;
                                    livePlayActivity2.O_0053(4);
                                    o_00762.O_0002(p_0051.O_0001.O_0002().f883O_0006);
                                    o_0061.f3193O_0005.scrollToPosition(arrayList2.indexOf(addressItem));
                                    p_0023.O_0011.O_0016(0, "已添加");
                                }
                            } else {
                                p_0023.O_0011.O_0016(2, "列表已存在相同名称");
                            }
                        }
                        break;
                    case 1:
                        O_0061 o_00612 = this.f3188O_0002;
                        o_00612.f3189O_0001.setText("");
                        o_00612.f3190O_0002.setText("");
                        o_00612.f3191O_0003.f1223O_0006 = false;
                        break;
                    default:
                        O_0061 o_00613 = this.f3188O_0002;
                        o_00613.getClass();
                        o_00613.f3194O_0009.O_0022(5, LivePlayActivity.f2963O_0101);
                        o_00613.dismiss();
                        break;
                }
            }
        });
        textView.setText("扫码输入(点击二维码查看说明)\n" + LivePlayActivity.f2963O_0101);
        imageView.setImageBitmap(LivePlayActivity.f2962O_0100);
        final int i3 = 2;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.github.tvbox.osc.ui.dialog.O_0050

            /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
            public final /* synthetic */ O_0061 f3188O_0002;

            {
                this.f3188O_0002 = O_0061.this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i3) {
                    case 0:
                        O_0061 o_0061 = this.f3188O_0002;
                        String strTrim = o_0061.f3189O_0001.getText().toString().trim();
                        String strTrim2 = o_0061.f3190O_0002.getText().toString().trim();
                        AddressItem addressItem = new AddressItem();
                        if (TextUtils.isEmpty(strTrim2)) {
                            p_0023.O_0011.O_0016(2, "请输入地址后保存");
                        } else {
                            if (strTrim.isEmpty()) {
                                strTrim = strTrim2;
                            }
                            addressItem.setLiveUrl(strTrim2);
                            addressItem.setLiveUrlName(strTrim);
                            p_0037.O_0076 o_00762 = o_0061.f3191O_0003;
                            boolean z = o_00762.f1223O_0006;
                            ArrayList<AddressItem> arrayList2 = o_0061.f3192O_0006;
                            if (z || !arrayList2.contains(addressItem)) {
                                boolean z2 = o_00762.f1223O_0006;
                                LivePlayActivity livePlayActivity2 = o_0061.f3194O_0009;
                                if (z2) {
                                    AddressItem addressItem2 = o_00762.f1226O_0008;
                                    int iIndexOf = arrayList2.indexOf(addressItem2);
                                    if (iIndexOf != -1) {
                                        for (AddressItem addressItem3 : arrayList2) {
                                            if (!addressItem3.equals(addressItem2) && addressItem3.getLiveUrlName().equals(strTrim)) {
                                                p_0023.O_0011.O_0016(2, "列表已存在相同名称");
                                                break;
                                            }
                                        }
                                        arrayList2.set(iIndexOf, addressItem);
                                        o_00762.f1223O_0006 = false;
                                        livePlayActivity2.O_0053(4);
                                        o_00762.O_0002(p_0051.O_0001.O_0002().f883O_0006);
                                        p_0023.O_0011.O_0016(0, "修改成功");
                                    } else {
                                        p_0023.O_0011.O_0016(1, "修改失败，该频道项不存在");
                                    }
                                } else {
                                    arrayList2.add(addressItem);
                                    o_00762.f1223O_0006 = false;
                                    livePlayActivity2.O_0053(4);
                                    o_00762.O_0002(p_0051.O_0001.O_0002().f883O_0006);
                                    o_0061.f3193O_0005.scrollToPosition(arrayList2.indexOf(addressItem));
                                    p_0023.O_0011.O_0016(0, "已添加");
                                }
                            } else {
                                p_0023.O_0011.O_0016(2, "列表已存在相同名称");
                            }
                        }
                        break;
                    case 1:
                        O_0061 o_00612 = this.f3188O_0002;
                        o_00612.f3189O_0001.setText("");
                        o_00612.f3190O_0002.setText("");
                        o_00612.f3191O_0003.f1223O_0006 = false;
                        break;
                    default:
                        O_0061 o_00613 = this.f3188O_0002;
                        o_00613.getClass();
                        o_00613.f3194O_0009.O_0022(5, LivePlayActivity.f2963O_0101);
                        o_00613.dismiss();
                        break;
                }
            }
        });
        if (p_0080.O_0006.O_0002().O_0005(this)) {
            return;
        }
        p_0080.O_0006.O_0002().O_0012(this);
    }

    @p_0080.O_0012(threadMode = ThreadMode.MAIN)
    public void refresh(p_0073.O_0001 o_0001) {
        int i = o_0001.f978O_0001;
        String str = o_0001.f979O_0002;
        if (i == 1) {
            this.f3189O_0001.setText(str);
        }
        if (o_0001.f978O_0001 == 2) {
            this.f3190O_0002.setText(str);
        }
    }
}
