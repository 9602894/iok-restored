package androidx.media3.exoplayer.offline;

import androidx.media3.datasource.cache.CacheWriter;
import androidx.media3.exoplayer.scheduler.RequirementsWatcher;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0005 implements RequirementsWatcher.Listener, CacheWriter.ProgressListener {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ Object f2615O_0001;

    public /* synthetic */ O_0005(Object obj) {
        this.f2615O_0001 = obj;
    }

    @Override // androidx.media3.datasource.cache.CacheWriter.ProgressListener
    public void onProgress(long j, long j2, long j3) {
        ((ProgressiveDownloader) this.f2615O_0001).onProgress(j, j2, j3);
    }

    @Override // androidx.media3.exoplayer.scheduler.RequirementsWatcher.Listener
    public void onRequirementsStateChanged(RequirementsWatcher requirementsWatcher, int i) {
        ((DownloadManager) this.f2615O_0001).onRequirementsStateChanged(requirementsWatcher, i);
    }
}
