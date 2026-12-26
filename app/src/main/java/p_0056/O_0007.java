package p_0056;

import p_0023.O_0018;
import android.util.Log;
import com.orhanobut.hawk.Hawk;
import com.tencent.smtt.sdk.QbSdk;

/* JADX INFO: loaded from: classes.dex */
public final class O_0007 implements QbSdk.PreInitCallback {
    @Override // com.tencent.smtt.sdk.QbSdk.PreInitCallback
    public final void onCoreInitFinished() {
        Log.d("WebViewUtil", "X5内核加载完成");
    }

    @Override // com.tencent.smtt.sdk.QbSdk.PreInitCallback
    public final void onViewInitFinished(boolean z) {
        Log.d("WebViewUtil", "WebView类型: ".concat(z ? "X5" : "系统"));
        O_0018.O_0004().getClass();
        if (((Integer) Hawk.get("浏览内核", 0)).intValue() == 0) {
            QbSdk.forceSysWebView();
        }
    }
}
