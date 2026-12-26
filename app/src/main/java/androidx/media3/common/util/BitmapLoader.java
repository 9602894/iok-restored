package androidx.media3.common.util;

import android.net.Uri;
import androidx.annotation.Nullable;
import androidx.media3.common.MediaMetadata;
import com.google.common.util.concurrent.O_0032;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public interface BitmapLoader {
    O_0032 decodeBitmap(byte[] bArr);

    O_0032 loadBitmap(Uri uri);

    @Nullable
    O_0032 loadBitmapFromMetadata(MediaMetadata mediaMetadata);

    boolean supportsMimeType(String str);
}
