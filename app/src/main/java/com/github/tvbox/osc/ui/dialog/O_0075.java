package com.github.tvbox.osc.ui.dialog;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.player.ku9pz.R;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class O_0075 extends O_0003 implements View.OnLongClickListener {

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public static final HashMap f3217O_0003 = new HashMap();

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final LivePlayActivity f3218O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final p_0060.O_0008 f3219O_0002;

    public O_0075(LivePlayActivity livePlayActivity) {
        super(livePlayActivity);
        p_0060.O_0008 o_0008 = new p_0060.O_0008(this, 1);
        this.f3219O_0002 = o_0008;
        this.f3218O_0001 = livePlayActivity;
        if (LivePlayActivity.f2958O_0069.f3097O_0043 == null) {
            return;
        }
        setContentView(R.layout.dialog_play_messgae);
        setCanceledOnTouchOutside(true);
        O_0008();
        o_0008.sendEmptyMessage(0);
    }

    public static String O_0009(String str) {
        String str2 = (String) f3217O_0003.get(str);
        return str2 != null ? str2 : "";
    }

    public final void O_0008() {
        ((ScrollView) findViewById(R.id.scrollView)).setVisibility(0);
        ((TextView) findViewById(R.id.title)).setText("媒体信息");
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.seekbackurlGroup);
        LinearLayout linearLayout2 = (LinearLayout) findViewById(R.id.fpsGroup);
        LinearLayout linearLayout3 = (LinearLayout) findViewById(R.id.videoBitrateGroup);
        LinearLayout linearLayout4 = (LinearLayout) findViewById(R.id.userAgentGroup);
        LinearLayout linearLayout5 = (LinearLayout) findViewById(R.id.headersGroup);
        LinearLayout linearLayout6 = (LinearLayout) findViewById(R.id.jsNameGroup);
        LinearLayout linearLayout7 = (LinearLayout) findViewById(R.id.jsUrlGroup);
        LinearLayout linearLayout8 = (LinearLayout) findViewById(R.id.jsReturnGroup);
        LinearLayout linearLayout9 = (LinearLayout) findViewById(R.id.hostGroup);
        LinearLayout linearLayout10 = (LinearLayout) findViewById(R.id.groupConfigurationGroup);
        ((TextView) findViewById(R.id.name)).setText("频道名称:  ");
        ((TextView) findViewById(R.id.num)).setText("频道序号:  ");
        ((TextView) findViewById(R.id.grp)).setText("分组名称:  ");
        ((TextView) findViewById(R.id.decoding)).setText("解码方式:  ");
        ((TextView) findViewById(R.id.scale)).setText("画面比例:  ");
        ((TextView) findViewById(R.id.groupConfiguration)).setText("分组配置:  ");
        ((TextView) findViewById(R.id.url)).setText("频道地址:  ");
        ((TextView) findViewById(R.id.seekbackurl)).setText("回看地址:  ");
        ((TextView) findViewById(R.id.videoResolution)).setText("视频质量:  ");
        ((TextView) findViewById(R.id.fps)).setText("视频帧率:  ");
        ((TextView) findViewById(R.id.videoBitrate)).setText("视频码率:  ");
        ((TextView) findViewById(R.id.audioTrack)).setText("声道信息:  ");
        ((TextView) findViewById(R.id.userAgent)).setText("用户代理:  ");
        ((TextView) findViewById(R.id.headers)).setText("请求参数:  ");
        ((TextView) findViewById(R.id.host)).setText("域名映射:  ");
        ((TextView) findViewById(R.id.jsName)).setText("脚本名称:  ");
        ((TextView) findViewById(R.id.jsUrl)).setText("请求地址:  ");
        ((TextView) findViewById(R.id.jsReturn)).setText("返回内容:  ");
        TextView textView = (TextView) findViewById(R.id.nameTxt);
        textView.setText(LivePlayActivity.f2958O_0069.f3097O_0043.f942O_0006);
        TextView textView2 = (TextView) findViewById(R.id.numTxt);
        textView2.setText(LivePlayActivity.f2958O_0069.f3097O_0043.f941O_0003 + "");
        TextView textView3 = (TextView) findViewById(R.id.grpTxt);
        textView3.setText(LivePlayActivity.f2958O_0069.f3097O_0043.f954O_0016.f912O_0002);
        TextView textView4 = (TextView) findViewById(R.id.decodingTxt);
        textView4.setText(p_0004.O_0007.O_0016());
        TextView textView5 = (TextView) findViewById(R.id.scaleTxt);
        textView5.setText(p_0004.O_0007.O_0015());
        TextView textView6 = (TextView) findViewById(R.id.groupConfigurationTxt);
        p_0033.O_0005 o_0005 = LivePlayActivity.f2958O_0069.f3097O_0043.f954O_0016;
        String strO_0001 = (o_0005 == null || TextUtils.isEmpty(o_0005.O_0001())) ? null : o_0005.O_0001();
        textView6.setText(strO_0001 != null ? strO_0001 : "");
        linearLayout10.setVisibility(TextUtils.isEmpty(strO_0001) ? 8 : 0);
        TextView textView7 = (TextView) findViewById(R.id.urlTxt);
        textView7.setText(LivePlayActivity.f2958O_0069.f3097O_0043.O_0002());
        TextView textView8 = (TextView) findViewById(R.id.videoResolutionTxt);
        LivePlayActivity livePlayActivity = this.f3218O_0001;
        if (livePlayActivity.f2970O_0003.getVideoSize().length >= 2) {
            textView8.setText(livePlayActivity.f2970O_0003.getVideoSize()[0] + "x" + livePlayActivity.f2970O_0003.getVideoSize()[1]);
        }
        TextView textView9 = (TextView) findViewById(R.id.seekbackurlTxt);
        textView9.setText(O_0009("SeekBackUrl"));
        if (p_0037.O_0026.f1153O_0008) {
            linearLayout.setVisibility(0);
        } else {
            linearLayout.setVisibility(8);
        }
        TextView textView10 = (TextView) findViewById(R.id.fpsTxt);
        int videoFps = livePlayActivity.f2970O_0003.getVideoFps();
        textView10.setText(videoFps + "FPS");
        linearLayout2.setVisibility(videoFps == 0 ? 8 : 0);
        TextView textView11 = (TextView) findViewById(R.id.videoBitrateTxt);
        String videoBitrate = livePlayActivity.f2970O_0003.getVideoBitrate();
        textView11.setText(videoBitrate);
        linearLayout3.setVisibility(0);
        linearLayout3.setVisibility(TextUtils.isEmpty(videoBitrate) ? 8 : 0);
        TextView textView12 = (TextView) findViewById(R.id.audioTrackTxt);
        String audioTrack = livePlayActivity.f2970O_0003.getAudioTrack();
        if (audioTrack == null) {
            audioTrack = "N/A";
        }
        textView12.setText(audioTrack);
        TextView textView13 = (TextView) findViewById(R.id.userAgentTxt);
        String strO_0009 = O_0009("User_Agent");
        textView13.setText(strO_0009);
        linearLayout4.setVisibility(TextUtils.isEmpty(strO_0009) ? 8 : 0);
        TextView textView14 = (TextView) findViewById(R.id.headersTxt);
        String strO_00092 = O_0009("Headers");
        textView14.setText(strO_00092);
        linearLayout5.setVisibility((TextUtils.isEmpty(strO_00092) || "{}".equals(strO_00092)) ? 8 : 0);
        TextView textView15 = (TextView) findViewById(R.id.hostTxt);
        String strO_00093 = O_0009("Host");
        textView15.setText(strO_00093);
        linearLayout9.setVisibility(TextUtils.isEmpty(strO_00093) ? 8 : 0);
        TextView textView16 = (TextView) findViewById(R.id.jsNameTxt);
        String strO_00094 = O_0009("JsName");
        textView16.setText(strO_00094);
        linearLayout6.setVisibility(TextUtils.isEmpty(strO_00094) ? 8 : 0);
        TextView textView17 = (TextView) findViewById(R.id.jsUrlTxt);
        String strO_00095 = O_0009("RequestUrl");
        textView17.setText(strO_00095);
        linearLayout7.setVisibility(TextUtils.isEmpty(strO_00095) ? 8 : 0);
        TextView textView18 = (TextView) findViewById(R.id.jsReturnTxt);
        String strO_00096 = O_0009("JsReturn");
        textView18.setText(strO_00096);
        linearLayout8.setVisibility(TextUtils.isEmpty(strO_00096) ? 8 : 0);
        textView.setOnLongClickListener(this);
        textView2.setOnLongClickListener(this);
        textView3.setOnLongClickListener(this);
        textView6.setOnLongClickListener(this);
        textView7.setOnLongClickListener(this);
        textView9.setOnLongClickListener(this);
        textView8.setOnLongClickListener(this);
        textView10.setOnLongClickListener(this);
        textView12.setOnLongClickListener(this);
        textView13.setOnLongClickListener(this);
        textView14.setOnLongClickListener(this);
        textView15.setOnLongClickListener(this);
        textView16.setOnLongClickListener(this);
        textView17.setOnLongClickListener(this);
        textView18.setOnLongClickListener(this);
        textView4.setOnLongClickListener(this);
        textView5.setOnLongClickListener(this);
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        int id = view.getId();
        try {
            ((ClipboardManager) view.getContext().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("text", ((TextView) view).getText().toString()));
        } catch (Exception e) {
            p_0008.O_0001.O_0026(e, new StringBuilder("复制失败，请重新复制或重新打开界面再复制，错误信息："), 0);
        }
        switch (id) {
            case R.id.audioTrackTxt /* 2131427440 */:
                p_0023.O_0011.O_0016(0, "声道信息已复制到剪贴板");
                break;
            case R.id.decodingTxt /* 2131427539 */:
                p_0023.O_0011.O_0016(0, "解码方式已复制到剪贴板");
                break;
            case R.id.fpsTxt /* 2131427659 */:
                p_0023.O_0011.O_0016(0, "视频FPS已复制到剪贴板");
                break;
            case R.id.groupConfigurationTxt /* 2131427671 */:
                p_0023.O_0011.O_0016(0, "分组配置已复制到剪贴板");
                break;
            case R.id.grpTxt /* 2131427677 */:
                p_0023.O_0011.O_0016(0, "分组名称已复制到剪贴板");
                break;
            case R.id.headersTxt /* 2131427705 */:
                p_0023.O_0011.O_0016(0, "请求参数已复制到剪贴板");
                break;
            case R.id.hostTxt /* 2131427714 */:
                p_0023.O_0011.O_0016(0, "host已复制到剪贴板");
                break;
            case R.id.jsNameTxt /* 2131427755 */:
                p_0023.O_0011.O_0016(0, "脚本名称已复制到剪贴板");
                break;
            case R.id.jsReturnTxt /* 2131427758 */:
                p_0023.O_0011.O_0016(0, "返回内容已复制到剪贴板");
                break;
            case R.id.jsUrlTxt /* 2131427761 */:
                p_0023.O_0011.O_0016(0, "请求地址已复制到剪贴板");
                break;
            case R.id.nameTxt /* 2131427888 */:
                p_0023.O_0011.O_0016(0, "节目名称已复制到剪贴板");
                break;
            case R.id.numTxt /* 2131427904 */:
                p_0023.O_0011.O_0016(0, "节目序号已复制到剪贴板");
                break;
            case R.id.scaleTxt /* 2131427958 */:
                p_0023.O_0011.O_0016(0, "画面比例已复制到剪贴板");
                break;
            case R.id.seekbackurlTxt /* 2131427993 */:
                p_0023.O_0011.O_0016(0, "回看URL已复制到剪贴板");
                break;
            case R.id.urlTxt /* 2131428161 */:
                p_0023.O_0011.O_0016(0, "节目URL已复制到剪贴板");
                break;
            case R.id.userAgentTxt /* 2131428166 */:
                p_0023.O_0011.O_0016(0, "用户代理已复制到剪贴板");
                break;
            case R.id.videoResolutionTxt /* 2131428173 */:
                p_0023.O_0011.O_0016(0, "视频分辨率已复制到剪贴板");
                break;
        }
        return true;
    }
}
