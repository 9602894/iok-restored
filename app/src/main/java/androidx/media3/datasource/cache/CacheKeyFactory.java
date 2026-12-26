package androidx.media3.datasource.cache;

import p_0023.O_0004;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.datasource.DataSpec;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public interface CacheKeyFactory {
    public static final CacheKeyFactory DEFAULT = new O_0004(14);

    String buildCacheKey(DataSpec dataSpec);
}
