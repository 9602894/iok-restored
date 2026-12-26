package com.github.tvbox.osc.ui.dialog;

import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.github.tvbox.osc.bean.AddressItem;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.github.tvbox.osc.ui.tv.CustomView.CustomRecyclerView;
import com.orhanobut.hawk.Hawk;
import com.player.ku9pz.R;
import java.util.ArrayList;
import java.util.Arrays;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public final class O_0041 extends O_0003 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final EditText f3157O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final EditText f3158O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final p_0037.O_0043 f3159O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final ArrayList f3160O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final TextView f3161O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final TextView f3162O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public final LivePlayActivity f3163O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public final CustomRecyclerView f3164O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public final ArrayList f3165O_0007;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public final ArrayList f3166O_0012;

    public O_0041(LivePlayActivity livePlayActivity) {
        super(livePlayActivity);
        this.f3165O_0007 = new ArrayList(Arrays.asList("EPG时间偏移设置", "EPG缓存至外部储存"));
        this.f3166O_0012 = new ArrayList(Arrays.asList("关闭缓存", "每天2点", "每天4点", "每天6点", "每天8点", "每天10点", "每天12点", "每天14点", "每天16点", "每天18点", "每天20点", "每天22点"));
        this.f3163O_0008 = livePlayActivity;
        setContentView(R.layout.dialog_url_edit);
        setCanceledOnTouchOutside(true);
        ((TextView) findViewById(R.id.title)).setText("EPG订阅");
        ImageView imageView = (ImageView) findViewById(R.id.ivQRCode);
        TextView textView = (TextView) findViewById(R.id.tvAddress);
        this.f3157O_0001 = (EditText) findViewById(R.id.input_liveName);
        EditText editText = (EditText) findViewById(R.id.input_live);
        this.f3158O_0002 = editText;
        editText.setHint("地址(点击左侧提示按钮配置headers)");
        ((TextView) findViewById(R.id.typeHint)).setText("其他设置");
        ((TextView) findViewById(R.id.cacheHint)).setText("缓存");
        this.f3161O_0005 = (TextView) findViewById(R.id.cacheText);
        this.f3161O_0005.setText((CharSequence) this.f3166O_0012.get(p_0023.O_0018.O_0004().O_0003()));
        CustomRecyclerView customRecyclerView = (CustomRecyclerView) findViewById(R.id.mLiveUrlGridView);
        this.f3164O_0010 = customRecyclerView;
        p_0023.O_0018.O_0004().getClass();
        ArrayList arrayList = (ArrayList) Hawk.get("live_epg_list", new ArrayList());
        this.f3160O_0006 = arrayList;
        customRecyclerView.addItemDecoration(new p_0044.O_0008(6));
        p_0037.O_0043 o_0043 = new p_0037.O_0043();
        o_0043.f1171O_0001 = -1;
        o_0043.f1172O_0002 = livePlayActivity;
        o_0043.f1173O_0003 = this;
        o_0043.f1175O_0005 = arrayList;
        o_0043.setHasStableIds(true);
        this.f3159O_0003 = o_0043;
        customRecyclerView.setAdapter(o_0043);
        ((LinearLayout) findViewById(R.id.epgSetGroup)).setVisibility(0);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.epgTypeGroup);
        LinearLayout linearLayout2 = (LinearLayout) findViewById(R.id.epgCacheGroup);
        ImageView imageView2 = (ImageView) findViewById(R.id.urlTypeButton);
        imageView2.setVisibility(0);
        TextView textView2 = (TextView) findViewById(R.id.jsonButton);
        this.f3162O_0009 = textView2;
        textView2.setVisibility(0);
        textView2.setText("XML");
        TextView textView3 = (TextView) findViewById(R.id.okButton);
        ImageView imageView3 = (ImageView) findViewById(R.id.urlClearButton);
        imageView3.requestFocus();
        o_0043.setOnSelectListener(new p_0023.O_0019(this, 13));
        textView2.setOnClickListener(new O_0030(this));
        final int i = 0;
        linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.github.tvbox.osc.ui.dialog.O_0028

            /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
            public final /* synthetic */ O_0041 f3152O_0002;

            {
                this.f3152O_0002 = O_0041.this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i) {
                    case 0:
                        O_0041 o_0041 = this.f3152O_0002;
                        ArrayList arrayList2 = o_0041.f3165O_0007;
                        LivePlayActivity livePlayActivity2 = o_0041.f3163O_0008;
                        O_0019 o_0019 = new O_0019(livePlayActivity2, R.style.CustomDialogStyleDim);
                        o_0019.setContentView(R.layout.dialog_theme);
                        o_0019.setCanceledOnTouchOutside(true);
                        CustomRecyclerView customRecyclerView2 = (CustomRecyclerView) o_0019.findViewById(R.id.theme_GridView);
                        customRecyclerView2.addItemDecoration(new p_0044.O_0008(6));
                        p_0037.O_0014 o_0014 = new p_0037.O_0014(livePlayActivity2, arrayList2);
                        customRecyclerView2.setAdapter(o_0014);
                        o_0014.setOnSelectListener(new p_0023.O_0020(o_0019, o_0014, 13));
                        customRecyclerView2.setOnItemListener(new p_0023.O_0019(o_0014, 12));
                        o_0019.show();
                        break;
                    case 1:
                        O_0041 o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o001 = this.f3152O_0002;
                        ArrayList arrayList3 = o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o001.f3166O_0012;
                        LivePlayActivity livePlayActivity3 = o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o001.f3163O_0008;
                        O_0021 o_0021 = new O_0021(livePlayActivity3, R.style.CustomDialogStyleDim);
                        o_0021.setContentView(R.layout.dialog_theme);
                        o_0021.setCanceledOnTouchOutside(true);
                        CustomRecyclerView customRecyclerView3 = (CustomRecyclerView) o_0021.findViewById(R.id.theme_GridView);
                        o_0021.f3123O_0001 = customRecyclerView3;
                        customRecyclerView3.addItemDecoration(new p_0044.O_0008(6));
                        p_0037.O_0007 o_0007 = new p_0037.O_0007(livePlayActivity3, arrayList3);
                        customRecyclerView3.setAdapter(o_0007);
                        o_0007.setOnSelectListener(new O_0018(o_0021, o_0007, 0));
                        customRecyclerView3.setOnItemListener(new O_0018(o_0021, o_0007, 1));
                        o_0021.show();
                        int iO_0003 = p_0023.O_0018.O_0004().O_0003();
                        customRecyclerView3.O_0006(iO_0003);
                        customRecyclerView3.setSelection(iO_0003);
                        break;
                    case 2:
                        O_0041 o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o002 = this.f3152O_0002;
                        String strTrim = o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o002.f3157O_0001.getText().toString().trim();
                        String strTrim2 = o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o002.f3158O_0002.getText().toString().trim();
                        String string = o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o002.f3162O_0009.getText().toString();
                        AddressItem addressItem = new AddressItem();
                        if (TextUtils.isEmpty(strTrim2)) {
                            p_0023.O_0011.O_0016(2, "请输入地址后保存");
                        } else {
                            if (strTrim.isEmpty()) {
                                strTrim = strTrim2;
                            }
                            O_0070.O_0008(addressItem, strTrim2);
                            addressItem.setLiveUrlName(strTrim);
                            addressItem.setFormat(string);
                            p_0037.O_0043 o_00432 = o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o002.f3159O_0003;
                            boolean z = o_00432.f1174O_0006;
                            ArrayList<AddressItem> arrayList4 = o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o002.f3160O_0006;
                            if (!z && arrayList4.contains(addressItem)) {
                                p_0023.O_0011.O_0016(2, "列表已存在相同名称");
                            } else if (o_00432.f1174O_0006) {
                                AddressItem addressItem2 = o_00432.f1177O_0008;
                                int iIndexOf = arrayList4.indexOf(addressItem2);
                                if (iIndexOf != -1) {
                                    for (AddressItem addressItem3 : arrayList4) {
                                        if (!addressItem3.equals(addressItem2) && addressItem3.getLiveUrlName().equals(strTrim)) {
                                            p_0023.O_0011.O_0016(2, "列表已存在相同名称");
                                            break;
                                        }
                                    }
                                    if (o_00432.f1177O_0008.isSelected()) {
                                        addressItem.setSelected(true);
                                        if (!TextUtils.isEmpty(addressItem.getRequestUrl())) {
                                            if ("XML".equals(addressItem.getFormat())) {
                                                p_0047.O_0001.O_0013(new p_0037.O_0038(addressItem, 2));
                                            }
                                        }
                                    }
                                    arrayList4.set(iIndexOf, addressItem);
                                    o_00432.notifyItemChanged(iIndexOf);
                                    o_00432.f1174O_0006 = false;
                                    p_0023.O_0018.O_0004().getClass();
                                    Hawk.put("live_epg_list", arrayList4);
                                } else {
                                    o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o002.O_0009(addressItem);
                                }
                                p_0023.O_0011.O_0016(0, "修改成功");
                            } else {
                                o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o002.O_0009(addressItem);
                                p_0023.O_0011.O_0016(0, "已添加");
                            }
                        }
                        break;
                    case 3:
                        O_0041 o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o003 = this.f3152O_0002;
                        o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o003.f3157O_0001.setText("");
                        o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o003.f3158O_0002.setText("");
                        o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o003.f3159O_0003.f1174O_0006 = false;
                        break;
                    default:
                        O_0041 o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o004 = this.f3152O_0002;
                        o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o004.getClass();
                        o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o004.f3163O_0008.O_0022(1, LivePlayActivity.f2963O_0101);
                        o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o004.dismiss();
                        break;
                }
            }
        });
        final int i2 = 1;
        linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.github.tvbox.osc.ui.dialog.O_0028

            /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
            public final /* synthetic */ O_0041 f3152O_0002;

            {
                this.f3152O_0002 = O_0041.this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i2) {
                    case 0:
                        O_0041 o_0041 = this.f3152O_0002;
                        ArrayList arrayList2 = o_0041.f3165O_0007;
                        LivePlayActivity livePlayActivity2 = o_0041.f3163O_0008;
                        O_0019 o_0019 = new O_0019(livePlayActivity2, R.style.CustomDialogStyleDim);
                        o_0019.setContentView(R.layout.dialog_theme);
                        o_0019.setCanceledOnTouchOutside(true);
                        CustomRecyclerView customRecyclerView2 = (CustomRecyclerView) o_0019.findViewById(R.id.theme_GridView);
                        customRecyclerView2.addItemDecoration(new p_0044.O_0008(6));
                        p_0037.O_0014 o_0014 = new p_0037.O_0014(livePlayActivity2, arrayList2);
                        customRecyclerView2.setAdapter(o_0014);
                        o_0014.setOnSelectListener(new p_0023.O_0020(o_0019, o_0014, 13));
                        customRecyclerView2.setOnItemListener(new p_0023.O_0019(o_0014, 12));
                        o_0019.show();
                        break;
                    case 1:
                        O_0041 o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o001 = this.f3152O_0002;
                        ArrayList arrayList3 = o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o001.f3166O_0012;
                        LivePlayActivity livePlayActivity3 = o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o001.f3163O_0008;
                        O_0021 o_0021 = new O_0021(livePlayActivity3, R.style.CustomDialogStyleDim);
                        o_0021.setContentView(R.layout.dialog_theme);
                        o_0021.setCanceledOnTouchOutside(true);
                        CustomRecyclerView customRecyclerView3 = (CustomRecyclerView) o_0021.findViewById(R.id.theme_GridView);
                        o_0021.f3123O_0001 = customRecyclerView3;
                        customRecyclerView3.addItemDecoration(new p_0044.O_0008(6));
                        p_0037.O_0007 o_0007 = new p_0037.O_0007(livePlayActivity3, arrayList3);
                        customRecyclerView3.setAdapter(o_0007);
                        o_0007.setOnSelectListener(new O_0018(o_0021, o_0007, 0));
                        customRecyclerView3.setOnItemListener(new O_0018(o_0021, o_0007, 1));
                        o_0021.show();
                        int iO_0003 = p_0023.O_0018.O_0004().O_0003();
                        customRecyclerView3.O_0006(iO_0003);
                        customRecyclerView3.setSelection(iO_0003);
                        break;
                    case 2:
                        O_0041 o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o002 = this.f3152O_0002;
                        String strTrim = o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o002.f3157O_0001.getText().toString().trim();
                        String strTrim2 = o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o002.f3158O_0002.getText().toString().trim();
                        String string = o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o002.f3162O_0009.getText().toString();
                        AddressItem addressItem = new AddressItem();
                        if (TextUtils.isEmpty(strTrim2)) {
                            p_0023.O_0011.O_0016(2, "请输入地址后保存");
                        } else {
                            if (strTrim.isEmpty()) {
                                strTrim = strTrim2;
                            }
                            O_0070.O_0008(addressItem, strTrim2);
                            addressItem.setLiveUrlName(strTrim);
                            addressItem.setFormat(string);
                            p_0037.O_0043 o_00432 = o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o002.f3159O_0003;
                            boolean z = o_00432.f1174O_0006;
                            ArrayList<AddressItem> arrayList4 = o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o002.f3160O_0006;
                            if (!z && arrayList4.contains(addressItem)) {
                                p_0023.O_0011.O_0016(2, "列表已存在相同名称");
                            } else if (o_00432.f1174O_0006) {
                                AddressItem addressItem2 = o_00432.f1177O_0008;
                                int iIndexOf = arrayList4.indexOf(addressItem2);
                                if (iIndexOf != -1) {
                                    for (AddressItem addressItem3 : arrayList4) {
                                        if (!addressItem3.equals(addressItem2) && addressItem3.getLiveUrlName().equals(strTrim)) {
                                            p_0023.O_0011.O_0016(2, "列表已存在相同名称");
                                            break;
                                        }
                                    }
                                    if (o_00432.f1177O_0008.isSelected()) {
                                        addressItem.setSelected(true);
                                        if (!TextUtils.isEmpty(addressItem.getRequestUrl())) {
                                            if ("XML".equals(addressItem.getFormat())) {
                                                p_0047.O_0001.O_0013(new p_0037.O_0038(addressItem, 2));
                                            }
                                        }
                                    }
                                    arrayList4.set(iIndexOf, addressItem);
                                    o_00432.notifyItemChanged(iIndexOf);
                                    o_00432.f1174O_0006 = false;
                                    p_0023.O_0018.O_0004().getClass();
                                    Hawk.put("live_epg_list", arrayList4);
                                } else {
                                    o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o002.O_0009(addressItem);
                                }
                                p_0023.O_0011.O_0016(0, "修改成功");
                            } else {
                                o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o002.O_0009(addressItem);
                                p_0023.O_0011.O_0016(0, "已添加");
                            }
                        }
                        break;
                    case 3:
                        O_0041 o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o003 = this.f3152O_0002;
                        o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o003.f3157O_0001.setText("");
                        o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o003.f3158O_0002.setText("");
                        o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o003.f3159O_0003.f1174O_0006 = false;
                        break;
                    default:
                        O_0041 o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o004 = this.f3152O_0002;
                        o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o004.getClass();
                        o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o004.f3163O_0008.O_0022(1, LivePlayActivity.f2963O_0101);
                        o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o004.dismiss();
                        break;
                }
            }
        });
        final int i3 = 2;
        textView3.setOnClickListener(new View.OnClickListener() { // from class: com.github.tvbox.osc.ui.dialog.O_0028

            /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
            public final /* synthetic */ O_0041 f3152O_0002;

            {
                this.f3152O_0002 = O_0041.this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i3) {
                    case 0:
                        O_0041 o_0041 = this.f3152O_0002;
                        ArrayList arrayList2 = o_0041.f3165O_0007;
                        LivePlayActivity livePlayActivity2 = o_0041.f3163O_0008;
                        O_0019 o_0019 = new O_0019(livePlayActivity2, R.style.CustomDialogStyleDim);
                        o_0019.setContentView(R.layout.dialog_theme);
                        o_0019.setCanceledOnTouchOutside(true);
                        CustomRecyclerView customRecyclerView2 = (CustomRecyclerView) o_0019.findViewById(R.id.theme_GridView);
                        customRecyclerView2.addItemDecoration(new p_0044.O_0008(6));
                        p_0037.O_0014 o_0014 = new p_0037.O_0014(livePlayActivity2, arrayList2);
                        customRecyclerView2.setAdapter(o_0014);
                        o_0014.setOnSelectListener(new p_0023.O_0020(o_0019, o_0014, 13));
                        customRecyclerView2.setOnItemListener(new p_0023.O_0019(o_0014, 12));
                        o_0019.show();
                        break;
                    case 1:
                        O_0041 o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o001 = this.f3152O_0002;
                        ArrayList arrayList3 = o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o001.f3166O_0012;
                        LivePlayActivity livePlayActivity3 = o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o001.f3163O_0008;
                        O_0021 o_0021 = new O_0021(livePlayActivity3, R.style.CustomDialogStyleDim);
                        o_0021.setContentView(R.layout.dialog_theme);
                        o_0021.setCanceledOnTouchOutside(true);
                        CustomRecyclerView customRecyclerView3 = (CustomRecyclerView) o_0021.findViewById(R.id.theme_GridView);
                        o_0021.f3123O_0001 = customRecyclerView3;
                        customRecyclerView3.addItemDecoration(new p_0044.O_0008(6));
                        p_0037.O_0007 o_0007 = new p_0037.O_0007(livePlayActivity3, arrayList3);
                        customRecyclerView3.setAdapter(o_0007);
                        o_0007.setOnSelectListener(new O_0018(o_0021, o_0007, 0));
                        customRecyclerView3.setOnItemListener(new O_0018(o_0021, o_0007, 1));
                        o_0021.show();
                        int iO_0003 = p_0023.O_0018.O_0004().O_0003();
                        customRecyclerView3.O_0006(iO_0003);
                        customRecyclerView3.setSelection(iO_0003);
                        break;
                    case 2:
                        O_0041 o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o002 = this.f3152O_0002;
                        String strTrim = o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o002.f3157O_0001.getText().toString().trim();
                        String strTrim2 = o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o002.f3158O_0002.getText().toString().trim();
                        String string = o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o002.f3162O_0009.getText().toString();
                        AddressItem addressItem = new AddressItem();
                        if (TextUtils.isEmpty(strTrim2)) {
                            p_0023.O_0011.O_0016(2, "请输入地址后保存");
                        } else {
                            if (strTrim.isEmpty()) {
                                strTrim = strTrim2;
                            }
                            O_0070.O_0008(addressItem, strTrim2);
                            addressItem.setLiveUrlName(strTrim);
                            addressItem.setFormat(string);
                            p_0037.O_0043 o_00432 = o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o002.f3159O_0003;
                            boolean z = o_00432.f1174O_0006;
                            ArrayList<AddressItem> arrayList4 = o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o002.f3160O_0006;
                            if (!z && arrayList4.contains(addressItem)) {
                                p_0023.O_0011.O_0016(2, "列表已存在相同名称");
                            } else if (o_00432.f1174O_0006) {
                                AddressItem addressItem2 = o_00432.f1177O_0008;
                                int iIndexOf = arrayList4.indexOf(addressItem2);
                                if (iIndexOf != -1) {
                                    for (AddressItem addressItem3 : arrayList4) {
                                        if (!addressItem3.equals(addressItem2) && addressItem3.getLiveUrlName().equals(strTrim)) {
                                            p_0023.O_0011.O_0016(2, "列表已存在相同名称");
                                            break;
                                        }
                                    }
                                    if (o_00432.f1177O_0008.isSelected()) {
                                        addressItem.setSelected(true);
                                        if (!TextUtils.isEmpty(addressItem.getRequestUrl())) {
                                            if ("XML".equals(addressItem.getFormat())) {
                                                p_0047.O_0001.O_0013(new p_0037.O_0038(addressItem, 2));
                                            }
                                        }
                                    }
                                    arrayList4.set(iIndexOf, addressItem);
                                    o_00432.notifyItemChanged(iIndexOf);
                                    o_00432.f1174O_0006 = false;
                                    p_0023.O_0018.O_0004().getClass();
                                    Hawk.put("live_epg_list", arrayList4);
                                } else {
                                    o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o002.O_0009(addressItem);
                                }
                                p_0023.O_0011.O_0016(0, "修改成功");
                            } else {
                                o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o002.O_0009(addressItem);
                                p_0023.O_0011.O_0016(0, "已添加");
                            }
                        }
                        break;
                    case 3:
                        O_0041 o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o003 = this.f3152O_0002;
                        o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o003.f3157O_0001.setText("");
                        o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o003.f3158O_0002.setText("");
                        o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o003.f3159O_0003.f1174O_0006 = false;
                        break;
                    default:
                        O_0041 o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o004 = this.f3152O_0002;
                        o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o004.getClass();
                        o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o004.f3163O_0008.O_0022(1, LivePlayActivity.f2963O_0101);
                        o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o004.dismiss();
                        break;
                }
            }
        });
        final int i4 = 3;
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: com.github.tvbox.osc.ui.dialog.O_0028

            /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
            public final /* synthetic */ O_0041 f3152O_0002;

            {
                this.f3152O_0002 = O_0041.this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i4) {
                    case 0:
                        O_0041 o_0041 = this.f3152O_0002;
                        ArrayList arrayList2 = o_0041.f3165O_0007;
                        LivePlayActivity livePlayActivity2 = o_0041.f3163O_0008;
                        O_0019 o_0019 = new O_0019(livePlayActivity2, R.style.CustomDialogStyleDim);
                        o_0019.setContentView(R.layout.dialog_theme);
                        o_0019.setCanceledOnTouchOutside(true);
                        CustomRecyclerView customRecyclerView2 = (CustomRecyclerView) o_0019.findViewById(R.id.theme_GridView);
                        customRecyclerView2.addItemDecoration(new p_0044.O_0008(6));
                        p_0037.O_0014 o_0014 = new p_0037.O_0014(livePlayActivity2, arrayList2);
                        customRecyclerView2.setAdapter(o_0014);
                        o_0014.setOnSelectListener(new p_0023.O_0020(o_0019, o_0014, 13));
                        customRecyclerView2.setOnItemListener(new p_0023.O_0019(o_0014, 12));
                        o_0019.show();
                        break;
                    case 1:
                        O_0041 o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o001 = this.f3152O_0002;
                        ArrayList arrayList3 = o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o001.f3166O_0012;
                        LivePlayActivity livePlayActivity3 = o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o001.f3163O_0008;
                        O_0021 o_0021 = new O_0021(livePlayActivity3, R.style.CustomDialogStyleDim);
                        o_0021.setContentView(R.layout.dialog_theme);
                        o_0021.setCanceledOnTouchOutside(true);
                        CustomRecyclerView customRecyclerView3 = (CustomRecyclerView) o_0021.findViewById(R.id.theme_GridView);
                        o_0021.f3123O_0001 = customRecyclerView3;
                        customRecyclerView3.addItemDecoration(new p_0044.O_0008(6));
                        p_0037.O_0007 o_0007 = new p_0037.O_0007(livePlayActivity3, arrayList3);
                        customRecyclerView3.setAdapter(o_0007);
                        o_0007.setOnSelectListener(new O_0018(o_0021, o_0007, 0));
                        customRecyclerView3.setOnItemListener(new O_0018(o_0021, o_0007, 1));
                        o_0021.show();
                        int iO_0003 = p_0023.O_0018.O_0004().O_0003();
                        customRecyclerView3.O_0006(iO_0003);
                        customRecyclerView3.setSelection(iO_0003);
                        break;
                    case 2:
                        O_0041 o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o002 = this.f3152O_0002;
                        String strTrim = o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o002.f3157O_0001.getText().toString().trim();
                        String strTrim2 = o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o002.f3158O_0002.getText().toString().trim();
                        String string = o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o002.f3162O_0009.getText().toString();
                        AddressItem addressItem = new AddressItem();
                        if (TextUtils.isEmpty(strTrim2)) {
                            p_0023.O_0011.O_0016(2, "请输入地址后保存");
                        } else {
                            if (strTrim.isEmpty()) {
                                strTrim = strTrim2;
                            }
                            O_0070.O_0008(addressItem, strTrim2);
                            addressItem.setLiveUrlName(strTrim);
                            addressItem.setFormat(string);
                            p_0037.O_0043 o_00432 = o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o002.f3159O_0003;
                            boolean z = o_00432.f1174O_0006;
                            ArrayList<AddressItem> arrayList4 = o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o002.f3160O_0006;
                            if (!z && arrayList4.contains(addressItem)) {
                                p_0023.O_0011.O_0016(2, "列表已存在相同名称");
                            } else if (o_00432.f1174O_0006) {
                                AddressItem addressItem2 = o_00432.f1177O_0008;
                                int iIndexOf = arrayList4.indexOf(addressItem2);
                                if (iIndexOf != -1) {
                                    for (AddressItem addressItem3 : arrayList4) {
                                        if (!addressItem3.equals(addressItem2) && addressItem3.getLiveUrlName().equals(strTrim)) {
                                            p_0023.O_0011.O_0016(2, "列表已存在相同名称");
                                            break;
                                        }
                                    }
                                    if (o_00432.f1177O_0008.isSelected()) {
                                        addressItem.setSelected(true);
                                        if (!TextUtils.isEmpty(addressItem.getRequestUrl())) {
                                            if ("XML".equals(addressItem.getFormat())) {
                                                p_0047.O_0001.O_0013(new p_0037.O_0038(addressItem, 2));
                                            }
                                        }
                                    }
                                    arrayList4.set(iIndexOf, addressItem);
                                    o_00432.notifyItemChanged(iIndexOf);
                                    o_00432.f1174O_0006 = false;
                                    p_0023.O_0018.O_0004().getClass();
                                    Hawk.put("live_epg_list", arrayList4);
                                } else {
                                    o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o002.O_0009(addressItem);
                                }
                                p_0023.O_0011.O_0016(0, "修改成功");
                            } else {
                                o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o002.O_0009(addressItem);
                                p_0023.O_0011.O_0016(0, "已添加");
                            }
                        }
                        break;
                    case 3:
                        O_0041 o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o003 = this.f3152O_0002;
                        o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o003.f3157O_0001.setText("");
                        o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o003.f3158O_0002.setText("");
                        o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o003.f3159O_0003.f1174O_0006 = false;
                        break;
                    default:
                        O_0041 o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o004 = this.f3152O_0002;
                        o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o004.getClass();
                        o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o004.f3163O_0008.O_0022(1, LivePlayActivity.f2963O_0101);
                        o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o004.dismiss();
                        break;
                }
            }
        });
        imageView2.setOnClickListener(new O_0038(this, 0));
        textView.setText("扫码输入(点击二维码查看说明)\n" + LivePlayActivity.f2963O_0101);
        imageView.setImageBitmap(LivePlayActivity.f2962O_0100);
        final int i5 = 4;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.github.tvbox.osc.ui.dialog.O_0028

            /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
            public final /* synthetic */ O_0041 f3152O_0002;

            {
                this.f3152O_0002 = O_0041.this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i5) {
                    case 0:
                        O_0041 o_0041 = this.f3152O_0002;
                        ArrayList arrayList2 = o_0041.f3165O_0007;
                        LivePlayActivity livePlayActivity2 = o_0041.f3163O_0008;
                        O_0019 o_0019 = new O_0019(livePlayActivity2, R.style.CustomDialogStyleDim);
                        o_0019.setContentView(R.layout.dialog_theme);
                        o_0019.setCanceledOnTouchOutside(true);
                        CustomRecyclerView customRecyclerView2 = (CustomRecyclerView) o_0019.findViewById(R.id.theme_GridView);
                        customRecyclerView2.addItemDecoration(new p_0044.O_0008(6));
                        p_0037.O_0014 o_0014 = new p_0037.O_0014(livePlayActivity2, arrayList2);
                        customRecyclerView2.setAdapter(o_0014);
                        o_0014.setOnSelectListener(new p_0023.O_0020(o_0019, o_0014, 13));
                        customRecyclerView2.setOnItemListener(new p_0023.O_0019(o_0014, 12));
                        o_0019.show();
                        break;
                    case 1:
                        O_0041 o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o001 = this.f3152O_0002;
                        ArrayList arrayList3 = o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o001.f3166O_0012;
                        LivePlayActivity livePlayActivity3 = o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o001.f3163O_0008;
                        O_0021 o_0021 = new O_0021(livePlayActivity3, R.style.CustomDialogStyleDim);
                        o_0021.setContentView(R.layout.dialog_theme);
                        o_0021.setCanceledOnTouchOutside(true);
                        CustomRecyclerView customRecyclerView3 = (CustomRecyclerView) o_0021.findViewById(R.id.theme_GridView);
                        o_0021.f3123O_0001 = customRecyclerView3;
                        customRecyclerView3.addItemDecoration(new p_0044.O_0008(6));
                        p_0037.O_0007 o_0007 = new p_0037.O_0007(livePlayActivity3, arrayList3);
                        customRecyclerView3.setAdapter(o_0007);
                        o_0007.setOnSelectListener(new O_0018(o_0021, o_0007, 0));
                        customRecyclerView3.setOnItemListener(new O_0018(o_0021, o_0007, 1));
                        o_0021.show();
                        int iO_0003 = p_0023.O_0018.O_0004().O_0003();
                        customRecyclerView3.O_0006(iO_0003);
                        customRecyclerView3.setSelection(iO_0003);
                        break;
                    case 2:
                        O_0041 o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o002 = this.f3152O_0002;
                        String strTrim = o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o002.f3157O_0001.getText().toString().trim();
                        String strTrim2 = o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o002.f3158O_0002.getText().toString().trim();
                        String string = o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o002.f3162O_0009.getText().toString();
                        AddressItem addressItem = new AddressItem();
                        if (TextUtils.isEmpty(strTrim2)) {
                            p_0023.O_0011.O_0016(2, "请输入地址后保存");
                        } else {
                            if (strTrim.isEmpty()) {
                                strTrim = strTrim2;
                            }
                            O_0070.O_0008(addressItem, strTrim2);
                            addressItem.setLiveUrlName(strTrim);
                            addressItem.setFormat(string);
                            p_0037.O_0043 o_00432 = o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o002.f3159O_0003;
                            boolean z = o_00432.f1174O_0006;
                            ArrayList<AddressItem> arrayList4 = o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o002.f3160O_0006;
                            if (!z && arrayList4.contains(addressItem)) {
                                p_0023.O_0011.O_0016(2, "列表已存在相同名称");
                            } else if (o_00432.f1174O_0006) {
                                AddressItem addressItem2 = o_00432.f1177O_0008;
                                int iIndexOf = arrayList4.indexOf(addressItem2);
                                if (iIndexOf != -1) {
                                    for (AddressItem addressItem3 : arrayList4) {
                                        if (!addressItem3.equals(addressItem2) && addressItem3.getLiveUrlName().equals(strTrim)) {
                                            p_0023.O_0011.O_0016(2, "列表已存在相同名称");
                                            break;
                                        }
                                    }
                                    if (o_00432.f1177O_0008.isSelected()) {
                                        addressItem.setSelected(true);
                                        if (!TextUtils.isEmpty(addressItem.getRequestUrl())) {
                                            if ("XML".equals(addressItem.getFormat())) {
                                                p_0047.O_0001.O_0013(new p_0037.O_0038(addressItem, 2));
                                            }
                                        }
                                    }
                                    arrayList4.set(iIndexOf, addressItem);
                                    o_00432.notifyItemChanged(iIndexOf);
                                    o_00432.f1174O_0006 = false;
                                    p_0023.O_0018.O_0004().getClass();
                                    Hawk.put("live_epg_list", arrayList4);
                                } else {
                                    o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o002.O_0009(addressItem);
                                }
                                p_0023.O_0011.O_0016(0, "修改成功");
                            } else {
                                o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o002.O_0009(addressItem);
                                p_0023.O_0011.O_0016(0, "已添加");
                            }
                        }
                        break;
                    case 3:
                        O_0041 o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o003 = this.f3152O_0002;
                        o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o003.f3157O_0001.setText("");
                        o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o003.f3158O_0002.setText("");
                        o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o003.f3159O_0003.f1174O_0006 = false;
                        break;
                    default:
                        O_0041 o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o004 = this.f3152O_0002;
                        o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o004.getClass();
                        o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o004.f3163O_0008.O_0022(1, LivePlayActivity.f2963O_0101);
                        o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o004.dismiss();
                        break;
                }
            }
        });
        if (p_0080.O_0006.O_0002().O_0005(this)) {
            return;
        }
        p_0080.O_0006.O_0002().O_0012(this);
    }

    public final void O_0009(AddressItem addressItem) {
        ArrayList arrayList = this.f3160O_0006;
        arrayList.add(addressItem);
        int iIndexOf = arrayList.indexOf(addressItem);
        p_0037.O_0043 o_0043 = this.f3159O_0003;
        o_0043.notifyItemInserted(iIndexOf);
        o_0043.notifyItemChanged(arrayList.indexOf(addressItem));
        o_0043.f1174O_0006 = false;
        p_0023.O_0018.O_0004().getClass();
        Hawk.put("live_epg_list", arrayList);
        this.f3164O_0010.scrollToPosition(arrayList.indexOf(addressItem));
    }

    @p_0080.O_0012(threadMode = ThreadMode.MAIN)
    public void refresh(p_0073.O_0001 o_0001) {
        int i = o_0001.f978O_0001;
        String str = o_0001.f979O_0002;
        if (i == 1) {
            this.f3157O_0001.setText(str);
        }
        if (o_0001.f978O_0001 == 2) {
            this.f3158O_0002.setText(str);
        }
    }
}
