package androidx.core.view;

import android.view.WindowInsets;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.contentcapture.ContentCaptureSession;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class O_0015 {
    public static /* synthetic */ WindowInsets.Builder O_0006() {
        return new WindowInsets.Builder();
    }

    public static /* synthetic */ WindowInsets.Builder O_0005(WindowInsets windowInsets) {
        return new WindowInsets.Builder(windowInsets);
    }

    public static /* synthetic */ AccessibilityNodeInfo.TouchDelegateInfo O_0007(Map map) {
        return new AccessibilityNodeInfo.TouchDelegateInfo(map);
    }

    public static /* synthetic */ ContentCaptureSession O_0014(Object obj) {
        return (ContentCaptureSession) obj;
    }
}
