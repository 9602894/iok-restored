package androidx.media3.exoplayer.trackselection;

import android.os.Bundle;
import androidx.media3.exoplayer.source.TrackGroupArray;
import com.google.common.base.O_0004;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0005 implements O_0004 {
    public O_0005(int arg0) {}


    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2713O_0001;

    @Override // com.google.common.base.O_0004
    public final Object apply(Object obj) {
        switch (this.f2713O_0001) {
            case 0:
                return ((TrackGroupArray) obj).toBundle();
            case 1:
                return ((DefaultTrackSelector.SelectionOverride) obj).toBundle();
            case 2:
                return TrackGroupArray.fromBundle((Bundle) obj);
            default:
                return DefaultTrackSelector.SelectionOverride.fromBundle((Bundle) obj);
        }
    }
}
