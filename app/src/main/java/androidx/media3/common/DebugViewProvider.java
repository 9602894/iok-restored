package androidx.media3.common;

import android.view.SurfaceView;
import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public interface DebugViewProvider {
    public static final DebugViewProvider NONE = new p_0023.O_0004(8);

    @Nullable
    SurfaceView getDebugPreviewSurfaceView(int i, int i2);
}
