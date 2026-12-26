package androidx.media3.datasource;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import androidx.annotation.Nullable;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.BitmapLoader;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.google.common.base.O_0026;
import com.google.common.util.concurrent.O_0032;
import com.google.common.util.concurrent.O_0035;
import com.google.common.util.concurrent.O_0053;
import com.google.common.util.concurrent.O_0083;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class DataSourceBitmapLoader implements BitmapLoader {
    public static final O_0026 DEFAULT_EXECUTOR_SERVICE = p_0047.O_0001.O_0018(new O_0006());
    private final DataSource.Factory dataSourceFactory;
    private final O_0035 listeningExecutorService;
    private final int maximumOutputDimension;

    @Nullable
    private final BitmapFactory.Options options;

    public DataSourceBitmapLoader(Context context) {
        this((O_0035) Assertions.checkStateNotNull((O_0035) DEFAULT_EXECUTOR_SERVICE.get()), new DefaultDataSource.Factory(context));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Bitmap lambda$decodeBitmap$1(byte[] bArr) {
        try { return BitmapUtil.decode(bArr, bArr.length, this.options, this.maximumOutputDimension); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Bitmap lambda$loadBitmap$2(Uri uri) {
        return load(this.dataSourceFactory.createDataSource(), uri, this.options, this.maximumOutputDimension);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static O_0035 lambda$static$0() {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        if (executorServiceNewSingleThreadExecutor instanceof O_0035) {
            return (O_0035) executorServiceNewSingleThreadExecutor;
        }
        return executorServiceNewSingleThreadExecutor instanceof ScheduledExecutorService ? new O_0083((ScheduledExecutorService) executorServiceNewSingleThreadExecutor) : new O_0053(executorServiceNewSingleThreadExecutor);
    }

    private static Bitmap load(DataSource dataSource, Uri uri, @Nullable BitmapFactory.Options options, int i) {
        try {
            try { dataSource.open(new DataSpec(uri)); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
            byte[] toEnd = DataSourceUtil.readToEnd(dataSource);
            try { return BitmapUtil.decode(toEnd, toEnd.length, options, i); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
        } finally {
            try { dataSource.close(); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
        }
    }

    @Override // androidx.media3.common.util.BitmapLoader
    public O_0032 decodeBitmap(byte[] bArr) {
        return ((O_0053) this.listeningExecutorService).O_0001(new O_0005(this, bArr, 0));
    }

    @Override // androidx.media3.common.util.BitmapLoader
    public O_0032 loadBitmap(Uri uri) {
        return ((O_0053) this.listeningExecutorService).O_0001(new O_0005(this, uri, 1));
    }

    @Override // androidx.media3.common.util.BitmapLoader
    public final /* synthetic */ O_0032 loadBitmapFromMetadata(MediaMetadata mediaMetadata) {
        return androidx.media3.common.util.O_0002.O_0001(this, mediaMetadata);
    }

    @Override // androidx.media3.common.util.BitmapLoader
    public boolean supportsMimeType(String str) {
        return Util.isBitmapFactorySupportedMimeType(str);
    }

    public DataSourceBitmapLoader(O_0035 o_0035, DataSource.Factory factory) {
        this(o_0035, factory, null);
    }

    public DataSourceBitmapLoader(O_0035 o_0035, DataSource.Factory factory, @Nullable BitmapFactory.Options options) {
        this(o_0035, factory, options, -1);
    }

    public DataSourceBitmapLoader(O_0035 o_0035, DataSource.Factory factory, @Nullable BitmapFactory.Options options, int i) {
        this.listeningExecutorService = o_0035;
        this.dataSourceFactory = factory;
        this.options = options;
        this.maximumOutputDimension = i;
    }
}
