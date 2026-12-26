package androidx.media3.exoplayer.offline;

import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.database.DatabaseIOException;

/* JADX INFO: loaded from: classes.dex */
@WorkerThread
@UnstableApi
public interface DownloadIndex {
    @Nullable
    Download getDownload(String str) throws DatabaseIOException;

    DownloadCursor getDownloads(int... iArr) throws DatabaseIOException;
}
