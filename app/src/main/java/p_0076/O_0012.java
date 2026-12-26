package p_0076;

import p_0023.O_0043;
import android.util.Log;
import com.tencent.smtt.sdk.ValueCallback;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0012 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f999O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ O_0015 f1000O_0002;

    public /* synthetic */ O_0012(O_0015 o_0015, int i) {
        this.f999O_0001 = i;
        this.f1000O_0002 = o_0015;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f999O_0001) {
            case 0:
                final O_0015 o_0015 = this.f1000O_0002;
                final int i = 1;
                o_0015.f1015O_0002.evaluateJavascript("javascript: play()", new ValueCallback() { // from class: O_0076.O_0004
                    @Override // com.tencent.smtt.sdk.ValueCallback, android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj) {
                        switch (i) {
                            case 0:
                                o_0015.f1018O_0005 = false;
                                break;
                            default:
                                o_0015.f1018O_0005 = true;
                                break;
                        }
                    }
                });
                break;
            case 1:
                O_0043 o_0043 = this.f1000O_0002.f1015O_0002;
                if (o_0043.getProgress() >= 20) {
                    if (o_0043.f1553O_0008.getVisibility() == 0) {
                        o_0043.f1553O_0008.setVisibility(8);
                    }
                    o_0043.f1554O_0010.setText("");
                    o_0043.f1555O_0007.setText("");
                    o_0043.f1558O_0013.setText("");
                    o_0043.f1557O_0014.setText("");
                    o_0043.f1556O_0012.setText("");
                    Log.e("SimpleWebView", "hideLoading");
                    break;
                }
                break;
            default:
                final O_0015 o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01 = this.f1000O_0002;
                final int i2 = 0;
                o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01.f1015O_0002.evaluateJavascript("javascript: pause()", new ValueCallback() { // from class: O_0076.O_0004
                    @Override // com.tencent.smtt.sdk.ValueCallback, android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj) {
                        switch (i2) {
                            case 0:
                                o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01.f1018O_0005 = false;
                                break;
                            default:
                                o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01.f1018O_0005 = true;
                                break;
                        }
                    }
                });
                break;
        }
    }
}
