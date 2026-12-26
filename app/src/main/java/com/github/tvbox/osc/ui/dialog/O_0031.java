package com.github.tvbox.osc.ui.dialog;

import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.github.tvbox.osc.ui.tv.CustomView.CustomRecyclerView;
import com.orhanobut.hawk.Hawk;
import com.player.ku9pz.R;
import java.util.ArrayList;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public final class O_0031 extends O_0003 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final EditText f3128O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final EditText f3129O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final p_0037.O_0011 f3130O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final CustomRecyclerView f3131O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final LivePlayActivity f3132O_0005;

    public O_0031(LivePlayActivity livePlayActivity) {
        super(livePlayActivity);
        this.f3132O_0005 = livePlayActivity;
        setContentView(R.layout.dialog_url_edit);
        setCanceledOnTouchOutside(true);
        ((TextView) findViewById(R.id.title)).setText("分组参数配置");
        ImageView imageView = (ImageView) findViewById(R.id.ivQRCode);
        TextView textView = (TextView) findViewById(R.id.tvAddress);
        EditText editText = (EditText) findViewById(R.id.input_liveName);
        this.f3128O_0001 = editText;
        editText.setHint("分组名称，勿更改");
        EditText editText2 = (EditText) findViewById(R.id.input_live);
        this.f3129O_0002 = editText2;
        editText2.setHint("多个使用#号隔开");
        CustomRecyclerView customRecyclerView = (CustomRecyclerView) findViewById(R.id.mLiveUrlGridView);
        this.f3131O_0006 = customRecyclerView;
        ImageView imageView2 = (ImageView) findViewById(R.id.urlClearButton);
        imageView2.requestFocus();
        TextView textView2 = (TextView) findViewById(R.id.okButton);
        customRecyclerView.addItemDecoration(new p_0044.O_0008(6));
        p_0037.O_0011 o_0011 = new p_0037.O_0011();
        o_0011.f1124O_0001 = -1;
        o_0011.f1127O_0006 = new ArrayList();
        o_0011.f1125O_0002 = this;
        o_0011.setHasStableIds(true);
        this.f3130O_0003 = o_0011;
        customRecyclerView.setAdapter(o_0011);
        final int i = 0;
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.github.tvbox.osc.ui.dialog.O_0025

            /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
            public final /* synthetic */ O_0031 f3127O_0002;

            {
                this.f3127O_0002 = O_0031.this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i) {
                    case 0:
                        O_0031 o_0031 = this.f3127O_0002;
                        String strTrim = o_0031.f3129O_0002.getText().toString().trim();
                        p_0037.O_0011 o00000O00oOOo000000OOOo00OOOo0OooOO00OO1 = o_0031.f3130O_0003;
                        if (o00000O00oOOo000000OOOo00OOOo0OooOO00OO1.f1126O_0003) {
                            p_0033.O_0005 o_0005 = o00000O00oOOo000000OOOo00OOOo0OooOO00OO1.f1128O_0005;
                            if (o_0005 == null) {
                                p_0023.O_0011.O_0016(1, "修改失败，分组不存在");
                            } else {
                                String str = "GROUP_CONFIG/" + o_0005.f932O_0020 + "-" + o_0005.f933O_0025.f909O_0001 + "-" + o_0005.f912O_0002;
                                p_0023.O_0018.O_0004().getClass();
                                Hawk.put(str, strTrim);
                                o_0005.f916O_0009 = strTrim;
                                String[] strArrSplit = strTrim.split("#");
                                p_0051.O_0001.O_0002().getClass();
                                p_0051.O_0001.O_0007(o_0005, strArrSplit);
                                o00000O00oOOo000000OOOo00OOOo0OooOO00OO1.f1126O_0003 = false;
                                p_0023.O_0011.O_0016(0, "修改成功");
                            }
                        }
                        break;
                    case 1:
                        O_0031 o_00312 = this.f3127O_0002;
                        o_00312.f3128O_0001.setText("");
                        o_00312.f3129O_0002.setText("");
                        o_00312.f3130O_0003.f1126O_0003 = false;
                        break;
                    default:
                        O_0031 o_00313 = this.f3127O_0002;
                        o_00313.getClass();
                        o_00313.f3132O_0005.O_0022(4, LivePlayActivity.f2963O_0101);
                        o_00313.dismiss();
                        break;
                }
            }
        });
        final int i2 = 1;
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.github.tvbox.osc.ui.dialog.O_0025

            /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
            public final /* synthetic */ O_0031 f3127O_0002;

            {
                this.f3127O_0002 = O_0031.this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i2) {
                    case 0:
                        O_0031 o_0031 = this.f3127O_0002;
                        String strTrim = o_0031.f3129O_0002.getText().toString().trim();
                        p_0037.O_0011 o00000O00oOOo000000OOOo00OOOo0OooOO00OO1 = o_0031.f3130O_0003;
                        if (o00000O00oOOo000000OOOo00OOOo0OooOO00OO1.f1126O_0003) {
                            p_0033.O_0005 o_0005 = o00000O00oOOo000000OOOo00OOOo0OooOO00OO1.f1128O_0005;
                            if (o_0005 == null) {
                                p_0023.O_0011.O_0016(1, "修改失败，分组不存在");
                            } else {
                                String str = "GROUP_CONFIG/" + o_0005.f932O_0020 + "-" + o_0005.f933O_0025.f909O_0001 + "-" + o_0005.f912O_0002;
                                p_0023.O_0018.O_0004().getClass();
                                Hawk.put(str, strTrim);
                                o_0005.f916O_0009 = strTrim;
                                String[] strArrSplit = strTrim.split("#");
                                p_0051.O_0001.O_0002().getClass();
                                p_0051.O_0001.O_0007(o_0005, strArrSplit);
                                o00000O00oOOo000000OOOo00OOOo0OooOO00OO1.f1126O_0003 = false;
                                p_0023.O_0011.O_0016(0, "修改成功");
                            }
                        }
                        break;
                    case 1:
                        O_0031 o_00312 = this.f3127O_0002;
                        o_00312.f3128O_0001.setText("");
                        o_00312.f3129O_0002.setText("");
                        o_00312.f3130O_0003.f1126O_0003 = false;
                        break;
                    default:
                        O_0031 o_00313 = this.f3127O_0002;
                        o_00313.getClass();
                        o_00313.f3132O_0005.O_0022(4, LivePlayActivity.f2963O_0101);
                        o_00313.dismiss();
                        break;
                }
            }
        });
        textView.setText("扫码输入(点击二维码查看说明)\n" + LivePlayActivity.f2963O_0101);
        imageView.setImageBitmap(LivePlayActivity.f2962O_0100);
        final int i3 = 2;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.github.tvbox.osc.ui.dialog.O_0025

            /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
            public final /* synthetic */ O_0031 f3127O_0002;

            {
                this.f3127O_0002 = O_0031.this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i3) {
                    case 0:
                        O_0031 o_0031 = this.f3127O_0002;
                        String strTrim = o_0031.f3129O_0002.getText().toString().trim();
                        p_0037.O_0011 o00000O00oOOo000000OOOo00OOOo0OooOO00OO1 = o_0031.f3130O_0003;
                        if (o00000O00oOOo000000OOOo00OOOo0OooOO00OO1.f1126O_0003) {
                            p_0033.O_0005 o_0005 = o00000O00oOOo000000OOOo00OOOo0OooOO00OO1.f1128O_0005;
                            if (o_0005 == null) {
                                p_0023.O_0011.O_0016(1, "修改失败，分组不存在");
                            } else {
                                String str = "GROUP_CONFIG/" + o_0005.f932O_0020 + "-" + o_0005.f933O_0025.f909O_0001 + "-" + o_0005.f912O_0002;
                                p_0023.O_0018.O_0004().getClass();
                                Hawk.put(str, strTrim);
                                o_0005.f916O_0009 = strTrim;
                                String[] strArrSplit = strTrim.split("#");
                                p_0051.O_0001.O_0002().getClass();
                                p_0051.O_0001.O_0007(o_0005, strArrSplit);
                                o00000O00oOOo000000OOOo00OOOo0OooOO00OO1.f1126O_0003 = false;
                                p_0023.O_0011.O_0016(0, "修改成功");
                            }
                        }
                        break;
                    case 1:
                        O_0031 o_00312 = this.f3127O_0002;
                        o_00312.f3128O_0001.setText("");
                        o_00312.f3129O_0002.setText("");
                        o_00312.f3130O_0003.f1126O_0003 = false;
                        break;
                    default:
                        O_0031 o_00313 = this.f3127O_0002;
                        o_00313.getClass();
                        o_00313.f3132O_0005.O_0022(4, LivePlayActivity.f2963O_0101);
                        o_00313.dismiss();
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
            this.f3128O_0001.setText(str);
        }
        if (o_0001.f978O_0001 == 2) {
            this.f3129O_0002.setText(str);
        }
    }
}
