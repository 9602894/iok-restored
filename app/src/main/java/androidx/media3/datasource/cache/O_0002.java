package androidx.media3.datasource.cache;

import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class O_0002 {
    public static long O_0001(ContentMetadata contentMetadata) {
        return contentMetadata.get(ContentMetadata.KEY_CONTENT_LENGTH, -1L);
    }

    public static Uri O_0002(ContentMetadata contentMetadata) {
        String str = contentMetadata.get(ContentMetadata.KEY_REDIRECTED_URI, (String) null);
        if (str == null) {
            return null;
        }
        return Uri.parse(str);
    }
}
