package com.github.tvbox.osc.ui.dialog;

import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.github.tvbox.osc.bean.AddressItem;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.github.tvbox.osc.ui.tv.CustomView.CustomRecyclerView;
import com.orhanobut.hawk.Hawk;
import com.player.ku9pz.R;
import java.util.ArrayList;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes.dex */
public final class O_0070 extends O_0003 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final EditText f3209O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final EditText f3210O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final p_0037.O_0044 f3211O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final ArrayList f3212O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final CustomRecyclerView f3213O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final LivePlayActivity f3214O_0009;

    public O_0070(LivePlayActivity livePlayActivity) {
        super(livePlayActivity);
        this.f3214O_0009 = livePlayActivity;
        setContentView(R.layout.dialog_url_edit);
        setCanceledOnTouchOutside(true);
        ((TextView) findViewById(R.id.title)).setText("列表订阅");
        ImageView imageView = (ImageView) findViewById(R.id.ivQRCode);
        TextView textView = (TextView) findViewById(R.id.tvAddress);
        this.f3209O_0001 = (EditText) findViewById(R.id.input_liveName);
        EditText editText = (EditText) findViewById(R.id.input_live);
        this.f3210O_0002 = editText;
        editText.setHint("地址(点击左侧提示按钮配置headers)");
        CustomRecyclerView customRecyclerView = (CustomRecyclerView) findViewById(R.id.mLiveUrlGridView);
        this.f3213O_0005 = customRecyclerView;
        ImageView imageView2 = (ImageView) findViewById(R.id.urlTypeButton);
        imageView2.setVisibility(0);
        ImageView imageView3 = (ImageView) findViewById(R.id.urlClearButton);
        imageView3.requestFocus();
        TextView textView2 = (TextView) findViewById(R.id.okButton);
        p_0023.O_0018.O_0004().getClass();
        ArrayList arrayList = (ArrayList) Hawk.get("live_url_list", new ArrayList());
        this.f3212O_0006 = arrayList;
        customRecyclerView.addItemDecoration(new p_0044.O_0008(6));
        p_0037.O_0044 o_0044 = new p_0037.O_0044();
        o_0044.f1250O_0001 = -1;
        o_0044.f1251O_0002 = livePlayActivity;
        o_0044.f1252O_0003 = this;
        o_0044.f1254O_0005 = arrayList;
        o_0044.setHasStableIds(true);
        this.f3211O_0003 = o_0044;
        customRecyclerView.setAdapter(o_0044);
        o_0044.setOnSelectListener(new p_0023.O_0019(this, 16));
        final int i = 0;
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.github.tvbox.osc.ui.dialog.O_0086

            /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
            public final /* synthetic */ O_0070 f3204O_0002;

            {
                this.f3204O_0002 = O_0070.this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i) {
                    case 0:
                        O_0070 o_0070 = this.f3204O_0002;
                        String strTrim = o_0070.f3209O_0001.getText().toString().trim();
                        String strTrim2 = o_0070.f3210O_0002.getText().toString().trim();
                        AddressItem addressItem = new AddressItem();
                        if (TextUtils.isEmpty(strTrim2)) {
                            p_0023.O_0011.O_0016(2, "请输入地址后保存");
                        } else {
                            if (strTrim.isEmpty()) {
                                strTrim = strTrim2;
                            }
                            O_0070.O_0008(addressItem, strTrim2);
                            addressItem.setLiveUrlName(strTrim);
                            addressItem.setItemId(p_0023.O_0011.O_0006(strTrim + "_" + strTrim2, "MD5"));
                            addressItem.setSelected(false);
                            p_0037.O_0044 o_00442 = o_0070.f3211O_0003;
                            boolean z = o_00442.f1253O_0006;
                            ArrayList<AddressItem> arrayList2 = o_0070.f3212O_0006;
                            if (!z && arrayList2.contains(addressItem)) {
                                p_0023.O_0011.O_0016(2, "列表已存在相同名称");
                            } else if (o_00442.f1253O_0006) {
                                AddressItem addressItem2 = o_00442.f1256O_0008;
                                int iIndexOf = arrayList2.indexOf(addressItem2);
                                if (iIndexOf != -1) {
                                    for (AddressItem addressItem3 : arrayList2) {
                                        if (!addressItem3.equals(addressItem2) && addressItem3.getLiveUrlName().equals(strTrim)) {
                                            p_0023.O_0011.O_0016(2, "列表已存在相同名称");
                                            break;
                                        }
                                    }
                                    if (o_00442.f1256O_0008.isSelected()) {
                                        addressItem.setSelected(true);
                                        o_00442.O_0002(addressItem);
                                    }
                                    arrayList2.set(iIndexOf, addressItem);
                                    o_00442.notifyItemChanged(iIndexOf);
                                    o_00442.f1253O_0006 = false;
                                    p_0023.O_0018.O_0004().getClass();
                                    p_0023.O_0018.O_0083(arrayList2);
                                } else {
                                    o_0070.O_0009(addressItem);
                                }
                                p_0023.O_0011.O_0016(0, "修改成功");
                            } else {
                                o_0070.O_0009(addressItem);
                                p_0023.O_0011.O_0016(0, "已添加");
                            }
                        }
                        break;
                    case 1:
                        O_0070 o_00702 = this.f3204O_0002;
                        o_00702.f3209O_0001.setText("");
                        o_00702.f3210O_0002.setText("");
                        o_00702.f3211O_0003.f1253O_0006 = false;
                        break;
                    default:
                        O_0070 o_00703 = this.f3204O_0002;
                        o_00703.getClass();
                        o_00703.f3214O_0009.O_0022(0, LivePlayActivity.f2963O_0101);
                        o_00703.dismiss();
                        break;
                }
            }
        });
        final int i2 = 1;
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: com.github.tvbox.osc.ui.dialog.O_0086

            /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
            public final /* synthetic */ O_0070 f3204O_0002;

            {
                this.f3204O_0002 = O_0070.this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i2) {
                    case 0:
                        O_0070 o_0070 = this.f3204O_0002;
                        String strTrim = o_0070.f3209O_0001.getText().toString().trim();
                        String strTrim2 = o_0070.f3210O_0002.getText().toString().trim();
                        AddressItem addressItem = new AddressItem();
                        if (TextUtils.isEmpty(strTrim2)) {
                            p_0023.O_0011.O_0016(2, "请输入地址后保存");
                        } else {
                            if (strTrim.isEmpty()) {
                                strTrim = strTrim2;
                            }
                            O_0070.O_0008(addressItem, strTrim2);
                            addressItem.setLiveUrlName(strTrim);
                            addressItem.setItemId(p_0023.O_0011.O_0006(strTrim + "_" + strTrim2, "MD5"));
                            addressItem.setSelected(false);
                            p_0037.O_0044 o_00442 = o_0070.f3211O_0003;
                            boolean z = o_00442.f1253O_0006;
                            ArrayList<AddressItem> arrayList2 = o_0070.f3212O_0006;
                            if (!z && arrayList2.contains(addressItem)) {
                                p_0023.O_0011.O_0016(2, "列表已存在相同名称");
                            } else if (o_00442.f1253O_0006) {
                                AddressItem addressItem2 = o_00442.f1256O_0008;
                                int iIndexOf = arrayList2.indexOf(addressItem2);
                                if (iIndexOf != -1) {
                                    for (AddressItem addressItem3 : arrayList2) {
                                        if (!addressItem3.equals(addressItem2) && addressItem3.getLiveUrlName().equals(strTrim)) {
                                            p_0023.O_0011.O_0016(2, "列表已存在相同名称");
                                            break;
                                        }
                                    }
                                    if (o_00442.f1256O_0008.isSelected()) {
                                        addressItem.setSelected(true);
                                        o_00442.O_0002(addressItem);
                                    }
                                    arrayList2.set(iIndexOf, addressItem);
                                    o_00442.notifyItemChanged(iIndexOf);
                                    o_00442.f1253O_0006 = false;
                                    p_0023.O_0018.O_0004().getClass();
                                    p_0023.O_0018.O_0083(arrayList2);
                                } else {
                                    o_0070.O_0009(addressItem);
                                }
                                p_0023.O_0011.O_0016(0, "修改成功");
                            } else {
                                o_0070.O_0009(addressItem);
                                p_0023.O_0011.O_0016(0, "已添加");
                            }
                        }
                        break;
                    case 1:
                        O_0070 o_00702 = this.f3204O_0002;
                        o_00702.f3209O_0001.setText("");
                        o_00702.f3210O_0002.setText("");
                        o_00702.f3211O_0003.f1253O_0006 = false;
                        break;
                    default:
                        O_0070 o_00703 = this.f3204O_0002;
                        o_00703.getClass();
                        o_00703.f3214O_0009.O_0022(0, LivePlayActivity.f2963O_0101);
                        o_00703.dismiss();
                        break;
                }
            }
        });
        imageView2.setOnClickListener(new O_0057(this));
        textView.setText("扫码输入(点击二维码查看说明)\n" + LivePlayActivity.f2963O_0101);
        imageView.setImageBitmap(LivePlayActivity.f2962O_0100);
        final int i3 = 2;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.github.tvbox.osc.ui.dialog.O_0086

            /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
            public final /* synthetic */ O_0070 f3204O_0002;

            {
                this.f3204O_0002 = O_0070.this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i3) {
                    case 0:
                        O_0070 o_0070 = this.f3204O_0002;
                        String strTrim = o_0070.f3209O_0001.getText().toString().trim();
                        String strTrim2 = o_0070.f3210O_0002.getText().toString().trim();
                        AddressItem addressItem = new AddressItem();
                        if (TextUtils.isEmpty(strTrim2)) {
                            p_0023.O_0011.O_0016(2, "请输入地址后保存");
                        } else {
                            if (strTrim.isEmpty()) {
                                strTrim = strTrim2;
                            }
                            O_0070.O_0008(addressItem, strTrim2);
                            addressItem.setLiveUrlName(strTrim);
                            addressItem.setItemId(p_0023.O_0011.O_0006(strTrim + "_" + strTrim2, "MD5"));
                            addressItem.setSelected(false);
                            p_0037.O_0044 o_00442 = o_0070.f3211O_0003;
                            boolean z = o_00442.f1253O_0006;
                            ArrayList<AddressItem> arrayList2 = o_0070.f3212O_0006;
                            if (!z && arrayList2.contains(addressItem)) {
                                p_0023.O_0011.O_0016(2, "列表已存在相同名称");
                            } else if (o_00442.f1253O_0006) {
                                AddressItem addressItem2 = o_00442.f1256O_0008;
                                int iIndexOf = arrayList2.indexOf(addressItem2);
                                if (iIndexOf != -1) {
                                    for (AddressItem addressItem3 : arrayList2) {
                                        if (!addressItem3.equals(addressItem2) && addressItem3.getLiveUrlName().equals(strTrim)) {
                                            p_0023.O_0011.O_0016(2, "列表已存在相同名称");
                                            break;
                                        }
                                    }
                                    if (o_00442.f1256O_0008.isSelected()) {
                                        addressItem.setSelected(true);
                                        o_00442.O_0002(addressItem);
                                    }
                                    arrayList2.set(iIndexOf, addressItem);
                                    o_00442.notifyItemChanged(iIndexOf);
                                    o_00442.f1253O_0006 = false;
                                    p_0023.O_0018.O_0004().getClass();
                                    p_0023.O_0018.O_0083(arrayList2);
                                } else {
                                    o_0070.O_0009(addressItem);
                                }
                                p_0023.O_0011.O_0016(0, "修改成功");
                            } else {
                                o_0070.O_0009(addressItem);
                                p_0023.O_0011.O_0016(0, "已添加");
                            }
                        }
                        break;
                    case 1:
                        O_0070 o_00702 = this.f3204O_0002;
                        o_00702.f3209O_0001.setText("");
                        o_00702.f3210O_0002.setText("");
                        o_00702.f3211O_0003.f1253O_0006 = false;
                        break;
                    default:
                        O_0070 o_00703 = this.f3204O_0002;
                        o_00703.getClass();
                        o_00703.f3214O_0009.O_0022(0, LivePlayActivity.f2963O_0101);
                        o_00703.dismiss();
                        break;
                }
            }
        });
        if (p_0080.O_0006.O_0002().O_0005(this)) {
            return;
        }
        p_0080.O_0006.O_0002().O_0012(this);
    }

    public static void O_0008(AddressItem addressItem, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.has("url") ? jSONObject.getString("url") : "";
            String string2 = jSONObject.has("user") ? jSONObject.getString("user") : "";
            String string3 = jSONObject.has("pass") ? jSONObject.getString("pass") : "";
            String string4 = jSONObject.has("headers") ? jSONObject.getString("headers") : "";
            String string5 = jSONObject.has(IjkMediaMeta.IJKM_KEY_FORMAT) ? jSONObject.getString(IjkMediaMeta.IJKM_KEY_FORMAT) : "";
            boolean zEquals = "true".equals(jSONObject.has("b64decode") ? jSONObject.getString("b64decode") : "false");
            if ("xtream".equals(string5)) {
                string = string + "/get.php?username=" + string2 + "&password=" + string3 + "&type=m3u_plus&output=ts";
            }
            addressItem.setLiveUrl(str);
            addressItem.setRequestUrl(string);
            addressItem.setUser(string2);
            addressItem.setPass(string3);
            addressItem.setHeaders(string4);
            addressItem.setFormat(string5);
            addressItem.setB64decode(zEquals);
        } catch (JSONException unused) {
            addressItem.setLiveUrl(str);
        }
    }

    public final void O_0009(AddressItem addressItem) {
        ArrayList arrayList = this.f3212O_0006;
        arrayList.add(addressItem);
        int iIndexOf = arrayList.indexOf(addressItem);
        p_0037.O_0044 o_0044 = this.f3211O_0003;
        o_0044.notifyItemInserted(iIndexOf);
        o_0044.notifyItemChanged(arrayList.indexOf(addressItem));
        o_0044.f1253O_0006 = false;
        p_0023.O_0018.O_0004().getClass();
        p_0023.O_0018.O_0083(arrayList);
        this.f3213O_0005.scrollToPosition(arrayList.indexOf(addressItem));
    }

    @p_0080.O_0012(threadMode = ThreadMode.MAIN)
    public void refresh(p_0073.O_0001 o_0001) {
        int i = o_0001.f978O_0001;
        String str = o_0001.f979O_0002;
        if (i == 1) {
            this.f3209O_0001.setText(str);
        }
        if (o_0001.f978O_0001 == 2) {
            this.f3210O_0002.setText(str);
        }
    }
}
