package androidx.media3.common;

import androidx.media3.common.util.UnstableApi;
import androidx.media3.datasource.AssetDataSource.AssetDataSourceException;
import androidx.media3.datasource.ContentDataSource.ContentDataSourceException;
import androidx.media3.datasource.DataSourceException;
import androidx.media3.datasource.FileDataSource.FileDataSourceException;
import androidx.media3.datasource.RawResourceDataSource.RawResourceDataSourceException;
import androidx.media3.datasource.UdpDataSource.UdpDataSourceException;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public interface DataReader {
    int read(byte[] bArr, int i, int i2) throws AssetDataSourceException, FileDataSourceException, DataSourceException, UdpDataSourceException, ContentDataSourceException, RawResourceDataSourceException, IOException;
}
