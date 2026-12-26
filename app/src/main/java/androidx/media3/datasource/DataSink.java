package androidx.media3.datasource;

import androidx.media3.common.util.UnstableApi;
import androidx.media3.datasource.cache.CacheDataSink.CacheDataSinkException;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public interface DataSink {

    public interface Factory {
        DataSink createDataSink();
    }

    void close() throws IOException, CacheDataSinkException;

    void open(DataSpec dataSpec) throws CacheDataSinkException;

    void write(byte[] bArr, int i, int i2) throws CacheDataSinkException;
}
