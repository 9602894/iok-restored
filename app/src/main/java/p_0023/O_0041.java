package p_0023;

import com.tencent.smtt.sdk.WebChromeClient;
import com.tencent.smtt.sdk.WebView;

/* JADX INFO: loaded from: classes.dex */
public final class O_0041 extends WebChromeClient {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ O_0043 f1545O_0001;

    public O_0041(O_0043 o_0043) {
        this.f1545O_0001 = o_0043;
    }

    @Override // com.tencent.smtt.sdk.WebChromeClient
    public final void onProgressChanged(WebView webView, int i) {
        super.onProgressChanged(webView, i);
        this.f1545O_0001.f1557O_0014.setText(i + "%");
    }

    @Override // com.tencent.smtt.sdk.WebChromeClient
    public final void onReceivedTitle(WebView webView, String str) {
        super.onReceivedTitle(webView, str);
        this.f1545O_0001.f1556O_0012.setText(str);
    }
}
