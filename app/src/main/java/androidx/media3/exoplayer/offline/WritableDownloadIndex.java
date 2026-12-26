package androidx.media3.exoplayer.offline;

import androidx.annotation.WorkerThread;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.database.DatabaseIOException;

/* JADX INFO: loaded from: classes.dex */
@WorkerThread
@UnstableApi
public interface WritableDownloadIndex extends DownloadIndex {
    void putDownload(Download download) throws DatabaseIOException;

    void removeDownload(String str) throws DatabaseIOException;

    void setDownloadingStatesToQueued() throws DatabaseIOException;

    void setStatesToRemoving() throws DatabaseIOException;

    void setStopReason(int i) throws DatabaseIOException;

    void setStopReason(String str, int i) throws DatabaseIOException;
}
