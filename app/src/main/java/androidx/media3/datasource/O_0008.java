package androidx.media3.datasource;

import android.text.TextUtils;
import androidx.media3.common.MimeTypes;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class O_0008 {
    public static /* synthetic */ boolean O_0001(String str) {
        if (str == null) {
            return false;
        }
        String strO_0030 = p_0047.O_0001.O_0030(str);
        if (TextUtils.isEmpty(strO_0030)) {
            return false;
        }
        return ((strO_0030.contains("text") && !strO_0030.contains(MimeTypes.TEXT_VTT)) || strO_0030.contains("html") || strO_0030.contains("xml")) ? false : true;
    }
}
