package p_0023;

import android.graphics.Bitmap;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import com.tencent.smtt.export.external.interfaces.SslError;
import com.tencent.smtt.export.external.interfaces.SslErrorHandler;
import com.tencent.smtt.export.external.interfaces.WebResourceRequest;
import com.tencent.smtt.export.external.interfaces.WebResourceResponse;
import com.tencent.smtt.sdk.WebView;
import com.tencent.smtt.sdk.WebViewClient;
import java.io.ByteArrayInputStream;

/* JADX INFO: loaded from: classes.dex */
public final class O_0038 extends WebViewClient {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ O_0043 f1544O_0001;

    public O_0038(O_0043 o_0043) {
        this.f1544O_0001 = o_0043;
    }

    @Override // com.tencent.smtt.sdk.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        O_0043 o_0043 = this.f1544O_0001;
        if (!TextUtils.isEmpty(o_0043.f1547O_0001)) {
            o_0043.evaluateJavascript(o_0043.f1547O_0001, null);
        }
        Log.e("SimpleWebView", "onPageFinished");
        p_0076.O_0015 o_0015 = o_0043.f1550O_0006;
        if (o_0015 != null) {
            o_0015.O_0002();
        }
        if (o_0043.f1548O_0002 > 0) {
            new Handler().postDelayed(new p_0007.O_0003(this, 6), o_0043.f1548O_0002);
        }
    }

    @Override // com.tencent.smtt.sdk.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        Log.e("SimpleWebView", "onPageStarted");
    }

    @Override // com.tencent.smtt.sdk.WebViewClient
    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        sslErrorHandler.proceed();
    }

    @Override // com.tencent.smtt.sdk.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, WebViewClient.RenderProcessGoneDetail renderProcessGoneDetail) {
        if (!renderProcessGoneDetail.didCrash()) {
            return false;
        }
        p_0076.O_0015 o_0015 = this.f1544O_0001.f1550O_0006;
        if (o_0015 == null) {
            return true;
        }
        o_0015.O_0001();
        return true;
    }

    @Override // com.tencent.smtt.sdk.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        webResourceRequest.getUrl().toString();
        O_0043 o_0043 = this.f1544O_0001;
        o_0043.getClass();
        String path = webResourceRequest.getUrl().getPath();
        return (webResourceRequest.isForMainFrame() || path == null || !o_0043.f1559O_0004.matcher(path).matches()) ? super.shouldInterceptRequest(webView, webResourceRequest) : new WebResourceResponse("image/png", "utf-8", new ByteArrayInputStream(new byte[0]));
    }

    @Override // com.tencent.smtt.sdk.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        return false;
    }

    @Override // com.tencent.smtt.sdk.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        return false;
    }
}
