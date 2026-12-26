package com.github.tvbox.osc.ui.dialog;

import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.text.method.ScrollingMovementMethod;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.player.ku9pz.R;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0023 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f3314O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ O_0056 f3315O_0002;

    public /* synthetic */ O_0023(O_0056 o_0056, int i) {
        this.f3314O_0001 = i;
        this.f3315O_0002 = o_0056;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3314O_0001) {
            case 0:
                O_0056 o_0056 = this.f3315O_0002;
                LivePlayActivity livePlayActivity = o_0056.f3319O_0001;
                try {
                    String str = p_0023.O_0018.O_0004().f1508O_0126;
                    if (!TextUtils.isEmpty(str)) {
                        String strO_0016 = p_0047.O_0001.O_0016(str, null);
                        if (strO_0016 != null && strO_0016.startsWith("\ufeff")) {
                            strO_0016 = strO_0016.substring(1);
                        }
                        if (!TextUtils.isEmpty(strO_0016)) {
                            JSONObject jSONObject = new JSONObject(strO_0016);
                            if (jSONObject.has("Update")) {
                                JSONObject jSONObject2 = jSONObject.getJSONObject("Update");
                                o_0056.f3324O_0009 = jSONObject2.getBoolean("hasUpdate");
                                o_0056.f3325O_0008 = jSONObject2.getInt("versionCode");
                                O_0056.f3318O_0022 = jSONObject2.getString("updateLog");
                                o_0056.f3327O_0007 = jSONObject2.getString("apkSize");
                                o_0056.f3321O_0003 = jSONObject2.getString("apkUrl");
                            }
                        }
                        PackageManager packageManager = livePlayActivity.getPackageManager();
                        o_0056.f3326O_0010 = 0;
                        try {
                            o_0056.f3326O_0010 = packageManager.getPackageInfo(livePlayActivity.getPackageName(), 0).versionCode;
                        } catch (PackageManager.NameNotFoundException e) {
                            e.printStackTrace();
                        }
                        if (o_0056.f3326O_0010 < o_0056.f3325O_0008 && o_0056.f3324O_0009) {
                            o_0056.f3320O_0002 = true;
                        }
                        livePlayActivity.runOnUiThread(new O_0023(o_0056, 1));
                        break;
                    }
                } catch (JSONException e2) {
                    e2.printStackTrace();
                    return;
                }
                break;
            default:
                O_0056 o0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o1 = this.f3315O_0002;
                if (o0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o1.f3320O_0002) {
                    ((TextView) o0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o1.findViewById(R.id.title)).setText("发现新版本");
                    TextView textView = (TextView) o0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o1.findViewById(R.id.size);
                    textView.setText(o0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o1.f3327O_0007);
                    if (TextUtils.isEmpty(o0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o1.f3327O_0007)) {
                        textView.setVisibility(8);
                    } else {
                        textView.setVisibility(0);
                    }
                    TextView textView2 = (TextView) o0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o1.findViewById(R.id.mes);
                    textView2.setText(O_0056.f3318O_0022);
                    textView2.setMovementMethod(ScrollingMovementMethod.getInstance());
                    TextView textView3 = (TextView) o0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o1.findViewById(R.id.ok);
                    o0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o1.f3328O_0012 = textView3;
                    textView3.setText("更新");
                    TextView textView4 = (TextView) o0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o1.findViewById(R.id.cancel);
                    o0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o1.f3329O_0014 = textView4;
                    textView4.setText("取消");
                    o0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o1.f3323O_0005 = (ProgressBar) o0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o1.findViewById(R.id.update_progressbar);
                    o0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o1.f3331O_0004 = (TextView) o0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o1.findViewById(R.id.percentage);
                    FrameLayout frameLayout = (FrameLayout) o0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o1.findViewById(R.id.frameLayout);
                    o0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o1.f3330O_0013 = frameLayout;
                    frameLayout.setVisibility(8);
                    o0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o1.f3328O_0012.setOnClickListener(o0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o1);
                    o0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o1.f3329O_0014.setOnClickListener(o0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o1);
                    o0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o1.show();
                }
                break;
        }
    }
}
