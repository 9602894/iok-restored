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
import java.util.HashMap;
import java.util.Iterator;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class O_0043 extends O_0003 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final EditText f3169O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final EditText f3170O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final p_0037.O_0053 f3171O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final ArrayList f3172O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final CustomRecyclerView f3173O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final LivePlayActivity f3174O_0009;

    public O_0043(LivePlayActivity livePlayActivity) {
        super(livePlayActivity);
        this.f3174O_0009 = livePlayActivity;
        setContentView(R.layout.dialog_url_edit);
        setCanceledOnTouchOutside(true);
        ((TextView) findViewById(R.id.title)).setText("Headers配置");
        ImageView imageView = (ImageView) findViewById(R.id.ivQRCode);
        TextView textView = (TextView) findViewById(R.id.tvAddress);
        this.f3169O_0001 = (EditText) findViewById(R.id.input_liveName);
        EditText editText = (EditText) findViewById(R.id.input_live);
        this.f3170O_0002 = editText;
        editText.setHint("json格式:{\"User-Agent\":\"Player\"}");
        CustomRecyclerView customRecyclerView = (CustomRecyclerView) findViewById(R.id.mLiveUrlGridView);
        this.f3173O_0005 = customRecyclerView;
        ImageView imageView2 = (ImageView) findViewById(R.id.urlClearButton);
        imageView2.requestFocus();
        TextView textView2 = (TextView) findViewById(R.id.okButton);
        p_0023.O_0018 o_0018O_0004 = p_0023.O_0018.O_0004();
        ArrayList arrayList = new ArrayList();
        o_0018O_0004.getClass();
        ArrayList arrayList2 = (ArrayList) Hawk.get("live_headers_list", arrayList);
        this.f3172O_0006 = arrayList2;
        customRecyclerView.addItemDecoration(new p_0044.O_0008(6));
        p_0037.O_0053 o_0053 = new p_0037.O_0053();
        o_0053.f1183O_0001 = -1;
        o_0053.f1184O_0002 = livePlayActivity;
        o_0053.f1185O_0003 = this;
        o_0053.f1187O_0005 = arrayList2;
        o_0053.setHasStableIds(true);
        this.f3171O_0003 = o_0053;
        customRecyclerView.setAdapter(o_0053);
        o_0053.setOnSelectListener(new p_0023.O_0019(this, 14));
        final int i = 0;
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.github.tvbox.osc.ui.dialog.O_0055

            /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
            public final /* synthetic */ O_0043 f3168O_0002;

            {
                this.f3168O_0002 = O_0043.this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i) {
                    case 0:
                        O_0043 o_0043 = this.f3168O_0002;
                        String strTrim = o_0043.f3169O_0001.getText().toString().trim();
                        String strTrim2 = o_0043.f3170O_0002.getText().toString().trim();
                        AddressItem addressItem = new AddressItem();
                        if (TextUtils.isEmpty(strTrim2)) {
                            p_0023.O_0011.O_0016(2, "请输入地址后保存");
                        } else {
                            if (strTrim.isEmpty()) {
                                strTrim = strTrim2;
                            }
                            addressItem.setLiveUrl(strTrim2);
                            addressItem.setLiveUrlName(strTrim);
                            p_0037.O_0053 o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1 = o_0043.f3171O_0003;
                            boolean z = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1.f1186O_0006;
                            ArrayList<AddressItem> arrayList3 = o_0043.f3172O_0006;
                            if (!z && arrayList3.contains(addressItem)) {
                                p_0023.O_0011.O_0016(2, "列表已存在相同名称");
                            } else if (o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1.f1186O_0006) {
                                AddressItem addressItem2 = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1.f1189O_0008;
                                int iIndexOf = arrayList3.indexOf(addressItem2);
                                if (iIndexOf != -1) {
                                    for (AddressItem addressItem3 : arrayList3) {
                                        if (!addressItem3.equals(addressItem2) && addressItem3.getLiveUrlName().equals(strTrim)) {
                                            p_0023.O_0011.O_0016(2, "列表已存在相同名称");
                                            break;
                                        }
                                    }
                                    arrayList3.set(iIndexOf, addressItem);
                                    o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1.notifyItemChanged(iIndexOf);
                                    o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1.f1186O_0006 = false;
                                    p_0023.O_0018.O_0004().getClass();
                                    Hawk.put("live_headers_list", arrayList3);
                                    if (o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1.f1190O_0010) {
                                        p_0023.O_0018.O_0004().getClass();
                                        Hawk.put("HEADERS地址", addressItem);
                                        O_0043.O_0008(strTrim2, o_0043.f3174O_0009);
                                    }
                                } else {
                                    o_0043.O_0009(addressItem);
                                }
                                p_0023.O_0011.O_0016(0, "修改成功");
                            } else {
                                o_0043.O_0009(addressItem);
                                p_0023.O_0011.O_0016(0, "已添加");
                            }
                        }
                        break;
                    case 1:
                        O_0043 o_00432 = this.f3168O_0002;
                        o_00432.f3169O_0001.setText("");
                        o_00432.f3170O_0002.setText("");
                        o_00432.f3171O_0003.f1186O_0006 = false;
                        break;
                    default:
                        O_0043 o_00433 = this.f3168O_0002;
                        o_00433.getClass();
                        o_00433.f3174O_0009.O_0022(3, LivePlayActivity.f2963O_0101);
                        o_00433.dismiss();
                        break;
                }
            }
        });
        final int i2 = 1;
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.github.tvbox.osc.ui.dialog.O_0055

            /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
            public final /* synthetic */ O_0043 f3168O_0002;

            {
                this.f3168O_0002 = O_0043.this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i2) {
                    case 0:
                        O_0043 o_0043 = this.f3168O_0002;
                        String strTrim = o_0043.f3169O_0001.getText().toString().trim();
                        String strTrim2 = o_0043.f3170O_0002.getText().toString().trim();
                        AddressItem addressItem = new AddressItem();
                        if (TextUtils.isEmpty(strTrim2)) {
                            p_0023.O_0011.O_0016(2, "请输入地址后保存");
                        } else {
                            if (strTrim.isEmpty()) {
                                strTrim = strTrim2;
                            }
                            addressItem.setLiveUrl(strTrim2);
                            addressItem.setLiveUrlName(strTrim);
                            p_0037.O_0053 o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1 = o_0043.f3171O_0003;
                            boolean z = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1.f1186O_0006;
                            ArrayList<AddressItem> arrayList3 = o_0043.f3172O_0006;
                            if (!z && arrayList3.contains(addressItem)) {
                                p_0023.O_0011.O_0016(2, "列表已存在相同名称");
                            } else if (o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1.f1186O_0006) {
                                AddressItem addressItem2 = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1.f1189O_0008;
                                int iIndexOf = arrayList3.indexOf(addressItem2);
                                if (iIndexOf != -1) {
                                    for (AddressItem addressItem3 : arrayList3) {
                                        if (!addressItem3.equals(addressItem2) && addressItem3.getLiveUrlName().equals(strTrim)) {
                                            p_0023.O_0011.O_0016(2, "列表已存在相同名称");
                                            break;
                                        }
                                    }
                                    arrayList3.set(iIndexOf, addressItem);
                                    o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1.notifyItemChanged(iIndexOf);
                                    o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1.f1186O_0006 = false;
                                    p_0023.O_0018.O_0004().getClass();
                                    Hawk.put("live_headers_list", arrayList3);
                                    if (o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1.f1190O_0010) {
                                        p_0023.O_0018.O_0004().getClass();
                                        Hawk.put("HEADERS地址", addressItem);
                                        O_0043.O_0008(strTrim2, o_0043.f3174O_0009);
                                    }
                                } else {
                                    o_0043.O_0009(addressItem);
                                }
                                p_0023.O_0011.O_0016(0, "修改成功");
                            } else {
                                o_0043.O_0009(addressItem);
                                p_0023.O_0011.O_0016(0, "已添加");
                            }
                        }
                        break;
                    case 1:
                        O_0043 o_00432 = this.f3168O_0002;
                        o_00432.f3169O_0001.setText("");
                        o_00432.f3170O_0002.setText("");
                        o_00432.f3171O_0003.f1186O_0006 = false;
                        break;
                    default:
                        O_0043 o_00433 = this.f3168O_0002;
                        o_00433.getClass();
                        o_00433.f3174O_0009.O_0022(3, LivePlayActivity.f2963O_0101);
                        o_00433.dismiss();
                        break;
                }
            }
        });
        textView.setText("扫码输入(点击二维码查看说明)\n" + LivePlayActivity.f2963O_0101);
        imageView.setImageBitmap(LivePlayActivity.f2962O_0100);
        final int i3 = 2;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.github.tvbox.osc.ui.dialog.O_0055

            /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
            public final /* synthetic */ O_0043 f3168O_0002;

            {
                this.f3168O_0002 = O_0043.this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i3) {
                    case 0:
                        O_0043 o_0043 = this.f3168O_0002;
                        String strTrim = o_0043.f3169O_0001.getText().toString().trim();
                        String strTrim2 = o_0043.f3170O_0002.getText().toString().trim();
                        AddressItem addressItem = new AddressItem();
                        if (TextUtils.isEmpty(strTrim2)) {
                            p_0023.O_0011.O_0016(2, "请输入地址后保存");
                        } else {
                            if (strTrim.isEmpty()) {
                                strTrim = strTrim2;
                            }
                            addressItem.setLiveUrl(strTrim2);
                            addressItem.setLiveUrlName(strTrim);
                            p_0037.O_0053 o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1 = o_0043.f3171O_0003;
                            boolean z = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1.f1186O_0006;
                            ArrayList<AddressItem> arrayList3 = o_0043.f3172O_0006;
                            if (!z && arrayList3.contains(addressItem)) {
                                p_0023.O_0011.O_0016(2, "列表已存在相同名称");
                            } else if (o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1.f1186O_0006) {
                                AddressItem addressItem2 = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1.f1189O_0008;
                                int iIndexOf = arrayList3.indexOf(addressItem2);
                                if (iIndexOf != -1) {
                                    for (AddressItem addressItem3 : arrayList3) {
                                        if (!addressItem3.equals(addressItem2) && addressItem3.getLiveUrlName().equals(strTrim)) {
                                            p_0023.O_0011.O_0016(2, "列表已存在相同名称");
                                            break;
                                        }
                                    }
                                    arrayList3.set(iIndexOf, addressItem);
                                    o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1.notifyItemChanged(iIndexOf);
                                    o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1.f1186O_0006 = false;
                                    p_0023.O_0018.O_0004().getClass();
                                    Hawk.put("live_headers_list", arrayList3);
                                    if (o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1.f1190O_0010) {
                                        p_0023.O_0018.O_0004().getClass();
                                        Hawk.put("HEADERS地址", addressItem);
                                        O_0043.O_0008(strTrim2, o_0043.f3174O_0009);
                                    }
                                } else {
                                    o_0043.O_0009(addressItem);
                                }
                                p_0023.O_0011.O_0016(0, "修改成功");
                            } else {
                                o_0043.O_0009(addressItem);
                                p_0023.O_0011.O_0016(0, "已添加");
                            }
                        }
                        break;
                    case 1:
                        O_0043 o_00432 = this.f3168O_0002;
                        o_00432.f3169O_0001.setText("");
                        o_00432.f3170O_0002.setText("");
                        o_00432.f3171O_0003.f1186O_0006 = false;
                        break;
                    default:
                        O_0043 o_00433 = this.f3168O_0002;
                        o_00433.getClass();
                        o_00433.f3174O_0009.O_0022(3, LivePlayActivity.f2963O_0101);
                        o_00433.dismiss();
                        break;
                }
            }
        });
        if (p_0080.O_0006.O_0002().O_0005(this)) {
            return;
        }
        p_0080.O_0006.O_0002().O_0012(this);
    }

    public static void O_0008(String str, LivePlayActivity livePlayActivity) {
        HashMap map;
        if (str == null) {
            map = null;
        } else {
            try {
                HashMap map2 = new HashMap();
                JSONObject jSONObject = new JSONObject(str);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map2.put(next, jSONObject.getString(next));
                }
                map = map2;
            } catch (JSONException e) {
                p_0023.O_0011.O_0016(1, "headers参数格式错误" + e.getMessage());
                return;
            }
        }
        p_0023.O_0018.O_0004().getClass();
        Hawk.put("all_headers_hashmap", map);
        livePlayActivity.O_0026();
    }

    public final void O_0009(AddressItem addressItem) {
        ArrayList arrayList = this.f3172O_0006;
        arrayList.add(addressItem);
        int iIndexOf = arrayList.indexOf(addressItem);
        p_0037.O_0053 o_0053 = this.f3171O_0003;
        o_0053.notifyItemInserted(iIndexOf);
        o_0053.notifyItemChanged(arrayList.indexOf(addressItem));
        o_0053.f1186O_0006 = false;
        p_0023.O_0018.O_0004().getClass();
        Hawk.put("live_headers_list", arrayList);
        this.f3173O_0005.scrollToPosition(arrayList.indexOf(addressItem));
    }

    @p_0080.O_0012(threadMode = ThreadMode.MAIN)
    public void refresh(p_0073.O_0001 o_0001) {
        int i = o_0001.f978O_0001;
        String str = o_0001.f979O_0002;
        if (i == 1) {
            this.f3169O_0001.setText(str);
        }
        if (o_0001.f978O_0001 == 2) {
            this.f3170O_0002.setText(str);
        }
    }
}
