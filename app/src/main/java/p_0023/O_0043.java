package p_0023;

import android.net.Uri;
import android.os.Handler;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.orhanobut.hawk.Hawk;
import com.player.ku9pz.R;
import com.tencent.smtt.sdk.CookieManager;
import com.tencent.smtt.sdk.WebSettings;
import com.tencent.smtt.sdk.WebView;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class O_0043 extends WebView {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public String f1547O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public long f1548O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public CookieManager f1549O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public p_0076.O_0015 f1550O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public Handler f1551O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final long f1552O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public final View f1553O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public final TextView f1554O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public final TextView f1555O_0007;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public final TextView f1556O_0012;

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public final TextView f1557O_0014;

    /* JADX INFO: renamed from: O_0013, reason: collision with root package name */
    public final TextView f1558O_0013;

    /* JADX INFO: renamed from: O_0004, reason: collision with root package name */
    public final Pattern f1559O_0004;

    /* JADX INFO: renamed from: O_0011, reason: collision with root package name */
    public final p_0015.O_0001 f1560O_0011;

    public O_0043(com.github.tvbox.osc.base.O_0001 o_0001) {
        super(o_0001);
        this.f1548O_0002 = 0L;
        this.f1552O_0009 = 600000L;
        this.f1559O_0004 = Pattern.compile(".*\\.(png|jpe?g|gif|webp|bmp|svg|ico)$", 2);
        this.f1560O_0011 = new p_0015.O_0001(this, 3);
        try {
            this.f1549O_0003 = CookieManager.getInstance();
            setWebViewClient(new O_0038(this));
            setWebChromeClient(new O_0041(this));
            setLayerType(2, null);
            setClickable(false);
            setLongClickable(false);
            setFocusable(false);
            setEnabled(false);
            setFocusableInTouchMode(false);
            clearFocus();
            setBackgroundColor(-16777216);
            WebSettings settings = getSettings();
            settings.setDatabaseEnabled(true);
            settings.setDomStorageEnabled(true);
            settings.setJavaScriptEnabled(true);
            settings.setUseWideViewPort(true);
            settings.setLoadWithOverviewMode(true);
            settings.setSupportZoom(false);
            settings.setBuiltInZoomControls(false);
            settings.setDisplayZoomControls(false);
            settings.setUserAgentString("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/133.0.0.0 Safari/537.36");
            settings.setMediaPlaybackRequiresUserGesture(false);
            settings.setLoadsImagesAutomatically(false);
            settings.setBlockNetworkImage(true);
            this.f1549O_0003.setAcceptCookie(true);
            if (getSettingsExtension() != null) {
                getSettingsExtension().setPicModel(2);
            }
            settings.setCacheMode(2);
            settings.setAppCacheEnabled(false);
            settings.setMixedContentMode(0);
            settings.setRenderPriority(WebSettings.RenderPriority.HIGH);
        } catch (Exception e) {
            p_0008.O_0001.O_0026(e, new StringBuilder("webview初始化出错 "), 1);
        }
        O_0001();
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.webview_video_loading, (ViewGroup) null);
        this.f1553O_0008 = viewInflate;
        this.f1554O_0010 = (TextView) viewInflate.findViewById(R.id.tv_index);
        this.f1555O_0007 = (TextView) this.f1553O_0008.findViewById(R.id.tv_channel_name);
        this.f1556O_0012 = (TextView) this.f1553O_0008.findViewById(R.id.tv_title);
        this.f1557O_0014 = (TextView) this.f1553O_0008.findViewById(R.id.tv_progress_percent);
        this.f1558O_0013 = (TextView) this.f1553O_0008.findViewById(R.id.tv_url);
        addView(this.f1553O_0008, new FrameLayout.LayoutParams(-1, -1));
        this.f1553O_0008.setVisibility(8);
    }

    public final void O_0001() {
        Handler handler = this.f1551O_0005;
        if (handler != null) {
            handler.removeCallbacks(this.f1560O_0011);
        }
        removeJavascriptInterface("ku9");
        this.f1550O_0006 = null;
        this.f1548O_0002 = 0L;
        stopLoading();
        loadUrl("about:blank");
        clearHistory();
        clearCache(true);
        clearFormData();
        this.f1549O_0003.removeAllCookies(null);
        this.f1549O_0003.flush();
        getSettings().setUserAgentString("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/133.0.0.0 Safari/537.36");
    }

    public final void O_0002(String str, Map map) {
        Uri uri = Uri.parse(str);
        String fragment = uri.getFragment();
        String query = uri.getQuery();
        if (fragment != null) {
            String str2 = fragment.contains("?") ? "&" : "?";
            str = query != null ? str.substring(0, str.indexOf("#")) + "&time=" + System.currentTimeMillis() + "#" + fragment + str2 : str.substring(0, str.indexOf("#")) + "?time=" + System.currentTimeMillis() + "#" + fragment + str2;
        }
        if (map != null) {
            for (String str3 : (Iterable<String>) (Iterable) (map.keySet())) {
                if ("User-Agent".equalsIgnoreCase(str3)) {
                    getSettings().setUserAgentString((String) map.get(str3));
                }
                if (p_0074.O_0001.HEAD_KEY_COOKIE.equalsIgnoreCase(str3)) {
                    try {
                        for (String str4 : ((String) map.get(str3)).split(";")) {
                            this.f1549O_0003.setCookie(str, str4);
                        }
                        this.f1549O_0003.flush();
                    } catch (Exception e) {
                        Log.e("SimpleWebView", "Failed to set cookie: " + e.getMessage());
                    }
                }
            }
        }
        loadUrl(str, map);
        this.f1553O_0008.setVisibility(((Integer) Hawk.get("webview加载类型", Integer.valueOf(O_0018.O_0004().f1463O_0025))).intValue() != 1 ? 8 : 0);
        com.github.tvbox.osc.ui.dialog.O_0015 o_0015 = LivePlayActivity.f2958O_0069;
        if (o_0015 != null && o_0015.f3097O_0043 != null) {
            this.f1554O_0010.setText(LivePlayActivity.f2958O_0069.f3097O_0043.f941O_0003 + "");
            this.f1555O_0007.setText(LivePlayActivity.f2958O_0069.f3097O_0043.f942O_0006);
            this.f1558O_0013.setText(getUrl());
        }
        Log.e("SimpleWebView", "showLoading");
        Log.e("SimpleWebView", "start url：" + str);
        p_0076.O_0015 o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01 = this.f1550O_0006;
        if (o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01 != null) {
            o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01.O_0003();
        }
        if (this.f1551O_0005 == null) {
            this.f1551O_0005 = new Handler();
        }
        Handler handler = this.f1551O_0005;
        p_0015.O_0001 o_0001 = this.f1560O_0011;
        if (handler != null) {
            handler.removeCallbacks(o_0001);
        }
        this.f1551O_0005.postDelayed(o_0001, this.f1552O_0009);
    }

    @Override // com.tencent.smtt.sdk.WebView
    public final void destroy() {
        Handler handler = this.f1551O_0005;
        if (handler != null) {
            handler.removeCallbacks(this.f1560O_0011);
        }
        Handler handler2 = this.f1551O_0005;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages(null);
            this.f1551O_0005 = null;
        }
        super.destroy();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0 && (keyEvent.getKeyCode() == 23 || keyEvent.getKeyCode() == 66)) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override // com.tencent.smtt.sdk.WebView
    public final void onPause() {
        super.onPause();
        resumeTimers();
    }

    @Override // com.tencent.smtt.sdk.WebView
    public final void onResume() {
        super.onResume();
        resumeTimers();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    public void setJscode(String str) {
        this.f1547O_0001 = str;
    }

    public void setPlayer(p_0076.O_0015 o_0015) {
        this.f1550O_0006 = o_0015;
    }

    public synchronized void setSnifferListener(O_0021 o_0021) {
        addJavascriptInterface(new O_0055(this), "ku9");
    }

    public void setTimeout(long j) {
        if (j >= 0) {
            this.f1548O_0002 = j;
        } else {
            this.f1548O_0002 = 0L;
        }
    }

    public void setRegex(String str) {
    }
}
