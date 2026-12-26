package p_0060;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.player.ku9pz.R;
import com.tencent.smtt.sdk.WebView;
import com.tencent.smtt.sdk.WebViewClient;

/* JADX INFO: loaded from: classes.dex */
public final class O_0014 extends Fragment {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public WebView f1095O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public String f1096O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public boolean f1097O_0003;

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_webview, viewGroup, false);
        WebView webView = (WebView) viewInflate.findViewById(R.id.webview);
        this.f1095O_0001 = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.f1095O_0001.setWebViewClient(new WebViewClient());
        this.f1095O_0001.loadUrl(this.f1096O_0002);
        this.f1097O_0003 = true;
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        WebView webView = this.f1095O_0001;
        if (webView != null) {
            webView.destroy();
        }
        this.f1097O_0003 = false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        if (getActivity() != null) {
            getActivity().setRequestedOrientation(6);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (this.f1096O_0002.equals("https://debugtbs.qq.com") || getActivity() == null) {
            return;
        }
        getActivity().setRequestedOrientation(1);
    }
}
