package com.github.tvbox.osc.ui.dialog;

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

/* JADX INFO: loaded from: classes.dex */
public final class O_0045 extends O_0003 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final EditText f3197O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final EditText f3198O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final p_0037.O_0042 f3199O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final ArrayList f3200O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final CustomRecyclerView f3201O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final LivePlayActivity f3202O_0009;

    public O_0045(LivePlayActivity livePlayActivity) {
        super(livePlayActivity);
        this.f3202O_0009 = livePlayActivity;
        setContentView(R.layout.dialog_url_edit);
        setCanceledOnTouchOutside(true);
        ((TextView) findViewById(R.id.title)).setText("UserAgent配置");
        ImageView imageView = (ImageView) findViewById(R.id.ivQRCode);
        TextView textView = (TextView) findViewById(R.id.tvAddress);
        this.f3197O_0001 = (EditText) findViewById(R.id.input_liveName);
        EditText editText = (EditText) findViewById(R.id.input_live);
        this.f3198O_0002 = editText;
        editText.setHint("请输入User-Agent");
        CustomRecyclerView customRecyclerView = (CustomRecyclerView) findViewById(R.id.mLiveUrlGridView);
        this.f3201O_0005 = customRecyclerView;
        ImageView imageView2 = (ImageView) findViewById(R.id.urlClearButton);
        imageView2.requestFocus();
        TextView textView2 = (TextView) findViewById(R.id.okButton);
        p_0023.O_0018 o_0018O_0004 = p_0023.O_0018.O_0004();
        ArrayList arrayList = new ArrayList();
        o_0018O_0004.getClass();
        ArrayList arrayList2 = (ArrayList) Hawk.get("live_ua_list", arrayList);
        this.f3200O_0006 = arrayList2;
        customRecyclerView.addItemDecoration(new p_0044.O_0008(6));
        p_0037.O_0042 o_0042 = new p_0037.O_0042();
        o_0042.f1232O_0001 = -1;
        o_0042.f1233O_0002 = -1;
        o_0042.f1234O_0003 = livePlayActivity;
        o_0042.f1235O_0006 = this;
        o_0042.f1237O_0009 = arrayList2;
        o_0042.setHasStableIds(true);
        this.f3199O_0003 = o_0042;
        customRecyclerView.setAdapter(o_0042);
        o_0042.setOnSelectListener(new p_0023.O_0019(this, 15));
        textView2.setOnClickListener(new O_0032(this, livePlayActivity, 1));
        final int i = 0;
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.github.tvbox.osc.ui.dialog.O_0083

            /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
            public final /* synthetic */ O_0045 f3196O_0002;

            {
                this.f3196O_0002 = O_0045.this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i) {
                    case 0:
                        O_0045 o_0045 = this.f3196O_0002;
                        o_0045.f3197O_0001.setText("");
                        o_0045.f3198O_0002.setText("");
                        o_0045.f3199O_0003.f1236O_0005 = false;
                        break;
                    default:
                        O_0045 o0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O1 = this.f3196O_0002;
                        o0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O1.getClass();
                        o0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O1.f3202O_0009.O_0022(2, LivePlayActivity.f2963O_0101);
                        o0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O1.dismiss();
                        break;
                }
            }
        });
        textView.setText("扫码输入(点击二维码查看说明)\n" + LivePlayActivity.f2963O_0101);
        imageView.setImageBitmap(LivePlayActivity.f2962O_0100);
        final int i2 = 1;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.github.tvbox.osc.ui.dialog.O_0083

            /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
            public final /* synthetic */ O_0045 f3196O_0002;

            {
                this.f3196O_0002 = O_0045.this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i2) {
                    case 0:
                        O_0045 o_0045 = this.f3196O_0002;
                        o_0045.f3197O_0001.setText("");
                        o_0045.f3198O_0002.setText("");
                        o_0045.f3199O_0003.f1236O_0005 = false;
                        break;
                    default:
                        O_0045 o0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O1 = this.f3196O_0002;
                        o0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O1.getClass();
                        o0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O1.f3202O_0009.O_0022(2, LivePlayActivity.f2963O_0101);
                        o0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O1.dismiss();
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
        ArrayList arrayList = this.f3200O_0006;
        arrayList.add(addressItem);
        int iIndexOf = arrayList.indexOf(addressItem);
        p_0037.O_0042 o_0042 = this.f3199O_0003;
        o_0042.notifyItemInserted(iIndexOf);
        o_0042.notifyItemChanged(arrayList.indexOf(addressItem));
        o_0042.f1236O_0005 = false;
        p_0023.O_0018.O_0004().getClass();
        Hawk.put("live_ua_list", arrayList);
        this.f3201O_0005.scrollToPosition(arrayList.indexOf(addressItem));
    }

    @p_0080.O_0012(threadMode = ThreadMode.MAIN)
    public void refresh(p_0073.O_0001 o_0001) {
        int i = o_0001.f978O_0001;
        String str = o_0001.f979O_0002;
        if (i == 1) {
            this.f3197O_0001.setText(str);
        }
        if (o_0001.f978O_0001 == 2) {
            this.f3198O_0002.setText(str);
        }
    }
}
