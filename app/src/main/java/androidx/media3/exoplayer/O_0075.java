package androidx.media3.exoplayer;

import androidx.media3.common.Timeline;
import androidx.media3.exoplayer.source.TrackGroupArray;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0075 implements MetadataRetriever.MetadataRetrieverInternal.OnPreparedListener, MetadataRetriever.MetadataRetrieverInternal.OnFailureListener {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ MetadataRetriever f2418O_0001;

    public /* synthetic */ O_0075(MetadataRetriever metadataRetriever) {
        this.f2418O_0001 = metadataRetriever;
    }

    @Override // androidx.media3.exoplayer.MetadataRetriever.MetadataRetrieverInternal.OnFailureListener
    public void onFailure(Exception exc) {
        this.f2418O_0001.lambda$startPreparation$1(exc);
    }

    @Override // androidx.media3.exoplayer.MetadataRetriever.MetadataRetrieverInternal.OnPreparedListener
    public void onPrepared(TrackGroupArray trackGroupArray, Timeline timeline) {
        this.f2418O_0001.lambda$startPreparation$0(trackGroupArray, timeline);
    }
}
