package androidx.media3.exoplayer.upstream;

import androidx.media3.common.MediaItem;
import com.google.common.collect.O_0034;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class O_0006 {
    public static /* synthetic */ CmcdConfiguration O_0001(MediaItem mediaItem) {
        String string = UUID.randomUUID().toString();
        String str = mediaItem.mediaId;
        if (str == null) {
            str = "";
        }
        return new CmcdConfiguration(string, str, new CmcdConfiguration.RequestConfig() { // from class: androidx.media3.exoplayer.upstream.CmcdConfiguration.Factory.1
            @Override // androidx.media3.exoplayer.upstream.CmcdConfiguration.RequestConfig
            public final /* synthetic */ O_0034 getCustomData() {
                return O_0005.O_0001(this);
            }

            @Override // androidx.media3.exoplayer.upstream.CmcdConfiguration.RequestConfig
            public final /* synthetic */ int getRequestedMaximumThroughputKbps(int i) {
                return O_0005.O_0002(this, i);
            }

            @Override // androidx.media3.exoplayer.upstream.CmcdConfiguration.RequestConfig
            public final /* synthetic */ boolean isKeyAllowed(String str2) {
                return O_0005.O_0003(this, str2);
            }
        });
    }
}
